package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ArR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22774ArR implements S2B {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ C181968hL A05;

    public C22774ArR(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadKey threadKey2, C181968hL c181968hL, long j) {
        this.A05 = c181968hL;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A04 = threadKey;
        this.A00 = j;
        this.A03 = threadKey2;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKey = this.A04;
        long j = this.A00;
        ThreadKey threadKey2 = this.A03;
        String strA0i = C18P.A0i();
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        AbstractC272018e.A05(82871);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        String strValueOf = String.valueOf(j);
        DAA.A03(fbUserSession, interfaceC875145mA00, CLR.A0G, threadKey, strValueOf, strA0i);
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, C18O.A0g(threadKey2), strValueOf, C18O.A0g(threadKey), null, "invite_button", "thread_view", "render_direct_invite_sheet", null, null, C18O.A0x("search_session_id", strA0i)));
    }
}
