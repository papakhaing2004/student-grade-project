from flask import Flask, request, jsonify
import pandas as pd
from sklearn.linear_model import LinearRegression
import joblib

app = Flask(__name__)

# Load your trained model instead of retraining every time!
model = joblib.load("final_grade_model.pkl")  # use joblib.dump(model, ...) after training

@app.route('/predict', methods=['POST'])
def predict():
    data = request.get_json()
    input_df = pd.DataFrame([data])
    prediction = model.predict(input_df)[0]
    prediction = max(0, min(100, prediction))
    return jsonify({'predicted_grade': round(prediction, 2)})

if __name__ == '__main__':
    app.run(port=5000)