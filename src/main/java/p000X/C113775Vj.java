package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.msys.mci.TransportAgnosticLogging;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;

/* renamed from: X.5Vj */
/* loaded from: classes4.dex */
public final class C113775Vj {
    public final C273418w A00 = C273318u.A00(66038);
    public final PrivacyContext A01;

    public C113775Vj() {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        this.A01 = privacyContextNewPrivacyContextWithTransportKeyNative;
    }

    @NeverInline
    public int A00(ThreadKey threadKey, boolean z) {
        C24750yX.A0G(threadKey, 1);
        boolean zA19 = threadKey.A19();
        return z ? zA19 ? 13 : 1 : zA19 ? 15 : 4;
    }

    @NeverInline
    public String A01(int i) {
        this.A00.A00.get();
        return TraceLogger.createTraceIdForType(i);
    }

    public void A02(Context context, ThreadKey threadKey, Long l, String str, boolean z) {
        int i;
        int i2;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(threadKey, 2);
        int iIntValue = C5QO.A00(threadKey).intValue();
        C0M4 c0m4 = this.A00.A00;
        C105094wT c105094wT = (C105094wT) c0m4.get();
        boolean zA19 = threadKey.A19();
        if (z) {
            i = 1;
            if (zA19) {
                i = 13;
            }
        } else {
            i = 4;
            if (zA19) {
                i = 15;
            }
        }
        List listSingletonList = Collections.singletonList(Long.valueOf(iIntValue));
        C24750yX.A0C(listSingletonList);
        c105094wT.A00.A01(str, listSingletonList, i);
        if (!z && zA19 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324909244307448L) && l != null) {
            long jLongValue = l.longValue();
            if (jLongValue != 0) {
                PlatformLogger.platformEventStructuredLoggerFBNStartS2SFlowForMedia(jLongValue, 0, "advanced_crypto_send_logger", null);
                PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(jLongValue, 0, "entry_point", C5QP.A00(context, C0RG.A00));
            }
        }
        TransportAgnosticLogging.logTalEventToPipe(this.A01, 0, false, 2, new Object[]{24, 0L, (byte) 0, Boolean.valueOf(z), 3, 0L, (byte) 2, str}, AbstractC1520179i.A00);
        c0m4.get();
        if (z) {
            i2 = 1;
            if (zA19) {
                i2 = 13;
            }
        } else {
            i2 = 4;
            if (zA19) {
                i2 = 15;
            }
        }
        TraceLogger.logWithLabeledTags(null, i2, null, 2222, str, null, 0, C5QP.A01(context, C0RG.A00), C03S.A01(new C03R(4L, Long.valueOf(threadKey.A01))), null);
    }
}
