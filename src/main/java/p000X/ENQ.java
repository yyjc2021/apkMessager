package p000X;

import android.app.Notification;
import android.os.Bundle;
import androidx.core.app.NotificationCompat$BigPictureStyle;
import androidx.core.app.NotificationCompat$BigTextStyle;
import androidx.core.app.NotificationCompat$CallStyle;
import androidx.core.app.NotificationCompat$DecoratedCustomViewStyle;
import androidx.core.app.NotificationCompat$InboxStyle;
import androidx.core.app.NotificationCompat$MessagingStyle;
import java.util.Iterator;

/* loaded from: classes7.dex */
public abstract class ENQ {
    public C1518078k A00;
    public CharSequence A01;
    public CharSequence A02;
    public boolean A03 = false;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ENQ A03(Notification notification) {
        ENQ notificationCompat$BigPictureStyle;
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE");
        if (string != null) {
            switch (string.hashCode()) {
                case -716705180:
                    if (!string.equals("androidx.core.app.NotificationCompat$DecoratedCustomViewStyle")) {
                        if (!bundle.containsKey(AbstractC93724aA.A00(945)) && !bundle.containsKey(AbstractC93724aA.A00(944))) {
                            if (!bundle.containsKey("android.picture") && !bundle.containsKey("android.pictureIcon")) {
                                if (!bundle.containsKey("android.bigText")) {
                                    if (!bundle.containsKey("android.textLines")) {
                                        if (!bundle.containsKey(AbstractC93724aA.A00(941))) {
                                            String string2 = bundle.getString("android.template");
                                            notificationCompat$BigPictureStyle = null;
                                            if (string2 != null) {
                                                if (!string2.equals(Notification.BigPictureStyle.class.getName())) {
                                                    if (string2.equals(Notification.BigTextStyle.class.getName())) {
                                                        notificationCompat$BigPictureStyle = new NotificationCompat$BigTextStyle();
                                                        break;
                                                    } else if (!string2.equals(Notification.InboxStyle.class.getName())) {
                                                        if (!string2.equals(Notification.MessagingStyle.class.getName())) {
                                                            if (string2.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
                                                                notificationCompat$BigPictureStyle = new NotificationCompat$DecoratedCustomViewStyle();
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    notificationCompat$BigPictureStyle = new NotificationCompat$BigPictureStyle();
                                                    break;
                                                }
                                            }
                                        } else {
                                            notificationCompat$BigPictureStyle = new NotificationCompat$CallStyle();
                                            break;
                                        }
                                    } else {
                                        notificationCompat$BigPictureStyle = new NotificationCompat$InboxStyle();
                                        break;
                                    }
                                } else {
                                    notificationCompat$BigPictureStyle = new NotificationCompat$BigTextStyle();
                                    break;
                                }
                            } else {
                                notificationCompat$BigPictureStyle = new NotificationCompat$BigPictureStyle();
                                break;
                            }
                        } else {
                            notificationCompat$BigPictureStyle = new NotificationCompat$MessagingStyle();
                            break;
                        }
                    }
                    break;
                case -171946061:
                    if (!string.equals("androidx.core.app.NotificationCompat$BigPictureStyle")) {
                    }
                    break;
                case 714386739:
                    if (string.equals("androidx.core.app.NotificationCompat$CallStyle")) {
                        notificationCompat$BigPictureStyle = new NotificationCompat$CallStyle();
                        break;
                    }
                    break;
                case 912942987:
                    if (!string.equals("androidx.core.app.NotificationCompat$InboxStyle")) {
                    }
                    break;
                case 919595044:
                    if (!string.equals("androidx.core.app.NotificationCompat$BigTextStyle")) {
                    }
                    break;
                case 2090799565:
                    if (!string.equals(AbstractC93724aA.A00(952))) {
                    }
                    break;
            }
        }
        if (notificationCompat$BigPictureStyle == null) {
            return null;
        }
        try {
            notificationCompat$BigPictureStyle.A07(bundle);
            return notificationCompat$BigPictureStyle;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public String A04() {
        return this instanceof NotificationCompat$BigTextStyle ? "androidx.core.app.NotificationCompat$BigTextStyle" : this instanceof NotificationCompat$InboxStyle ? "androidx.core.app.NotificationCompat$InboxStyle" : this instanceof NotificationCompat$DecoratedCustomViewStyle ? "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle" : "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    public void A05(Bundle bundle) {
        if (this.A03) {
            bundle.putCharSequence("android.summaryText", this.A02);
        }
        CharSequence charSequence = this.A01;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", A04());
    }

    public void A06(Bundle bundle) {
        bundle.remove("android.summaryText");
        bundle.remove("android.title.big");
        bundle.remove("androidx.core.app.extra.COMPAT_TEMPLATE");
    }

    public void A07(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.A02 = bundle.getCharSequence("android.summaryText");
            this.A03 = true;
        }
        this.A01 = bundle.getCharSequence("android.title.big");
    }

    public void A08(InterfaceC161117gb interfaceC161117gb) {
        if (this instanceof NotificationCompat$BigTextStyle) {
            NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = (NotificationCompat$BigTextStyle) this;
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(((C5VC) interfaceC161117gb).A04).setBigContentTitle(notificationCompat$BigTextStyle.A01).bigText(notificationCompat$BigTextStyle.A00);
            if (notificationCompat$BigTextStyle.A03) {
                bigTextStyleBigText.setSummaryText(notificationCompat$BigTextStyle.A02);
                return;
            }
            return;
        }
        if (!(this instanceof NotificationCompat$InboxStyle)) {
            ((C5VC) interfaceC161117gb).A04.setStyle(new Notification.DecoratedCustomViewStyle());
            return;
        }
        NotificationCompat$InboxStyle notificationCompat$InboxStyle = (NotificationCompat$InboxStyle) this;
        Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(((C5VC) interfaceC161117gb).A04).setBigContentTitle(notificationCompat$InboxStyle.A01);
        if (notificationCompat$InboxStyle.A03) {
            bigContentTitle.setSummaryText(notificationCompat$InboxStyle.A02);
        }
        Iterator it = notificationCompat$InboxStyle.A00.iterator();
        while (it.hasNext()) {
            bigContentTitle.addLine((CharSequence) it.next());
        }
    }

    public void A09(C1518078k c1518078k) {
        if (this.A00 != c1518078k) {
            this.A00 = c1518078k;
            c1518078k.A0I(this);
        }
    }
}
