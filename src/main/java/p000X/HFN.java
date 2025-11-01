package p000X;

import android.app.Notification;
import com.facebook.messaging.notify.survey.model.MessagingNotificationSurveyData;

/* loaded from: classes7.dex */
public final class HFN implements Runnable {
    public static final String __redex_internal_original_name = "MessengerNotificationAndroidSurveyReceiver$MessengerNotificationAndroidSurveyAction$onReceive$1";
    public final /* synthetic */ Notification A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ MessagingNotificationSurveyData A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public HFN(Notification notification, C273418w c273418w, C273418w c273418w2, MessagingNotificationSurveyData messagingNotificationSurveyData, String str, String str2, String str3) {
        this.A03 = messagingNotificationSurveyData;
        this.A05 = str;
        this.A04 = str2;
        this.A00 = notification;
        this.A06 = str3;
        this.A01 = c273418w;
        this.A02 = c273418w2;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        ((C126375x2) C273418w.A0D(this.A01)).A00(this.A03.A00, true);
        C0M4 c0m4 = this.A02.A00;
        AnonymousClass531 anonymousClass531 = (AnonymousClass531) c0m4.get();
        String str = this.A05;
        anonymousClass531.A08(this.A00, null, str, Integer.parseInt(this.A04));
        ((AnonymousClass531) c0m4.get()).A09(str, Integer.parseInt(this.A06));
    }
}
