package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import p000X.AnonymousClass001;
import p000X.C52327Pki;

/* loaded from: classes5.dex */
public final class JsonPrimitive extends JsonElement {
    public final Object value;

    public JsonPrimitive(Boolean bool) {
        bool.getClass();
        this.value = bool;
    }

    public static boolean isIntegral(JsonPrimitive jsonPrimitive) {
        Object obj = jsonPrimitive.value;
        if (obj instanceof Number) {
            return (obj instanceof BigInteger) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte);
        }
        return false;
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ JsonElement deepCopy() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
                Object obj2 = this.value;
                if (obj2 == null) {
                    if (jsonPrimitive.value == null) {
                    }
                } else if (isIntegral(this) && isIntegral(jsonPrimitive)) {
                    if (getAsNumber().longValue() == jsonPrimitive.getAsNumber().longValue()) {
                        return true;
                    }
                } else {
                    if (!(obj2 instanceof Number) || !(jsonPrimitive.value instanceof Number)) {
                        return obj2.equals(jsonPrimitive.value);
                    }
                    double dDoubleValue = getAsNumber().doubleValue();
                    double dDoubleValue2 = jsonPrimitive.getAsNumber().doubleValue();
                    if (dDoubleValue != dDoubleValue2) {
                        if (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.gson.JsonElement
    public BigDecimal getAsBigDecimal() {
        Object obj = this.value;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public BigInteger getAsBigInteger() {
        Object obj = this.value;
        return obj instanceof BigInteger ? (BigInteger) obj : new BigInteger(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        Object obj = this.value;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
        return this.value instanceof Number ? getAsNumber().byteValue() : Byte.parseByte(getAsString());
    }

    @Override // com.google.gson.JsonElement
    @Deprecated
    public char getAsCharacter() {
        String asString = getAsString();
        if (asString.isEmpty()) {
            throw AnonymousClass001.A0q("String value is empty");
        }
        return asString.charAt(0);
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
        return this.value instanceof Number ? getAsNumber().doubleValue() : Double.parseDouble(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
        return this.value instanceof Number ? getAsNumber().floatValue() : Float.parseFloat(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
        return this.value instanceof Number ? getAsNumber().intValue() : Integer.parseInt(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
        return this.value instanceof Number ? getAsNumber().longValue() : Long.parseLong(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public Number getAsNumber() {
        Object obj = this.value;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new C52327Pki((String) obj);
        }
        throw AnonymousClass001.A0q("Primitive is neither a number nor a string");
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
        return this.value instanceof Number ? getAsNumber().shortValue() : Short.parseShort(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public String getAsString() {
        Object asNumber = this.value;
        if (asNumber instanceof String) {
            return (String) asNumber;
        }
        if (asNumber instanceof Number) {
            asNumber = getAsNumber();
        } else if (!(asNumber instanceof Boolean)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(asNumber, "Unexpected value type: ", sbA0k);
            throw new AssertionError(sbA0k.toString());
        }
        return asNumber.toString();
    }

    public int hashCode() {
        long jDoubleToLongBits;
        Object obj = this.value;
        if (obj == null) {
            return 31;
        }
        if (isIntegral(this)) {
            jDoubleToLongBits = getAsNumber().longValue();
        } else {
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(getAsNumber().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public boolean isBoolean() {
        return this.value instanceof Boolean;
    }

    public boolean isNumber() {
        return this.value instanceof Number;
    }

    public boolean isString() {
        return this.value instanceof String;
    }

    public JsonPrimitive(String str) {
        str.getClass();
        this.value = str;
    }

    @Override // com.google.gson.JsonElement
    public JsonPrimitive deepCopy() {
        return this;
    }

    public JsonPrimitive(Character ch) {
        ch.getClass();
        this.value = ch.toString();
    }

    public JsonPrimitive(Number number) {
        number.getClass();
        this.value = number;
    }
}
