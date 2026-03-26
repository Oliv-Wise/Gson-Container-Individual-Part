package com.google.gson.internal.bind;
 
import static com.google.common.truth.Truth.assertThat;
 
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import org.junit.Test;
 
public final class LongAsStringAdapterTest {
 
  @Test
  public void testReadLongValue() throws IOException {
    JsonReader reader = new JsonReader(new StringReader("123456789"));
 
    Number result = TypeAdapters.LONG_AS_STRING.read(reader);
 
    assertThat(result).isEqualTo(123456789L);
  }
 
  @Test
  public void testWriteLongAsJsonString() throws IOException {
    StringWriter stringWriter = new StringWriter();
    JsonWriter writer = new JsonWriter(stringWriter);
 
    TypeAdapters.LONG_AS_STRING.write(writer, 42L);
    writer.close();
 
    assertThat(stringWriter.toString()).isEqualTo("\"42\"");
  }
 
  @Test
  public void testWriteNull() throws IOException {
    StringWriter stringWriter = new StringWriter();
    JsonWriter writer = new JsonWriter(stringWriter);

    TypeAdapters.LONG_AS_STRING.write(writer, null);
    writer.close();

    assertThat(stringWriter.toString()).isEqualTo("null");
  }

  @Test
  public void testReadNull() throws IOException {
    JsonReader reader = new JsonReader(new StringReader("null"));
    Number result = TypeAdapters.LONG_AS_STRING.read(reader);
    assertThat(result).isNull();
  }
}
