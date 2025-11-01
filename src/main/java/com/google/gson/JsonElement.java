package com.google.gson;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import p000X.AbstractC1286364i;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C179858ct;
import p000X.C18P;

/* loaded from: classes5.dex */
public abstract class JsonElement {
    @Deprecated
    public JsonElement() {
    }

    public abstract JsonElement deepCopy();

    public BigDecimal getAsBigDecimal() {
        throw AbstractC165647oU.A0e(this);
    }

    public BigInteger getAsBigInteger() {
        throw AbstractC165647oU.A0e(this);
    }

    public boolean getAsBoolean() {
        throw AbstractC165647oU.A0e(this);
    }

    public byte getAsByte() {
        throw AbstractC165647oU.A0e(this);
    }

    @Deprecated
    public char getAsCharacter() {
        throw AbstractC165647oU.A0e(this);
    }

    public double getAsDouble() {
        throw AbstractC165647oU.A0e(this);
    }

    public float getAsFloat() {
        throw AbstractC165647oU.A0e(this);
    }

    public int getAsInt() {
        throw AbstractC165647oU.A0e(this);
    }

    public JsonArray getAsJsonArray() {
        if (this instanceof JsonArray) {
            return (JsonArray) this;
        }
        throw C18P.A0d(this, "Not a JSON Array: ", AnonymousClass001.A0k());
    }

    public C179858ct getAsJsonNull() {
        if (this instanceof C179858ct) {
            return (C179858ct) this;
        }
        throw C18P.A0d(this, "Not a JSON Null: ", AnonymousClass001.A0k());
    }

    public JsonObject getAsJsonObject() {
        if (this instanceof JsonObject) {
            return (JsonObject) this;
        }
        throw C18P.A0d(this, "Not a JSON Object: ", AnonymousClass001.A0k());
    }

    public JsonPrimitive getAsJsonPrimitive() {
        if (this instanceof JsonPrimitive) {
            return (JsonPrimitive) this;
        }
        throw C18P.A0d(this, "Not a JSON Primitive: ", AnonymousClass001.A0k());
    }

    public long getAsLong() {
        throw AbstractC165647oU.A0e(this);
    }

    public Number getAsNumber() {
        throw AbstractC165647oU.A0e(this);
    }

    public short getAsShort() {
        throw AbstractC165647oU.A0e(this);
    }

    public String getAsString() {
        throw AbstractC165647oU.A0e(this);
    }

    public boolean isJsonArray() {
        return this instanceof JsonArray;
    }

    public boolean isJsonNull() {
        return this instanceof C179858ct;
    }

    public boolean isJsonObject() {
        return this instanceof JsonObject;
    }

    public boolean isJsonPrimitive() {
        return this instanceof JsonPrimitive;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.A02 = true;
            AbstractC1286364i.A0F.write(jsonWriter, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
