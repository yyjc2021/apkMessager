package p000X;

/* renamed from: X.DUg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28312DUg implements C4BK {
    public final /* synthetic */ C479229a A00;
    public final /* synthetic */ C1075453g A01;
    public final /* synthetic */ C2JG A02;
    public final /* synthetic */ C24855BmW A03;

    public C28312DUg(C479229a c479229a, C1075453g c1075453g, C2JG c2jg, C24855BmW c24855BmW) {
        this.A02 = c2jg;
        this.A03 = c24855BmW;
        this.A01 = c1075453g;
        this.A00 = c479229a;
    }

    @Override // p000X.C4BK
    public /* bridge */ /* synthetic */ void ADH(Object[] objArr) {
        C2JG c2jg = this.A02;
        C24855BmW c24855BmW = this.A03;
        boolean z = c24855BmW.A0F;
        AbstractC22355AkG.A1P(c2jg, z);
        if (z) {
            C1075453g c1075453g = this.A01;
            if (AbstractC22360AkL.A1X(c1075453g)) {
                AbstractC165627oS.A0N().A04(new RunnableC28777Dgc(this.A00, c24855BmW));
                c1075453g.A01(C18N.A0g());
            }
        }
    }
}
