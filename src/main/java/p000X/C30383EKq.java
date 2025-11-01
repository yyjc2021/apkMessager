package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.EKq */
/* loaded from: classes7.dex */
public final class C30383EKq {
    public final C10C A02;
    public final C273418w A01 = C273318u.A00(100745);
    public final C273418w A00 = C273518x.A00(100316);

    public C30383EKq() {
        C1074152s c1074152s = ((C1074052r) C1Y5.A00("com_facebook_messaging_stella_plugins_interfaces_incomingmessageconfig_IncomingMessageConfigInterfaceSpec", "IncomingMessageConfig", C18N.A1Z())).A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1074152s.A01;
        c1ye.A05(AbstractC93724aA.A00(1359), "getMessengerIpcIntentServiceName");
        try {
            if (C1074152s.A00(c1074152s)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04(AbstractC93724aA.A00(1360), "getMessengerIpcIntentServiceName");
                C18P.A18(c1ye);
            }
            c1ye.A00();
            C061204t c061204t = AbstractC061304u.A26;
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put(c061204t, "com.facebook.stella");
            this.A02 = C09a.A00().A0F(AbstractC061404v.A01(mapA0w));
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }

    public static final PackageInfo A00(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.facebook.stella", 0);
        } catch (PackageManager.NameNotFoundException | Exception e) {
            C18960nH.A09(C30383EKq.class, "Failed getting package %s", e, "com.facebook.stella");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Context context, Intent intent, FbUserSession fbUserSession, String str) {
        String strLocaleSafe;
        PackageInfo packageInfoA00;
        String str2;
        Integer num;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 2);
        Integer numA00 = AbstractC30387EKu.A00(intent.getAction());
        String action = intent.getAction();
        C24750yX.A0G(numA00, 2);
        C32724Fa9 c32724Fa9 = new C32724Fa9();
        c32724Fa9.A03 = true;
        c32724Fa9.A00 = numA00;
        c32724Fa9.A01 = action;
        C30384EKr c30384EKr = new C30384EKr(c32724Fa9, "IntentLauncher");
        c30384EKr.A02();
        this.A01.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156128772758077L)) {
            AnonymousClass466 anonymousClass466 = (AnonymousClass466) C273318u.A01(context, 67062).A00.get();
            if (anonymousClass466.A01()) {
                intent.putExtra("user_id", (String) AbstractC93744aC.A0f(anonymousClass466.A00, 66274));
                Intent intent2 = new Intent(intent);
                intent2.setComponent(new ComponentName("com.facebook.stella", "com.facebook.stella.assistant.services.StellaMessengerIpcIntentService"));
                PackageInfo packageInfoA002 = A00(context);
                if (packageInfoA002 != null && (str2 = packageInfoA002.versionName) != null) {
                    c30384EKr.A03(AbstractC30386EKt.A00(C0RG.A0C), str2);
                }
                intent2.getAction();
                try {
                } catch (IllegalStateException e) {
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Cannot start intent service because the process is not foregrounded: %s", e.getMessage());
                    c30384EKr.A05(C0RG.A0S, strLocaleSafe, false);
                    C30388EKw c30388EKw = (C30388EKw) C273418w.A0D(this.A00);
                    C24750yX.A0F(strLocaleSafe);
                    c30388EKw.A01(intent2, strLocaleSafe);
                    C18960nH.A0C(C30383EKq.class, "Failed to send intent to Stella: %s", intent.getAction());
                    packageInfoA00 = A00(context);
                    if (packageInfoA00 == null) {
                        C18960nH.A03(C30383EKq.class, "Unable to get information about the target app, resetting paired user");
                        C48c c48cA0A = C273418w.A0A(anonymousClass466.A01);
                        c48cA0A.CkF(AnonymousClass466.A02, "");
                        c48cA0A.commit();
                    }
                    AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                    return;
                } catch (SecurityException e2) {
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Cannot start intent service because %s", e2.getMessage());
                    c30384EKr.A05(C0RG.A0X, strLocaleSafe, true);
                    C30388EKw c30388EKw2 = (C30388EKw) C273418w.A0D(this.A00);
                    C24750yX.A0F(strLocaleSafe);
                    c30388EKw2.A01(intent2, strLocaleSafe);
                    C18960nH.A0C(C30383EKq.class, "Failed to send intent to Stella: %s", intent.getAction());
                    packageInfoA00 = A00(context);
                    if (packageInfoA00 == null) {
                    }
                    AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                    return;
                }
                if (this.A02.A0F(str).A0E(context, intent2) != null) {
                    intent2.getAction();
                    ((C30388EKw) C273418w.A0D(this.A00)).A02(intent2, null);
                    AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                    return;
                }
                C18960nH.A03(C30383EKq.class, "Failed sending intent, the app might not be installed");
                Integer num2 = C0RG.A0F;
                c30384EKr.A05(num2, "App might not be installed", true);
                ((C30388EKw) C273418w.A0D(this.A00)).A01(intent2, AbstractC30386EKt.A00(num2));
                C18960nH.A0C(C30383EKq.class, "Failed to send intent to Stella: %s", intent.getAction());
                packageInfoA00 = A00(context);
                if (packageInfoA00 == null || packageInfoA00.applicationInfo == null) {
                    C18960nH.A03(C30383EKq.class, "Unable to get information about the target app, resetting paired user");
                    C48c c48cA0A2 = C273418w.A0A(anonymousClass466.A01);
                    c48cA0A2.CkF(AnonymousClass466.A02, "");
                    c48cA0A2.commit();
                }
                AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                return;
            }
            num = C0RG.A0c;
            c30384EKr.A04(num, num);
        } else {
            C18960nH.A03(C33386Fof.class, "User does not pass the Stella GK");
            C18960nH.A03(C30383EKq.class, "User is not allowed to IPC");
            num = C0RG.A0I;
            c30384EKr.A05(num, "User is not allowed to IPC", true);
        }
        AbstractC30385EKs.A01(c30384EKr, (short) 3376);
        ((C30388EKw) this.A00.A00.get()).A01(intent, AbstractC30386EKt.A00(num));
    }
}
