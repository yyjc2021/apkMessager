package p000X;

/* loaded from: classes6.dex */
public final class BR2 extends C0JW {

    /* renamed from: $t */
    public final int f1055$t;
    public final long A00;
    public final boolean A01;

    public BR2(long j, int i, boolean z) {
        this.f1055$t = i;
        this.A00 = j;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f1055$t) {
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof BR2)) {
            return false;
        }
        BR2 br2 = (BR2) obj;
        return br2.f1055$t == i && this.A00 == br2.A00 && this.A01 == br2.A01;
    }

    public int hashCode() {
        switch (this.f1055$t) {
            case 1:
            case 2:
                return AbstractC93734aB.A00(AbstractC22358AkJ.A03(this.A00), this.A01);
            default:
                return super.hashCode();
        }
    }
}
