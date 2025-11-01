package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3Ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70113Ji {
    public final int A00;
    public final String A01;

    @NeverInline
    public C70113Ji(String str, int i) {
        this.A01 = str;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C70113Ji)) {
            return false;
        }
        C70113Ji c70113Ji = (C70113Ji) obj;
        return C24750yX.areEqual(c70113Ji.A01, this.A01) && c70113Ji.A00 == this.A00;
    }

    public int hashCode() {
        return C18P.A06(this.A01) + this.A00;
    }
}
