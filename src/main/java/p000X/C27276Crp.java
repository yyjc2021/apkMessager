package p000X;

import android.content.Intent;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingDefaultNotification;
import java.util.Map;

/* renamed from: X.Crp */
/* loaded from: classes6.dex */
public final class C27276Crp {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final Intent A00(CommunityMessagingDefaultNotification communityMessagingDefaultNotification, C27276Crp c27276Crp, Map map) {
        Intent intentA08 = ((C122035or) C273418w.A0D(c27276Crp.A03)).A08(communityMessagingDefaultNotification.A02, communityMessagingDefaultNotification.A03, "notification");
        C273418w.A0G(c27276Crp.A01);
        intentA08.putExtra("logger", GRf.A02(communityMessagingDefaultNotification, map));
        intentA08.putExtra("notifications_logger_model", C5JW.A01.A04(communityMessagingDefaultNotification, map));
        return intentA08;
    }
}
