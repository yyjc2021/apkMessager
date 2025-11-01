package p000X;

/* loaded from: classes9.dex */
public final class N0H {
    public final /* synthetic */ long A00;
    public final /* synthetic */ NGU A01;
    public final /* synthetic */ C47948Mqz A02;
    public final /* synthetic */ String A03;

    public N0H(NGU ngu, C47948Mqz c47948Mqz, String str, long j) {
        this.A01 = ngu;
        this.A00 = j;
        this.A03 = str;
        this.A02 = c47948Mqz;
    }

    public final void A00(NEj nEj) {
        C24750yX.A0G(nEj, 0);
        Nv2 nv2 = new Nv2(nEj);
        MGn mGnA01 = N6B.A01(nEj.A00);
        MGn mGn = MGn.A0A;
        C104524v2 c104524v2 = this.A01.A02;
        EnumC46653MKf enumC46653MKf = EnumC46653MKf.GET_BILLING_CONFIG_ASYNC;
        long j = this.A00;
        if (mGnA01 == mGn) {
            c104524v2.A0K(enumC46653MKf, Long.valueOf(j), this.A03, null, null);
        } else {
            c104524v2.A0J(enumC46653MKf, nv2, Long.valueOf(j), this.A03, null, null);
        }
        C47948Mqz c47948Mqz = this.A02;
        if (c47948Mqz != null) {
            MG3 mg3 = nv2.A01 == mGn ? MG3.A03 : MG3.A02;
            C104674vK c104674vK = c47948Mqz.A01;
            String strValueOf = String.valueOf((Object) null);
            C24750yX.A0G(strValueOf, 0);
            ((AbstractC22714AqG) c104674vK).A00.A05 = strValueOf;
            c47948Mqz.A00.A00.resumeWith(new BTR(mg3, String.valueOf((Object) null)));
        }
    }
}
