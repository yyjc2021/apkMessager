package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.B4s, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23347B4s extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "CommunityProfilePreviewPictureFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C27580Cxy A02;
    public D4P A03;
    public C93784aG A04;
    public boolean A05;
    public final C273418w A06 = AbstractC22354AkF.A0N();
    public final C273418w A07 = AbstractC22354AkF.A0V(this);
    public final C273418w A08 = C273318u.A00(82548);
    public final C0K4 A0A = AnonymousClass016.A01(C29673DwS.A00(this, 48));
    public final C0K4 A09 = AnonymousClass016.A01(C29673DwS.A00(this, 47));

    public static final C26T A01(C41681s6 c41681s6, C23347B4s c23347B4s) {
        C53V c53vA01;
        C26u c26uA00 = C26D.A00(c41681s6);
        C0M4 c0m4 = c23347B4s.A07.A00;
        AbstractC22353AkE.A1G(c26uA00, AbstractC22354AkF.A0i(c0m4));
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2S(c23347B4s.A05 ? 2132020690 : 2132020696);
        AbstractC22357AkI.A1M(AbstractC22354AkF.A0i(c0m4), c93934aXA05, false);
        C28261DSh.A03(c93934aXA05, c23347B4s, 65);
        c93934aXA05.A0F();
        AbstractC22355AkG.A1E(c26uA00, c93934aXA05);
        FbUserSession fbUserSession = c23347B4s.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        boolean z = c23347B4s.A05;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        Uri uri = (Uri) c23347B4s.A0A.getValue();
        C29673DwS c29673DwSA00 = C29673DwS.A00(c23347B4s, 49);
        AbstractC22360AkL.A1O(migColorSchemeA0i, uri);
        C24757Bkw c24757Bkw = new C24757Bkw();
        c24757Bkw.A03 = fbUserSession;
        c24757Bkw.A08 = z;
        c24757Bkw.A06 = migColorSchemeA0i;
        c24757Bkw.A02 = uri;
        c24757Bkw.A07 = c29673DwSA00;
        c24757Bkw.A04 = CallerContext.A0B("Community_Profile_Preview");
        c24757Bkw.A00 = z ? 300.0f : 200.0f;
        c24757Bkw.A01 = z ? 500.0f : 200.0f;
        C53G c53gA0E = AbstractC165607oQ.A0E();
        if (z) {
            c53gA0E.A01(InterfaceC84623wX.A05);
            c53vA01 = C53U.A01(5.0f, 5.0f, 0.0f, 0.0f);
        } else {
            c53vA01 = C53V.A05;
        }
        ((HTF) c53gA0E).A05 = c53vA01;
        c53gA0E.A0J = true;
        c24757Bkw.A05 = AbstractC22352AkD.A0G(c53gA0E);
        return AbstractC165617oR.A0G(c26uA00, c24757Bkw);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = AbstractC22359AkK.A0I(this);
        FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(this);
        this.A04 = AbstractC22358AkJ.A0l();
        this.A02 = (C27580Cxy) AbstractC29061Hl.A06(fbUserSessionA0I, 82547);
        this.A03 = (D4P) AbstractC29061Hl.A06(fbUserSessionA0I, 82695);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        String str;
        D4P d4p = this.A03;
        if (d4p == null) {
            str = "communityProfileLogger";
        } else {
            C0K4 c0k4 = this.A09;
            D4P.A00(d4p, null, null, 16, AbstractC165627oS.A00(this.A05 ? 1 : 0), AbstractC22357AkI.A0B((Community) c0k4.getValue()), AbstractC22358AkJ.A09((Community) c0k4.getValue()), AbstractC22362AkN.A05(this.A06));
            if (this.A04 != null) {
                C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(requireContext(), this.A07);
                c23061AwOA0U.A0M(2132021702);
                c23061AwOA0U.A05(2132021699);
                DDF.A04(c23061AwOA0U, this, 37, 2132021701);
                c23061AwOA0U.A0B(DCD.A00, 2132021700);
                c23061AwOA0U.A03();
                return true;
            }
            str = "alertDialogBuilderFactory";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1427143501);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A01 = lithoViewA0Q;
        lithoViewA0Q.A10(A01(AbstractC22352AkD.A0O(lithoViewA0Q), this));
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
            throw C0RU.createAndThrow();
        }
        C0DX.A08(-1290859627, iA05);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-78681717);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.requestLayout();
        }
        C0DX.A08(-809850483, iA02);
    }
}
