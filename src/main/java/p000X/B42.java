package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B42 extends C62082rd {
    public static final String __redex_internal_original_name = "SafeWebsiteBrowsingFragment";
    public FbUserSession A00;
    public C27767D3c A01;
    public final C273418w A02 = C273318u.A00(82120);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        Context contextA02 = AbstractC22354AkF.A02(this, 148064);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C27767D3c c27767D3c = new C27767D3c();
        c27767D3c.A00 = contextA02;
        c27767D3c.A01 = fbUserSession;
        c27767D3c.A07 = AbstractC29061Hl.A00(contextA02, fbUserSession, 82247);
        c27767D3c.A04 = C273318u.A01(contextA02, 68401);
        c27767D3c.A05 = C273518x.A00(100027);
        c27767D3c.A0A = new DUF(c27767D3c, 6);
        c27767D3c.A06 = C273318u.A01(contextA02, 131952);
        c27767D3c.A02 = C273518x.A00(131951);
        C273418w c273418wA00 = C273318u.A00(82248);
        c27767D3c.A03 = c273418wA00;
        C273418w.A0G(c273418wA00);
        c27767D3c.A09 = C18N.A1X(C1CO.A05(fbUserSession), 72341985297637469L) ? new C27023CnZ(c27767D3c) : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c27767D3c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1X() throws Resources.NotFoundException {
        String string;
        String str;
        C24645Bj8 c24645Bj8;
        LithoView lithoView;
        D3H d3h = (D3H) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            C27767D3c c27767D3c = this.A01;
            if (c27767D3c != null) {
                Context contextRequireContext = requireContext();
                DRR drr = new DRR(contextRequireContext, c27767D3c, 33);
                DFI dfiA01 = DFI.A01(contextRequireContext, c27767D3c, 67);
                if (((C122545pm) C273418w.A0D(c27767D3c.A07)).A03() != EnumC122555pn.A05) {
                    boolean z = ((C122545pm) C273418w.A0D(c27767D3c.A07)).A03() == EnumC122555pn.A02;
                    BT9 bt9 = new BT9(dfiA01, drr, ((C122545pm) C273418w.A0D(c27767D3c.A07)).A03(), c27767D3c.A09, C28260DSg.A00(c27767D3c, 58), z);
                    Bundle bundle = this.mArguments;
                    if (bundle == null || (string = bundle.getString("ENTRYPOINT")) == null) {
                        string = "account_settings";
                    }
                    AbstractC272018e.A05(82248);
                    str = "colorScheme";
                    if (C18N.A1X(C1CO.A05(fbUserSession), 72341985297637469L)) {
                        LithoView lithoView2 = d3h.A00;
                        if (lithoView2 != null) {
                            C24750yX.A0C(lithoView2.getContext());
                            MigColorScheme migColorScheme = d3h.A01;
                            if (migColorScheme != null) {
                                C0M4 c0m4 = d3h.A03.A00;
                                String strA0k = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132030974);
                                String strA0k2 = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132018131);
                                String strA0k3 = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132018133);
                                String strA0k4 = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132018132);
                                String strA0k5 = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132018130);
                                String strA0k6 = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132018129);
                                SpannableString spannableStringA00 = D3H.A00((View.OnClickListener) bt9.A03, d3h, 2132032529);
                                C24824Bm1 c24824Bm1 = new C24824Bm1();
                                c24824Bm1.A01 = fbUserSession;
                                c24824Bm1.A04 = migColorScheme;
                                c24824Bm1.A03 = bt9;
                                c24824Bm1.A09 = strA0k;
                                c24824Bm1.A08 = strA0k2;
                                c24824Bm1.A0B = strA0k3;
                                c24824Bm1.A0A = strA0k4;
                                c24824Bm1.A06 = strA0k5;
                                c24824Bm1.A05 = strA0k6;
                                c24824Bm1.A00 = spannableStringA00;
                                c24824Bm1.A07 = string;
                                c24824Bm1.A02 = C273318u.A00(82246);
                                c24645Bj8 = c24824Bm1;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView = d3h.A00;
                                if (lithoView != null) {
                                    lithoView.A11(c24645Bj8);
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O("lithoView");
                    } else {
                        MigColorScheme migColorScheme2 = d3h.A01;
                        if (migColorScheme2 != null) {
                            String strA0k7 = AbstractC93744aC.A0k(AbstractC93744aC.A06(d3h.A03), 2132030981);
                            SpannableString spannableStringA002 = D3H.A00((View.OnClickListener) bt9.A03, d3h, 2132032530);
                            C24645Bj8 c24645Bj82 = new C24645Bj8();
                            c24645Bj82.A01 = fbUserSession;
                            c24645Bj82.A04 = migColorScheme2;
                            c24645Bj82.A03 = bt9;
                            c24645Bj82.A05 = strA0k7;
                            c24645Bj82.A00 = spannableStringA002;
                            c24645Bj82.A02 = C273318u.A00(82246);
                            c24645Bj8 = c24645Bj82;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView = d3h.A00;
                            if (lithoView != null) {
                            }
                            C24750yX.A0O("lithoView");
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            str = "presenter";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1325643682);
        MigColorScheme migColorSchemeA0k = AbstractC22362AkN.A0k(this);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(getContext());
        D3H d3h = (D3H) C273418w.A0D(this.A02);
        C24750yX.A0G(migColorSchemeA0k, 1);
        d3h.A00 = lithoViewA0N;
        d3h.A01 = migColorSchemeA0k;
        C0DX.A08(210711334, iA02);
        return lithoViewA0N;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2017726176);
        C27767D3c c27767D3c = this.A01;
        if (c27767D3c == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c27767D3c.A08 = null;
        super.onDestroyView();
        C0DX.A08(125159196, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-348809290);
        C27767D3c c27767D3c = this.A01;
        if (c27767D3c == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C122545pm c122545pm = (C122545pm) C273418w.A0D(c27767D3c.A07);
        C28061Ce c28061Ce = C1DM.A7Z;
        C4GU c4gu = c27767D3c.A0A;
        C24750yX.A0G(c4gu, 1);
        C122545pm.A01(c122545pm).DH1(c4gu, C122545pm.A02(c122545pm, c28061Ce));
        super.onPause();
        C0DX.A08(-2136390317, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws Resources.NotFoundException {
        int iA02 = C0DX.A02(-176188216);
        super.onResume();
        C27767D3c c27767D3c = this.A01;
        if (c27767D3c == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C122545pm c122545pm = (C122545pm) C273418w.A0D(c27767D3c.A07);
        C28061Ce c28061Ce = C1DM.A7Z;
        C4GU c4gu = c27767D3c.A0A;
        C24750yX.A0G(c4gu, 1);
        C122545pm.A01(c122545pm).CmX(c4gu, C122545pm.A02(c122545pm, c28061Ce));
        B42 b42 = c27767D3c.A08;
        if (b42 != null) {
            b42.A1X();
        }
        C0DX.A08(-1172715871, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C27767D3c c27767D3c = this.A01;
        if (c27767D3c == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c27767D3c.A08 = this;
    }
}
