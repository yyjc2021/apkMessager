package p000X;

/* loaded from: classes11.dex */
public final class SB2 extends C4CG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C57202Sik A01;
    public final /* synthetic */ C27466Cva A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public SB2(C57202Sik c57202Sik, C27466Cva c27466Cva, String str, String str2, int i) {
        this.A01 = c57202Sik;
        this.A02 = c27466Cva;
        this.A00 = i;
        this.A04 = str;
        this.A03 = str2;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        ((C48396N2n) C273418w.A0D(this.A01.A02)).A01(this.A00);
        this.A02.A00(this.A04, this.A03);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        C57202Sik c57202Sik = this.A01;
        C273418w.A06(c57202Sik.A03).softReport("edit_username", th);
        c57202Sik.A07.A01(new C152387Av(2132032568));
        C25716C6n c25716C6n = this.A02.A00;
        c25716C6n.A0K = false;
        c25716C6n.A1d();
    }
}
