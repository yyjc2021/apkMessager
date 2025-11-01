package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.search.filtertab.SearchFilterBottomsheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* renamed from: X.Gpa */
/* loaded from: classes7.dex */
public final class C35293Gpa implements InterfaceC82763se {

    /* renamed from: $t */
    public final int f1904$t;
    public final Object A00;
    public final Object A01;

    public C35293Gpa(Object obj, Object obj2, int i) {
        this.f1904$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC82763se
    public String BCG() {
        int i = this.f1904$t;
        Object obj = this.A00;
        return i != 0 ? AbstractC480029j.A08((C49D) obj, 2132029165) : ((C41681s6) obj).A0P(2132026162);
    }

    @Override // p000X.InterfaceC82763se
    public void CZH(String str) {
        if (this.f1904$t == 0) {
            C26741Cio c26741Cio = new C26741Cio();
            c26741Cio.A00 = str;
            ((C89744Gn) this.A01).A00(c26741Cio);
            return;
        }
        SearchFilterBottomsheetFragment searchFilterBottomsheetFragment = ((C25049Bpe) this.A01).A01.A00;
        if (searchFilterBottomsheetFragment.getContext() != null) {
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            FVY fvy = (FVY) C273418w.A0D(searchFilterBottomsheetFragment.A0B);
            searchFilterBottomsheetFragment.requireContext();
            C34323GIe c34323GIe = searchFilterBottomsheetFragment.A05;
            Integer num = c34323GIe != null ? c34323GIe.A00 : C0RG.A15;
            String str2 = searchFilterBottomsheetFragment.A06;
            C35305Gpn c35305Gpn = new C35305Gpn(searchFilterBottomsheetFragment, str);
            C18O.A1L(num, 1, str2);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(109);
            c58472jeA0H.A0A("query", str);
            c58472jeA0H.A0A("session_id", str2);
            int iIntValue = num.intValue();
            c58472jeA0H.A0B("page_categories", iIntValue != 0 ? iIntValue != 1 ? C17700kr.A00 : AbstractC16250gj.A1H("SCHOOL", "PUBLIC_SCHOOL", "PRIVATE_SCHOOL", "HIGH_SCHOOL", "UNIVERSITY", "EDUCATION_COMPANY", "UNIVERSITY_STATUS") : C24750yX.A07("CITY_WITH_ID"));
            c58472jeA0H.A0A("context", "mobile_search_android");
            c58472jeA0H.A09("max_results", 8);
            c58472jeA0H.A0B("filter", C24750yX.A07((iIntValue == 0 || iIntValue == 1) ? "page" : iIntValue != 2 ? "" : "user"));
            graphQlQueryParamSetA0U.A01(c58472jeA0H, "query_params");
            C1E6.A0E(new EGA(23, num, fvy, c35305Gpn), AbstractC93744aC.A0T(fvy.A00, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31364ElP.class, null, "SearchSubFilterQueryStateQuery", null, "fbandroid", null, -1783137495, 0, 2665686995L, 2665686995L, false, true))), fvy.A01);
        }
    }
}
