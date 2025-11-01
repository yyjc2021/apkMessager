package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.core.graphics.drawable.IconCompat;
import p000X.AbstractC122055ou;
import p000X.AbstractC125775vy;
import p000X.AbstractC152557Bo;
import p000X.AnonymousClass001;
import p000X.C125715vs;
import p000X.C125725vt;
import p000X.C125735vu;
import p000X.C5VC;
import p000X.ENQ;
import p000X.InterfaceC161117gb;

/* loaded from: classes4.dex */
public final class NotificationCompat$CallStyle extends ENQ {
    public int A00;
    public PendingIntent A01;
    public PendingIntent A02;
    public PendingIntent A03;
    public C125715vs A04;
    public Integer A05;
    public Integer A06;
    public boolean A07;
    public IconCompat A08;
    public CharSequence A09;

    public static C125735vu A00(PendingIntent pendingIntent, NotificationCompat$CallStyle notificationCompat$CallStyle, Integer num, int i, int i2, int i3) {
        if (num == null) {
            num = Integer.valueOf(((ENQ) notificationCompat$CallStyle).A00.A0C.getColor(i3));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ((ENQ) notificationCompat$CallStyle).A00.A0C.getResources().getString(i2));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = ((ENQ) notificationCompat$CallStyle).A00.A0C;
        if (context == null) {
            throw new NullPointerException();
        }
        C125735vu c125735vuA01 = new C125725vt(pendingIntent, IconCompat.A00(context.getResources(), context.getPackageName(), i), spannableStringBuilder).A01();
        c125735vuA01.A08.putBoolean("key_action_priority", true);
        return c125735vuA01;
    }

    public static NotificationCompat$CallStyle A01(PendingIntent pendingIntent, PendingIntent pendingIntent2, C125715vs c125715vs) {
        NotificationCompat$CallStyle notificationCompat$CallStyle = new NotificationCompat$CallStyle();
        if (TextUtils.isEmpty(c125715vs.A01)) {
            throw AnonymousClass001.A0L("person must have a non-empty a name");
        }
        notificationCompat$CallStyle.A00 = 1;
        notificationCompat$CallStyle.A04 = c125715vs;
        notificationCompat$CallStyle.A01 = pendingIntent2;
        notificationCompat$CallStyle.A02 = pendingIntent;
        notificationCompat$CallStyle.A03 = null;
        return notificationCompat$CallStyle;
    }

    public static NotificationCompat$CallStyle A02(PendingIntent pendingIntent, C125715vs c125715vs) {
        NotificationCompat$CallStyle notificationCompat$CallStyle = new NotificationCompat$CallStyle();
        if (TextUtils.isEmpty(c125715vs.A01)) {
            throw AnonymousClass001.A0L("person must have a non-empty a name");
        }
        notificationCompat$CallStyle.A00 = 2;
        notificationCompat$CallStyle.A04 = c125715vs;
        notificationCompat$CallStyle.A01 = null;
        notificationCompat$CallStyle.A02 = null;
        notificationCompat$CallStyle.A03 = pendingIntent;
        return notificationCompat$CallStyle;
    }

