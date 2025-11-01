package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DLR implements E9M {
    public final /* synthetic */ C23337B4h A00;

    public DLR(C23337B4h c23337B4h) {
        this.A00 = c23337B4h;
    }

    @Override // p000X.E9M
    public void C4c(String str, String str2) {
        C24750yX.A0I(str, str2);
        C18960nH.A0E(C23337B4h.__redex_internal_original_name, "Failed to create or edit channel.");
        C23337B4h c23337B4h = this.A00;
        int i = C23337B4h.A0i;
        C273418w.A0G(c23337B4h.A0a);
        if (c23337B4h.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        GEY.A00(c23337B4h.requireContext(), AbstractC165627oS.A0o(c23337B4h.A0b), str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    @Override // p000X.E9M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CXq(ThreadKey threadKey) {
        String str;
        C23337B4h c23337B4h = this.A00;
        int i = C23337B4h.A0i;
        if (threadKey == null) {
            boolean z = c23337B4h.A0P;
            if (z) {
                String str2 = c23337B4h.A0E;
                if (str2 == null) {
                    str = "channelEditingVersion";
                } else if (str2.equals("CHAT_SUGGESTION")) {
                    Context contextRequireContext = c23337B4h.requireContext();
                    C93834aM c93834aMA0g = AbstractC22359AkK.A0g(contextRequireContext);
                    MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
                    String strA0t = C18N.A0t(contextRequireContext, 2132033648);
                    LithoView lithoView = c23337B4h.A02;
                    if (lithoView == null) {
                        str = "lithoView";
                    } else {
                        c93834aMA0g.A04(lithoView, migColorSchemeA0Y, strA0t);
                    }
                }
            } else if (!z) {
                return;
            }
            C23337B4h.A04(c23337B4h);
            return;
        }
        CWy cWy = (CWy) C273418w.A0D(c23337B4h.A0Z);
        FbUserSession fbUserSession = c23337B4h.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            Context contextRequireContext2 = c23337B4h.requireContext();
            InterfaceC875145m interfaceC875145m = c23337B4h.A01;
            if (interfaceC875145m != null) {
                Long l = c23337B4h.A0A;
                String str3 = c23337B4h.A0G;
                cWy.A00(contextRequireContext2, c23337B4h.mView, fbUserSession, interfaceC875145m, CommunityChannelPrivacyType.PUBLIC, threadKey, l, C23337B4h.__redex_internal_original_name, str3, c23337B4h.A0K, null);
                return;
            }
            str = "contentViewManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
