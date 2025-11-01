package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5p, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23369B5p extends C62082rd implements C4EI {
    public static final String __redex_internal_original_name = "CommunityCreationPreviewFragment";
    public Pj8 A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public C34820Gfu A03;
    public DAT A04;
    public Cv7 A05;
    public C4CP A06;
    public LithoView A07;
    public final C273418w A0A = C273318u.A02(this, 82473);
    public final C273418w A09 = AbstractC22354AkF.A0V(this);
    public final C273418w A0B = C273318u.A00(82446);
    public final C273418w A08 = AbstractC22354AkF.A0S();
    public final C26793Cje A0C = new C26793Cje(this);

    private final C24483BgW A01() {
        String str;
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            DAT dat = this.A04;
            if (dat != null) {
                CommunityCreationState communityCreationStateA01 = DAT.A01(dat);
                C26793Cje c26793Cje = this.A0C;
                C28261DSh c28261DShA00 = C28261DSh.A00(this, 57);
                C18O.A1M(migColorSchemeA0V, 2, c26793Cje);
                C24483BgW c24483BgW = new C24483BgW();
                c24483BgW.A00 = fbUserSession;
                c24483BgW.A03 = migColorSchemeA0V;
                c24483BgW.A01 = communityCreationStateA01;
                c24483BgW.A02 = c26793Cje;
                c24483BgW.A04 = c28261DShA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24483BgW;
            }
            str = "communityCreationViewData";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A06 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        CommunityCreationState communityCreationState;
        int iA02 = C0DX.A02(-1241537920);
        String string = requireArguments().getString("community_creation_fragment_entry_point");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = D0D.A01(string);
        if (bundle != null && (communityCreationState = (CommunityCreationState) bundle.getParcelable("community_creation_state")) != null) {
            AbstractC272018e.A05(147697);
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            DAT dat = new DAT(fbUserSession, requireContext());
            Long l = communityCreationState.A06;
            if (l != null) {
                dat.A03.A01(l.longValue());
            }
            DAT.A02(communityCreationState, dat);
            dat.A03.A03.observeForever(dat.A01);
            this.A04 = dat;
        }
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A07 = lithoViewA0Q;
        AbstractC22364AkP.A11(ComponentTree.A01(A01(), lithoViewA0Q.A0A), lithoViewA0Q, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
        LithoView lithoView = this.A07;
        C0DX.A08(1600540818, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1844964142);
        super.onDestroyView();
        this.A07 = null;
        C0DX.A08(1303430055, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        DAT dat = this.A04;
        if (dat == null) {
            C24750yX.A0O("communityCreationViewData");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("community_creation_state", (Parcelable) dat.A00.getValue());
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A02 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        InterfaceC875145m interfaceC875145m = this.A02;
        if (interfaceC875145m == null) {
            str = "contentViewManager";
        } else {
            this.A05 = Cv7.A00(contextRequireContext, fbUserSessionA0L, interfaceC875145m, this.A06);
            DAT dat = this.A04;
            if (dat == null) {
                str = "communityCreationViewData";
            } else {
                DGL.A00(getViewLifecycleOwner(), dat.A00, new C29971E3m(45, fbUserSessionA0L, this), 18);
                this.A02 = AbstractC44921yC.A00(view);
                this.A03 = ((GDQ) C273418w.A0D(this.A0A)).A01(requireContext(), 2132024942);
                LithoView lithoView = this.A07;
                if (lithoView != null) {
                    lithoView.A10(A01());
                }
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A08);
                Pj8 pj8 = this.A00;
                if (pj8 != null) {
                    c22724AqUA0S.A02(new CommunityMessagingLoggerModel(null, pj8, null, null, null, null, null, "community_creation_chat_bundle", "community_creation_chat_bundle_rendered", "community_creation_sheet_guided", null, null));
                    return;
                }
                str = "creationFlowEntrypoint";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
