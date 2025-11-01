package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.Vibrator;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.business.bizrtc.model.PageIncomingCallNotification;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashSet;

/* renamed from: X.Gdd */
/* loaded from: classes7.dex */
public final class C34685Gdd implements CallerContextable {
    public static final CallerContext A09 = CallerContext.A08(C34685Gdd.class, "pages_public_view");
    public static final HashSet A0A = AnonymousClass001.A0x();
    public static final String __redex_internal_original_name = "PageIncomingCallNotificationHandler";
    public PowerManager.WakeLock A00;
    public final C273418w A01 = C273318u.A00(131137);
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final Handler A08;

    public C34685Gdd() {
        Integer num = C0RG.A0C;
        this.A05 = AnonymousClass016.A00(num, HJC.A00);
        this.A06 = AnonymousClass016.A00(num, HJD.A00);
        this.A04 = AnonymousClass016.A00(num, HJB.A00);
        this.A03 = AnonymousClass016.A00(num, HJA.A00);
        this.A07 = AnonymousClass016.A00(num, HJE.A00);
        this.A02 = AnonymousClass016.A00(num, HJ9.A00);
        this.A08 = AnonymousClass001.A09();
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final PendingIntent A00(PendingIntent pendingIntent, Context context, PageIncomingCallNotification pageIncomingCallNotification, C34685Gdd c34685Gdd, String str, int i) {
        String str2;
        int i2;
        String str3;
        Parcelable parcelableExtra;
        String str4;
        String str5;
        PendingIntent pendingIntentA05;
        String str6;
        Intent intentA01 = A01(pageIncomingCallNotification, str);
        String strA00 = AbstractC76793hO.A00(331);
        intentA01.putExtra(strA00, pendingIntent);
        int iHashCode = str.hashCode();
        if (iHashCode != -2034635050) {
            if (iHashCode != -1382453013) {
                if (iHashCode == 1924835592 && str.equals("ACCEPT")) {
                    String str7 = pageIncomingCallNotification.A02;
                    if (str7 != null && str7.length() != 0 && (str6 = pageIncomingCallNotification.A07) != null && str6.length() != 0) {
                        intentA01.putExtra(C18M.A00(824), str7);
                        intentA01.putExtra(C18M.A00(823), str6);
                        intentA01.putExtra(C18M.A00(822), pageIncomingCallNotification.A01);
                    }
                    str2 = pageIncomingCallNotification.A02;
                    if (str2 != null && (str4 = pageIncomingCallNotification.A07) != null) {
                        intentA01.putExtra(AbstractC76793hO.A00(330), str4);
                        if (str2.length() != 0 && str4.length() != 0) {
                            pendingIntentA05 = ((C126775xz) AbstractC272018e.A07(context, 100516)).A05(((C122035or) A02(c34685Gdd.A04)).A05(AbstractC76803hP.A0A(str2, str4), EnumC28021Bz.A1o), pageIncomingCallNotification, i);
                            if (pendingIntentA05 != null) {
                                intentA01.putExtra(strA00, pendingIntentA05);
                            }
                        }
                        str5 = pageIncomingCallNotification.A08;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        if (str5 == null) {
                            str5 = "";
                        }
                        intentA01.putExtra(AbstractC76793hO.A00(329), new MessengerAccountSwitchUiInfo(EnumC32451FKt.A03, str5, null, str4, AbstractC93764aE.A0e("targetAccountType", hashSetA0x, hashSetA0x)));
                    }
                    i2 = pageIncomingCallNotification.A00;
                    str3 = pageIncomingCallNotification.A05;
                    if (str3 != null && str3.length() != 0) {
                        Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(161));
                        intentA07.putExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_ACTION_TYPE", AbstractC76793hO.A00(340));
                        intentA07.putExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_AUTO_CONNECT_JSON_STRING", str3);
                        intentA07.putExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_AUTO_CONNECT_SOURCE_ORDINAL", i2);
                        parcelableExtra = intentA01.getParcelableExtra(strA00);
                        if (parcelableExtra != null) {
                            intentA07.putExtra(strA00, parcelableExtra);
                        }
                        C072409y c072409yA0d = ECI.A0d(context, intentA07);
                        c072409yA0d.A08();
                        c072409yA0d.A09();
                        intentA01.putExtra(strA00, ECL.A02(context, c34685Gdd.A01, c072409yA0d));
                    }
                }
            } else if (str.equals("NOTIFICATION")) {
                str2 = pageIncomingCallNotification.A02;
                if (str2 != null) {
                    intentA01.putExtra(AbstractC76793hO.A00(330), str4);
                    if (str2.length() != 0) {
                        pendingIntentA05 = ((C126775xz) AbstractC272018e.A07(context, 100516)).A05(((C122035or) A02(c34685Gdd.A04)).A05(AbstractC76803hP.A0A(str2, str4), EnumC28021Bz.A1o), pageIncomingCallNotification, i);
                        if (pendingIntentA05 != null) {
                        }
                    }
                    str5 = pageIncomingCallNotification.A08;
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    if (str5 == null) {
                    }
                    intentA01.putExtra(AbstractC76793hO.A00(329), new MessengerAccountSwitchUiInfo(EnumC32451FKt.A03, str5, null, str4, AbstractC93764aE.A0e("targetAccountType", hashSetA0x2, hashSetA0x2)));
                }
                i2 = pageIncomingCallNotification.A00;
                str3 = pageIncomingCallNotification.A05;
                if (str3 != null) {
                    Intent intentA072 = C18Q.A07(AbstractC76793hO.A00(161));
                    intentA072.putExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_ACTION_TYPE", AbstractC76793hO.A00(340));
                    intentA072.putExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_AUTO_CONNECT_JSON_STRING", str3);
                    intentA072.putExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_AUTO_CONNECT_SOURCE_ORDINAL", i2);
                    parcelableExtra = intentA01.getParcelableExtra(strA00);
                    if (parcelableExtra != null) {
                    }
                    C072409y c072409yA0d2 = ECI.A0d(context, intentA072);
                    c072409yA0d2.A08();
                    c072409yA0d2.A09();
                    intentA01.putExtra(strA00, ECL.A02(context, c34685Gdd.A01, c072409yA0d2));
                }
            }
        }
        C072409y c072409yA0d3 = ECI.A0d(context, intentA01);
        c072409yA0d3.A08();
        c072409yA0d3.A09();
        c072409yA0d3.A00 = AbstractC061404v.A00();
        return ECL.A02(context, c34685Gdd.A01, c072409yA0d3);
    }

