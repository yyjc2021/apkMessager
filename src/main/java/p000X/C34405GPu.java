package p000X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.plugins.handler.messagereminder.MessageNotificationSurveyReceiver;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Map;

/* renamed from: X.GPu */
/* loaded from: classes7.dex */
public final class C34405GPu {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;

    public static final PendingIntent A00(Context context, String str, String str2) {
        Intent intentA08 = AnonymousClass001.A08(str2);
        C072409y c072409y = new C072409y();
        c072409y.A0C(intentA08);
        ((AnonymousClass103) c072409y).A03 = new ComponentName(context, (Class<?>) MessageNotificationSurveyReceiver.class);
        c072409y.A00 = AbstractC061404v.A00();
        c072409y.A0B();
        Bundle bundleA0G = c072409y.A07;
        if (bundleA0G == null) {
            bundleA0G = C18N.A0G();
            c072409y.A07 = bundleA0G;
        }
        bundleA0G.putString("thread_key", str);
        return c072409y.A02(context, 0, 134217728);
    }

    public static final RemoteViews A01(Context context, ThreadKey threadKey, C34405GPu c34405GPu, String str, String str2, Map map, boolean z) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), z ? C01932._name_removed__res_0x7f1e06c6 : 2132674247);
        remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b1707, str);
        remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b1681, str2);
        remoteViews.setTextColor(R.id._name_removed__res_0x7f0b17fb, ((C78773lK) C273418w.A0D(c34405GPu.A0A)).A00());
        remoteViews.setTextColor(R.id._name_removed__res_0x7f0b0f7d, ((C78773lK) C273418w.A0D(c34405GPu.A0A)).A00());
        PendingIntent pendingIntentA00 = A00(context, C24750yX.A03(threadKey), "com.facebook.messaging.notify.plugins.handler.messagereminder.MESSAGE_NOTIF_SURVEY_ACTION_USEFUL");
        if (pendingIntentA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        remoteViews.setOnClickPendingIntent(R.id._name_removed__res_0x7f0b17fb, pendingIntentA00);
        PendingIntent pendingIntentA002 = A00(context, C24750yX.A03(threadKey), "com.facebook.messaging.notify.plugins.handler.messagereminder.MESSAGE_NOTIF_SURVEY_ACTION_NOT_USEFUL");
        if (pendingIntentA002 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        remoteViews.setOnClickPendingIntent(R.id._name_removed__res_0x7f0b0f7d, pendingIntentA002);
        Bitmap bitmap = (Bitmap) map.get(AbstractC93744aC.A0P(threadKey.A02));
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(R.id._name_removed__res_0x7f0b01bc, bitmap);
            return remoteViews;
        }
        remoteViews.setViewVisibility(R.id._name_removed__res_0x7f0b01bc, 8);
        return remoteViews;
    }

    public static final boolean A02(ThreadKey threadKey, C34405GPu c34405GPu) {
        return ((C78773lK) C273418w.A0D(c34405GPu.A0A)).A05() && ((C78773lK) C273418w.A0D(c34405GPu.A0A)).A08(threadKey);
    }
}
