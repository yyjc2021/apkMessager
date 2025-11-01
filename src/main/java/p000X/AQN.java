package p000X;

import android.content.Context;
import androidx.media.AudioAttributesCompat;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;

/* loaded from: classes5.dex */
public final class AQN implements Runnable {
    public static final String __redex_internal_original_name = "LowBatteryNotificationImplementation$maybeReportLowBattery$1";
    public final /* synthetic */ LowBatteryNotificationImplementation A00;

    public AQN(LowBatteryNotificationImplementation lowBatteryNotificationImplementation) {
        this.A00 = lowBatteryNotificationImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C194939Hi c194939Hi;
        C209299xJ c209299xJ;
        LowBatteryNotificationImplementation lowBatteryNotificationImplementation = this.A00;
        C0M4 c0m4 = lowBatteryNotificationImplementation.A04.A00;
        CallModel callModelA01 = AbstractC186988qx.A01(AbstractC165627oS.A0s(c0m4));
        if (callModelA01 != null && callModelA01.inCallState == 7 && ((C99234kL) C273418w.A0D(lowBatteryNotificationImplementation.A01)).A04(15)) {
            C176398Lm c176398Lm = (C176398Lm) C273418w.A0D(lowBatteryNotificationImplementation.A05);
            C185568o1 c185568o1 = ((C8o0) C273418w.A0D(lowBatteryNotificationImplementation.A07)).A08;
            AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
            c176398Lm.A09(c185568o1, true);
            C8KB c8kb = ((AbstractC199529br) lowBatteryNotificationImplementation).A00;
            if (c8kb != null) {
                C9Z8 c9z8 = C9Z8.A0c;
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A12;
                CallModel callModelA00 = AbstractC186988qx.A00(c0m4);
                int iB98 = AbstractC165627oS.A0o(lowBatteryNotificationImplementation.A03).B98();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                long jAxI = mobileConfigUnsafeContext.AxI(36606577494466532L);
                if (C8R2.A0H(callModelA00)) {
                    boolean zAc4 = mobileConfigUnsafeContext.Ac4(36325102517835874L);
                    Context context = lowBatteryNotificationImplementation.A00;
                    String strA0t = C18N.A0t(context, 2132024921);
                    if (zAc4) {
                        c209299xJ = null;
                    } else {
                        c209299xJ = new C209299xJ(A8B.A00(lowBatteryNotificationImplementation, 59), C18N.A0t(context, 2132024922));
                    }
                    c194939Hi = new C194939Hi(null, null, enumC34131dQ, EnumC45771zl.SIZE_32, c209299xJ, null, c9z8, strA0t, null, C17700kr.A00, iB98, 0, jAxI, false);
                } else {
                    c194939Hi = new C194939Hi(null, null, enumC34131dQ, EnumC45771zl.SIZE_32, null, null, c9z8, C18N.A0t(lowBatteryNotificationImplementation.A00, 2132024920), null, C17700kr.A00, iB98, 0, jAxI, false);
                }
                c8kb.A03(c194939Hi);
            }
            AbstractC78323kT.A02("low_battery_indicator_toast_impression", C17700kr.A00, null);
        }
    }
}
