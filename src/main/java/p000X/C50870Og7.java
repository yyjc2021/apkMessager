package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.Og7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50870Og7 extends TypeAdapter {

    /* renamed from: $t */
    public final int f3058$t;

    public C50870Og7(int i) {
        this.f3058$t = i;
    }

    public static JsonElement A00(JsonReader jsonReader, Integer num) throws C52131Pcf {
        int iIntValue = num.intValue();
        if (iIntValue == 6) {
            String strA0P = jsonReader.A0P();
            C52327Pki c52327Pki = new C52327Pki();
            c52327Pki.value = strA0P;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new JsonPrimitive(c52327Pki);
        }
        if (iIntValue == 5) {
            return new JsonPrimitive(jsonReader.A0P());
        }
        if (iIntValue == 7) {
            return new JsonPrimitive(Boolean.valueOf(jsonReader.A0X()));
        }
        if (iIntValue != 8) {
            throw C18O.A0W("Unexpected token: ", AbstractC53806Qbd.A02(num));
        }
        jsonReader.A0U();
        return C179858ct.A00;
    }

    private void A01(JsonElement jsonElement, JsonWriter jsonWriter) throws IOException {
        if (jsonElement == null || (jsonElement instanceof C179858ct)) {
            jsonWriter.A09();
            return;
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            Object obj = asJsonPrimitive.value;
            if (obj instanceof Number) {
                jsonWriter.A0D((Number) obj);
                return;
            } else if (obj instanceof Boolean) {
                jsonWriter.A0H(asJsonPrimitive.getAsBoolean());
                return;
            } else {
                jsonWriter.A0G(obj instanceof String ? (String) obj : asJsonPrimitive.getAsString());
                return;
            }
        }
        if (jsonElement instanceof JsonArray) {
            jsonWriter.A05();
            Iterator it = jsonElement.getAsJsonArray().iterator();
            while (it.hasNext()) {
                A01((JsonElement) it.next(), jsonWriter);
            }
            jsonWriter.A07();
            return;
        }
        if (!(jsonElement instanceof JsonObject)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(jsonElement, "Couldn't write ", sbA0k);
            throw C18O.A0R(sbA0k);
        }
        jsonWriter.A06();
        for (Map.Entry entry : jsonElement.getAsJsonObject().entrySet()) {
            jsonWriter.A0F((String) entry.getKey());
            A01((JsonElement) entry.getValue(), jsonWriter);
        }
        jsonWriter.A08();
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0240 A[PHI: r4
      0x0240: PHI (r4v15 java.lang.String) = (r4v6 java.lang.String), (r4v13 java.lang.String), (r4v17 java.lang.String) binds: [B:129:0x01f9, B:77:0x0135, B:71:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x029b A[SYNTHETIC] */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) throws C52131Pcf, NumberFormatException {
        JsonElement jsonArray;
        JsonElement jsonArray2;
        boolean z;
        String strNextToken;
        switch (this.f3058$t) {
            case 0:
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                jsonReader.A0Q();
                while (jsonReader.A0W()) {
                    try {
                        AnonymousClass001.A1J(arrayListA0t, jsonReader.A0I());
                    } catch (NumberFormatException e) {
                        throw new C79503mi(e);
                    }
                }
                jsonReader.A0S();
                int size = arrayListA0t.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, AbstractC50864Ofz.A0D(arrayListA0t, i));
                }
                return atomicIntegerArray;
            case 1:
                if (jsonReader.A0K() != C0RG.A1G) {
                    try {
                        return Long.valueOf(jsonReader.A0J());
                    } catch (NumberFormatException e2) {
                        throw new C79503mi(e2);
                    }
                }
                jsonReader.A0U();
                return null;
            case 2:
                if (jsonReader.A0K() != C0RG.A1G) {
                    String strA0P = jsonReader.A0P();
                    if (strA0P.length() == 1) {
                        return Character.valueOf(strA0P.charAt(0));
                    }
                    throw new C79503mi(AbstractC10760Rg.A0x("Expecting character, got: ", strA0P, "; at ", jsonReader.A0M()));
                }
                jsonReader.A0U();
                return null;
            case 3:
                Integer numA0K = jsonReader.A0K();
                if (numA0K != C0RG.A1G) {
                    return numA0K == C0RG.A15 ? Boolean.toString(jsonReader.A0X()) : jsonReader.A0P();
                }
                jsonReader.A0U();
                return null;
            case 4:
                if (jsonReader.A0K() != C0RG.A1G) {
                    String strA0P2 = jsonReader.A0P();
                    try {
                        return new BigDecimal(strA0P2);
                    } catch (NumberFormatException e3) {
                        throw C55181Rc1.A00(jsonReader, strA0P2, "' as BigDecimal; at path ", e3);
                    }
                }
                jsonReader.A0U();
                return null;
            case 5:
                if (jsonReader.A0K() != C0RG.A1G) {
                    String strA0P3 = jsonReader.A0P();
                    try {
                        return new BigInteger(strA0P3);
                    } catch (NumberFormatException e4) {
                        throw C55181Rc1.A00(jsonReader, strA0P3, "' as BigInteger; at path ", e4);
                    }
                }
                jsonReader.A0U();
                return null;
            case 6:
                if (jsonReader.A0K() != C0RG.A1G) {
                    String strA0P4 = jsonReader.A0P();
                    C52327Pki c52327Pki = new C52327Pki();
                    c52327Pki.value = strA0P4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c52327Pki;
                }
                jsonReader.A0U();
                return null;
            case 7:
                if (jsonReader.A0K() != C0RG.A1G) {
                    return AnonymousClass001.A0o(jsonReader.A0P());
                }
                jsonReader.A0U();
                return null;
            case 8:
                throw AnonymousClass001.A0q("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 9:
                if (jsonReader.A0K() != C0RG.A1G) {
                    return new StringBuffer(jsonReader.A0P());
                }
                jsonReader.A0U();
                return null;
            case 10:
                strNextToken = null;
                if (jsonReader.A0K() != C0RG.A1G) {
                    String strA0P5 = jsonReader.A0P();
                    if (!StrictModeDI.empty.equals(strA0P5)) {
                        return new URL(strA0P5);
                    }
                } else {
                    jsonReader.A0U();
                }
                return strNextToken;
            case 11:
                strNextToken = null;
                if (jsonReader.A0K() != C0RG.A1G) {
                    try {
                        String strA0P6 = jsonReader.A0P();
                        if (!StrictModeDI.empty.equals(strA0P6)) {
                            return new URI(strA0P6);
                        }
                    } catch (URISyntaxException e5) {
                        throw new C51981PQq(e5);
                    }
                }
                return strNextToken;
            case 12:
                if (jsonReader.A0K() != C0RG.A1G) {
                    return InetAddress.getByName(jsonReader.A0P());
                }
                jsonReader.A0U();
                return null;
            case 13:
                if (jsonReader.A0K() != C0RG.A1G) {
                    String strA0P7 = jsonReader.A0P();
                    try {
                        return UUID.fromString(strA0P7);
                    } catch (IllegalArgumentException e6) {
                        throw C55181Rc1.A00(jsonReader, strA0P7, "' as UUID; at path ", e6);
                    }
                }
                jsonReader.A0U();
                return null;
            case 14:
                String strA0P8 = jsonReader.A0P();
                try {
                    return Currency.getInstance(strA0P8);
                } catch (IllegalArgumentException e7) {
                    throw C55181Rc1.A00(jsonReader, strA0P8, "' as Currency; at path ", e7);
                }
            case 15:
                if (jsonReader.A0K() != C0RG.A1G) {
                    jsonReader.A0R();
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    while (jsonReader.A0K() != C0RG.A0N) {
                        String strA0O = jsonReader.A0O();
                        int iA0I = jsonReader.A0I();
                        if ("year".equals(strA0O)) {
                            i2 = iA0I;
                        } else if ("month".equals(strA0O)) {
                            i3 = iA0I;
                        } else if ("dayOfMonth".equals(strA0O)) {
                            i4 = iA0I;
                        } else if ("hourOfDay".equals(strA0O)) {
                            i5 = iA0I;
                        } else if ("minute".equals(strA0O)) {
                            i6 = iA0I;
                        } else if ("second".equals(strA0O)) {
                            i7 = iA0I;
                        }
                    }
                    jsonReader.A0T();
                    return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
                }
                jsonReader.A0U();
                return null;
            case 16:
                if (jsonReader.A0K() != C0RG.A1G) {
                    StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.A0P(), "_");
                    String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                    String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                    strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                    if (strNextToken3 == null) {
                        if (strNextToken == null) {
                            return new Locale(strNextToken2);
                        }
                    } else if (strNextToken == null) {
                        return new Locale(strNextToken2, strNextToken3);
                    }
                    return new Locale(strNextToken2, strNextToken3, strNextToken);
                }
                jsonReader.A0U();
                return strNextToken;
            case 17:
                if (jsonReader instanceof C51991PRg) {
                    C51991PRg c51991PRg = (C51991PRg) jsonReader;
                    Integer numA0K2 = c51991PRg.A0K();
                    if (numA0K2 == C0RG.A0Y || numA0K2 == C0RG.A01 || numA0K2 == C0RG.A0N || numA0K2 == C0RG.A1O) {
                        throw C18O.A0X("Unexpected ", AbstractC53806Qbd.A02(numA0K2), " when reading a JsonElement.");
                    }
                    Object objA0m = AbstractC50863Ofy.A0m(c51991PRg);
                    c51991PRg.A0V();
                    return objA0m;
                }
                Integer numA0K3 = jsonReader.A0K();
                int iIntValue = numA0K3.intValue();
                if (iIntValue == 0) {
                    jsonReader.A0Q();
                    jsonArray = new JsonArray();
                } else {
                    if (iIntValue != 2) {
                        return A00(jsonReader, numA0K3);
                    }
                    jsonReader.A0R();
                    jsonArray = new JsonObject();
                }
                ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
                while (true) {
                    if (jsonReader.A0W()) {
                        String strA0O2 = jsonArray instanceof JsonObject ? jsonReader.A0O() : null;
                        Integer numA0K4 = jsonReader.A0K();
                        int iIntValue2 = numA0K4.intValue();
                        if (iIntValue2 == 0) {
                            jsonReader.A0Q();
                            jsonArray2 = new JsonArray();
                        } else if (iIntValue2 != 2) {
                            z = false;
                            jsonArray2 = A00(jsonReader, numA0K4);
                            if (jsonArray instanceof JsonArray) {
                                ((JsonObject) jsonArray).add(strA0O2, jsonArray2);
                            } else {
                                ((JsonArray) jsonArray).add(jsonArray2);
                            }
                            if (!z) {
                                arrayDequeA11.addLast(jsonArray);
                                jsonArray = jsonArray2;
                            }
                        } else {
                            jsonReader.A0R();
                            jsonArray2 = new JsonObject();
                        }
                        z = true;
                        if (jsonArray instanceof JsonArray) {
                        }
                        if (!z) {
                        }
                    } else {
                        if (jsonArray instanceof JsonArray) {
                            jsonReader.A0S();
                        } else {
                            jsonReader.A0T();
                        }
                        if (arrayDequeA11.isEmpty()) {
                            return jsonArray;
                        }
                        jsonArray = (JsonElement) arrayDequeA11.removeLast();
                    }
                }
                break;
            case 18:
                BitSet bitSet = new BitSet();
                jsonReader.A0Q();
                Integer numA0K5 = jsonReader.A0K();
                int i8 = 0;
                while (numA0K5 != C0RG.A01) {
                    int iIntValue3 = numA0K5.intValue();
                    if (iIntValue3 == 6 || iIntValue3 == 5) {
                        int iA0I2 = jsonReader.A0I();
                        if (iA0I2 == 0) {
                            continue;
                        } else {
                            if (iA0I2 != 1) {
                                throw new C79503mi(AbstractC10760Rg.A0F(iA0I2, "Invalid bitset value ", ", expected 0 or 1; at path ", jsonReader.A0M()));
                            }
                            bitSet.set(i8);
                        }
                    } else {
                        if (iIntValue3 != 7) {
                            throw new C79503mi(AbstractC10760Rg.A0x("Invalid bitset value type: ", AbstractC53806Qbd.A02(numA0K5), "; at path ", jsonReader.A0L()));
                        }
                        if (jsonReader.A0X()) {
                            bitSet.set(i8);
                        }
                    }
                    i8++;
                    numA0K5 = jsonReader.A0K();
                }
                jsonReader.A0S();
                return bitSet;
            case 19:
                Integer numA0K6 = jsonReader.A0K();
                if (numA0K6 != C0RG.A1G) {
                    return Boolean.valueOf(numA0K6 == C0RG.A0j ? Boolean.parseBoolean(jsonReader.A0P()) : jsonReader.A0X());
                }
                jsonReader.A0U();
                return null;
            case 20:
                if (jsonReader.A0K() != C0RG.A1G) {
                    return Boolean.valueOf(jsonReader.A0P());
                }
                jsonReader.A0U();
                return null;
            case 21:
                if (jsonReader.A0K() != C0RG.A1G) {
                    try {
                        int iA0I3 = jsonReader.A0I();
                        if (iA0I3 > 255 || iA0I3 < -128) {
                            throw new C79503mi(AbstractC10760Rg.A0F(iA0I3, "Lossy conversion from ", " to byte; at path ", jsonReader.A0M()));
                        }
                        return Byte.valueOf((byte) iA0I3);
                    } catch (NumberFormatException e8) {
                        throw new C79503mi(e8);
                    }
                }
                jsonReader.A0U();
                return null;
            case 22:
                if (jsonReader.A0K() != C0RG.A1G) {
                    try {
                        int iA0I4 = jsonReader.A0I();
                        if (iA0I4 > 65535 || iA0I4 < -32768) {
                            throw new C79503mi(AbstractC10760Rg.A0F(iA0I4, "Lossy conversion from ", " to short; at path ", jsonReader.A0M()));
                        }
                        return Short.valueOf((short) iA0I4);
                    } catch (NumberFormatException e9) {
                        throw new C79503mi(e9);
                    }
                }
                jsonReader.A0U();
                return null;
            case 23:
                if (jsonReader.A0K() != C0RG.A1G) {
                    try {
                        return Integer.valueOf(jsonReader.A0I());
                    } catch (NumberFormatException e10) {
                        throw new C79503mi(e10);
                    }
                }
                jsonReader.A0U();
                return null;
            case 24:
                try {
                    return AbstractC50863Ofy.A18(jsonReader.A0I());
                } catch (NumberFormatException e11) {
                    throw new C79503mi(e11);
                }
            case 25:
                return AbstractC36435HSq.A1K(jsonReader.A0X());
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        long jLongValue;
        String strValueOf;
        int iByteValue;
        switch (this.f3058$t) {
            case 0:
                jsonWriter.A05();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i = 0; i < length; i++) {
                    jsonWriter.A0B(r6.get(i));
                }
                jsonWriter.A07();
                return;
            case 1:
                Number number = (Number) obj;
                if (number != null) {
                    jLongValue = number.longValue();
                    jsonWriter.A0B(jLongValue);
                    return;
                }
                jsonWriter.A09();
                return;
            case 2:
                strValueOf = obj != null ? String.valueOf(obj) : null;
                jsonWriter.A0G(strValueOf);
                return;
            case 3:
                strValueOf = (String) obj;
                jsonWriter.A0G(strValueOf);
                return;
            case 4:
            case 5:
            case 6:
                jsonWriter.A0D((Number) obj);
                return;
            case 7:
            case 9:
            case 13:
            case 16:
                if (obj != null) {
                    strValueOf = obj.toString();
                }
                jsonWriter.A0G(strValueOf);
                return;
            case 8:
                throw AnonymousClass001.A0q(AbstractC10760Rg.A0k("Attempted to serialize java.lang.Class: ", ((Class) obj).getName(), ". Forgot to register a type adapter?"));
            case 10:
                URL url = (URL) obj;
                if (url != null) {
                    strValueOf = url.toExternalForm();
                }
                jsonWriter.A0G(strValueOf);
                return;
            case 11:
                URI uri = (URI) obj;
                if (uri != null) {
                    strValueOf = uri.toASCIIString();
                }
                jsonWriter.A0G(strValueOf);
                return;
            case 12:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress != null) {
                    strValueOf = inetAddress.getHostAddress();
                }
                jsonWriter.A0G(strValueOf);
                return;
            case 14:
                strValueOf = ((Currency) obj).getCurrencyCode();
                jsonWriter.A0G(strValueOf);
                return;
            case 15:
                if (((Calendar) obj) != null) {
                    jsonWriter.A06();
                    jsonWriter.A0F("year");
                    jsonWriter.A0B(r6.get(1));
                    jsonWriter.A0F("month");
                    jsonWriter.A0B(r6.get(2));
                    jsonWriter.A0F("dayOfMonth");
                    jsonWriter.A0B(r6.get(5));
                    jsonWriter.A0F("hourOfDay");
                    jsonWriter.A0B(r6.get(11));
                    jsonWriter.A0F("minute");
                    jsonWriter.A0B(r6.get(12));
                    jsonWriter.A0F("second");
                    jsonWriter.A0B(r6.get(13));
                    jsonWriter.A08();
                    return;
                }
                jsonWriter.A09();
                return;
            case 17:
                A01((JsonElement) obj, jsonWriter);
                return;
            case 18:
                BitSet bitSet = (BitSet) obj;
                jsonWriter.A05();
                int length2 = bitSet.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    jsonWriter.A0B(bitSet.get(i2) ? 1L : 0L);
                }
                jsonWriter.A07();
                return;
            case 19:
                jsonWriter.A0C((Boolean) obj);
                return;
            case 20:
                if (obj == null) {
                    strValueOf = StrictModeDI.empty;
                }
                jsonWriter.A0G(strValueOf);
                return;
            case 21:
                Number number2 = (Number) obj;
                if (number2 != null) {
                    iByteValue = number2.byteValue();
                    jLongValue = iByteValue;
                    jsonWriter.A0B(jLongValue);
                    return;
                }
                jsonWriter.A09();
                return;
            case 22:
                Number number3 = (Number) obj;
                if (number3 != null) {
                    iByteValue = number3.shortValue();
                    jLongValue = iByteValue;
                    jsonWriter.A0B(jLongValue);
                    return;
                }
                jsonWriter.A09();
                return;
            case 23:
                Number number4 = (Number) obj;
                if (number4 != null) {
                    iByteValue = number4.intValue();
                    jLongValue = iByteValue;
                    jsonWriter.A0B(jLongValue);
                    return;
                }
                jsonWriter.A09();
                return;
            case 24:
                iByteValue = ((AtomicInteger) obj).get();
                jLongValue = iByteValue;
                jsonWriter.A0B(jLongValue);
                return;
            case 25:
                jsonWriter.A0H(((AtomicBoolean) obj).get());
                return;
            default:
                return;
        }
    }
}
