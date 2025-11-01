package p000X;

import com.facebook.messaging.communitymessaging.notify.survey.CommunityMessagingNotificationSurveyData;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cbh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26330Cbh {
    public static final CommunityMessagingNotificationSurveyData A00(String str, boolean z) {
        if (str == null) {
            return null;
        }
        int i = 2132020137;
        int i2 = 2132020136;
        int i3 = 2132020135;
        int i4 = 2132020134;
        if (str.equals("889106479400559")) {
            i = 2132027440;
            i2 = 2132027441;
            i3 = 2132027439;
            i4 = 2132027438;
        }
        CommunityMessagingNotificationSurveyData communityMessagingNotificationSurveyData = new CommunityMessagingNotificationSurveyData();
        communityMessagingNotificationSurveyData.A04 = str;
        communityMessagingNotificationSurveyData.A05 = true;
        communityMessagingNotificationSurveyData.A06 = z;
        communityMessagingNotificationSurveyData.A03 = i;
        communityMessagingNotificationSurveyData.A01 = i2;
        communityMessagingNotificationSurveyData.A00 = i3;
        communityMessagingNotificationSurveyData.A02 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communityMessagingNotificationSurveyData;
    }
}
