package p000X;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$DecoratedCustomViewStyle;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Locale;

/* renamed from: X.8o3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8o3 extends AnonymousClass988 {
    public final Uri A00;
    public final InterfaceC22261Aih A01;
    public final String A02;
    public final long[] A03;

    public C8o3(Context context, InterfaceC22261Aih interfaceC22261Aih) {
        C24750yX.A0G(interfaceC22261Aih, 1);
        C24750yX.A0G(context, 2);
        this.A01 = interfaceC22261Aih;
        long[] jArr = {0, 800, 1838};
        this.A03 = jArr;
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        Uri uriA00 = AbstractC185588o4.A00(resources, this.A01.Asr());
        this.A00 = uriA00;
        String strAsp = this.A01.Asp();
        this.A02 = strAsp == null ? "incoming_calls_1" : strAsp;
        Object systemService = context.getApplicationContext().getSystemService("notification");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        InterfaceC22261Aih interfaceC22261Aih2 = this.A01;
        if (interfaceC22261Aih2.Asp() == null || interfaceC22261Aih2.B3J() == null) {
            notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("calling_channel_group", context.getResources().getString(2132031959)));
        }
        if (this.A01.Asp() == null) {
            notificationManager.deleteNotificationChannel("incoming_calls");
            NotificationChannel notificationChannel = new NotificationChannel("incoming_calls_1", context.getResources().getString(2132031953), 4);
            notificationChannel.setDescription(context.getResources().getString(2132031952));
            notificationChannel.setGroup("calling_channel_group");
            if (this.A01.AnK().A0B) {
                notificationChannel.setVibrationPattern(jArr);
                notificationChannel.setSound(uriA00, new AudioAttributes.Builder().setUsage(6).setContentType(4).build());
            } else {
                notificationChannel.enableVibration(false);
                notificationChannel.setSound(null, null);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        } else {
            notificationManager.deleteNotificationChannel("incoming_calls_1");
        }
        if (this.A01.B3J() == null) {
            NotificationChannel notificationChannel2 = new NotificationChannel("ongoing_calls", context.getResources().getString(2132031961), 2);
            notificationChannel2.setDescription(context.getResources().getString(2132031960));
            notificationChannel2.setGroup("calling_channel_group");
            notificationManager.createNotificationChannel(notificationChannel2);
        } else {
            notificationManager.deleteNotificationChannel("ongoing_calls");
        }
        InterfaceC22261Aih interfaceC22261Aih3 = this.A01;
        if (interfaceC22261Aih3.B3J() == null || interfaceC22261Aih3.Asp() == null) {
            return;
        }
        notificationManager.deleteNotificationChannelGroup("calling_channel_group");
    }

    public static final SpannableString A00(Context context, int i, int i2) {
        SpannableString spannableString = new SpannableString(context.getString(i2));
        spannableString.setSpan(new AbsoluteSizeSpan(14, true), 0, spannableString.length(), 0);
        spannableString.setSpan(new ForegroundColorSpan(context.getColor(i)), 0, spannableString.length(), 0);
        return spannableString;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, Context context, C1518078k c1518078k, InterfaceC22261Aih interfaceC22261Aih, String str, String str2, boolean z) {
        boolean z2;
        C24750yX.A0J(str, str2);
        if (interfaceC22261Aih.AnK().A0E) {
            String str3 = Build.MANUFACTURER;
            C24750yX.A0D(str3);
            String strA0u = AbstractC93754aD.A0u(Locale.US, str3);
            if (pendingIntent != null && pendingIntent2 != null && AbstractC18130li.A0V(strA0u, "samsung", false) && Build.VERSION.SDK_INT < 31) {
                C78333kU.A00.A06("CustomNotificationContentHelper", "Creating custom notification content for Samsung", null);
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), C01932._name_removed__res_0x7f1e016b);
                remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b059c, str);
                remoteViews.setTextViewText(R.id._name_removed__res_0x7f0b059b, str2);
                RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), C01932._name_removed__res_0x7f1e016b);
                remoteViews2.setTextViewText(R.id._name_removed__res_0x7f0b059c, str);
                remoteViews2.setTextViewText(R.id._name_removed__res_0x7f0b059b, str2);
                if (z) {
                    z2 = interfaceC22261Aih.AnK().A0F;
                }
                RemoteViews remoteViews3 = new RemoteViews(context.getPackageName(), C01932._name_removed__res_0x7f1e016a);
                remoteViews3.setTextViewText(R.id._name_removed__res_0x7f0b001b, context.getText(z2 ? 2132031916 : 2132031915));
                remoteViews3.setTextViewCompoundDrawablesRelative(R.id._name_removed__res_0x7f0b001b, z2 ? interfaceC22261Aih.BN8() : interfaceC22261Aih.AZx(), 0, 0, 0);
                remoteViews3.setTextViewText(R.id._name_removed__res_0x7f0b0674, context.getText(2132031947));
                remoteViews3.setTextViewCompoundDrawablesRelative(R.id._name_removed__res_0x7f0b0674, 0, 0, interfaceC22261Aih.AmA(), 0);
                remoteViews3.setOnClickPendingIntent(R.id._name_removed__res_0x7f0b0674, pendingIntent);
                remoteViews3.setOnClickPendingIntent(R.id._name_removed__res_0x7f0b001b, pendingIntent2);
                if (pendingIntent3 != null) {
                    remoteViews3.setViewVisibility(R.id._name_removed__res_0x7f0b001c, 0);
                    remoteViews3.setTextViewText(R.id._name_removed__res_0x7f0b001c, context.getText(2132031917));
                    remoteViews3.setOnClickPendingIntent(R.id._name_removed__res_0x7f0b001c, pendingIntent3);
                }
                remoteViews2.addView(R.id._name_removed__res_0x7f0b058b, remoteViews3);
                c1518078k.A0F = remoteViews;
                c1518078k.A0E = remoteViews2;
                c1518078k.A0G = remoteViews2;
                c1518078k.A0I(new NotificationCompat$DecoratedCustomViewStyle());
                return true;
            }
        }
        return false;
    }
}
