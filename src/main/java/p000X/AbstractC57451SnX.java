package p000X;

import android.os.Handler;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.utils.CircularEventLog;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.SnX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57451SnX {
    public static final SAD A00() {
        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65621);
        C49Y c49y2 = (C49Y) C28231Dh.A01(FbInjector.A00(), 65619);
        Handler handler = (Handler) C272118f.A01(65617);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C59202lr c59202lr = (C59202lr) C272118f.A01(16856);
        C56912gl c56912gl = (C56912gl) C272118f.A01(67307);
        NNS nns = (NNS) C272118f.A01(132848);
        InterfaceC75703dU interfaceC75703dU = (InterfaceC75703dU) C272118f.A01(16876);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1GO c1go = (C1GO) C272118f.A01(65725);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        FbDataConnectionManager fbDataConnectionManager = (FbDataConnectionManager) C272118f.A01(16831);
        C59162ln c59162ln = (C59162ln) C272118f.A01(66021);
        C59212ls c59212ls = ((C59012lW) interfaceC75703dU).A00;
        if (c59212ls == null) {
            C18960nH.A0F("CloudseederModule", "CloudSeederNetworkTracer disabled due to missing NetworkStatusMonitor");
            return null;
        }
        long jAxI = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(36592459937088387L);
        String strA04 = C17890lF.A00().A05() ? "main" : C17890lF.A00().A04();
        CircularEventLog circularEventLog = c59162ln.A00;
        SAD sad = new SAD();
        sad.A0J = AnonymousClass001.A0x();
        sad.A03 = c49y;
        sad.A04 = c49y2;
        sad.A00 = handler;
        sad.A0E = fbNetworkManager;
        sad.A0B = fbDataConnectionManager;
        sad.A09 = c59202lr;
        sad.A0D = c56912gl;
        sad.A0G = nns;
        sad.A08 = c1go;
        sad.A0H = quickPerformanceLogger;
        sad.A0I = C0RG.A0Y;
        sad.A0F = c0Js;
        sad.A0K = true;
        SAE sae = new SAE();
        sae.A0C = AnonymousClass001.A0w();
        sae.A0E = AnonymousClass001.A0w();
        sae.A0F = AnonymousClass001.A0w();
        sae.A0D = AnonymousClass001.A0w();
        sae.A0A = AbstractC44812L6r.A1D();
        sae.A0I = Executors.newSingleThreadScheduledExecutor();
        sae.A09 = AnonymousClass001.A0w();
        sae.A0G = Collections.synchronizedSet(AnonymousClass001.A0x());
        sae.A0B = AbstractC44812L6r.A1D();
        sae.A0H = Collections.synchronizedSet(AnonymousClass001.A0x());
        sae.A0J = scheduledExecutorService;
        sae.A05 = c59212ls;
        sae.A04 = c0Js;
        sae.A03 = interfaceC17960lN;
        sae.A07 = quickPerformanceLogger;
        sae.A01 = (int) jAxI;
        sae.A00 = 300000;
        sae.A08 = strA04;
        sae.A06 = circularEventLog;
        sae.A0K = true;
        sae.A02 = new C58574TVu();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sad.A05 = sae;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sad;
    }
}
