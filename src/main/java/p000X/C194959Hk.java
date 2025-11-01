package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194959Hk extends C0JW {

    /* renamed from: $t */
    public final int f671$t = 1;
    public boolean A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public C194959Hk(String str, String str2, boolean z) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A03 = z;
        this.A02 = str2;
    }

    public boolean equals(Object obj) {
        C194959Hk c194959Hk;
        if (this.f671$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C194959Hk)) {
                return false;
            }
            c194959Hk = (C194959Hk) obj;
            if (c194959Hk.f671$t != 1 || !C24750yX.areEqual(this.A01, c194959Hk.A01) || this.A03 != c194959Hk.A03) {
                return false;
            }
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C194959Hk)) {
                return false;
            }
            c194959Hk = (C194959Hk) obj;
            if (c194959Hk.f671$t != 0 || this.A00 != c194959Hk.A00 || this.A03 != c194959Hk.A03 || !C24750yX.areEqual(this.A01, c194959Hk.A01)) {
                return false;
            }
        }
        return C24750yX.areEqual(this.A02, c194959Hk.A02);
    }

    public int hashCode() {
        int iA01;
        int iHashCode;
        if (this.f671$t != 0) {
            iA01 = AbstractC93734aB.A03(this.A01);
            iHashCode = AbstractC56782gY.A02(this.A03);
        } else {
            iA01 = AbstractC56782gY.A01(AbstractC93734aB.A06(this.A00), this.A03);
            iHashCode = this.A01.hashCode();
        }
        return ((iA01 + iHashCode) * 31) + C18P.A05(this.A02);
    }

    public C194959Hk(String str, boolean z) {
        this(str, null, z);
    }

    @NeverInline
    public C194959Hk(String str, String str2, boolean z, boolean z2) {
        this.A00 = z;
        this.A03 = z2;
        this.A01 = str;
        this.A02 = str2;
    }
}
