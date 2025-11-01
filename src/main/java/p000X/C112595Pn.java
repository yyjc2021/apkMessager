package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.push.negativefeedback.PushNegativeFeedbackReceiver;

/* renamed from: X.5Pn */
/* loaded from: classes4.dex */
public final class C112595Pn {
    public static PendingIntent A04;
    public static final C28051Cd A05 = C18N.A0S(AbstractC28041Cc.A04, "push_neg/");
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    public static synchronized PendingIntent A00(Context context) {
        PendingIntent pendingIntentA02;
        pendingIntentA02 = A04;
        if (pendingIntentA02 == null) {
            Intent intentA0E = C18N.A0E(context, PushNegativeFeedbackReceiver.class);
            intentA0E.setAction(C104894vt.A00("PUSH_NEGATIVE_FEEDBACK_SERVICE"));
            C072409y c072409y = new C072409y();
            c072409y.A0C(intentA0E);
            pendingIntentA02 = c072409y.A02(context, 0, 134217728);
            A04 = pendingIntentA02;
        }
        C06D.A03(pendingIntentA02, "sPendingIntent can only be null if FLAG_NO_CREATE is supplied");
        return pendingIntentA02;
    }
}
