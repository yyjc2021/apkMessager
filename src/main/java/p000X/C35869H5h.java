package p000X;

/* renamed from: X.H5h */
/* loaded from: classes7.dex */
public final class C35869H5h implements InterfaceC36365HPq {

    /* renamed from: $t */
    public final int f2015$t;
    public final Object A00;

    public C35869H5h(Object obj, int i) {
        this.f2015$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36365HPq
    public void C5c(int i) {
        if (this.f2015$t == 0) {
            ((HDW) this.A00).A01.C5c(i);
        }
    }

    @Override // p000X.InterfaceC36365HPq
    public void CWG(Integer num) {
        if (this.f2015$t == 0) {
            if (num != C0RG.A00) {
                ((HDW) this.A00).A01.CWG(num);
            }
        } else {
            EY8 ey8 = (EY8) this.A00;
            if (ey8.getCount() > 0) {
                AbstractC17590kg.A00(ey8, -775851487);
            } else {
                AbstractC17590kg.A01(ey8, -405253193);
            }
        }
    }
}
