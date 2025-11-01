package p000X;

import com.facebook.messaging.notify.survey.model.MessagingNotificationSurveyData;
import java.util.HashMap;

/* renamed from: X.5x2 */
/* loaded from: classes4.dex */
public final class C126375x2 {
    public final HashMap A02 = new HashMap();
    public final HashMap A01 = new HashMap();
    public final C273418w A00 = C273318u.A00(100472);

    public final void A00(String str, boolean z) {
        C24750yX.A0G(str, 0);
        HashMap map = this.A02;
        if (map.get(str) != null) {
            MessagingNotificationSurveyData messagingNotificationSurveyData = (MessagingNotificationSurveyData) map.get(str);
            if (messagingNotificationSurveyData != null) {
                messagingNotificationSurveyData.A03 = true;
            }
            MessagingNotificationSurveyData messagingNotificationSurveyData2 = (MessagingNotificationSurveyData) map.get(str);
            if (messagingNotificationSurveyData2 != null) {
                messagingNotificationSurveyData2.A04 = z;
            }
        }
    }
}
