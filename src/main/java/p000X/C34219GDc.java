package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.GDc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34219GDc {
    public static volatile EnumC34131dQ A06;
    public final int A00;
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final EnumC34131dQ A04;
    public final Set A05;

    public C34219GDc(EnumC34131dQ enumC34131dQ, String str, String str2, Set set, int i, boolean z) {
        C2N6.A07(str, "description");
        this.A01 = str;
        this.A04 = enumC34131dQ;
        this.A00 = i;
        this.A03 = z;
        ECF.A1Y(str2);
        this.A02 = str2;
        this.A05 = Collections.unmodifiableSet(set);
        String str3 = this.A02;
        if (str3 == null || str3.length() == 0) {
            throw C18N.A0k();
        }
    }

    public EnumC34131dQ A00() {
        if (this.A05.contains("icon")) {
            return this.A04;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = EnumC34131dQ.A4X;
                }
            }
        }
        return A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34219GDc) {
                C34219GDc c34219GDc = (C34219GDc) obj;
                if (!C24750yX.areEqual(this.A01, c34219GDc.A01) || A00() != c34219GDc.A00() || this.A00 != c34219GDc.A00 || this.A03 != c34219GDc.A03 || !C24750yX.areEqual(this.A02, c34219GDc.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02((((C2N6.A03(this.A01) * 31) + AbstractC165647oU.A08(A00())) * 31) + this.A00, this.A03));
    }
}
