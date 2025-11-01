package p000X;

/* renamed from: X.9Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195019Hy extends C0JW implements C4GI {

    /* renamed from: $t */
    public final int f676$t;
    public final String A00;
    public final boolean A01;

    public C195019Hy(String str, boolean z, int i) {
        this.f676$t = i;
        C24750yX.A0G(str, 1);
        this.A00 = str;
        this.A01 = z;
    }

    @Override // p000X.C4GI
    public int AVp() {
        return this.f676$t != 0 ? 37 : 35;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f676$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C195019Hy)) {
            return false;
        }
        C195019Hy c195019Hy = (C195019Hy) obj;
        return c195019Hy.f676$t == i && C24750yX.areEqual(this.A00, c195019Hy.A00) && this.A01 == c195019Hy.A01;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A03(this.A00), this.A01);
    }
}
