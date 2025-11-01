package p000X;

/* renamed from: X.Bo2 */
/* loaded from: classes6.dex */
public final class C24949Bo2 extends C1H4 {
    public final Integer A00;
    public final int A01;
    public final C1GB A02;
    public final C29X A03;

    public C24949Bo2(C1GB c1gb, C29X c29x, Integer num, int i) {
        this.A03 = c29x;
        this.A02 = c1gb;
        this.A00 = num;
        this.A01 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, new C22387Akn(this, 46), new Object[]{this.A00});
        C29X c29x = this.A03;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = c29x.A00(AbstractC165637oT.A0T(AbstractC22361AkM.A0Q(C0RG.A0C, 0, AbstractC480029j.A05(c479229a, this.A01)), C0RG.A00, objA00));
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC22354AkF.A0b(this.A02, c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA00);
    }
}
