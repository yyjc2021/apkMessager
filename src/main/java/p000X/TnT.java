package p000X;

/* loaded from: classes11.dex */
public final class TnT implements OVT {

    /* renamed from: $t */
    public final int f3422$t;
    public final Object A00;
    public final String A01;

    public TnT(C60412od c60412od, String str, int i) {
        this.f3422$t = i;
        this.A00 = c60412od;
        this.A01 = str;
    }

    @Override // p000X.OVT
    public final void BwU(AnonymousClass416 anonymousClass416) {
        C60412od c60412od;
        Object[] objArr;
        String str;
        int i = this.f3422$t;
        C24750yX.A0G(anonymousClass416, 0);
        boolean zA0F = anonymousClass416.A0F();
        if (i != 0) {
            String strA00 = zA0F ? "successful" : AbstractC57683StI.A00(anonymousClass416);
            c60412od = (C60412od) this.A00;
            objArr = new Object[]{this.A01, strA00};
            str = "deferredUninstall: %s result: %s";
        } else {
            String strA002 = zA0F ? "successful" : AbstractC57683StI.A00(anonymousClass416);
            c60412od = (C60412od) this.A00;
            objArr = new Object[]{this.A01, strA002};
            str = "deferredInstall: %s result: %s";
        }
        c60412od.A01(str, objArr);
    }
}
