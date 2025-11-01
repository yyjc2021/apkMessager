package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.6kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC142176kw {
    public static final void A00(FbUserSession fbUserSession, int i, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C02M.A05("FBNTextS2STracingHelper.maybeLogIsE2ee", 1618652387);
        try {
            FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, Integer.valueOf(i));
            if (fBFOAMessagingSendToSentLoggerA00 != null) {
                fBFOAMessagingSendToSentLoggerA00.onLogIsE2ee(z ? 1 : 0);
            }
            C02M.A00(1347539921);
        } catch (Throwable th) {
            C02M.A00(1131377291);
            throw th;
        }
    }

    @NeverInline
    public static final void A01(FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(fbUserSession, 1);
        C02M.A05("FBNTextS2STracingHelper.maybeLogFailedRetryUnifiedLogger", 2043567425);
        try {
            FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, num);
            if (fBFOAMessagingSendToSentLoggerA00 != null) {
                fBFOAMessagingSendToSentLoggerA00.onLogFailedRetry();
            }
            C02M.A00(-1181794311);
        } catch (Throwable th) {
            C02M.A00(1636693682);
            throw th;
        }
    }

    public static final void A02(FbUserSession fbUserSession, String str, int i) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str, 2);
        C02M.A05("FBNTextS2STracingHelper.maybeLogMessageSenderInfo", -2115073356);
        try {
            FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, Integer.valueOf(i));
            if (fBFOAMessagingSendToSentLoggerA00 != null) {
                fBFOAMessagingSendToSentLoggerA00.onLogMessageSenderInfo(str);
            }
            C02M.A00(1813373232);
        } catch (Throwable th) {
            C02M.A00(-15661994);
            throw th;
        }
    }

    public static final void A03(FbUserSession fbUserSession, String str, int i) {
        C24750yX.A0G(fbUserSession, 1);
        C02M.A05("FBNTextS2STracingHelper.maybeLogSendAttribution", 2129872833);
        if (str != null) {
            try {
                FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, Integer.valueOf(i));
                if (fBFOAMessagingSendToSentLoggerA00 != null) {
                    fBFOAMessagingSendToSentLoggerA00.onLogSendAttribution(str);
                }
            } catch (Throwable th) {
                C02M.A00(382673194);
                throw th;
            }
        }
        C02M.A00(-1868664546);
    }

    public static final void A04(FbUserSession fbUserSession, String str, int i) {
        C24750yX.A0G(str, 2);
        C02M.A05("FBNTextS2STracingHelper.maybeLogSendTrigger", 1352884417);
        try {
            FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, Integer.valueOf(i));
            if (fBFOAMessagingSendToSentLoggerA00 != null) {
                fBFOAMessagingSendToSentLoggerA00.onLogSendTrigger(str);
            }
            C02M.A00(211727845);
        } catch (Throwable th) {
            C02M.A00(-119633038);
            throw th;
        }
    }

    public static final void A05(Integer num) {
        QuickPerformanceLogger qPLInstance;
        if (num == null || (qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance()) == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (qPLInstance.isMarkerOn(936451789, iIntValue)) {
            QuickPerformanceLogger qPLInstance2 = QuickPerformanceLoggerProvider.getQPLInstance();
            if (qPLInstance2 != null) {
                qPLInstance2.markerAnnotate(936451789, iIntValue, "time_out_at_app_layer_direct", iIntValue);
            }
            QuickPerformanceLogger qPLInstance3 = QuickPerformanceLoggerProvider.getQPLInstance();
            if (qPLInstance3 != null) {
                qPLInstance3.markerEnd(936451789, iIntValue, (short) 113);
            }
        }
    }

    public static final boolean A06(FbUserSession fbUserSession, Integer num, boolean z) {
        int i;
        C24750yX.A0G(fbUserSession, 1);
        C02M.A05("FBNTextS2STracingHelper.maybeStartUnifiedLogger", 691470096);
        if (num == null) {
            i = -2066024898;
        } else {
            try {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (!z && !((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36324174805423472L)) {
                    i = 781728282;
                } else if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36324174804964713L)) {
                    i = 1286486837;
                } else {
                    if (C142186kx.A00(fbUserSession, num) == null) {
                        int iIntValue = num.intValue();
                        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324174805095787L);
                        C142196ky c142196ky = C142186kx.A00;
                        C24750yX.A0G(c142196ky, 1);
                        HashMap map = new HashMap();
                        C140236hH c140236hH = (C140236hH) C1C7.A05(fbUserSession, 148519);
                        new C142246l5(c140236hH, new C142236l4(new C142206l1(zAc4 ? 30 : Integer.MAX_VALUE), PeX.A05, c142196ky, EnumC142226l3.A05, EnumC142216l2.A02, C0RG.A0C, new ConcurrentHashMap(), iIntValue, z, true, true), fbUserSession, map).onStartFlow();
                        C02M.A00(-233003392);
                        return true;
                    }
                    i = -1307876137;
                }
            } catch (Throwable th) {
                C02M.A00(1037045157);
                throw th;
            }
        }
        C02M.A00(i);
        return false;
    }
}