    public static final Intent A01(PageIncomingCallNotification pageIncomingCallNotification, String str) {
        Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(161));
        intentA07.putExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_ACTION_TYPE", str);
        intentA07.putExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_CALLING_USER_ID", pageIncomingCallNotification.A02);
        intentA07.putExtra(AbstractC76793hO.A00(328), pageIncomingCallNotification.A07);
        intentA07.putExtra(AbstractC76793hO.A00(327), pageIncomingCallNotification.A01);
        return intentA07;
    }

    public static Object A02(C0K4 c0k4) {
        return ((C0M4) c0k4.getValue()).get();
    }

    public static final String A03(String str, String str2) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str2 == null || str2.length() == 0) {
            str2 = "";
        }
        return AbstractC10760Rg.A0Z(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(Notification notification, PendingIntent pendingIntent, PendingIntent pendingIntent2, Context context, FbUserSession fbUserSession, PageIncomingCallNotification pageIncomingCallNotification, C34685Gdd c34685Gdd, int i, boolean z) {
        boolean z2;
        int ringerMode;
        ((AnonymousClass531) C273318u.A05(context, 67054)).A07(notification, pageIncomingCallNotification, i);
        C34398GPl c34398GPl = (C34398GPl) A02(c34685Gdd.A06);
        if (c34398GPl.A00) {
            C34398GPl.A00(context);
            C0M4 c0m4 = c34398GPl.A02;
            if (!C34398GPl.A05.equals(C18N.A0Q(c0m4).BGI(AbstractC103204s7.A0F, null)) && !C34398GPl.A00(context)) {
                ((C176398Lm) c34398GPl.A03.get()).A0B("missing_call_id", null, false);
            }
            if (C18N.A0Q(c0m4).Ac7(AbstractC103204s7.A0G, true) && !C34398GPl.A00(context) && ((ringerMode = ((AudioManager) c34398GPl.A01.get()).getRingerMode()) == 1 || ringerMode == 2)) {
                SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
                C5v9 c5v9 = new C5v9();
                AudioAttributes.Builder builder = c5v9.A00;
                builder.setUsage(6);
                builder.setContentType(4);
                AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
                AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
                audioAttributesCompat.A00 = audioAttributesImplApi26A00;
                AbstractC185038n3.A02((Vibrator) c34398GPl.A04.get(), audioAttributesCompat, C34398GPl.A06);
            }
        }
        String strA03 = A03(pageIncomingCallNotification.A07, pageIncomingCallNotification.A01);
        if (strA03 != null && strA03.length() != 0) {
            HashSet hashSet = A0A;
            synchronized (hashSet) {
                hashSet.add(strA03);
            }
        }
        c34685Gdd.A08.postDelayed(new HF3(pendingIntent, pendingIntent2, context, fbUserSession, pageIncomingCallNotification, c34685Gdd), 60000L);
        C187478rr c187478rr = (C187478rr) A02(c34685Gdd.A07);
        String str = pageIncomingCallNotification.A07;
        String str2 = pageIncomingCallNotification.A01;
        String str3 = pageIncomingCallNotification.A03;
        if (str3 != null) {
            z2 = str3.length() == 0;
        }
        boolean z3 = !z2;
        if (C187478rr.A01(c187478rr)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c187478rr.A00), "page_rtc_notification_triggered");
            if (c62112rgA0A.isSampled()) {
                if (str == null) {
                    str = "";
                }
                c62112rgA0A.A7f("page_id", str);
                c62112rgA0A.A7f("call_id", C187478rr.A00(c187478rr, str2));
                c62112rgA0A.A5N("user_name_available", Boolean.valueOf(z3));
                c62112rgA0A.A5N("user_profile_available", Boolean.valueOf(z));
                c62112rgA0A.A6Z("extra_info", null);
                c62112rgA0A.Beo();
            }
        }
    }

    public static final boolean A05(PageIncomingCallNotification pageIncomingCallNotification) {
        boolean zContains;
        String strA03 = A03(pageIncomingCallNotification.A07, pageIncomingCallNotification.A01);
        if (strA03 == null || strA03.length() == 0) {
            return false;
        }
        HashSet hashSet = A0A;
        synchronized (hashSet) {
            zContains = hashSet.contains(strA03);
        }
        return zContains;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A06(PendingIntent pendingIntent, PendingIntent pendingIntent2, Context context, FbUserSession fbUserSession, PageIncomingCallNotification pageIncomingCallNotification, Integer num, int i) {
        Integer num2;
        C2CD c2cdA01;
        C18O.A1O(fbUserSession, 0, num);
        String str = pageIncomingCallNotification.A02;
        if (str != null) {
            ((C8LL) A02(this.A05)).A00(str);
        }
        String str2 = pageIncomingCallNotification.A07;
        String str3 = pageIncomingCallNotification.A01;
        C0K4 c0k4 = this.A02;
        ((C0M4) c0k4.getValue()).get();
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36313570531417445L) && A05(pageIncomingCallNotification)) {
            ((C0M4) c0k4.getValue()).get();
            C1BN.A0A();
            if (!C18N.A1X(C1CO.A08(), 36313570533645685L)) {
                C187478rr c187478rr = (C187478rr) A02(this.A07);
                String str4 = pageIncomingCallNotification.A07;
                if (C187478rr.A01(c187478rr)) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c187478rr.A00), "page_rtc_missed_call_notification_impression");
                    if (c62112rgA0A.isSampled()) {
                        if (str4 == null) {
                            str4 = "";
                        }
                        AbstractC165617oR.A12(c62112rgA0A, str4);
                    }
                }
                String strA0t = pageIncomingCallNotification.A03;
                if (strA0t == null) {
                    strA0t = C18N.A0t(context, 2132030034);
                }
                if (strA0t.length() == 0) {
                    num2 = C0RG.A0u;
                } else {
                    String strA14 = AbstractC165627oS.A14(context, pageIncomingCallNotification.A08, 2132030035);
                    PendingIntent pendingIntentA00 = A00(pendingIntent, context, pageIncomingCallNotification, this, "NOTIFICATION", i);
                    C5V0 c5v0A00 = ((C100474md) AbstractC272018e.A07(context, 67056)).A00(context, fbUserSession, i);
                    c5v0A00.A0K(strA0t);
                    c5v0A00.A0J(strA14);
                    c5v0A00.A0A(pendingIntentA00);
                    c5v0A00.A0C(pendingIntentA00, context.getString(2132030033), C01892.fb_ic_app_messenger_outline_24);
                    c5v0A00.A0B(pendingIntent2);
                    c5v0A00.A08(C01892.voip_titlebar_button_icon_missed_white);
                    ((C1518078k) c5v0A00).A03 = 2;
                    c5v0A00.A0M(true);
                    ((C1518078k) c5v0A00).A01 = context.getColor(C01872._name_removed__res_0x7f180302);
                    String str5 = pageIncomingCallNotification.A04;
                    if (str5 == null || str5.length() == 0 || (c2cdA01 = C2CD.A01(str5)) == null) {
                        ((AnonymousClass531) AbstractC272018e.A07(context, 67054)).A07(ECG.A04(c5v0A00), pageIncomingCallNotification, i);
                        num2 = C0RG.A01;
                    } else {
                        ((C2DT) A02(this.A03)).A09(c2cdA01, A09).DDv(new C31706Er7(context, c5v0A00, pageIncomingCallNotification, i), C1E5.A01);
                        num2 = C0RG.A0Y;
                    }
                }
            }
        } else {
            num2 = C0RG.A0N;
        }
        A07(context, num, str2, str3, null);
        return num2;
    }

    public final void A07(Context context, Integer num, String str, String str2, String str3) {
        boolean zRemove;
        String str4;
        C24750yX.A0G(num, 3);
        String strA03 = A03(str, str2);
        if (strA03 == null || strA03.length() == 0) {
            return;
        }
        HashSet hashSet = A0A;
        synchronized (hashSet) {
            zRemove = hashSet.remove(strA03);
        }
        if (zRemove) {
            C187478rr c187478rr = (C187478rr) A02(this.A07);
            if (C187478rr.A01(c187478rr)) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c187478rr.A00), "page_rtc_notification_dismissed");
                if (c62112rgA0A.isSampled()) {
                    if (str == null) {
                        str = "";
                    }
                    c62112rgA0A.A7f("page_id", str);
                    c62112rgA0A.A7f("call_id", C187478rr.A00(c187478rr, str2));
                    switch (num.intValue()) {
                        case 0:
                            str4 = "CALL_HANGUP";
                            break;
                        case 1:
                            str4 = "CLEARED";
                            break;
                        default:
                            str4 = "AUTO_DISMISS";
                            break;
                    }
                    c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str4);
                    c62112rgA0A.A7f("action", str3);
                    c62112rgA0A.A6Z("extra_info", null);
                    c62112rgA0A.Beo();
                }
            }
            ((AnonymousClass531) AbstractC272018e.A07(context, 67054)).A06(10075);
            C34398GPl c34398GPl = (C34398GPl) A02(this.A06);
            if (c34398GPl.A00) {
                ((Vibrator) c34398GPl.A04.get()).cancel();
                ((C176398Lm) c34398GPl.A03.get()).A07();
            }
            PowerManager.WakeLock wakeLock = this.A00;
            if (wakeLock != null) {
                C0HT.A01(wakeLock);
                this.A00 = null;
            }
        }
    }
}
