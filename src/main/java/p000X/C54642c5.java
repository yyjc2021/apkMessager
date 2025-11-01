package p000X;

import java.util.Arrays;

/* renamed from: X.2c5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54642c5 {
    public final String A00;
    public final String A01;
    public final String A02;
    public final boolean A03 = false;

    public C54642c5(String str, String str2) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C54642c5)) {
            return super.equals(obj);
        }
        C54642c5 c54642c5 = (C54642c5) obj;
        return AbstractC54002ao.A01(this.A01, c54642c5.A01) && AbstractC54002ao.A01(this.A02, c54642c5.A02) && AbstractC54002ao.A01(this.A00, c54642c5.A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, this.A00});
    }

    public C54642c5(String str, String str2, String str3) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = str3;
    }
}
