import streamlit as st
import pandas as pd
from sklearn.linear_model import LinearRegression
import joblib
import json

# Title
st.title("📘 Student Final Grade Prediction App")

# Load dataset
@st.cache_data
def load_data():
    return pd.read_csv("student_dataset_60.csv")

data = load_data()

# Show dataset
st.subheader("📊 Dataset Preview")
st.dataframe(data)

# Split features and target
X = data[['Attendance', 'Assignment1', 'Assignment2', 'Quiz', 'Midterm']]
y = data['FinalGrade']

# Train model
model = LinearRegression()
model.fit(X, y)

# ----------------------------
# ✅ EXPORT MODEL HERE
# ----------------------------

# 1. Export model using joblib
joblib.dump(model, "final_grade_model.pkl")

# 2. Export coefficients (optional)
params = {
    "coef": model.coef_.tolist(),
    "intercept": float(model.intercept_)
}

with open("model_params.json", "w") as f:
    json.dump(params, f, indent=4)

st.success("Model exported: final_grade_model.pkl + model_params.json")
# ----------------------------

st.subheader("📝 Enter New Student Data to Predict Final Grade")

attendance = st.number_input("Attendance (%)", min_value=0, max_value=100, value=80)
assign1 = st.number_input("Assignment 1 Score", min_value=0, max_value=100, value=75)
assign2 = st.number_input("Assignment 2 Score", min_value=0, max_value=100, value=80)
quiz = st.number_input("Quiz Score", min_value=0, max_value=100, value=70)
midterm = st.number_input("Midterm Score", min_value=0, max_value=100, value=65)

if st.button("Predict Final Grade"):
    new_data = pd.DataFrame(
        [[attendance, assign1, assign2, quiz, midterm]],
        columns=['Attendance', 'Assignment1', 'Assignment2', 'Quiz', 'Midterm']
    )

    prediction = model.predict(new_data)[0]
    prediction = max(0, min(100, prediction))

    st.success(f"🎉 Predicted Final Grade: **{round(prediction, 2)}**")
