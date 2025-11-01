package p000X;

/* loaded from: classes6.dex */
public final class DHP implements InterfaceC60101U7x {

    /* renamed from: $t */
    public final int f1215$t;
    public final Object A00;
    public final Object A01;

    public DHP(C118825ig c118825ig, HTZ htz, int i) {
        this.f1215$t = i;
        this.A01 = htz;
        this.A00 = c118825ig;
    }

    public static void A00(DHP dhp, C36443HSz c36443HSz) {
        C24750yX.A0G(c36443HSz, 0);
        c36443HSz.A04(dhp.A01, 0);
        c36443HSz.A03(dhp.A00);
    }

    @Override // p000X.InterfaceC60101U7x
    public /* bridge */ /* synthetic */ void CwG(C36443HSz c36443HSz, Object obj) {
        switch (this.f1215$t) {
            case 0:
                c36443HSz.A02(this.A01);
                c36443HSz.A03(this.A00);
                break;
            case 1:
                A00(this, c36443HSz);
                break;
            case 2:
                A00(this, c36443HSz);
                break;
            case 3:
                A00(this, c36443HSz);
                break;
            default:
                A00(this, c36443HSz);
                break;
        }
    }
}
