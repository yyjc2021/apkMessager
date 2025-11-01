package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;

/* renamed from: X.Cbc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26325Cbc {
    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, BVr bVr, CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint) {
        Long l;
        boolean zA1a = AbstractC22361AkM.A1a(fbUserSession, context, c0x0);
        AbstractC272018e.A05(163933);
        DAS dasA00 = D0A.A00(context, c0x0, Pj8.A0u, fbUserSession, null, communityMessagingJoinFlowEntrypoint, null, C29817Dyy.A00);
        String str = bVr.A04;
        if (bVr.A01 != EnumC182918jA.A03 || (l = bVr.A03) == null || l.longValue() == 0) {
            dasA00.A05(fbUserSession, String.valueOf(bVr.A00), bVr.A05);
        } else {
            dasA00.A06(fbUserSession, String.valueOf(bVr.A00), String.valueOf(l), bVr.A05, zA1a);
        }
        if (str != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            dasA00.A08(fbUserSession, false, String.valueOf(AbstractC26322CbZ.A00(uriA04)));
        }
    }
}
