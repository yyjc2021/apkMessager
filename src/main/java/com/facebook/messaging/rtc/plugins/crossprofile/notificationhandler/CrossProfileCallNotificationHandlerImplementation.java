package com.facebook.messaging.rtc.plugins.crossprofile.notificationhandler;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import androidx.core.app.NotificationCompat$CallStyle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.rtc.crossprofile.model.CrossProfileDismissCallNotification;
import com.facebook.messaging.rtc.crossprofile.model.CrossProfileIncomingCallNotification;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import p000X.AbstractC76793hO;
import p000X.C072409y;
import p000X.C0RG;
import p000X.C100474md;
import p000X.C125715vs;
import p000X.C1518078k;
import p000X.C185518nv;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C34024G0r;
import p000X.C5V0;
import p000X.ECG;
import p000X.ECH;
import p000X.ECL;
import p000X.RunnableC36044HCm;

/* loaded from: classes7.dex */
public final class CrossProfileCallNotificationHandlerImplementation {
    public Context A00;
    public Handler A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x0019. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final PendingIntent A00(CrossProfileIncomingCallNotification crossProfileIncomingCallNotification, String str) {
        String str2;
        boolean zEquals;
        Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(465));
        intentA07.putExtra(AbstractC76793hO.A00(266), str);
        switch (str.hashCode()) {
            case -2034635050:
                str2 = "DECLINE";
                if (str.equals(str2)) {
                    intentA07.putExtra(AbstractC76793hO.A00(270), crossProfileIncomingCallNotification.A02);
                    break;
                }
                break;
            case -1905312150:
                str2 = "DISMISS";
                if (str.equals(str2)) {
                }
                break;
            case 1669513305:
                zEquals = str.equals("CONTENT");
                if (zEquals) {
                    intentA07.putExtra(C18M.A00(684), crossProfileIncomingCallNotification.A05);
                    intentA07.putExtra(C18M.A00(683), str.equals("ACCEPT"));
                    intentA07.putExtra(AbstractC76793hO.A00(268), crossProfileIncomingCallNotification.A03);
                    intentA07.putExtra(AbstractC76793hO.A00(269), crossProfileIncomingCallNotification.A04);
                    intentA07.putExtra(AbstractC76793hO.A00(267), crossProfileIncomingCallNotification.A00.value);
                    break;
                }
                break;
            case 1924835592:
                zEquals = str.equals("ACCEPT");
                if (zEquals) {
                }
                break;
        }
        C072409y c072409y = new C072409y();
        Context context = this.A00;
        c072409y.A0D(intentA07, context.getClassLoader());
        c072409y.A08();
        c072409y.A09();
        return ECL.A02(context, this.A06, c072409y);
    }

    public static final SpannableString A01(Context context, int i, int i2) {
        SpannableString spannableString = new SpannableString(context.getString(i2));
        spannableString.setSpan(new AbsoluteSizeSpan(14, true), 0, spannableString.length(), 0);
        spannableString.setSpan(new ForegroundColorSpan(context.getColor(i)), 0, spannableString.length(), 0);
        return spannableString;
    }

    public final Integer A02(MessagingNotification messagingNotification) {
        PendingIntent pendingIntentA00;
        PendingIntent pendingIntentA002;
        if (messagingNotification instanceof CrossProfileIncomingCallNotification) {
            Context context = this.A00;
            CrossProfileIncomingCallNotification crossProfileIncomingCallNotification = (CrossProfileIncomingCallNotification) messagingNotification;
            PendingIntent pendingIntentA003 = A00(crossProfileIncomingCallNotification, "ACCEPT");
            if (pendingIntentA003 != null && (pendingIntentA00 = A00(crossProfileIncomingCallNotification, "CONTENT")) != null && (pendingIntentA002 = A00(crossProfileIncomingCallNotification, "DECLINE")) != null) {
                this.A01.postDelayed(new RunnableC36044HCm(crossProfileIncomingCallNotification, this), 60000L);
                C5V0 c5v0A02 = ((C100474md) C273418w.A0D(this.A04)).A02(context, this.A02, crossProfileIncomingCallNotification, 10240);
                String strA0t = crossProfileIncomingCallNotification.A06;
                if (strA0t == null) {
                    strA0t = C18N.A0t(this.A00, 2132021204);
                }
                c5v0A02.A0K(strA0t);
                String str = crossProfileIncomingCallNotification.A04;
                String string = (str == null || str.length() == 0) ? this.A00.getString(2132021202) : C18O.A0f(this.A00, str, 2132021203);
                C24750yX.A0C(string);
                c5v0A02.A0J(string);
                boolean z = crossProfileIncomingCallNotification.A08;
                C273418w.A0G(this.A05);
                int i = C01892.voip_titlebar_button_white_icon;
                if (z) {
                    i = C01892.voip_video_titlebar_button_white_icon;
                }
                c5v0A02.A08(i);
                ((C1518078k) c5v0A02).A03 = 2;
                c5v0A02.A09(0L);
                C1518078k.A03(c5v0A02, 2, true);
                c5v0A02.A0M(false);
                c5v0A02.A0A(pendingIntentA00);
                c5v0A02.A0B = pendingIntentA00;
                C1518078k.A03(c5v0A02, 128, true);
                ((C1518078k) c5v0A02).A01 = ((C185518nv) C273418w.A0D(this.A05)).A00;
                if (Build.VERSION.SDK_INT >= 31) {
                    c5v0A02.A0I(NotificationCompat$CallStyle.A01(pendingIntentA002, pendingIntentA003, new C125715vs(null, crossProfileIncomingCallNotification.A06, null, null, false, false)));
                } else {
                    c5v0A02.A0C(pendingIntentA002, A01(context, C01872._name_removed__res_0x7f18037c, 2132031946), C01892.voip_end_call_white);
                    c5v0A02.A0C(pendingIntentA003, A01(context, C01872._name_removed__res_0x7f18037b, 2132031914), C01892.voip_titlebar_button_white_icon);
                }
                C34024G0r c34024G0r = (C34024G0r) C273418w.A0D(this.A03);
                String str2 = crossProfileIncomingCallNotification.A02;
                Notification notificationA04 = ECG.A04(c5v0A02);
                C24750yX.A0G(str2, 0);
                ECH.A0P(c34024G0r.A00).A08(notificationA04, crossProfileIncomingCallNotification, str2, 10240);
                return C0RG.A01;
            }
        } else if (messagingNotification instanceof CrossProfileDismissCallNotification) {
            String str3 = ((CrossProfileDismissCallNotification) messagingNotification).A01;
            C34024G0r c34024G0r2 = (C34024G0r) C273418w.A0D(this.A03);
            C24750yX.A0G(str3, 0);
            ECH.A0P(c34024G0r2.A00).A09(str3, 10240);
            return C0RG.A00;
        }
        return C0RG.A15;
    }
}
