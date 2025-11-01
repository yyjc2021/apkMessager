package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.pushdatahandler.ReplyReminderDigestPushDataHandlerImpl;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.Gxi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35659Gxi implements MailboxCallback {
    public final /* synthetic */ ReplyReminderDigestPushDataHandlerImpl A00;
    public final /* synthetic */ PushProperty A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;

    public C35659Gxi(ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl, PushProperty pushProperty, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.A00 = replyReminderDigestPushDataHandlerImpl;
        this.A08 = z;
        this.A06 = str;
        this.A01 = pushProperty;
        this.A04 = str2;
        this.A07 = str3;
        this.A02 = str4;
        this.A05 = str5;
        this.A03 = str6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ThreadKey threadKeyA02;
        G2r g2r = (G2r) obj;
        C24750yX.A0G(g2r, 0);
        ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl = this.A00;
        C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A09);
        FbUserSession fbUserSession = replyReminderDigestPushDataHandlerImpl.A01;
        boolean z = this.A08;
        Number number = g2r.A02;
        Long lA0Y = number != null ? AbstractC93744aC.A0Y(number) : null;
        C24750yX.A0G(fbUserSession, 0);
        if (lA0Y != null) {
            long jLongValue = lA0Y.longValue();
            threadKeyA02 = z ? ThreadKey.A02(jLongValue) : ECI.A0P(fbUserSession, jLongValue);
        } else {
            threadKeyA02 = null;
        }
        String str = this.A06;
        Boolean bool = g2r.A00;
        Number number2 = g2r.A01;
        PushProperty pushProperty = this.A01;
        if (ReplyReminderDigestPushDataHandlerImpl.A04(threadKeyA02, replyReminderDigestPushDataHandlerImpl, bool, number2, null, str, pushProperty.A0C, null)) {
            return;
        }
        C48c c48cA0A = C273418w.A0A(((C70103Jh) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A08)).A00);
        c48cA0A.CkF(C1DM.A2n, str);
        c48cA0A.commit();
        C70103Jh c70103Jh = (C70103Jh) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A08);
        String str2 = this.A04;
        C48c c48cA0A2 = C273418w.A0A(c70103Jh.A00);
        c48cA0A2.CkF(C1DM.A2m, str2);
        c48cA0A2.commit();
        ReplyReminderDigestPushDataHandlerImpl.A01(threadKeyA02, replyReminderDigestPushDataHandlerImpl, pushProperty, this.A07, this.A02, this.A05, this.A03, str, null);
    }
}
