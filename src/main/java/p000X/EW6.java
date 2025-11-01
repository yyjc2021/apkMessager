package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.pagesurface.about.params.PageAboutInputParams;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class EW6 extends C62082rd implements InterfaceC44573Kyt, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "PageAboutFragment";
    public ProgressBar A00;
    public FbUserSession A01;
    public C0Js A02;
    public C41681s6 A03;
    public ComponentTree A04;
    public LithoView A05;
    public InterfaceC44599KzJ A06;
    public C34306GHk A07;
    public PageAboutInputParams A08;
    public Long A09;
    public ExecutorService A0A;

    public static final void A01(EW6 ew6) {
        String str;
        ProgressBar progressBar = ew6.A00;
        if (progressBar == null) {
            str = "progressBar";
        } else {
            progressBar.setVisibility(0);
            LithoView lithoView = ew6.A05;
            if (lithoView != null) {
                lithoView.setVisibility(8);
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
        this.A0A = ECI.A19();
        this.A02 = ECI.A0G();
        this.A07 = (C34306GHk) AbstractC272018e.A05(100702);
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Boa() {
        String str;
        C34306GHk c34306GHk = this.A07;
        if (c34306GHk == null) {
            str = "pageAboutAnalyticsLogger";
        } else {
            PageAboutInputParams pageAboutInputParams = this.A08;
            if (pageAboutInputParams != null) {
                String str2 = pageAboutInputParams.A02;
                if (str2 == null) {
                    str2 = "";
                }
                if (this.A09 != null) {
                    C0Js c0Js = this.A02;
                    if (c0Js == null) {
                        str = "clock";
                    } else {
                        long jNow = c0Js.now();
                        Long l = this.A09;
                        jLongValue = jNow - (l != null ? l.longValue() : 0L);
                    }
                }
                C34306GHk.A00(c34306GHk, Long.valueOf(jLongValue), "leave_page_profile_in_messenger", str2, null);
                return;
            }
            str = "inputParams";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Bob() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC44573Kyt
    public void BrT() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void CcE() {
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A06 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(895461340);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e05e5, false);
        C0DX.A08(-1140355156, iA02);
        return viewA0F;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        PageAboutInputParams pageAboutInputParams = bundle2 != null ? (PageAboutInputParams) bundle2.getParcelable("arg_page_about_params") : null;
        if (pageAboutInputParams == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A08 = pageAboutInputParams;
        this.A00 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1068);
        this.A05 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b1067);
        Context context = getContext();
        if (context == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = AbstractC22352AkD.A0L(context);
        A01(this);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        PageAboutInputParams pageAboutInputParams2 = this.A08;
        String str = "inputParams";
        if (pageAboutInputParams2 != null) {
            String str2 = pageAboutInputParams2.A02;
            if (str2 == null) {
                str2 = "";
            }
            graphQlQueryParamSetA0U.A06("page_id", str2);
            PageAboutInputParams pageAboutInputParams3 = this.A08;
            if (pageAboutInputParams3 != null) {
                ThreadKey threadKey = pageAboutInputParams3.A00;
                graphQlQueryParamSetA0U.A06("thread_id", String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null));
                graphQlQueryParamSetA0U.A05(AbstractC22351AkC.A00(79), Integer.valueOf(AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f190039)));
                if (this.A08 != null) {
                    C84783ws c84783ws = new C84783ws(C31655EqI.class, null, "PageAboutQuery", null, "fbandroid", null, -1245423706, 0, 2981444163L, 2981444163L, false, true);
                    c84783ws.A00 = graphQlQueryParamSetA0U;
                    C1F6 c1f6A17 = ECF.A17();
                    ECG.A1R(c1f6A17, 109250890);
                    ECG.A1R(c1f6A17, -338181066);
                    ECG.A1R(c1f6A17, 1735518709);
                    c1f6A17.build();
                    C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
                    FbUserSession fbUserSession = this.A01;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    requireContext();
                    C85303yD c85303yDA0A = ECG.A0A(fbUserSession, c84793wtA07);
                    EDM edmA00 = EDM.A00(this, 59);
                    ExecutorService executorService = this.A0A;
                    if (executorService != null) {
                        C1E6.A0E(edmA00, c85303yDA0A, executorService);
                        return;
                    }
                    str = "executorService";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
