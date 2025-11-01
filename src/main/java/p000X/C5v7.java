package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5v7 */
/* loaded from: classes4.dex */
public final class C5v7 {
    public final C273418w A02 = C273518x.A00(16494);
    public final C273418w A00 = C273518x.A00(16431);
    public final C273418w A01 = C273518x.A00(67574);

    public C5v7() {
        if (QuickPerformanceLoggerProvider.getQPLInstance() == null) {
            QuickPerformanceLoggerProvider.A00 = A00(this);
        }
    }

    @NeverInline
    public static final QuickPerformanceLogger A00(C5v7 c5v7) {
        return (QuickPerformanceLogger) c5v7.A02.A00.get();
    }

    private final void A01(int i, Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            A00(this).markerAnnotate(538655551, i, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
    }

    public static final void A02(final C5v7 c5v7, final int i) {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342164130299397425L)) {
            ((ScheduledExecutorService) c5v7.A00.A00.get()).schedule(new Runnable() { // from class: X.5w2
                public static final String __redex_internal_original_name = "RtcSignalingFlowLogger$addQplTimeout$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C5v7 c5v72 = this.A01;
                    QuickPerformanceLogger quickPerformanceLoggerA00 = C5v7.A00(c5v72);
                    int i2 = i;
                    if (quickPerformanceLoggerA00.isMarkerOn(538655551, i2)) {
                        C5v7.A00(c5v72).markerEnd(538655551, i2, (short) 113);
                    }
                }
            }, LocationComponentOptions.STALE_STATE_DELAY_MS, TimeUnit.MILLISECONDS);
        }
    }

    public void A03(long j, String str) {
        int i = (int) (j & KeyPairVersion.UINT32MAX);
        A00(this).markerStartWithCancelPolicy(538655551, false, i, -1L, TimeUnit.MILLISECONDS);
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        String str2 = C17890lF.A00().A00;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        quickPerformanceLoggerA00.markerAnnotate(538655551, i, "flow_start_process", str2);
        A00(this).markerAnnotate(538655551, i, UserFlowLoggerImpl.SOURCE_ANNOTATION, str);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A02(this, i);
    }

    public void A04(long j, String str) {
        A00(this).markerPoint(538655551, (int) (j & KeyPairVersion.UINT32MAX), str);
    }

    public void A05(long j, String str, String str2) {
        C24750yX.A0G(str2, 2);
        A00(this).markerAnnotate(538655551, (int) (j & KeyPairVersion.UINT32MAX), str, str2);
    }

    public final void A06(C06S c06s, Long l, String str) {
        C24750yX.A0G(str, 1);
        if (l != null) {
            A00(this).markerPoint(538654622, (int) l.longValue(), 7, str, c06s, -1L, TimeUnit.MILLISECONDS, 0);
        }
    }

    public final void A07(C06S c06s, String str, long j) {
        A00(this).markerPoint(538655551, (int) (j & KeyPairVersion.UINT32MAX), 7, str, c06s, -1L, TimeUnit.MILLISECONDS, 0);
    }

    public final void A08(MetricIdentifiers metricIdentifiers, EnumC125695vq enumC125695vq, String str, long j) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(enumC125695vq, 3);
        A03(j, str);
        int i = (int) (j & KeyPairVersion.UINT32MAX);
        A00(this).markerAnnotate(538655551, i, "message_type", metricIdentifiers.messageType);
        A00(this).markerAnnotate(538655551, i, "transaction_id", metricIdentifiers.transactionId);
        A00(this).markerAnnotate(538655551, i, "shared_call_id", metricIdentifiers.sharedCallId);
        A00(this).markerAnnotate(538655551, i, Property.SYMBOL_Z_ORDER_SOURCE, enumC125695vq.toString());
        final C125795w1 c125795w1 = ((C125785w0) this.A01.A00.get()).A01;
        final Long lValueOf = Long.valueOf(j);
        c125795w1.A01.put(lValueOf, metricIdentifiers);
        ((ScheduledExecutorService) c125795w1.A00.A00.get()).schedule(new Runnable() { // from class: X.5w3
            public static final String __redex_internal_original_name = "TtlCache$put$1";

            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashMap concurrentHashMap = c125795w1.A01;
                C07260Aa.A02(concurrentHashMap).remove(lValueOf);
            }
        }, 30L, c125795w1.A02);
    }

    @NeverInline
    public void A09(Integer num, long j) {
        C24750yX.A0G(num, 1);
        A0B(num, AnonymousClass001.A0w(), j);
    }

    public void A0A(Integer num, String str, long j) {
        C24750yX.A0G(num, 1);
        long j2 = (int) (j & KeyPairVersion.UINT32MAX);
        HashMap mapA0w = AnonymousClass001.A0w();
        int i = (int) (j2 & KeyPairVersion.UINT32MAX);
        A01(i, mapA0w);
        A00(this).markerAnnotate(538655551, i, "exception_location", AbstractC47377Mh8.A00(num));
        if (str != null) {
            A00(this).markerAnnotate(538655551, i, "dropped_on_exception", str);
        }
        A00(this).markerEnd(538655551, i, (short) 3);
    }

    public void A0B(Integer num, Map map, long j) {
        C24750yX.A0G(num, 1);
        int i = (int) (j & KeyPairVersion.UINT32MAX);
        A01(i, map);
        A00(this).markerAnnotate(538655551, i, "drop_reason", AbstractC47377Mh8.A00(num));
        A00(this).markerEnd(538655551, i, (short) 3);
    }

    public final void A0C(Long l, String str) {
        if (l != null) {
            int iLongValue = (int) (l.longValue() & KeyPairVersion.UINT32MAX);
            if (!str.endsWith("_end")) {
                str = AbstractC10760Rg.A0Z(str, "_end");
            }
            A00(this).markerPoint(538655551, iLongValue, str);
        }
    }

    public final void A0D(Long l, String str) {
        if (l != null) {
            int iLongValue = (int) (l.longValue() & KeyPairVersion.UINT32MAX);
            if (!str.endsWith("_start")) {
                str = AbstractC10760Rg.A0Z(str, "_start");
            }
            A00(this).markerPoint(538655551, iLongValue, str);
        }
    }
}
