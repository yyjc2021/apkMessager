package com.google.gson.stream;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import p000X.AbstractC10760Rg;
import p000X.AbstractC83773um;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C179858ct;
import p000X.C179868cw;
import p000X.C18P;

/* loaded from: classes5.dex */
public class JsonWriter implements Closeable, Flushable {
    public static final Pattern A07 = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] A08;
    public static final String[] A09;
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public int[] A04;
    public String A05;
    public final Writer A06;

    static {
        String[] strArr = new String[128];
        A09 = strArr;
        int i = 0;
        do {
            strArr[i] = String.format("\\u%04x", Integer.valueOf(i));
            i++;
        } while (i <= 31);
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        A08 = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        int[] iArr = new int[32];
        this.A04 = iArr;
        this.A00 = 0;
        this.A00 = 1;
        iArr[0] = 6;
        this.A03 = true;
        if (writer == null) {
            throw AnonymousClass001.A0R("out == null");
        }
        this.A06 = writer;
    }

    private void A00() throws IOException {
        int i;
        int i2 = this.A00;
        if (i2 == 0) {
            throw AnonymousClass001.A0P("JsonWriter is closed.");
        }
        int[] iArr = this.A04;
        int i3 = i2 - 1;
        int i4 = iArr[i3];
        if (i4 == 1) {
            iArr[i3] = 2;
            return;
        }
        if (i4 == 2) {
            this.A06.append(',');
            return;
        }
        if (i4 != 4) {
            i = 7;
            if (i4 != 6) {
                if (i4 != 7) {
                    throw AnonymousClass001.A0P("Nesting problem.");
                }
                if (!this.A02) {
                    throw AnonymousClass001.A0P("JSON must have only one top-level value.");
                }
            }
        } else {
            this.A06.append((CharSequence) ":");
            i = 5;
        }
        this.A04[this.A00 - 1] = i;
    }

    private void A01() throws IOException {
        if (this.A05 != null) {
            int i = this.A00;
            if (i == 0) {
                throw AnonymousClass001.A0P("JsonWriter is closed.");
            }
            int i2 = this.A04[i - 1];
            if (i2 == 5) {
                this.A06.write(44);
            } else if (i2 != 3) {
                throw AnonymousClass001.A0P("Nesting problem.");
            }
            this.A04[this.A00 - 1] = 4;
            A04(this.A05);
            this.A05 = null;
        }
    }

    private void A02(int i, char c) throws IOException {
        A00();
        int i2 = this.A00;
        int[] iArrCopyOf = this.A04;
        if (i2 == iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i2 * 2);
            this.A04 = iArrCopyOf;
        }
        int i3 = this.A00;
        this.A00 = i3 + 1;
        iArrCopyOf[i3] = i;
        this.A06.write(c);
    }

    private void A03(int i, int i2, char c) throws IOException {
        int i3 = this.A00;
        if (i3 == 0) {
            throw AnonymousClass001.A0P("JsonWriter is closed.");
        }
        int i4 = i3 - 1;
        int i5 = this.A04[i4];
        if (i5 != i2 && i5 != i) {
            throw AnonymousClass001.A0P("Nesting problem.");
        }
        String str = this.A05;
        if (str != null) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0Z("Dangling name: ", str));
        }
        this.A00 = i4;
        this.A06.write(c);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A04(String str) throws IOException {
        String str2;
        String[] strArr = this.A01 ? A08 : A09;
        Writer writer = this.A06;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < '\u0080') {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == '\u2028') {
                    str2 = "\\u2028";
                } else if (cCharAt == '\u2029') {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public void A05() throws IOException {
        if (!(this instanceof C179868cw)) {
            A01();
            A02(1, '[');
        } else {
            C179868cw c179868cw = (C179868cw) this;
            JsonArray jsonArray = new JsonArray();
            C179868cw.A00(jsonArray, c179868cw);
            c179868cw.A02.add(jsonArray);
        }
    }

    public void A06() throws IOException {
        if (!(this instanceof C179868cw)) {
            A01();
            A02(3, '{');
        } else {
            C179868cw c179868cw = (C179868cw) this;
            JsonObject jsonObject = new JsonObject();
            C179868cw.A00(jsonObject, c179868cw);
            c179868cw.A02.add(jsonObject);
        }
    }

    public void A07() throws IOException {
        if (!(this instanceof C179868cw)) {
            A03(1, 2, ']');
            return;
        }
        C179868cw c179868cw = (C179868cw) this;
        List list = c179868cw.A02;
        if (list.isEmpty() || c179868cw.A01 != null) {
            throw new IllegalStateException();
        }
        if (!(list.get(AnonymousClass001.A05(list)) instanceof JsonArray)) {
            throw new IllegalStateException();
        }
        list.remove(AnonymousClass001.A05(list));
    }

    public void A08() throws IOException {
        if (!(this instanceof C179868cw)) {
            A03(3, 5, '}');
            return;
        }
        C179868cw c179868cw = (C179868cw) this;
        List list = c179868cw.A02;
        if (list.isEmpty() || c179868cw.A01 != null) {
            throw new IllegalStateException();
        }
        if (!(list.get(AnonymousClass001.A05(list)) instanceof JsonObject)) {
            throw new IllegalStateException();
        }
        list.remove(AnonymousClass001.A05(list));
    }

    public void A09() {
        if (this instanceof C179868cw) {
            C179868cw.A00(C179858ct.A00, (C179868cw) this);
            return;
        }
        if (this.A05 != null) {
            if (!this.A03) {
                this.A05 = null;
                return;
            }
            A01();
        }
        A00();
        this.A06.write(StrictModeDI.empty);
    }

    public void A0A(double d) throws IOException {
        if (this instanceof C179868cw) {
            C179868cw c179868cw = (C179868cw) this;
            if (((JsonWriter) c179868cw).A02 || !(Double.isNaN(d) || Double.isInfinite(d))) {
                C179868cw.A00(new JsonPrimitive(Double.valueOf(d)), c179868cw);
                return;
            } else {
                StringBuilder sbA0n = AnonymousClass001.A0n("JSON forbids NaN and infinities: ");
                sbA0n.append(d);
                throw AnonymousClass001.A0L(sbA0n.toString());
            }
        }
        A01();
        if (this.A02 || !(Double.isNaN(d) || Double.isInfinite(d))) {
            A00();
            this.A06.append((CharSequence) Double.toString(d));
        } else {
            StringBuilder sbA0n2 = AnonymousClass001.A0n("Numeric values must be finite, but was ");
            sbA0n2.append(d);
            throw AnonymousClass001.A0L(sbA0n2.toString());
        }
    }

    public void A0B(long j) throws IOException {
        if (this instanceof C179868cw) {
            C179868cw.A00(new JsonPrimitive(Long.valueOf(j)), (C179868cw) this);
        } else {
            A01();
            A00();
            this.A06.write(Long.toString(j));
        }
    }

    public void A0C(Boolean bool) throws IOException {
        if (this instanceof C179868cw) {
            C179868cw c179868cw = (C179868cw) this;
            if (bool == null) {
                c179868cw.A09();
                return;
            } else {
                C179868cw.A00(new JsonPrimitive(bool), c179868cw);
                return;
            }
        }
        if (bool == null) {
            A09();
            return;
        }
        A01();
        A00();
        this.A06.write(bool.booleanValue() ? "true" : "false");
    }

    public void A0D(Number number) throws IOException {
        if (this instanceof C179868cw) {
            C179868cw c179868cw = (C179868cw) this;
            if (number == null) {
                c179868cw.A09();
                return;
            }
            if (!((JsonWriter) c179868cw).A02) {
                double dDoubleValue = number.doubleValue();
                if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                    throw AnonymousClass002.A05(number, "JSON forbids NaN and infinities: ", AnonymousClass001.A0k());
                }
            }
            C179868cw.A00(new JsonPrimitive(number), c179868cw);
            return;
        }
        if (number == null) {
            A09();
            return;
        }
        A01();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !A07.matcher(string).matches()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("String created by ");
                sbA0k.append(cls);
                throw AnonymousClass001.A0L(C18P.A0n(" is not a valid JSON number: ", string, sbA0k));
            }
        } else if (!this.A02) {
            throw AbstractC10760Rg.A04("Numeric values must be finite, but was ", string);
        }
        A00();
        this.A06.append((CharSequence) string);
    }

    public void A0E(String str) throws IOException {
        if (this instanceof C179868cw) {
            throw new UnsupportedOperationException();
        }
        if (str == null) {
            A09();
            return;
        }
        A01();
        A00();
        this.A06.append((CharSequence) str);
    }

    public void A0F(String str) {
        if (!(this instanceof C179868cw)) {
            if (str == null) {
                throw AnonymousClass001.A0R("name == null");
            }
            if (this.A05 != null) {
                throw new IllegalStateException();
            }
            if (this.A00 == 0) {
                throw AnonymousClass001.A0P("JsonWriter is closed.");
            }
            this.A05 = str;
            return;
        }
        C179868cw c179868cw = (C179868cw) this;
        AbstractC83773um.A00(str, "name == null");
        List list = c179868cw.A02;
        if (list.isEmpty() || c179868cw.A01 != null) {
            throw new IllegalStateException();
        }
        if (!(list.get(AnonymousClass001.A05(list)) instanceof JsonObject)) {
            throw new IllegalStateException();
        }
        c179868cw.A01 = str;
    }

    public void A0G(String str) throws IOException {
        if (this instanceof C179868cw) {
            C179868cw c179868cw = (C179868cw) this;
            if (str == null) {
                c179868cw.A09();
                return;
            } else {
                C179868cw.A00(new JsonPrimitive(str), c179868cw);
                return;
            }
        }
        if (str == null) {
            A09();
            return;
        }
        A01();
        A00();
        A04(str);
    }

    public void A0H(boolean z) throws IOException {
        if (this instanceof C179868cw) {
            C179868cw.A00(new JsonPrimitive(Boolean.valueOf(z)), (C179868cw) this);
            return;
        }
        A01();
        A00();
        this.A06.write(z ? "true" : "false");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this instanceof C179868cw) {
            List list = ((C179868cw) this).A02;
            if (!list.isEmpty()) {
                throw new IOException("Incomplete document");
            }
            list.add(C179868cw.A03);
            return;
        }
        this.A06.close();
        int i = this.A00;
        if (i > 1 || (i == 1 && this.A04[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.A00 = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this instanceof C179868cw) {
            return;
        }
        if (this.A00 == 0) {
            throw AnonymousClass001.A0P("JsonWriter is closed.");
        }
        this.A06.flush();
    }
}
