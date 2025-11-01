package p000X;

import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5s */
/* loaded from: classes6.dex */
public final class C23372B5s extends C62082rd implements C4EI, C4AH {
    public static final String __redex_internal_original_name = "CommunityCreationTemplateFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public C4CP A03;
    public String A04;
    public List A05;
    public List A06;
    public final C273418w A07;
    public final C4LW A08;

    public C23372B5s() {
        C17700kr c17700kr = C17700kr.A00;
        this.A06 = c17700kr;
        this.A05 = c17700kr;
        this.A07 = AbstractC22354AkF.A0S();
        this.A08 = C28534DcO.A00(this, 16);
    }

    public static final C24586BiB A01(C23372B5s c23372B5s) {
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(c23372B5s);
        FbUserSession fbUserSession = c23372B5s.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        List list = c23372B5s.A05;
        List list2 = c23372B5s.A06;
        C28261DSh c28261DShA00 = C28261DSh.A00(c23372B5s, 59);
        AbstractC93764aE.A0k(2, migColorSchemeA0V, list, list2);
        C24586BiB c24586BiB = new C24586BiB();
        c24586BiB.A00 = fbUserSession;
        c24586BiB.A02 = migColorSchemeA0V;
        c24586BiB.A04 = list;
        c24586BiB.A05 = list2;
        c24586BiB.A01 = c23372B5s;
        c24586BiB.A03 = c28261DShA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24586BiB;
    }

    public static final void A02(C23372B5s c23372B5s) {
        C4CP c4cp;
        AbstractC22357AkI.A0S(c23372B5s.A07).A03(new CommunityMessagingLoggerModel(null, D0D.A01(c23372B5s.A04), null, null, null, null, "dismiss", "community_creation_community_category", null, "community_creation_nux_interstitial", null, null));
        InterfaceC875145m interfaceC875145m = c23372B5s.A01;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = c23372B5s.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                if (C24750yX.areEqual(c23372B5s.requireArguments().getString("community_creation_template_entry_point"), "communities_tab")) {
                    return;
                }
                C272118f.A01(68049);
                if (C34831en.A00() || (c4cp = c23372B5s.A03) == null) {
                    return;
                }
                c4cp.CfX(C0RG.A0C);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        A02(this);
        return true;
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A03 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1591036151);
        C24750yX.A0G(layoutInflater, 0);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            getContext();
            C1E6.A0D(this.A08, AbstractC22353AkE.A0M(fbUserSession).A06(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23496BAn.class, null, "CommunityCreationTopicsQuery", null, "fbandroid", null, -1340311046, 0, 2847177436L, 2847177436L, false, true))));
            this.A04 = requireArguments().getString("community_creation_template_entry_point");
            C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A07);
            if (this.A00 != null) {
                c22724AqUA0S.A02(new CommunityMessagingLoggerModel(null, D0D.A01(this.A04), null, null, null, null, null, "community_creation_community_category", "community_creation_community_category_rendered", "community_creation_nux_interstitial", null, C18O.A0x("topics", ConstantsKt.CAMERA_ID_BACK)));
                LithoView lithoView = new LithoView(requireContext(), (AttributeSet) null);
                this.A02 = lithoView;
                C0DX.A08(-348492832, iA02);
                return lithoView;
            }
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-229269153);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(-328124116, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            lithoView.A10(A01(this));
        }
        this.A01 = AbstractC44921yC.A00(view);
        AbstractC22354AkF.A17(this);
    }
}
