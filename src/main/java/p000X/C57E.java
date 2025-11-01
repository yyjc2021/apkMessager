package p000X;

import java.util.Arrays;

/* renamed from: X.57E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57E {
    public final String A00;
    public final C57I A01;
    public final C57K A02;

    public C57E(String str, String str2, C57I c57i, C57K c57k) {
        this.A01 = c57i;
        this.A00 = str;
        this.A02 = c57k;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C57E)) {
            return false;
        }
        C57E c57e = (C57E) obj;
        return C24750yX.areEqual(this.A01, c57e.A01) && C24750yX.areEqual(this.A00, c57e.A00);
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.A01, this.A00});
    }

    public C57E(String str, String str2, C57I c57i) {
        this.A01 = c57i;
        this.A00 = str;
        String strA01 = C57J.A01(C0RG.A0C);
        this.A02 = new C57K(strA01, strA01);
    }

    public C57E(String str, C57I c57i, C57K c57k) {
        C24750yX.A0G(str, 2);
        this.A01 = c57i;
        this.A00 = str;
        this.A02 = c57k;
    }

    public C57E(String str, C57I c57i) {
        C24750yX.A0G(str, 2);
        this.A01 = c57i;
        this.A00 = str;
        String strA01 = C57J.A01(C0RG.A0C);
        this.A02 = new C57K(strA01, strA01);
    }

    public C57E() {
        this("", new C57I());
    }
}
