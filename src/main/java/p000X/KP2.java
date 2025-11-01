package p000X;

/* loaded from: classes8.dex */
public final class KP2 implements InterfaceC44395Kvy {

    /* renamed from: $t */
    public final int f2462$t;
    public final Object A00;

    public KP2(Object obj, int i) {
        this.f2462$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0062  */
    @Override // p000X.InterfaceC44395Kvy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CGj() {
        KL4 kl4;
        KL5 kl5A01;
        InterfaceC44164Ks8 interfaceC44164Ks8;
        KKK kkk;
        KL5 kl5;
        switch (this.f2462$t) {
            case 0:
                kl5A01 = C39421Iol.A01((C39421Iol) this.A00);
                interfaceC44164Ks8 = kl5A01.A00;
                if (!(interfaceC44164Ks8 instanceof KKK)) {
                    if (interfaceC44164Ks8 instanceof KL4) {
                        kl4 = (KL4) interfaceC44164Ks8;
                        kl4.A00();
                        break;
                    }
                } else {
                    ((KKK) interfaceC44164Ks8).A05(null);
                    break;
                }
                break;
            case 1:
            case 4:
            default:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                InterfaceC44164Ks8 interfaceC44164Ks8A08 = abstractC37438Hqe.A08();
                if ((interfaceC44164Ks8A08 instanceof KL5) && (kl5 = (KL5) interfaceC44164Ks8A08) != null) {
                    InterfaceC44164Ks8 interfaceC44164Ks82 = kl5.A00;
                    if (interfaceC44164Ks82 instanceof KKK) {
                        ((KKK) interfaceC44164Ks82).A05(null);
                    } else if (interfaceC44164Ks82 instanceof KL4) {
                        ((KL4) interfaceC44164Ks82).A00();
                    }
                }
                InterfaceC44164Ks8 interfaceC44164Ks8A082 = abstractC37438Hqe.A08();
                if ((interfaceC44164Ks8A082 instanceof KKK) && (kkk = (KKK) interfaceC44164Ks8A082) != null) {
                    kkk.A04(null);
                    break;
                }
                break;
            case 2:
                kl5A01 = C39423Ion.A01((C39423Ion) this.A00);
                interfaceC44164Ks8 = kl5A01.A00;
                if (!(interfaceC44164Ks8 instanceof KKK)) {
                }
                break;
            case 3:
                kl5A01 = C39425Iop.A01((C39425Iop) this.A00);
                interfaceC44164Ks8 = kl5A01.A00;
                if (!(interfaceC44164Ks8 instanceof KKK)) {
                }
                break;
            case 5:
                kl4 = ((C28545DcZ) AbstractC36435HSq.A17(this.A00)).A00;
                kl4.A00();
                break;
        }
    }
}
