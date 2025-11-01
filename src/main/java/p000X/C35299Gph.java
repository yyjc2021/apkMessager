package p000X;

import java.util.List;

/* renamed from: X.Gph, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35299Gph implements HPL {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C30461EOj A01;
    public final /* synthetic */ C34211GCr A02;
    public final /* synthetic */ EnumC681038m A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ C0WC A05;

    public C35299Gph(C30461EOj c30461EOj, C34211GCr c34211GCr, EnumC681038m enumC681038m, String str, C0WC c0wc, long j) {
        this.A01 = c30461EOj;
        this.A05 = c0wc;
        this.A03 = enumC681038m;
        this.A00 = j;
        this.A02 = c34211GCr;
        this.A04 = str;
    }

    @Override // p000X.HPL
    public void CSD(FO9 fo9) {
        C24750yX.A0G(fo9, 0);
        this.A01.A03 = null;
        this.A05.D60(new C31757Es4(EnumC32497FMp.SNIPPET_ERROR, null, null, null, "", "", "", "", null, null, null, null, null, C17700kr.A00, null, null, false, false));
        C34211GCr c34211GCr = this.A02;
        String str = this.A04;
        C35347GqU c35347GqU = c34211GCr.A02;
        ((C5TV) C1C7.A02(c35347GqU.A02, c35347GqU.A03, 49281)).A09(fo9, c34211GCr.A04, str);
    }

    @Override // p000X.HPL
    public void DJG(C31757Es4 c31757Es4) {
        this.A01.A03 = null;
        C0WC c0wc = this.A05;
        EnumC681038m enumC681038m = this.A03;
        String strValueOf = String.valueOf(this.A00);
        EnumC32497FMp enumC32497FMp = c31757Es4.A00;
        String str = c31757Es4.A04;
        String str2 = c31757Es4.A08;
        List list = c31757Es4.A0F;
        String str3 = c31757Es4.A07;
        String str4 = c31757Es4.A06;
        C27543Cx4 c27543Cx4 = c31757Es4.A01;
        C27289Cs3 c27289Cs3 = c31757Es4.A02;
        boolean z = c31757Es4.A0G;
        String str5 = c31757Es4.A0A;
        String str6 = c31757Es4.A0B;
        String str7 = c31757Es4.A09;
        List list2 = c31757Es4.A0E;
        List list3 = c31757Es4.A0D;
        String str8 = c31757Es4.A05;
        C24750yX.A0G(enumC32497FMp, 0);
        AbstractC22363AkO.A1U(str, str2, list, str3);
        C24750yX.A0G(str4, 5);
        c0wc.D60(new C31757Es4(enumC32497FMp, c27543Cx4, c27289Cs3, enumC681038m, str, str2, str3, str4, str5, str6, str7, str8, strValueOf, list, list2, list3, z, false));
    }
}
