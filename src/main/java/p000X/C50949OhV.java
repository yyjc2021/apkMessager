package p000X;

/* renamed from: X.OhV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50949OhV implements InterfaceC161707hY {

    /* renamed from: $t */
    public final int f3072$t;
    public final Object A00;
    public final Object A01;

    public C50949OhV(Object obj, Object obj2, int i) {
        this.f3072$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC161707hY
    public final void BUk(Object obj) {
        switch (this.f3072$t) {
            case 6:
                ((InterfaceC55964RtM) obj).C1o((C6NK) this.A00, (C6O3) this.A01);
                break;
            case 7:
                ((InterfaceC55964RtM) obj).CKx((C52294Pk8) this.A01);
                break;
            case 10:
                ((InterfaceC55964RtM) obj).C2F((Exception) this.A01);
                break;
        }
    }
}
