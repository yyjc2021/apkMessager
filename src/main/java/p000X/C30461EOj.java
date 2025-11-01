package p000X;

import android.os.Handler;
import androidx.lifecycle.ViewModel;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.List;

/* renamed from: X.EOj */
/* loaded from: classes7.dex */
public final class C30461EOj extends ViewModel {
    public Handler A00;
    public C32712FZr A01;
    public Long A02;
    public Runnable A03;
    public String A04;
    public C0WC A05;

    public final void A00(C34211GCr c34211GCr, EnumC681038m enumC681038m, String str, long j) {
        C0WC c0wc;
        C31757Es4 c31757Es4;
        C24750yX.A0H(enumC681038m, 1, str);
        Long l = this.A02;
        if (l == null || j != l.longValue()) {
            return;
        }
        C31757Es4 c31757Es42 = (C31757Es4) this.A05.getValue();
        if (c31757Es42 == null || !c31757Es42.A0H) {
            c0wc = this.A05;
            C35299Gph c35299Gph = new C35299Gph(this, c34211GCr, enumC681038m, str, c0wc, j);
            C32712FZr c32712FZr = this.A01;
            String strValueOf = String.valueOf(j);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("contact_id", strValueOf);
            int iOrdinal = enumC681038m.ordinal();
            graphQlQueryParamSetA0U.A06("summary_type", iOrdinal != 1 ? iOrdinal != 2 ? null : "BIO" : "TIMELINE");
            graphQlQueryParamSetA0U.A06(AbstractC36434HSp.A00(23), str);
            graphQlQueryParamSetA0U.A06("locale_str", ((C1D3) C273418w.A0D(c32712FZr.A03)).A04().toString());
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31360ElL.class, null, "SearchMetaAiSummaryQuery", null, "fbandroid", null, -1211012363, 0, 911586124L, 911586124L, false, true));
            c84793wtA0F.A08 = EnumC84823wx.A03;
            c32712FZr.A02 = C1O9.A02(c32712FZr.A01).ASc(new C30364EJw(c35299Gph, 5), new C34864Ggf(c35299Gph, 5), c84793wtA0F, AbstractC93734aB.A1F(16406));
            c31757Es4 = new C31757Es4(EnumC32497FMp.FETCHING, null, null, enumC681038m, "", "", "", "", null, null, null, null, strValueOf, C17700kr.A00, null, null, false, false);
        } else {
            c0wc = this.A05;
            C31757Es4 c31757Es43 = (C31757Es4) c0wc.getValue();
            if (c31757Es43 != null) {
                EnumC32497FMp enumC32497FMp = c31757Es43.A00;
                String str2 = c31757Es43.A04;
                String str3 = c31757Es43.A08;
                List list = c31757Es43.A0F;
                String str4 = c31757Es43.A07;
                String str5 = c31757Es43.A06;
                C27543Cx4 c27543Cx4 = c31757Es43.A01;
                C27289Cs3 c27289Cs3 = c31757Es43.A02;
                boolean z = c31757Es43.A0G;
                String str6 = c31757Es43.A0A;
                String str7 = c31757Es43.A0B;
                String str8 = c31757Es43.A09;
                List list2 = c31757Es43.A0E;
                List list3 = c31757Es43.A0D;
                String str9 = c31757Es43.A05;
                EnumC681038m enumC681038m2 = c31757Es43.A03;
                String str10 = c31757Es43.A0C;
                C24750yX.A0G(enumC32497FMp, 0);
                C24750yX.A0H(str2, 1, str3);
                AbstractC22361AkM.A0y(3, list, str4, str5);
                c31757Es4 = new C31757Es4(enumC32497FMp, c27543Cx4, c27289Cs3, enumC681038m2, str2, str3, str4, str5, str6, str7, str8, str9, str10, list, list2, list3, z, false);
            } else {
                c31757Es4 = null;
            }
        }
        c0wc.D60(c31757Es4);
    }
}
