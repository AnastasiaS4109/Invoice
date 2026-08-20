package com.invoice.main.database;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class DbConnection {
    private static final String INVOICE = "INVOICE";
    private static final Logger logger = LogManager.getLogger(DbConnection.class);


    public static String getDatabase() {
        return INVOICE;
    }

    public static Connection createConnection(String dataBase) throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/" + dataBase + "?serverTimezone=Europe/Moscow", "root", "Trd32kn!!");
    }


    public static int createTable(String table, String creation) throws SQLException {
        logger.info("public static int createTable(String table, String creation) throws SQLException ");
        int i = 0;
        try (Connection connection = DbConnection.createConnection(INVOICE);
             Statement statement = connection.createStatement()) {
            i = statement.executeUpdate("CREATE TABLE " + getDatabase() + "." + table + creation);
        }
        return i;
    }

    public static int drop(String table) {
        logger.info("public static int delete(String table)");
        int rtn = 0;
        try (Connection connection = DbConnection.createConnection(DbConnection.getDatabase());
             Statement stm = connection.createStatement()) {
            rtn = stm.executeUpdate("drop table " + getDatabase() + "." + table);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return rtn;
    }

    public static void insert(String table, HashMap<String, String> map) throws SQLException {
        logger.info("public static int insert(String database, String table, HashMap<String, String> map)");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String database = DbConnection.getDatabase();
            try (Connection connection = DbConnection.createConnection(database);
                 PreparedStatement preparedStatement = connection.prepareStatement("insert into " + database + "." + table + " values (?,?)")) {
                preparedStatement.setString(1, entry.getKey());
                preparedStatement.setString(2, entry.getValue());
                preparedStatement.execute();
            } catch (SQLException throwables) {
                new RuntimeException(throwables);
            }
        }
    }

    public static String select(String table, String field, String keyField, String keyValue) throws SQLException {
        logger.info("public static int createTable(String table, String creation) throws SQLException ");
        ResultSet resultSet;
        String value = "";
        try (Connection connection = DbConnection.createConnection(INVOICE);
             Statement statement = connection.createStatement()) {
            resultSet = statement.executeQuery("select " + field + " from " + getDatabase() + "." + table + " where " + keyField + " = '" + keyValue + "'");
            while (resultSet.next()) {
                value = String.valueOf(resultSet.getObject(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return value;
    }

    public static HashMap<String, String> readTable(String table) throws SQLException {
        logger.info("public static int createTable(String table, String creation) throws SQLException ");
        HashMap<String, String> content = new HashMap<>();
        ResultSet resultSet;
        try (Connection connection = DbConnection.createConnection(INVOICE);
             Statement statement = connection.createStatement()) {
            resultSet = statement.executeQuery("select * from " + getDatabase() + "." + table);
            while (resultSet.next()) {
                content.put(String.valueOf(resultSet.getObject(1)), String.valueOf(resultSet.getObject(2)));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return content;
    }

    public static int update(String table, String field, String value, String keyField, String keyValue) throws SQLException {
        logger.info("public static int createTable(String table, String creation) throws SQLException ");
        int i;
        try (Connection connection = DbConnection.createConnection(INVOICE);
             Statement statement = connection.createStatement()) {
            i = statement.executeUpdate("update " + getDatabase() + "." + table + " set " + field + " = " + "'" + value + "'" + " where " + keyField + " = " + "'" + keyValue + "'");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return i;
    }

    public static int delete(String table, String keyField, String keyValue) throws SQLException {
        logger.info("public static int createTable(String table, String creation) throws SQLException ");
        int i;
        try (Connection connection = DbConnection.createConnection(INVOICE);
             Statement statement = connection.createStatement()) {
            i = statement.executeUpdate("delete from " + getDatabase() + "." + table + " where " + keyField + " = " + "'" + keyValue + "'");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return i;
    }

    public static int emptyTable(String table) {
        logger.info("public static int delete(String table)");
        int rtn = 0;
        try (Connection connection = DbConnection.createConnection(DbConnection.getDatabase());
             Statement stm = connection.createStatement()) {
            rtn = stm.executeUpdate("delete from " + table);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return rtn;
    }

    public static void main(String[] args) throws SQLException {
        //DbConnection.drop(SqlTable.LOGIN.toString());
        //DbConnection.drop(SqlTable.CODE.toString().toLowerCase());
       // DbConnection.createTable("code", " (" + Column.CODE_MO + " VARCHAR (50), " + Column.PASSWORD + " VARCHAR (200))");
        //DbConnection.insert("code", new HashMap<>(Map.of("600007", "!ng2d1?s4^R", "600053", "28!?%akf1$F")));
        //System.out.println(select(SqlTable.CODE.toString(), Column.PASSWORD.name(), Column.CODE_MO.name(), "600007"));
        //System.out.println(update(SqlTable.CODE.toString(), Column.PASSWORD.name(), "12345", Column.CODE_MO.name(), "600007"));
        //System.out.println(delete(SqlTable.CODE.toString(), Column.CODE_MO.toString(), "600053"));
        //System.out.println(readTable(SqlTable.CODE.toString()));
  }
}
