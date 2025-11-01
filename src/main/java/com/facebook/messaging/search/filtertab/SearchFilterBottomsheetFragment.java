package com.facebook.messaging.search.filtertab;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26051CPu;
import p000X.AbstractC29061Hl;
import p000X.AbstractC34392GLp;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C0DX;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18O;
import p000X.C1E6;
import p000X.C23944BRv;
import p000X.C24750yX;
import p000X.C25049Bpe;
import p000X.C273418w;
import p000X.C31369ElU;
import p000X.C34196GBz;
import p000X.C34323GIe;
import p000X.C34421dv;
import p000X.C35304Gpm;
import p000X.C5TV;
import p000X.C82;
import p000X.C84783ws;
import p000X.ED8;
import p000X.FVY;
import p000X.HNU;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SearchFilterBottomsheetFragment extends BaseMigBottomSheetDialogFragment {
    public View A01;
    public LithoView A02;
    public C5TV A03;
    public HNU A04;
    public C34323GIe A05;
    public boolean A08;
    public int A09;
    public final List A0C = AnonymousClass001.A0t();
    public final C273418w A0A = AbstractC93734aB.A0W();
    public int A00 = -1;
    public final C273418w A0B = AbstractC29061Hl.A02(this.fbUserSession, 99595);
    public List A07 = C17700kr.A00;
    public final Set A0D = AbstractC165607oQ.A1B();
    public String A06 = "";
    public final C34196GBz A0E = new C34196GBz(this);

    public static final C25049Bpe A06(SearchFilterBottomsheetFragment searchFilterBottomsheetFragment) {
        boolean z;
        List list = searchFilterBottomsheetFragment.A0C;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((C23944BRv) it.next()).A00) {
                z = true;
                break;
            }
        }
        FbUserSession fbUserSession = searchFilterBottomsheetFragment.fbUserSession;
        MigColorScheme migColorSchemeA1U = searchFilterBottomsheetFragment.A1U();
        C34323GIe c34323GIe = searchFilterBottomsheetFragment.A05;
        String str = c34323GIe != null ? c34323GIe.A01 : "";
        boolean z2 = searchFilterBottomsheetFragment.A08;
        C34196GBz c34196GBz = searchFilterBottomsheetFragment.A0E;
        AbstractC165637oT.A1P(fbUserSession, migColorSchemeA1U, list);
        C24750yX.A0G(c34196GBz, 7);
        C25049Bpe c25049Bpe = new C25049Bpe();
        c25049Bpe.A00 = fbUserSession;
        c25049Bpe.A02 = migColorSchemeA1U;
        c25049Bpe.A03 = str;
        c25049Bpe.A04 = list;
        c25049Bpe.A06 = z2;
        c25049Bpe.A05 = z;
        c25049Bpe.A01 = c34196GBz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25049Bpe;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public View A1R() {
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        this.A02 = lithoViewA0G;
        return lithoViewA0G;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C82();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1559890047);
        super.onCreate(bundle);
        List list = this.A0C;
        list.clear();
        Set set = this.A0D;
        set.clear();
        this.A09 = requireArguments().getInt("arg_bottomsheet_filter_pill_tab_position");
        this.A00 = requireArguments().getInt("arg_bottomsheet_filter_pill_list_item_position");
        C34421dv c34421dv = C34323GIe.A03;
        this.A05 = (C34323GIe) AbstractC34392GLp.A00(requireContext()).get(this.A09);
        String string = requireArguments().getString("arg_bottomsheet_filter_pill_query_list_item_title", null);
        String string2 = requireArguments().getString("arg_bottomsheet_filter_pill_query_list_item_value", null);
        if (string != null && string2 != null) {
            list.add(new C23944BRv(string, string2, 2, true));
            set.add(string);
        }
        this.A03 = (C5TV) AbstractC29061Hl.A06(this.fbUserSession, 49281);
        this.A06 = requireArguments().getString("arg_bottomsheet_filter_pill_session_id", "");
        C0DX.A08(-1366745563, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(2117663144);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(-1446312348, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = view;
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            lithoView.A11(A06(this));
        }
        C34323GIe c34323GIe = this.A05;
        if (c34323GIe != null) {
            Integer num = c34323GIe.A00;
            FVY fvy = (FVY) C273418w.A0D(this.A0B);
            requireContext();
            C35304Gpm c35304Gpm = new C35304Gpm(this);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            int iIntValue = num.intValue();
            GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(anonymousClass067, iIntValue != 0 ? iIntValue != 2 ? iIntValue != 1 ? "" : "EDUCATION" : "FRIENDS" : "CITY", C18M.A00(432)), graphQlQueryParamSetA0U, "input");
            C1E6.A0E(ED8.A00(fvy, c35304Gpm, 55), AbstractC93744aC.A0T(fvy.A00, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31369ElU.class, null, "SearchSubfilterNullStateQuery", null, "fbandroid", null, 1770717852, 0, 1642051329L, 1642051329L, false, true))), fvy.A01);
        }
    }
}
