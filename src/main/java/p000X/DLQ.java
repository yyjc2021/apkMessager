package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DLQ implements E9M {
    public final /* synthetic */ C23336B4g A00;

    public DLQ(C23336B4g c23336B4g) {
        this.A00 = c23336B4g;
    }

    @Override // p000X.E9M
    public void C4c(String str, String str2) {
        C24750yX.A0I(str, str2);
        C18960nH.A0E(C23337B4h.__redex_internal_original_name, "Failed to create channel.");
        AbstractC272018e.A05(82395);
        C23336B4g c23336B4g = this.A00;
        int i = C23336B4g.A0E;
        if (c23336B4g.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        GEY.A00(c23336B4g.requireContext(), AbstractC165627oS.A0o(c23336B4g.A0A), str, str2);
    }

    @Override // p000X.E9M
    public void CXq(ThreadKey threadKey) {
        String str = "contentViewManager";
        C23336B4g c23336B4g = this.A00;
        int i = C23336B4g.A0E;
        if (threadKey != null) {
            CWy cWy = (CWy) C273418w.A0D(c23336B4g.A09);
            FbUserSession fbUserSession = c23336B4g.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                Context contextRequireContext = c23336B4g.requireContext();
                InterfaceC875145m interfaceC875145m = c23336B4g.A01;
                if (interfaceC875145m != null) {
                    C23128Axf c23128Axf = c23336B4g.A03;
                    str = "channelCreationViewModel";
                    if (c23128Axf != null) {
                        Long l = c23128Axf.A08;
                        String str2 = c23128Axf.A0A;
                        CommunityChannelPrivacyType communityChannelPrivacyTypeA00 = c23128Axf.A00();
                        C23128Axf c23128Axf2 = c23336B4g.A03;
                        if (c23128Axf2 != null) {
                            cWy.A00(contextRequireContext, c23336B4g.mView, fbUserSession, interfaceC875145m, communityChannelPrivacyTypeA00, threadKey, l, C23336B4g.__redex_internal_original_name, str2, c23128Axf2.A0C, null);
                            return;
                        }
                    }
                }
            }
        } else {
            InterfaceC875145m interfaceC875145m2 = c23336B4g.A01;
            if (interfaceC875145m2 != null) {
                if (!interfaceC875145m2.Baj()) {
                    return;
                }
                InterfaceC875145m interfaceC875145m3 = c23336B4g.A01;
                if (interfaceC875145m3 != null) {
                    interfaceC875145m3.Coh(C23336B4g.__redex_internal_original_name);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
