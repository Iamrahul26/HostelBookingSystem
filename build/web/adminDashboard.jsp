<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.sql.*, com.hostelbooking.dao.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard | Hostel Booking</title>
</head>
<body>
    <h1>Admin Dashboard</h1>
    <h3>Welcome, <%= ((com.hostelbooking.model.User)session.getAttribute("user")).getName() %></h3>

    <h2>Add Room</h2>
    <form action="addRoom" method="post">
        Room No: <input type="text" name="room_number" required><br>
        Type: <input type="text" name="type" required><br>
        Capacity: <input type="number" name="capacity" required><br>
        Price: <input type="number" step="0.01" name="price" required><br>
        <input type="submit" value="Add Room">
    </form>

    <h2>All Rooms</h2>
    <table border="1" cellpadding="10">
        <tr><th>ID</th><th>Room No</th><th>Type</th><th>Capacity</th><th>Price</th><th>Status</th></tr>
        <%
            try {
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM rooms");
                while (rs.next()) {
        %>
        <tr>
            <td><%= rs.getInt("id") %></td>
            <td><%= rs.getString("room_number") %></td>
            <td><%= rs.getString("type") %></td>
            <td><%= rs.getInt("capacity") %></td>
            <td><%= rs.getDouble("price") %></td>
            <td><%= rs.getString("status") %></td>
        </tr>
        <%
                }
                rs.close();
                st.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        %>
    </table>
</body>
</html>
