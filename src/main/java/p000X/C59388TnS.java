package p000X;

/* renamed from: X.TnS */
/* loaded from: classes11.dex */
public final class C59388TnS implements OVT {

    /* renamed from: $t */
    public final int f3421$t;
    public final int A00;
    public final Object A01;

    public C59388TnS(C60412od c60412od, int i, int i2) {
        this.f3421$t = i2;
        this.A01 = c60412od;
        this.A00 = i;
    }

    @Override // p000X.OVT
    public final void BwU(AnonymousClass416 anonymousClass416) {
        Object[] objArr;
        String str;
        Object objA00;
        int i = this.f3421$t;
        C24750yX.A0G(anonymousClass416, 0);
        C60412od c60412od = (C60412od) this.A01;
        Integer numValueOf = Integer.valueOf(this.A00);
        boolean zA0F = anonymousClass416.A0F();
        if (i != 0) {
            if (zA0F) {
                objA00 = anonymousClass416.A05();
                if (objA00 == null) {
                    throw AnonymousClass001.A0O();
                }
            } else {
                objA00 = AbstractC57683StI.A00(anonymousClass416);
            }
            objArr = new Object[]{numValueOf, objA00};
            str = "startInstall onCompleted id: %d result: %s";
        } else {
            objArr = new Object[]{numValueOf, zA0F ? "completed" : AbstractC57683StI.A00(anonymousClass416)};
            str = "cancelInstall: %d completed: %s";
        }
        c60412od.A01(str, objArr);
    }
}
