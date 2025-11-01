package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0A {
    public static DAS A00(Context context, C0X0 c0x0, Pj8 pj8, FbUserSession fbUserSession, EA6 ea6, CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint, String str, Function1 function1) {
        C18Q.A0W(fbUserSession, context, c0x0);
        DAS das = new DAS();
        das.A03 = fbUserSession;
        das.A00 = context;
        das.A01 = c0x0;
        das.A0H = communityMessagingJoinFlowEntrypoint;
        das.A0I = str;
        das.A0J = function1;
        das.A0E = ea6;
        das.A02 = pj8;
        das.A0A = C273318u.A01(context, 83051);
        das.A06 = C273318u.A01(context, 147713);
        das.A0C = C273318u.A01(context, 82473);
        das.A07 = C273318u.A01(context, 82686);
        das.A05 = AbstractC93734aB.A0W();
        das.A08 = C273518x.A00(82851);
        das.A09 = C273518x.A00(82852);
        das.A0B = AbstractC22354AkF.A0J();
        C273418w.A0G(das.A06);
        das.A0G = new D4Z(context);
        das.A04 = ((GDQ) C273418w.A0D(das.A0C)).A01(context, 2132024534);
        C273418w.A0G(das.A07);
        das.A0F = D0B.A00(context, c0x0, pj8, communityMessagingJoinFlowEntrypoint, str, C29968E3j.A00(das, 39));
        das.A0D = AbstractC165607oQ.A0J();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return das;
    }
}
