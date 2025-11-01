package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78553kt extends C0JW {
    public final Integer A00;
    public final boolean A01;

    @NeverInline
    public C78553kt(boolean z, Integer num) {
        C24750yX.A0G(num, 2);
        this.A01 = z;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C78553kt) {
                C78553kt c78553kt = (C78553kt) obj;
                if (this.A01 != c78553kt.A01 || this.A00 != c78553kt.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = AbstractC56782gY.A02(this.A01) * 31;
        int iIntValue = this.A00.intValue();
        return iA02 + (1 != iIntValue ? "DEFAULT" : "CUSTOM").hashCode() + iIntValue;
    }
}
