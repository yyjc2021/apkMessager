package p000X;

/* renamed from: X.GCr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34211GCr {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC36423HSd A01;
    public final /* synthetic */ C35347GqU A02;
    public final /* synthetic */ EnumC681038m A03;
    public final /* synthetic */ String A04;

    public C34211GCr(InterfaceC36423HSd interfaceC36423HSd, C35347GqU c35347GqU, EnumC681038m enumC681038m, String str, int i) {
        this.A02 = c35347GqU;
        this.A01 = interfaceC36423HSd;
        this.A00 = i;
        this.A03 = enumC681038m;
        this.A04 = str;
    }

    public void A00() {
        C35347GqU c35347GqU = this.A02;
        C5TV c5tv = (C5TV) C1C7.A02(c35347GqU.A02, c35347GqU.A03, 49281);
        FLC flc = FLC.A0C;
        c5tv.A0H(this.A01, flc, this.A03, null, null, this.A00);
    }

    public void A01(String str) {
        String str2 = this.A04;
        int length = str2 == null ? 0 : str2.length();
        C35347GqU c35347GqU = this.A02;
        ((C5TV) C1C7.A02(c35347GqU.A02, c35347GqU.A03, 49281)).A0G(this.A01, FLC.A0C, this.A03, C18N.A0l(length), str, null, this.A00);
        GK3 gk3 = (GK3) C272118f.A01(99235);
        C24750yX.A0G(str, 0);
        if (gk3.A01) {
            gk3.A01();
        }
        gk3.A01 = true;
        gk3.A00 = AbstractC08010Dg.A01.A03();
        C273418w.A0C(gk3.A02).markerStart(814293178, gk3.A00);
        GK3.A00(gk3, "entry_point", "MSGR__SEARCH__PEOPLE_SUMMARY_PILL");
        GK3.A00(gk3, AbstractC36434HSp.A00(23), str);
        GK3.A00(gk3, "qpl_join_id", str);
    }
}
