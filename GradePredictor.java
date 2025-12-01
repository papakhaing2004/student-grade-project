package src.ParentDashboard;

import java.io.*;
import java.net.*;
import org.json.JSONObject;

public class GradePredictor {
    // Returns predicted grade from Python API
    public static double predictGrade(Student student) {
        try {
            URL url = new URL("http://127.0.0.1:5000/predict");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true);

            JSONObject json = new JSONObject();
            json.put("Attendance", student.getAttendance());
            json.put("Assignment1", student.getAssignment1());
            json.put("Assignment2", student.getAssignment2());
            json.put("Quiz", student.getQuiz());
            json.put("Midterm", student.getMidterm());

            OutputStream os = con.getOutputStream();
            os.write(json.toString().getBytes());
            os.flush();
            os.close();

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();
            con.disconnect();

            JSONObject response = new JSONObject(content.toString());
            return response.getDouble("predicted_grade");
        } catch (Exception e) {
            e.printStackTrace();
            return -1; // error value
        }
    }
}