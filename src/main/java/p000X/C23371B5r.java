package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5r, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23371B5r extends C62082rd implements C4EI, C4AH {
    public static final String __redex_internal_original_name = "CommunityCreationNuxFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C27111Cp2 A02;
    public C4CP A03;
    public String A04;
    public Function0 A05;
    public final C273418w A08 = AbstractC22354AkF.A0S();
    public final C273418w A09 = C273518x.A00(101295);
    public final C0K4 A0A = AnonymousClass016.A00(C0RG.A0C, C29673DwS.A00(this, 39));
    public final View.OnClickListener A07 = DFG.A00(this, 53);
    public final View.OnClickListener A06 = DFG.A00(this, 52);

    public static final void A01(C23371B5r c23371B5r) {
        C4CP c4cp;
        A02(c23371B5r, "dismiss", null);
        InterfaceC875145m interfaceC875145m = c23371B5r.A01;
        String str = "contentViewManager";
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = c23371B5r.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                Function0 function0 = c23371B5r.A05;
                if (function0 != null) {
                    function0.invoke();
                }
                String string = c23371B5r.requireArguments().getString("community_creation_nux_entry_point");
                if (!C24750yX.areEqual(string, "menu_tab")) {
                    if (!C24750yX.areEqual(string, "community_creation_ia_inbox_folders") || (c4cp = c23371B5r.A03) == null) {
                        return;
                    }
                    c4cp.CfX(C0RG.A0C);
                    return;
                }
                GRh gRh = (GRh) C273418w.A0D(c23371B5r.A09);
                FbUserSession fbUserSession = c23371B5r.A00;
                if (fbUserSession != null) {
                    gRh.A03(fbUserSession, C0RG.A0Y);
                    return;
                }
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(C23371B5r c23371B5r, String str, String str2) {
        C27111Cp2 c27111Cp2 = c23371B5r.A02;
        if (c27111Cp2 == null) {
            C24750yX.A0O("communityCreationMigNuxCarousel");
            throw C0RU.createAndThrow();
        }
        int i = c27111Cp2.A00;
        AbstractC22357AkI.A0S(c23371B5r.A08).A03(new CommunityMessagingLoggerModel(D0D.A00(c23371B5r.A04), D0D.A01(c23371B5r.A04), null, null, null, null, str, "community_creation_nux_interstitial", str2, null, null, C18O.A0x("carousel_page", String.valueOf(i))));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        GRh gRh = (GRh) C273418w.A0D(this.A09);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        gRh.A05(fbUserSession, C0RG.A0Y, true);
        A01(this);
        return true;
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A03 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2053807605);
        C24750yX.A0G(layoutInflater, 0);
        this.A04 = requireArguments().getString("community_creation_nux_entry_point");
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e036b, viewGroup, false);
        C0DX.A08(-960993758, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A08);
        if (this.A00 == null) {
            str = "fbUserSession";
        } else {
            String str2 = this.A04;
            c22724AqUA0S.A02(new CommunityMessagingLoggerModel(D0D.A00(str2), D0D.A01(str2), null, null, null, null, null, "community_creation_nux_interstitial", "community_creation_nux_interstitial_rendered", null, null, null));
            C0K4 c0k4 = this.A0A;
            LithoView lithoView = (LithoView) c0k4.getValue();
            C41681s6 c41681s6A0O = AbstractC22352AkD.A0O((LithoView) c0k4.getValue());
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
            C27111Cp2 c27111Cp2 = (C27111Cp2) AbstractC272018e.A05(82392);
            this.A02 = c27111Cp2;
            if (c27111Cp2 == null) {
                str = "communityCreationMigNuxCarousel";
            } else {
                FbUserSession fbUserSession = this.A00;
                str = "fbUserSession";
                if (fbUserSession != null) {
                    String string = requireArguments().getString("community_creation_nux_entry_point");
                    View.OnClickListener onClickListener = this.A06;
                    View.OnClickListener onClickListener2 = this.A07;
                    boolean zA1Z = AbstractC22357AkI.A1Z(migColorSchemeA0V);
                    BT7 bt7A00 = BT7.A00(DFG.A00(onClickListener, 50), c41681s6A0O.A0P(2132020364), c41681s6A0O.A0P(2132020351), onClickListener2, 51);
                    int i = c27111Cp2.A00;
                    Function1 function1 = c27111Cp2.A01;
                    C24750yX.A0G(function1, 5);
                    C24482BgV c24482BgV = new C24482BgV();
                    c24482BgV.A01 = fbUserSession;
                    c24482BgV.A02 = migColorSchemeA0V;
                    c24482BgV.A03 = string;
                    c24482BgV.A00 = i;
                    c24482BgV.A04 = function1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C25014Bp5 c25014Bp5 = new C25014Bp5(null, CJ9.A02, null, new BW6(c24482BgV, bt7A00, null, null, "", null, null, null, null, null, zA1Z, zA1Z), migColorSchemeA0V, false);
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        C28261DSh c28261DShA00 = C28261DSh.A00(this, 56);
                        C24339BeC c24339BeC = new C24339BeC();
                        c24339BeC.A00 = fbUserSession2;
                        c24339BeC.A02 = migColorSchemeA0V;
                        c24339BeC.A01 = c25014Bp5;
                        c24339BeC.A03 = c28261DShA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A10(c24339BeC);
                        this.A01 = AbstractC44921yC.A00(view);
                        AbstractC22354AkF.A17(this);
                        View view2 = (View) c0k4.getValue();
                        C24750yX.A0C(view2);
                        AbstractC49542Gf.A05(view2, 500L);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
