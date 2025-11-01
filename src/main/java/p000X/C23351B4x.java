package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4x, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23351B4x extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "CommunityCreationGroupUpgradeMessageFragment";
    public FbUserSession A00;
    public ThreadKey A01;
    public InterfaceC78183kB A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A0A;
    public InterfaceC875145m A0B;
    public LithoView A0C;
    public String A09 = "";
    public final C273418w A0D = AbstractC22354AkF.A0S();

    public static final void A01(C23351B4x c23351B4x) {
        InterfaceC875145m interfaceC875145m = c23351B4x.A0B;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            AbstractC1072652a.A01(c23351B4x.mView);
            InterfaceC875145m interfaceC875145m2 = c23351B4x.A0B;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    public static final void A02(C23351B4x c23351B4x) {
        ThreadKey threadKey = c23351B4x.A01;
        if (threadKey != null) {
            long j = threadKey.A04;
            C272118f.A01(82554);
            if (c23351B4x.A00 != null) {
                if (!C18N.A1X(C1CO.A08(), 36324179100783992L)) {
                    return;
                }
                FbUserSession fbUserSession = c23351B4x.A00;
                if (fbUserSession != null) {
                    ((C52742Wq) C1C7.A05(fbUserSession, 65699)).A03(C2MT.A05.value, j);
                    return;
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    public static final void A03(C23351B4x c23351B4x) {
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(c23351B4x);
        LithoView lithoView = c23351B4x.A0C;
        if (lithoView != null) {
            FbUserSession fbUserSession = c23351B4x.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            InterfaceC78183kB interfaceC78183kB = c23351B4x.A02;
            String str = c23351B4x.A09;
            C28261DSh c28261DShA00 = C28261DSh.A00(c23351B4x, 60);
            C18O.A1M(migColorSchemeA0V, 2, str);
            C24587BiC c24587BiC = new C24587BiC();
            c24587BiC.A00 = fbUserSession;
            c24587BiC.A02 = migColorSchemeA0V;
            c24587BiC.A04 = interfaceC78183kB;
            c24587BiC.A05 = str;
            c24587BiC.A01 = c23351B4x;
            c24587BiC.A03 = c28261DShA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24587BiC);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        this.A06 = requireArguments().getString("community_creation_group_upgrade_message_entry_point");
        this.A04 = requireArguments().getString("community_creation_group_upgrade_message_community_creation_image_url");
        this.A05 = requireArguments().getString("community_creation_group_upgrade_message_community_description");
        this.A03 = AbstractC22358AkJ.A0t(requireArguments().getString("community_creation_group_upgrade_message_community_id"));
        this.A08 = GSl.A00(Pj8.A05, requireArguments().getString("community_creation_group_upgrade_message_invite_link"));
        String string = requireContext().getString(2132020376);
        this.A09 = string;
        String str = this.A08;
        if (str != null) {
            this.A09 = AbstractC10760Rg.A0b(string, str, ' ');
        }
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        A01(this);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1248607402);
        long j = requireArguments().getLong("community_creation_group_upgrade_message_upgraded_from_group_thread_id");
        if (j != 0) {
            C28231Dh.A01(requireContext(), 65901);
            ThreadKey threadKeyA0A = ThreadKey.A0A(j);
            this.A01 = threadKeyA0A;
            LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadKeyA0A);
            liveDataAU7.observe(getViewLifecycleOwner(), new DGE(liveDataAU7, this, 2));
        }
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A0C = lithoViewA0Q;
        C0DX.A08(-2002795168, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1521546932);
        if (!this.A0A) {
            A02(this);
        }
        super.onDestroy();
        C0DX.A08(1889245542, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0B = AbstractC44921yC.A00(view);
        A03(this);
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A0D);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c22724AqUA0S.A02(new CommunityMessagingLoggerModel(CO8.A0C, D0D.A01(this.A06), null, null, null, null, null, "community_creation_message_group_chat", "comunity_creation_mesasge_group_chat_rendered", null, null, null));
    }
}
