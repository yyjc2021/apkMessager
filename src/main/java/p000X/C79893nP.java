package p000X;

/* renamed from: X.3nP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79893nP {
    public C29X A00 = C29X.A02;

    public final void A00(C28u c28u) {
        C29X c29x = this.A00;
        C61692qy c61692qy = new C61692qy(C0RG.A00, c28u, 1);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        this.A00 = new C29X(c29x, c61692qy);
    }

    public final void A01(AnonymousClass277 anonymousClass277, float f) {
        Integer num;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(f);
        int iOrdinal = anonymousClass277.ordinal();
        C29X c29x = this.A00;
        switch (iOrdinal) {
            case 1:
                num = C0RG.A0A;
                break;
            case 2:
            default:
                num = C0RG.A0B;
                break;
            case 3:
                num = C0RG.A0D;
                break;
        }
        this.A00 = new C29X(c29x != C29X.A02 ? c29x : null, new C61682qx(num, 0, jDoubleToRawLongBits));
    }
}
