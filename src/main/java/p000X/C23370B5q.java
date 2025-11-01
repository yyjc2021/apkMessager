package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5q */
/* loaded from: classes6.dex */
public final class C23370B5q extends C62082rd implements C4EI, C4AH {
    public static final String __redex_internal_original_name = "ZeroChatSuggestionNuxFragment";
    public InterfaceC875145m A00;
    public C4CP A01;
    public FbUserSession A02;
    public final C0K4 A03 = AnonymousClass016.A00(C0RG.A0C, C22592AoB.A00(this, 49));

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18P.A0L(this);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        Bundle bundleRequireArguments = requireArguments();
        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, bundleRequireArguments.getString("ARG_COMMUNITY_ID"), bundleRequireArguments.getString("ARG_GROUP_ID"), null, null, null, "chat_suggestion_nux", "dismiss_chat_suggestion_nux", "ia_inbox", null, null));
        InterfaceC875145m interfaceC875145m = this.A00;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return true;
            }
            InterfaceC875145m interfaceC875145m2 = this.A00;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh("ZERO_CHAT_SUGGESTION_NUX_FRAGMENT_TAG");
                C4CP c4cp = this.A01;
                if (c4cp == null) {
                    return true;
                }
                c4cp.CfX(C0RG.A0C);
                return true;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A01 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1836709994);
        View viewA0A = AbstractC22364AkP.A0A(layoutInflater, viewGroup);
        C0DX.A08(2105760884, iA02);
        return viewA0A;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        Bundle bundleRequireArguments = requireArguments();
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession != null) {
            String string = bundleRequireArguments.getString("ARG_COMMUNITY_NAME");
            String string2 = bundleRequireArguments.getString("community_image_uri");
            DFJ dfjA01 = DFJ.A01(bundleRequireArguments, c22724AqUA0a, this, 16);
            C28261DSh c28261DShA00 = C28261DSh.A00(this, 73);
            C24750yX.A0G(migColorSchemeA0V, 2);
            C24594BiJ c24594BiJ = new C24594BiJ();
            c24594BiJ.A01 = fbUserSession;
            c24594BiJ.A02 = migColorSchemeA0V;
            c24594BiJ.A05 = string;
            c24594BiJ.A04 = string2;
            c24594BiJ.A00 = dfjA01;
            c24594BiJ.A03 = c28261DShA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((LithoView) this.A03.getValue()).A10(c24594BiJ);
            if (this.A02 != null) {
                c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, bundleRequireArguments.getString("ARG_COMMUNITY_ID"), bundleRequireArguments.getString("ARG_GROUP_ID"), null, null, null, "chat_suggestion_nux", "chat_suggestion_nux_rendered", "ia_inbox", null, null));
                this.A00 = AbstractC44921yC.A00(view);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
