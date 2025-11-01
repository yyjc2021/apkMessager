package p000X;

import android.content.Context;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.falco.fabric.FFSingletonJNILogger;
import com.facebook.falco.sampling.FFSamplingBridgeJava;
import com.facebook.inject.FbInjector;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4MS */
/* loaded from: classes3.dex */
public final class C4MS extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f351$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4MS(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        super(0);
        this.f351$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A05 = obj4;
        this.A09 = obj5;
        this.A00 = obj6;
        this.A04 = obj7;
        this.A08 = obj8;
        this.A06 = obj9;
        this.A07 = obj10;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws IOException {
        final C77273iM c77273iM;
        if (this.f351$t != 0) {
            return new DUI((C1075453g) this.A07, (C2JG) this.A02, (C2JG) this.A03, (C2JG) this.A00, (C2JG) this.A06, (C2JG) this.A05, (C2JG) this.A01, (C120855mo) this.A04, (C25224Bsb) this.A09, (C27547CxE) this.A08);
        }
        if (!C18P.A1Z((C0K4) this.A02)) {
            return new C70723Ne();
        }
        C77283iN c77283iN = C77273iM.A07;
        Context context = (Context) this.A01;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C273418w.A0D((C273418w) this.A03);
        C0M4 c0m4 = ((C273418w) this.A05).A00;
        String strA01 = ((C1LI) c0m4.get()).A01();
        ((C1LI) c0m4.get()).A00.get();
        ((C1LI) c0m4.get()).A01.get();
        String strA00 = AbstractC77293iO.A00(context, ((C1LI) c0m4.get()).A02());
        C24750yX.A0C(strA00);
        FbUserSession fbUserSession = C19p.A07;
        C0M4 c0m42 = ((C273418w) this.A09).A00;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c0m42.get());
        C24750yX.A0G(fbUserSessionA06, 0);
        C24750yX.A0C(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
        C44818L6z c44818L6z = new C44818L6z(AbstractC29061Hl.A02(fbUserSessionA06, 16851), 13);
        C0M4 c0m43 = ((C273418w) this.A00).A00;
        c0m43.get();
        boolean z = !C18N.A1X(AbstractC76803hP.A0B((InterfaceC90234Iy) c0m42.get()), 36310564057383366L);
        c0m43.get();
        long jA0B = C18N.A0B(AbstractC76803hP.A0B((InterfaceC90234Iy) c0m42.get()), 36592039033569620L);
        File file = new File(AbstractC14970eT.A00(context, 1543572765), "fflogger");
        file.mkdirs();
        String path = file.getPath();
        C24750yX.A0C(path);
        C77313iQ c77313iQ = new C77313iQ();
        Looper looper = ((C1BC) C273418w.A0D((C273418w) this.A04)).A00(EnumC275419y.A06, "a2_hc_logger").getLooper();
        C24750yX.A0C(looper);
        boolean zA1Z = C18P.A1Z((C0K4) this.A08);
        c0m43.get();
        boolean zA1X = C18N.A1X(AbstractC76803hP.A0B((InterfaceC90234Iy) c0m42.get()), 36310564057973193L);
        C1OR c1or = (C1OR) ((C0K4) this.A06).getValue();
        boolean zA1Z2 = C18P.A1Z((C0K4) this.A07);
        synchronized (c77283iN) {
            C18O.A1K(context, 0, scheduledExecutorService);
            C24750yX.A0G(c1or, 8);
            c77273iM = C77273iM.A00;
            if (c77273iM == null) {
                c77273iM = new C77273iM();
                C77273iM.A04 = c77313iQ;
                C77273iM.A02 = c1or;
                C77273iM.A06 = zA1Z;
                C77273iM.A05 = zA1Z2;
                C77273iM.A03 = new HandlerC77323iR(looper, new C4MB(c77273iM, 0), zA1X ? new L9C(c77273iM, 28) : new C4MC(c77273iM, 0), zA1X);
                C1OR c1or2 = C77273iM.A02;
                if (c1or2 == null) {
                    C24750yX.A0O("samplingConfig");
                    throw C0RU.createAndThrow();
                }
                C77273iM.A01 = new Object(c1or2) { // from class: X.3iS
                    public final C1OR A00;

                    public C77333iS(C1OR c1or22) {
                        this.A00 = c1or22;
                    }
                };
                try {
                    C20050pB.A06(context.getApplicationContext(), null, 0);
                    FFSingletonJNILogger.setAppId(strA01);
                    FFSingletonJNILogger.setAppVersion(BuildConfig.VERSION_NAME);
                    FFSingletonJNILogger.setClientToken("374e60f8b9bb6b8cbb30f78030438895");
                    FFSingletonJNILogger.setUserAgent(strA00);
                    FFSingletonJNILogger.setBaseFilePath(path);
                    FFSamplingBridgeJava.init(null, null, c44818L6z, null, null, null, null);
                    if (zA1Z) {
                        scheduledExecutorService.scheduleWithFixedDelay(new Runnable() { // from class: X.4XV
                            public static final String __redex_internal_original_name = "Analytics2HealthCounterLogger$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                FFSingletonJNILogger.flushHealthCounters();
                            }
                        }, 0L, 1000L, TimeUnit.MILLISECONDS);
                    } else if (z) {
                        scheduledExecutorService.scheduleWithFixedDelay(new Runnable() { // from class: X.3iV
                            public static final String __redex_internal_original_name = "Analytics2HealthCounterLogger$2";

                            @Override // java.lang.Runnable
                            public final void run() {
                                FFSingletonJNILogger.flushHealthCounters();
                            }
                        }, 15000L, jA0B, TimeUnit.MILLISECONDS);
                    }
                    if (zA1Z2) {
                        FFSingletonJNILogger.enableEventListeners();
                        FFSingletonJNILogger.setOneFabricHCEnabled(true);
                        FFSingletonJNILogger.setEnableInternalDebugLogging(true);
                    }
                    C77273iM.A00 = c77273iM;
                } catch (IOException e) {
                    throw new RuntimeException(AbstractC56223RyW.A00(28), e);
                }
            }
        }
        return c77273iM;
    }
}
