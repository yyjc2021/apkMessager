package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.MessengerMessageReminderNotification;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GxZ implements MailboxCallback {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ EnumC32484FMc A01;
    public final /* synthetic */ Gp3 A02;
    public final /* synthetic */ PushProperty A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;

    public GxZ(ThreadKey threadKey, EnumC32484FMc enumC32484FMc, Gp3 gp3, PushProperty pushProperty, String str, String str2, String str3, boolean z) {
        this.A02 = gp3;
        this.A06 = str;
        this.A04 = str2;
        this.A00 = threadKey;
        this.A07 = z;
        this.A01 = enumC32484FMc;
        this.A03 = pushProperty;
        this.A05 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C34064G2q c34064G2q = (C34064G2q) obj;
        C24750yX.A0G(c34064G2q, 0);
        Boolean bool = c34064G2q.A00;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        Gp3 gp3 = this.A02;
        String str = this.A06;
        String str2 = this.A04;
        ThreadKey threadKey = this.A00;
        boolean z = this.A07;
        EnumC32484FMc enumC32484FMc = this.A01;
        PushProperty pushProperty = this.A03;
        String str3 = this.A05;
        AbstractC22360AkL.A1P(pushProperty, str3);
        MessengerMessageReminderNotification messengerMessageReminderNotification = new MessengerMessageReminderNotification(EnumC83273tb.A2d, pushProperty);
        messengerMessageReminderNotification.A05 = str;
        messengerMessageReminderNotification.A03 = str2;
        messengerMessageReminderNotification.A00 = threadKey;
        messengerMessageReminderNotification.A01 = enumC32484FMc;
        messengerMessageReminderNotification.A06 = z;
        messengerMessageReminderNotification.A04 = str3;
        messengerMessageReminderNotification.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ECJ.A15(gp3.A00, messengerMessageReminderNotification);
    }
}
