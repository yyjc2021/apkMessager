package p000X;

import android.graphics.Bitmap;
import com.facebook.messaging.montage.notify.plugins.storyuploadfailed.handler.MessengerStoriesFailedToUploadNotificationHandlerImplementation;
import com.facebook.messaging.notify.type.MessagingNotification;

/* loaded from: classes7.dex */
public final class GoE implements InterfaceC44449Kwr {
    public final /* synthetic */ C1518078k A00;
    public final /* synthetic */ MessengerStoriesFailedToUploadNotificationHandlerImplementation A01;
    public final /* synthetic */ MessagingNotification A02;

    public GoE(C1518078k c1518078k, MessengerStoriesFailedToUploadNotificationHandlerImplementation messengerStoriesFailedToUploadNotificationHandlerImplementation, MessagingNotification messagingNotification) {
        this.A00 = c1518078k;
        this.A01 = messengerStoriesFailedToUploadNotificationHandlerImplementation;
        this.A02 = messagingNotification;
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        AnonymousClass531 anonymousClass531A0P = ECH.A0P(this.A01.A06);
        MessagingNotification messagingNotification = this.A02;
        ECI.A1D(this.A00, anonymousClass531A0P, messagingNotification, messagingNotification.A02.toString(), 10235);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        try {
            Bitmap bitmapA05 = c2d2.A09() instanceof C2D5 ? ECJ.A05(c2d2) : null;
            c2d2.close();
            if (bitmapA05 != null) {
                this.A00.A0D(bitmapA05);
            }
            AnonymousClass531 anonymousClass531A0P = ECH.A0P(this.A01.A06);
            MessagingNotification messagingNotification = this.A02;
            ECI.A1D(this.A00, anonymousClass531A0P, messagingNotification, messagingNotification.A02.toString(), 10235);
        } finally {
        }
    }
}
