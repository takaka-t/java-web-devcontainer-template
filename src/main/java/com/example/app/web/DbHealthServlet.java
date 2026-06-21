package com.example.app.web;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.app.db.DbConnectionFactory;

public class DbHealthServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DbConnectionFactory connectionFactory = new DbConnectionFactory();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        response.setContentType("text/plain; charset=UTF-8");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        try (Connection connection = connectionFactory.getConnection()) {
            int connectionCheck = checkConnection(connection);
            int messageCount = countSampleMessages(connection);
            String latestMessage = findLatestSampleMessage(connection);

            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write(
                    "OK: PostgreSQL connection is available.\n"
                            + "connectionCheck=" + connectionCheck + "\n"
                            + "sampleMessages.count=" + messageCount + "\n"
                            + "sampleMessages.latestMessage=" + latestMessage);

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(
                    "NG: PostgreSQL health check failed. message=" + e.getMessage());
        }
    }

    private int checkConnection(Connection connection) throws Exception {
        try (
                PreparedStatement statement = connection.prepareStatement("select 1");
                ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getInt(1);
            }

            throw new IllegalStateException("Connection check returned no result.");
        }
    }

    private int countSampleMessages(Connection connection) throws Exception {
        try (
                PreparedStatement statement = connection.prepareStatement(
                        "select count(*) from sample_messages");
                ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getInt(1);
            }

            throw new IllegalStateException("Sample message count returned no result.");
        }
    }

    private String findLatestSampleMessage(Connection connection) throws Exception {
        try (
                PreparedStatement statement = connection.prepareStatement(
                        "select message from sample_messages order by id desc limit 1");
                ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getString("message");
            }

            return "(no data)";
        }
    }
}