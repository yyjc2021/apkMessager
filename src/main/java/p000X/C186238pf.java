package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186238pf extends C0JW {

    /* renamed from: $t */
    public final int f403$t;
    public final boolean A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186238pf(int i) {
        this(false, 1);
        this.f403$t = i;
        this.f403$t = 1;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f403$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof C186238pf)) {
            return false;
        }
        C186238pf c186238pf = (C186238pf) obj;
        return c186238pf.f403$t == i && this.A00 == c186238pf.A00;
    }

    public int hashCode() {
        switch (this.f403$t) {
            case 0:
            case 1:
                return AbstractC56782gY.A02(this.A00);
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        return this.f403$t != 0 ? super.toString() : AbstractC10760Rg.A0T("CallStatusShowingAction(showing=", ')', this.A00);
    }

    @NeverInline
    public C186238pf(boolean z, int i) {
        this.f403$t = i;
        this.A00 = z;
    }
}
