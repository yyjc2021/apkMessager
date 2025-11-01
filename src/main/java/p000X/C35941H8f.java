package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.H8f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35941H8f implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C34366GKc A03;
    public final /* synthetic */ C35454GsY A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;

    public C35941H8f(Context context, FbUserSession fbUserSession, C34366GKc c34366GKc, C35454GsY c35454GsY, String str, String str2, long j, boolean z) {
        this.A03 = c34366GKc;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A06 = str;
        this.A05 = str2;
        this.A04 = c35454GsY;
        this.A07 = z;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C22724AqU.A01(AbstractC165627oS.A0a(), new CommunityMessagingLoggerModel(null, null, String.valueOf(this.A00), null, null, null, null, "direct_invite_sheet", "send_direct_invite_message_failure", null, null, C18O.A0x("direct_invite_message_failure_reason", AbstractC10760Rg.A0Z(th.getMessage(), " can not find cutover threadkey"))), null);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ThreadKey threadKey = (ThreadKey) obj;
        if (threadKey != null) {
            Context context = this.A01;
            FbUserSession fbUserSession = this.A02;
            String str = this.A06;
            String str2 = this.A05;
            C35454GsY c35454GsY = this.A04;
            boolean z = this.A07;
            C34366GKc.A00(context, fbUserSession, null, threadKey, c35454GsY, AbstractC10760Rg.A0b(str, str2, ' '), str2, this.A00, z, false);
        }
    }
}
