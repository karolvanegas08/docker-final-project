const express = require('express');
const axios = require('axios');

const app = express();

app.get('/report', async (req, res) => {

    try {

        const javaResponse = await axios.get(
            'http://java-service:8080/students'
        );

        const pythonResponse = await axios.get(
            'http://python-service:5000/stats'
        );

        res.json({
            java_service: javaResponse.data,
            python_service: pythonResponse.data
        });

    } catch (error) {

        res.status(500).json({
            error: 'Error connecting services'
        });
    }
});

app.listen(3000, () => {

    console.log('Node service running on port 3000');
});