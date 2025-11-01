package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.MessengerMessageReminderNotification;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gxe */
/* loaded from: classes7.dex */
public final class C35655Gxe implements MailboxCallback {

    /* renamed from: $t */
    public final int f1988$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    public C35655Gxe(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i, long j) {
        this.f1988$t = i;
        this.A05 = obj4;
        this.A01 = obj;
        this.A04 = obj2;
        this.A00 = j;
        this.A03 = obj3;
        this.A02 = obj5;
        this.A06 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String str;
        switch (this.f1988$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext = (PrivacyContext) this.A04;
                ECV ecvA02 = ECV.A02(this, 46);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxCommunity", "SendCommunityChannelDirectInvite", ecvA02);
                break;
            case 1:
                if (AnonymousClass001.A1U(obj)) {
                    C41331rM c41331rM = (C41331rM) this.A05;
                    if (c41331rM.A00 == null) {
                        long j = this.A00;
                        String str2 = this.A06;
                        c41331rM.A00 = new F7W((FbUserSession) this.A02, (HND) this.A01, c41331rM, (PrivacyContext) this.A04, str2, j);
                    }
                    ((C4GJ) ((C0M4) this.A03).get()).A09(ECr.A00(c41331rM, 64));
                    break;
                }
                break;
            default:
                C34062G2o c34062G2o = (C34062G2o) obj;
                C24750yX.A0G(c34062G2o, 0);
                String str3 = c34062G2o.A02;
                if (str3 != null && (str = c34062G2o.A01) != null) {
                    Context context = (Context) this.A01;
                    ThreadKey threadKey = (ThreadKey) this.A04;
                    long j2 = this.A00;
                    EnumC32484FMc enumC32484FMc = (EnumC32484FMc) this.A03;
                    PushProperty pushProperty = (PushProperty) this.A02;
                    String str4 = this.A06;
                    String strValueOf = String.valueOf(j2);
                    AbstractC22360AkL.A1P(pushProperty, strValueOf);
                    MessengerMessageReminderNotification messengerMessageReminderNotification = new MessengerMessageReminderNotification(EnumC83273tb.A2d, pushProperty);
                    messengerMessageReminderNotification.A05 = str3;
                    messengerMessageReminderNotification.A03 = str;
                    messengerMessageReminderNotification.A00 = threadKey;
                    messengerMessageReminderNotification.A01 = enumC32484FMc;
                    messengerMessageReminderNotification.A06 = false;
                    messengerMessageReminderNotification.A04 = strValueOf;
                    messengerMessageReminderNotification.A02 = str4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ECH.A1A(context, messengerMessageReminderNotification);
                    break;
                }
                break;
        }
    }
}
