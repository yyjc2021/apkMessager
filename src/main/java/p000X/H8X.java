package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class H8X implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C26795Cjg A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public H8X(FbUserSession fbUserSession, C273418w c273418w, C26795Cjg c26795Cjg, ThreadKey threadKey, String str, String str2, long j) {
        this.A00 = j;
        this.A04 = threadKey;
        this.A06 = str;
        this.A05 = str2;
        this.A01 = fbUserSession;
        this.A03 = c26795Cjg;
        this.A02 = c273418w;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        String message = th.getMessage();
        if (message == null) {
            message = "message failure unknown";
        }
        C22724AqU.A01(AbstractC22357AkI.A0S(this.A02), new CommunityMessagingLoggerModel(null, null, String.valueOf(this.A00), null, C18O.A0g(this.A04), null, null, "direct_invite_sheet", "send_direct_invite_message_failure", null, null, AbstractC165637oT.A0z("direct_invite_message_failure_reason", message, C18N.A17("direct_invite_message_thread_type", this.A06), C18N.A17("direct_invite_message_thread_level", this.A05))), null);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C22724AqU.A01(AbstractC22357AkI.A0S(this.A02), new CommunityMessagingLoggerModel(null, null, String.valueOf(this.A00), null, C18O.A0g(this.A04), null, null, "direct_invite_sheet", "send_direct_invite_message_success", null, null, AbstractC93754aD.A0y("direct_invite_message_thread_level", this.A05, C18N.A17("direct_invite_message_thread_type", this.A06))), null);
        C26795Cjg c26795Cjg = this.A03;
        if (c26795Cjg != null) {
            C23351B4x.A02(c26795Cjg.A00);
        }
    }
}
