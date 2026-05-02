<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.klef.fsad.exam.Hospital" %>
<!DOCTYPE html>
<html>
<head>
    <title>Hospital Management</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f4f4f4; }
        h2   { color: #333; }
        form { background: white; padding: 20px; border-radius: 8px; width: 400px; margin-bottom: 30px; }
        input, select { width: 100%; padding: 8px; margin: 6px 0 12px 0; box-sizing: border-box; }
        button { background: #4CAF50; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }
        table { width: 100%; border-collapse: collapse; background: white; border-radius: 8px; overflow: hidden; }
        th    { background: #4CAF50; color: white; padding: 10px; }
        td    { padding: 10px; border-bottom: 1px solid #ddd; text-align: center; }
        tr:hover { background: #f1f1f1; }
    </style>
</head>
<body>

    <h2>Add Hospital</h2>
    <form action="hospital" method="post">
        <label>Name:</label>
        <input type="text" name="name" required />

        <label>Description:</label>
        <input type="text" name="description" required />

        <label>Date:</label>
        <input type="date" name="date" required />

        <label>Status:</label>
        <select name="status">
            <option value="Active">Active</option>
            <option value="Inactive">Inactive</option>
        </select>

        <button type="submit">Insert</button>
    </form>

    <h2>Hospital Records</h2>
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Description</th>
            <th>Date</th>
            <th>Status</th>
        </tr>
        <%
            List<Hospital> hospitals = (List<Hospital>) request.getAttribute("hospitals");
            if (hospitals != null) {
                for (Hospital h : hospitals) {
        %>
        <tr>
            <td><%= h.getId() %></td>
            <td><%= h.getName() %></td>
            <td><%= h.getDescription() %></td>
            <td><%= h.getDate() %></td>
            <td><%= h.getStatus() %></td>
        </tr>
        <%
                }
            }
        %>
    </table>

</body>
</html>
