package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class DAA {
    public static final void A00(Context context, C0X0 c0x0, Pj8 pj8, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str, String str2, String str3) {
        String strA0g;
        ThreadKey threadKey2;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, c0x0, threadKey);
        Long lValueOf = null;
        if (threadSummary == null || (threadKey2 = threadSummary.A0g) == null) {
            strA0g = null;
            if (threadSummary != null) {
            }
            A01(context, pj8, fbUserSession, threadKey, strA0g, String.valueOf(lValueOf), str, str2, str3, "invite_button", "render_direct_invite_sheet");
        }
        strA0g = C18O.A0g(threadKey2);
        lValueOf = Long.valueOf(threadSummary.A06);
        A01(context, pj8, fbUserSession, threadKey, strA0g, String.valueOf(lValueOf), str, str2, str3, "invite_button", "render_direct_invite_sheet");
    }

    public static final void A01(Context context, Pj8 pj8, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C24750yX.A0I(fbUserSession, context);
        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, pj8, str, str2, C18O.A0g(threadKey), null, str6, str5, str7, str4, null, C18O.A0x("search_session_id", str3)));
    }

    public static final void A02(Pj8 pj8, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, CLR clr, ThreadKey threadKey, String str, String str2, String str3, String str4) {
        C24750yX.A0I(fbUserSession, interfaceC875145m);
        GJP gjp = C30604EVu.A0d;
        interfaceC875145m.DA5(GJP.A00(pj8, clr, threadKey, Integer.valueOf(((threadKey != null ? threadKey.A06 : null) == C2M9.A0C ? CommunityMemberListSource.A0F : CommunityMemberListSource.A0B).value), C0RG.A00, null, null, str2, str, null, null, null, str3, null, str4, null, false), ECE.A00(121));
    }

    public static final void A03(FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, CLR clr, ThreadKey threadKey, String str, String str2) {
        A02(Pj8.A0u, fbUserSession, interfaceC875145m, clr, threadKey, str, str2, null, null);
    }
}
