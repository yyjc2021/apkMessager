package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GKC {
    public static final C273418w A04;
    public static final C273418w A05;
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A03 = C273518x.A00(65777);
    public final C273418w A02 = C273518x.A00(99096);
    public final C273418w A01 = C18N.A0L();

    static {
        ((C30851Pw) ECI.A0u(114698)).A03();
        A05 = ECG.A0M();
        A04 = AbstractC93734aB.A0b();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(Context context) {
        Number number;
        long jA00;
        Long lValueOf;
        Long lValueOf2;
        Activity activity;
        C24750yX.A0G(context, 0);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C0M4 c0m4 = this.A02.A00;
        G1V g1v = (G1V) c0m4.get();
        long jAxI = ((C4MQ) C273418w.A0D(g1v.A01)).AxI(18585594801624264L);
        long jA0B = C18N.A0B(AbstractC93744aC.A0L(g1v.A00), 36605791515451122L);
        if (Long.valueOf(jAxI).equals(1440L)) {
            jAxI = jA0B;
        }
        boolean z = true;
        if (!((C4MQ) C273418w.A0D(((G1V) c0m4.get()).A01)).Ac4(18304119824988082L)) {
            if (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 33) {
                z = false;
            } else {
                if (AbstractC08530Ft.A00(context, AnonymousClass000.A00(6)) != 0) {
                    if (!((C4MQ) C273418w.A0D(((G1V) c0m4.get()).A01)).Ac4(18304119825053619L)) {
                        if (context.getApplicationInfo().targetSdkVersion >= 33 && (C273418w.A0B(this.A01).Atr(AbstractC83223tV.A0k, 0) == 0 || (activity = (Activity) AnonymousClass039.A00(context, Activity.class)) == null || (!((L77) C273418w.A0D(this.A03)).A06(activity, r3)))) {
                            try {
                                lValueOf = Long.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime);
                            } catch (PackageManager.NameNotFoundException e) {
                                AbstractC19000nL.A04("DeviceFeatureHelper", "Failed to get app first install time", e);
                                lValueOf = null;
                            }
                            try {
                                lValueOf2 = Long.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime);
                            } catch (PackageManager.NameNotFoundException e2) {
                                AbstractC19000nL.A04("DeviceFeatureHelper", "Failed to get app last update time", e2);
                                lValueOf2 = null;
                            }
                            if (lValueOf != null && lValueOf2 != null) {
                                long jLongValue = lValueOf.longValue();
                                long jLongValue2 = lValueOf2.longValue();
                                boolean zA1O = AnonymousClass001.A1O(((jLongValue - jLongValue2) > 0L ? 1 : ((jLongValue - jLongValue2) == 0L ? 0 : -1)));
                                C0M4 c0m42 = A05.A00;
                                boolean zAc4 = ((C4MQ) c0m42.get()).Ac4(18304119824463791L);
                                boolean zAc42 = ((C4MQ) c0m42.get()).Ac4(18304119824529328L);
                                if (!zA1O) {
                                    z = zAc4;
                                } else if (zAc42 && C273418w.A00(this.A00) - jLongValue2 < jAxI * 60000) {
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0G(fbUserSessionA08, 0);
        boolean z2 = true;
        if (!C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(((G1V) c0m4.get()).A00), 36324316539082217L)) {
            G1V g1v2 = (G1V) c0m4.get();
            long jAxI2 = ((C4MQ) C273418w.A0D(g1v2.A01)).AxI(18585594801820873L);
            long jA0B2 = C18N.A0B(AbstractC93744aC.A0L(g1v2.A00), 36605791515647731L);
            if (jAxI2 == 0) {
                jAxI2 = jA0B2;
            }
            G1V g1v3 = (G1V) c0m4.get();
            String strBGD = ((C4MQ) C273418w.A0D(g1v3.A01)).BGD(18867069778592903L);
            C24750yX.A0C(strBGD);
            String strA0k = C18O.A0k(AbstractC93744aC.A0L(g1v3.A00), 36887266492417751L);
            String strA00 = C18M.A00(1903);
            if (!strA00.equals(strBGD)) {
                strA0k = strBGD;
            }
            C0M4 c0m43 = this.A01.A00;
            int iAtr = C18N.A0R(c0m43).Atr(AbstractC83223tV.A0n, 0);
            long jAxM = C18N.A0R(c0m43).AxM(AbstractC83223tV.A0p, 0L);
            String strA0q = AbstractC93754aD.A0q(C18N.A0R(c0m43), AbstractC83223tV.A0o);
            if ("don't_allow".equals(strA0q)) {
                jA00 = C273418w.A00(this.A00) - jAxM;
            } else if (!strA00.equals(strA0k)) {
                HashMap mapA0w = AnonymousClass001.A0w();
                String strA0r = AbstractC93744aC.A0r(strA0k);
                C24750yX.A0G(strA0r, 0);
                int length = strA0r.length();
                String strA18 = AbstractC93734aB.A18(strA0r, 1 > length ? length : 1);
                int length2 = strA18.length() - 1;
                if (length2 < 0) {
                    length2 = 0;
                }
                for (String str : C18N.A1b(C18O.A0w(C0CQ.A02(strA18, length2), "), (", 0), 0)) {
                    String[] strArrA1b = C18N.A1b(C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0), 0);
                    try {
                        AnonymousClass001.A1E(ECG.A0n(strArrA1b[0]), mapA0w, Integer.parseInt(strArrA1b[1]));
                    } catch (NumberFormatException e3) {
                        C18960nH.A0H("FB4ADimissCoolDownTest", "invalid experiment input", e3);
                    }
                }
                if ("soft_deny_click_empty".equals(strA0q) && (number = (Number) mapA0w.get(Integer.valueOf(iAtr))) != null) {
                    int iIntValue = number.intValue();
                    jA00 = C273418w.A00(this.A00) - jAxM;
                    jAxI2 = iIntValue;
                }
            }
            if (jA00 <= jAxI2 * 60000) {
                z2 = false;
            }
        }
        return z && z2;
    }
}
