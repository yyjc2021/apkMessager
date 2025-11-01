package p000X;

import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountReplyReminderNotification;
import com.facebook.messaging.notify.backgroundaccount.plugins.replyreminder.pushdatahandler.BackgroundAccountReplyReminderPushDataHandlerImpl;

/* loaded from: classes7.dex */
public final class HCY implements Runnable {
    public static final String __redex_internal_original_name = "BackgroundAccountReplyReminderPushDataHandlerImpl$generateNotification$1";
    public final /* synthetic */ BackgroundAccountReplyReminderNotification A00;
    public final /* synthetic */ BackgroundAccountReplyReminderPushDataHandlerImpl A01;

    public HCY(BackgroundAccountReplyReminderNotification backgroundAccountReplyReminderNotification, BackgroundAccountReplyReminderPushDataHandlerImpl backgroundAccountReplyReminderPushDataHandlerImpl) {
        this.A01 = backgroundAccountReplyReminderPushDataHandlerImpl;
        this.A00 = backgroundAccountReplyReminderNotification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C45E) C273318u.A05(this.A01.A00, 66317)).BmB(this.A00);
    }
}
