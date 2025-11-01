package p000X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.zero.easydogfooding.notification.ZeroEasyDogfoodNotificationActionReceiver;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.Gys, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35694Gys implements C4GU {
    public static boolean A00;
    public static boolean A01;
    public static boolean A02;
    public static final C273418w A03;
    public static final C273418w A04;
    public static final C35694Gys A05;

    static {
        C35694Gys c35694Gys = new C35694Gys();
        A05 = c35694Gys;
        A04 = C273318u.A00(65997);
        A03 = C18N.A0L();
        C273418w.A0B(A03).CmX(c35694Gys, (C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0H.getValue());
    }

    public static final PendingIntent A00(String str, int i) {
        Context contextA01 = AppContext.A01();
        C072409y c072409y = new C072409y();
        Intent intentA0E = C18N.A0E(contextA01, ZeroEasyDogfoodNotificationActionReceiver.class);
        intentA0E.setAction(str);
        c072409y.A0C(intentA0E);
        return c072409y.A02(contextA01, i, 134217728);
    }

    public final void A01(FGQ fgq, Boolean bool, Boolean bool2, Boolean bool3) {
        String strA06;
        String str;
        PendingIntent pendingIntentA00;
        synchronized (this) {
            if (A02) {
                return;
            }
            A02 = true;
            Context contextA01 = AppContext.A01();
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(contextA01);
            C2mC c2mC = AbstractC59312mB.A04;
            if (!c2mC.A03(fbUserSessionA0M)) {
                if (A01) {
                    A01 = false;
                    ((NotificationManager) AppContext.A01().getSystemService(NotificationManager.class)).cancel(1909066919);
                }
                return;
            }
            A00 = bool != null ? bool.booleanValue() : A00;
            if (C24750yX.areEqual(bool2, true)) {
                strA06 = "Turning Off";
            } else {
                C0M4 c0m4 = A04.A00;
                strA06 = (C24750yX.areEqual(((C36881iW) c0m4.get()).A06(), "") || C24750yX.areEqual(bool3, true)) ? A00 ? "Logged Out" : "none" : ((C36881iW) c0m4.get()).A06();
            }
            String str2 = c2mC.A04(fbUserSessionA0M) ? "zero" : "paid";
            String str3 = C18O.A1Y(bool3, false) ? "\nFailed to turn off" : "";
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Carrier: ");
            sbA0k.append(strA06);
            sbA0k.append(" | Balance: ");
            sbA0k.append(str2);
            sbA0k.append(' ');
            String strA0e = AnonymousClass001.A0e(str3, sbA0k);
            try {
                NotificationChannel notificationChannel = new NotificationChannel("easy_dogfood_channel", "FOS Easy Dogfood Channel", 3);
                notificationChannel.setDescription("Channel for FOS Easy Dogfood notifications");
                ((NotificationManager) contextA01.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
                Context contextA012 = AppContext.A01();
                C273418w c273418wA0d = AbstractC93734aB.A0d();
                C1518078k c1518078k = new C1518078k(contextA012, "easy_dogfood_channel");
                c1518078k.A0K("FOS Easy Dogfooding");
                C0M4 c0m42 = c273418wA0d.A00;
                c1518078k.A09(C18P.A0F(c0m42));
                c1518078k.A0g = true;
                C1518078k.A03(c1518078k, 2, true);
                c1518078k.A08(C01892.fb_ic_cross_filled_24);
                c1518078k.A0b = true;
                c1518078k.A0c = true;
                c1518078k.A03 = 1;
                C072409y c072409y = new C072409y();
                c072409y.A0D = true;
                c1518078k.A0A(c072409y.A01(contextA012, (int) C18P.A0F(c0m42), 268435456));
                if (!A00 && !C24750yX.areEqual(bool2, true)) {
                    if (c2mC.A02(fbUserSessionA0M)) {
                        str = "Turn Off";
                        pendingIntentA00 = A00("turn_off_auto_config", 1);
                    } else {
                        str = "Turn On";
                        pendingIntentA00 = A00("turn_on_auto_config", 2);
                    }
                    c1518078k.A0G(new C125735vu(pendingIntentA00, (IconCompat) null, str));
                }
                c1518078k.A0G(!c2mC.A04(fbUserSessionA0M) ? new C125735vu(A00(AbstractC33494FqX.A00(C0RG.A01), 3), (IconCompat) null, "Zero Balance") : new C125735vu(A00(AbstractC33494FqX.A00(C0RG.A0C), 4), (IconCompat) null, "Paid Balance"));
                c1518078k.A0B(A00("delete", 5));
                c1518078k.A0J(strA0e);
                ((NotificationManager) contextA01.getSystemService(NotificationManager.class)).notify(1909066919, ECG.A04(c1518078k));
                A01 = true;
                if (fgq != null) {
                    fgq.BiQ("refresh_notif");
                }
            } finally {
                A02 = false;
            }
        }
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        if (AbstractC59312mB.A04.A03(AbstractC93754aD.A0M(AppContext.A01()))) {
            return;
        }
        A01(null, null, null, null);
    }
}
