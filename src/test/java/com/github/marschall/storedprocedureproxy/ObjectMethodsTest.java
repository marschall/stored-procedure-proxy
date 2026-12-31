package com.github.marschall.storedprocedureproxy;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ObjectMethodsTest {

  private DataSource dataSource;

  private Connection connection;

  private SimpleProcedures procedures;

  @BeforeEach
  public void setUp() throws SQLException {
    this.dataSource = mock(DataSource.class);
    this.connection = mock(Connection.class);
    DatabaseMetaData metaData = mock(DatabaseMetaData.class);

    when(this.dataSource.getConnection()).thenReturn(this.connection);
    when(this.connection.getMetaData()).thenReturn(metaData);
    when(metaData.getDatabaseProductName()).thenReturn("junit");
    when(this.connection.prepareCall(anyString())).thenThrow(SQLException.class);
    this.procedures = ProcedureCallerFactory.build(SimpleProcedures.class, this.dataSource);
  }

  @Test
  public void testEquals() {
    assertEquals(this.procedures, this.procedures);
    assertNotEquals(this.procedures, null);
  }

  @Test
  public void testToString() {
    assertThat(this.procedures.toString()).contains(SimpleProcedures.class.getName());
  }

  @Test
  public void testHashCode() {
    this.procedures.hashCode();
  }

  interface SimpleProcedures {

  }

}
