package p000X;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.notify.survey.model.MessagingNotificationSurveyData;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.AbstractMap;

/* renamed from: X.7dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159177dD implements InterfaceC09450Kv {
    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) throws NumberFormatException {
        int i;
        int iA00 = C0D8.A00(-1789905946);
        C24750yX.A0G(context, 0);
        C18P.A1I(intent, c0nl);
        C271918d c271918dA00 = C271918d.A00(100517);
        C273418w c273418wA00 = C273518x.A00(100658);
        C273418w c273418wA0e = AbstractC93734aB.A0e(context);
        MessagingNotificationSurveyData messagingNotificationSurveyData = (MessagingNotificationSurveyData) intent.getParcelableExtra("com.facebook.messaging.notify.util.intent.SURVE_DATA");
        String strValueOf = String.valueOf(intent.getStringExtra("com.facebook.messaging.notify.util.intent.NOSURVEY_NOTIF_ID"));
        String strValueOf2 = String.valueOf(intent.getStringExtra("com.facebook.messaging.notify.util.intent.SURVEY_NOTIF_ID"));
        String strValueOf3 = String.valueOf(intent.getStringExtra("com.facebook.messaging.notify.util.intent.NOTIF_TAG"));
        Object serializableExtra = intent.getSerializableExtra("com.facebook.messaging.notify.util.intent.NOTIF_DATA");
        C24750yX.A0K(serializableExtra, AbstractC44809L6o.A00(62));
        AbstractMap abstractMap = (AbstractMap) serializableExtra;
        if (messagingNotificationSurveyData == null || strValueOf == null || strValueOf2 == null) {
            C18960nH.A0G("MessengerNotificationAndroidSurveyReceiver", "MessengerNotificationAndroidSurveyReceiver onReceive Exception - surveyData or notifId from pending intent is null.");
            i = 866773582;
        } else {
            C24750yX.areEqual(intent.getAction(), "com.facebook.messaging.notify.util.intent.MESSENGER_NOTIFICATION_ANDROID_SURVEY_USEFUL_ACTION");
            c271918dA00.get();
            abstractMap.get("message_id");
            abstractMap.get("sender_id");
            abstractMap.get("delivery_id");
            C0M4 c0m4 = c273418wA00.A00;
            C126375x2 c126375x2 = (C126375x2) c0m4.get();
            String str = messagingNotificationSurveyData.A00;
            C24750yX.A0G(str, 0);
            Notification notification = (Notification) c126375x2.A01.get(str);
            if (notification != null) {
                ((C126375x2) c0m4.get()).A00(str, false);
                AnonymousClass531.A00(notification, (AnonymousClass531) C273418w.A0D(c273418wA0e), null, strValueOf3, Integer.parseInt(strValueOf2));
                AnonymousClass001.A09().postDelayed(new HFN(notification, c273418wA00, c273418wA0e, messagingNotificationSurveyData, strValueOf3, strValueOf, strValueOf2), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            } else {
                int i2 = Integer.parseInt(strValueOf2);
                AnonymousClass531 anonymousClass531 = (AnonymousClass531) C273418w.A0D(c273418wA0e);
                C133746Pz c133746Pz = (C133746Pz) C28231Dh.A01(context, 49494);
                anonymousClass531.A09(strValueOf3, i2);
                c133746Pz.A01(new C152387Av(2132029736));
            }
            i = 2016077876;
        }
        C0D8.A01(i, iA00);
    }
}
