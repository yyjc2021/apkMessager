package p000X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0B {
    public static C26189CXi A00(Context context, C0X0 c0x0, Pj8 pj8, CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint, String str, Function1 function1) {
        C24750yX.A0G(context, 1);
        C26189CXi c26189CXi = new C26189CXi();
        c26189CXi.A00 = context;
        c26189CXi.A0B = function1;
        c26189CXi.A09 = communityMessagingJoinFlowEntrypoint;
        c26189CXi.A0A = str;
        c26189CXi.A01 = c0x0;
        c26189CXi.A02 = pj8;
        c26189CXi.A03 = ((C19p) C271818c.A00(66011).get()).A02();
        c26189CXi.A07 = AbstractC22354AkF.A0J();
        c26189CXi.A05 = C273318u.A01(context, 83051);
        c26189CXi.A04 = C273518x.A00(82851);
        c26189CXi.A06 = C273518x.A00(66644);
        AbstractC22352AkD.A0J(context, 147713).get();
        c26189CXi.A08 = new D4Z(context);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26189CXi;
    }
}
