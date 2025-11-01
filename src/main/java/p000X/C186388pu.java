package p000X;

/* renamed from: X.8pu */
/* loaded from: classes5.dex */
public final class C186388pu extends C0JW {

    /* renamed from: $t */
    public final int f418$t;
    public final String A00;
    public final boolean A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186388pu(int i) {
        this(false, (String) null);
        this.f418$t = i;
        this.f418$t = 0;
    }

    public boolean equals(Object obj) {
        switch (this.f418$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186388pu)) {
                    return false;
                }
                C186388pu c186388pu = (C186388pu) obj;
                return c186388pu.f418$t == 0 && this.A01 == c186388pu.A01 && C24750yX.areEqual(this.A00, c186388pu.A00);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186388pu)) {
                    return false;
                }
                C186388pu c186388pu2 = (C186388pu) obj;
                return c186388pu2.f418$t == 1 && C24750yX.areEqual(this.A00, c186388pu2.A00) && this.A01 == c186388pu2.A01;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA03;
        int iA02;
        switch (this.f418$t) {
            case 0:
                iA03 = AbstractC93734aB.A06(this.A01);
                iA02 = C18P.A05(this.A00);
                break;
            case 1:
                iA03 = AbstractC93734aB.A03(this.A00);
                iA02 = AbstractC56782gY.A02(this.A01);
                break;
            default:
                return super.hashCode();
        }
        return iA03 + iA02;
    }

    public C186388pu(boolean z, String str) {
        this.f418$t = 0;
        this.A01 = z;
        this.A00 = str;
    }

    public C186388pu(String str, boolean z) {
        this.f418$t = 1;
        this.A00 = str;
        this.A01 = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186388pu() {
        this(false, (String) null);
        this.f418$t = 0;
    }
}
