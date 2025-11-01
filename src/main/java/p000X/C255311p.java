package p000X;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Queue;

/* renamed from: X.11p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C255311p {
    public int A00;
    public int A01;
    public NotificationManager A02;
    public Context A03;
    public String A04;
    public String A05;
    public String A06;
    public Queue A07;
    public boolean A08;
    public Notification.Builder A09;

    private Notification.InboxStyle A00() {
        Notification.InboxStyle summaryText = new Notification.InboxStyle().setBigContentTitle(AbstractC10760Rg.A0k("[", this.A05, "]")).setSummaryText(this.A06);
        Iterator it = this.A07.iterator();
        while (it.hasNext()) {
            summaryText.addLine((CharSequence) it.next());
        }
        return summaryText;
    }

    public void A01(String str) {
        int i;
        int i2;
        if (!this.A08) {
            try {
                this.A02.cancel("MqttDiagnosticNotification", this.A00);
                return;
            } catch (RuntimeException unused) {
                return;
            }
        }
        synchronized (this) {
            this.A01 = 0;
            this.A04 = str;
            if ("CONNECTED".equals(str)) {
                i = R.drawable.presence_online;
                i2 = -16711936;
            } else {
                boolean zEquals = "CONNECTING".equals(str);
                i = R.drawable.presence_busy;
                i2 = -65536;
                if (zEquals) {
                    i = R.drawable.presence_away;
                    i2 = -256;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("vrshell_aui_persist", false);
            Context context = this.A03;
            Notification.Builder smallIcon = new Notification.Builder(context).setChannelId("debug_channel").setSmallIcon(i);
            C072409y c072409y = new C072409y();
            c072409y.A0D = true;
            Notification.Builder extras = smallIcon.setContentIntent(c072409y.A01(context, 0, 0)).setContentTitle(AbstractC10760Rg.A0k("[", this.A05, "]")).setContentText(str).setExtras(bundle);
            this.A09 = extras;
            extras.setColor(i2);
            this.A09.setStyle(A00());
            this.A02.notify("MqttDiagnosticNotification", this.A00, this.A09.getNotification());
        }
    }

    public void A02(String str) {
        if (!this.A08) {
            try {
                this.A02.cancel("MqttDiagnosticNotification", this.A00);
                return;
            } catch (RuntimeException unused) {
                return;
            }
        }
        if (this.A09 != null) {
            synchronized (this) {
                Notification.Builder builder = this.A09;
                int i = this.A01 + 1;
                this.A01 = i;
                builder.setSubText(String.valueOf(i));
                String strA0k = AbstractC10760Rg.A0k(new SimpleDateFormat("h:mm:ss a").format(new Date()), " ", str);
                Queue queue = this.A07;
                queue.add(strA0k);
                if (queue.size() > 8) {
                    queue.poll();
                }
                this.A09.setContentText(this.A04);
                this.A09.setStyle(A00());
                this.A02.notify("MqttDiagnosticNotification", this.A00, this.A09.getNotification());
            }
        }
    }
}
