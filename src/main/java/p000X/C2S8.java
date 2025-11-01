package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mcd.MqttNetworkSessionPlugin;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.AuthData;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2S8, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2S8 {
    public static final void A00(C31361Sl c31361Sl, Mailbox mailbox, AuthData authData, NetworkSession networkSession) {
        boolean zA01;
        boolean zA012;
        boolean zA013;
        AbstractC63242ta abstractC63242ta = c31361Sl.A0W;
        if (abstractC63242ta.get() != null) {
            C1SV c1sv = c31361Sl.A00;
            if (!c1sv.A01.A00) {
                MqttNetworkSessionPlugin mqttNetworkSessionPlugin = MqttNetworkSessionPlugin.get();
                C41931sY c41931sY = (C41931sY) abstractC63242ta.get();
                C24750yX.A0F(c41931sY);
                C24750yX.A0F(networkSession);
                AccountSession accountSession = c1sv.A02;
                C24750yX.A0F(authData);
                Object obj = c31361Sl.A0f.get();
                if (obj != null) {
                    String str = (String) obj;
                    boolean zA1U = AnonymousClass001.A1U(c31361Sl.A0O.get());
                    Boolean boolValueOf = Boolean.valueOf(zA1U);
                    if (boolValueOf != null && (boolValueOf = Boolean.valueOf((zA01 = A01(c31361Sl.A0N)))) != null && (boolValueOf = Boolean.valueOf((zA012 = A01(c31361Sl.A0P)))) != null) {
                        boolean zA014 = A01(c31361Sl.A0F);
                        C1RM.A00(Boolean.valueOf(zA014));
                        boolean zA015 = A01(c31361Sl.A0K);
                        boolValueOf = Boolean.valueOf(zA015);
                        if (boolValueOf != null && (boolValueOf = Boolean.valueOf((zA013 = A01(c31361Sl.A0L)))) != null) {
                            mqttNetworkSessionPlugin.register(c41931sY, networkSession, accountSession, authData, mailbox, str, zA1U, zA01, zA012, zA014, zA015, zA013);
                        }
                    }
                    C1RM.A00(boolValueOf);
                } else {
                    C1RM.A00(obj);
                }
                throw C0RU.createAndThrow();
            }
            QuickPerformanceLogger quickPerformanceLogger = c1sv.A01.A0G;
            if (quickPerformanceLogger == null) {
                quickPerformanceLogger = null;
            }
            C1V8.A00(quickPerformanceLogger).A04();
        }
    }

    @NeverInline
    public static boolean A01(AbstractC63242ta abstractC63242ta) {
        return ((Boolean) abstractC63242ta.get()).booleanValue();
    }
}