    @Override // p000X.ENQ
    public String A04() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // p000X.ENQ
    public void A05(Bundle bundle) {
        super.A05(bundle);
        bundle.putInt("android.callType", this.A00);
        bundle.putBoolean("android.callIsVideo", this.A07);
        C125715vs c125715vs = this.A04;
        if (c125715vs != null) {
            bundle.putParcelable("android.callPerson", AbstractC125775vy.A00(c125715vs));
        }
        IconCompat iconCompat = this.A08;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", AbstractC122055ou.A00(super.A00.A0C, iconCompat));
        }
        bundle.putCharSequence("android.verificationText", this.A09);
        bundle.putParcelable("android.answerIntent", this.A01);
        bundle.putParcelable("android.declineIntent", this.A02);
        bundle.putParcelable("android.hangUpIntent", this.A03);
        Integer num = this.A05;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.A06;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
    @Override // p000X.ENQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(Bundle bundle) {
        C125715vs c125715vsA00;
        IconCompat iconCompatA02;
        super.A07(bundle);
        this.A00 = bundle.getInt("android.callType");
        this.A07 = bundle.getBoolean("android.callIsVideo");
        if (!bundle.containsKey("android.callPerson")) {
            if (bundle.containsKey("android.callPersonCompat")) {
                c125715vsA00 = C125715vs.A00(bundle.getBundle("android.callPersonCompat"));
            }
            if (bundle.containsKey("android.verificationIcon")) {
                if (bundle.containsKey("android.verificationIconCompat")) {
                    iconCompatA02 = IconCompat.A02(bundle.getBundle("android.verificationIconCompat"));
                }
                this.A09 = bundle.getCharSequence("android.verificationText");
                this.A01 = (PendingIntent) bundle.getParcelable("android.answerIntent");
                this.A02 = (PendingIntent) bundle.getParcelable("android.declineIntent");
                this.A03 = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
                this.A05 = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
                this.A06 = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
            }
            iconCompatA02 = AbstractC122055ou.A01(bundle.getParcelable("android.verificationIcon"));
            this.A08 = iconCompatA02;
            this.A09 = bundle.getCharSequence("android.verificationText");
            this.A01 = (PendingIntent) bundle.getParcelable("android.answerIntent");
            this.A02 = (PendingIntent) bundle.getParcelable("android.declineIntent");
            this.A03 = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
            this.A05 = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
            this.A06 = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
        }
        c125715vsA00 = AbstractC125775vy.A01((Person) bundle.getParcelable("android.callPerson"));
        this.A04 = c125715vsA00;
        if (bundle.containsKey("android.verificationIcon")) {
        }
        this.A08 = iconCompatA02;
        this.A09 = bundle.getCharSequence("android.verificationText");
        this.A01 = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.A02 = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.A03 = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        this.A05 = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
        this.A06 = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
    }

    @Override // p000X.ENQ
    public void A08(InterfaceC161117gb interfaceC161117gb) throws Resources.NotFoundException {
        Resources resources;
        int i;
        CharSequence string;
        Notification.CallStyle callStyleA01;
        if (Build.VERSION.SDK_INT >= 31) {
            int i2 = this.A00;
            if (i2 == 1) {
                callStyleA01 = AbstractC152557Bo.A01(AbstractC125775vy.A00(this.A04), this.A02, this.A01);
            } else if (i2 == 2) {
                callStyleA01 = AbstractC152557Bo.A00(AbstractC125775vy.A00(this.A04), this.A03);
            } else if (i2 != 3) {
                return;
            } else {
                callStyleA01 = AbstractC152557Bo.A02(AbstractC125775vy.A00(this.A04), this.A03, this.A01);
            }
            if (callStyleA01 != null) {
                callStyleA01.setBuilder(((C5VC) interfaceC161117gb).A04);
                Integer num = this.A05;
                if (num != null) {
                    AbstractC152557Bo.A03(callStyleA01, num.intValue());
                }
                Integer num2 = this.A06;
                if (num2 != null) {
                    AbstractC152557Bo.A04(callStyleA01, num2.intValue());
                }
                AbstractC152557Bo.A06(callStyleA01, this.A09);
                IconCompat iconCompat = this.A08;
                if (iconCompat != null) {
                    AbstractC152557Bo.A05(callStyleA01, AbstractC122055ou.A00(super.A00.A0C, iconCompat));
                }
                AbstractC152557Bo.A07(callStyleA01, this.A07);
                return;
            }
            return;
        }
        Notification.Builder builder = ((C5VC) interfaceC161117gb).A04;
        C125715vs c125715vs = this.A04;
        builder.setContentTitle(c125715vs != null ? c125715vs.A01 : null);
        Bundle bundle = super.A00.A0D;
        if (bundle == null || !bundle.containsKey("android.text") || (string = super.A00.A0D.getCharSequence("android.text")) == null) {
            int i3 = this.A00;
            if (i3 == 1) {
                resources = super.A00.A0C.getResources();
                i = 2132019635;
            } else if (i3 == 2) {
                resources = super.A00.A0C.getResources();
                i = 2132019636;
            } else if (i3 != 3) {
                string = null;
            } else {
                resources = super.A00.A0C.getResources();
                i = 2132019637;
            }
            string = resources.getString(i);
        }
        builder.setContentText(string);
        C125715vs c125715vs2 = this.A04;
        if (c125715vs2 != null) {
            IconCompat iconCompat2 = c125715vs2.A00;
            if (iconCompat2 != null) {
                builder.setLargeIcon(AbstractC122055ou.A00(super.A00.A0C, iconCompat2));
            }
            builder.addPerson(AbstractC125775vy.A00(this.A04));
        }
        builder.setCategory("call");
    }
}
