package p000X;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class S1C implements InterfaceC44636Kzv {
    public Boolean A00;
    public String A01;
    public final JsonToken A02;

    public S1C(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        this.A02 = jsonTokenPeek;
        int i = S1D.A00[jsonTokenPeek.ordinal()];
        if (i == 1) {
            this.A00 = Boolean.valueOf(jsonReader.nextBoolean());
            return;
        }
        if (i == 2) {
            jsonReader.nextNull();
        } else {
            if (i != 3 && i != 4) {
                throw AnonymousClass001.A0P("can't read value");
            }
            this.A01 = jsonReader.nextString();
        }
    }

    public static IOException A00(S1C s1c) {
        StringBuilder sb = new StringBuilder();
        sb.append("type mis matching");
        sb.append(s1c.A02);
        return new IOException(sb.toString());
    }

    @Override // p000X.InterfaceC44636Kzv
    public boolean AC8() throws IOException {
        Boolean bool = this.A00;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw A00(this);
    }

    @Override // p000X.InterfaceC44636Kzv
    public int BUN() throws IOException {
        String str = this.A01;
        if (str != null) {
            return Integer.valueOf(str).intValue();
        }
        throw A00(this);
    }

    @Override // p000X.InterfaceC44636Kzv
    public boolean BZc() {
        return this.A02 == JsonToken.NULL;
    }

    @Override // p000X.InterfaceC44636Kzv
    public long Bhz() throws IOException {
        String str = this.A01;
        if (str != null) {
            return Long.valueOf(str).longValue();
        }
        throw A00(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Long, java.lang.Number] */
    @Override // p000X.InterfaceC44636Kzv
    public Number Bmv() throws IOException, NumberFormatException {
        String strValueOf = this.A01;
        if (strValueOf == 0) {
            throw A00(this);
        }
        try {
            strValueOf = Long.valueOf((String) strValueOf);
            return strValueOf;
        } catch (NumberFormatException unused) {
            return Double.valueOf(strValueOf);
        }
    }

    @Override // p000X.InterfaceC44636Kzv
    public String DDh() throws IOException {
        String str = this.A01;
        if (str != null) {
            return str;
        }
        throw A00(this);
    }
}
