package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.pushdatahandler.ReplyReminderDigestPushDataHandlerImpl;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.push.constants.PushProperty;
import java.util.List;

/* loaded from: classes7.dex */
public final class GxP implements MailboxCallback {
    public final /* synthetic */ ReplyReminderDigestPushDataHandlerImpl A00;
    public final /* synthetic */ PushProperty A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;

    public GxP(ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl, PushProperty pushProperty, String str, String str2, String str3, String str4, List list) {
        this.A00 = replyReminderDigestPushDataHandlerImpl;
        this.A01 = pushProperty;
        this.A06 = list;
        this.A03 = str;
        this.A05 = str2;
        this.A04 = str3;
        this.A02 = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String str;
        Boolean bool;
        ThreadKey threadKeyA02;
        G58 g58 = (G58) obj;
        C24750yX.A0G(g58, 0);
        Number number = g58.A03;
        Number number2 = g58.A02;
        ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl = this.A00;
        String str2 = g58.A06;
        Boolean bool2 = g58.A01;
        PushProperty pushProperty = this.A01;
        String str3 = pushProperty.A0C;
        List list = this.A06;
        if (ReplyReminderDigestPushDataHandlerImpl.A04(null, replyReminderDigestPushDataHandlerImpl, bool2, number, number2, str2, str3, list) || str2 == null || (str = g58.A05) == null || (bool = g58.A00) == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A09);
        FbUserSession fbUserSession = replyReminderDigestPushDataHandlerImpl.A01;
        Number number3 = g58.A04;
        Long lA0Y = number3 != null ? AbstractC93744aC.A0Y(number3) : null;
        C24750yX.A0G(fbUserSession, 0);
        if (lA0Y != null) {
            long jLongValue = lA0Y.longValue();
            threadKeyA02 = zBooleanValue ? ThreadKey.A02(jLongValue) : ECI.A0P(fbUserSession, jLongValue);
        } else {
            threadKeyA02 = null;
        }
        C48c c48cA0A = C273418w.A0A(((C70103Jh) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A08)).A00);
        c48cA0A.CkF(C1DM.A2n, str2);
        c48cA0A.commit();
        C70103Jh c70103Jh = (C70103Jh) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A08);
        String str4 = this.A03;
        C48c c48cA0A2 = C273418w.A0A(c70103Jh.A00);
        c48cA0A2.CkF(C1DM.A2m, str4);
        c48cA0A2.commit();
        C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A02);
        ReplyReminderDigestPushDataHandlerImpl.A01(threadKeyA02, replyReminderDigestPushDataHandlerImpl, pushProperty, this.A05, str, this.A04, this.A02, str2, GFQ.A00(Integer.valueOf(list.size()), number != null ? ECH.A0r(number) : null, number2 != null ? ECH.A0r(number2) : null, list.toString(), ""));
    }
}
