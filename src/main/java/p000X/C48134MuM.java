package p000X;

import android.os.SystemClock;
import com.facebook.cameracore.fbspecific.voltron.FbVoltronModuleLoader;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.MuM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48134MuM {
    public MZV A00;
    public MYQ A01;
    public MS1 A02;
    public FbVoltronModuleLoader A03;
    public ScheduledExecutorService A04;

    public static final ListenableFuture A00(C48134MuM c48134MuM, C48168MvA c48168MvA, List list) {
        if (list.isEmpty()) {
            return AbstractC76803hP.A0E(true);
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        AtomicInteger atomicInteger = new AtomicInteger(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            MUn mUn = c48134MuM.A00.A00;
            int i = c48168MvA.A04 ? 22413315 : 22413316;
            int iA03 = AbstractC93744aC.A03(c48168MvA.A01, str);
            QuickPerformanceLogger quickPerformanceLogger = mUn.A05;
            quickPerformanceLogger.markerStart(i, iA03, false);
            if (quickPerformanceLogger.isMarkerOn(i, iA03)) {
                MQB mqb = mUn.A02;
                MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, iA03);
                synchronized (mqb) {
                    Map map = mqb.A01;
                    String str2 = c48168MvA.A01;
                    map.get(str2);
                    markerEditorWithMarker.annotate("asset_id", str);
                    markerEditorWithMarker.annotate("asset_type", "VoltronModule");
                    markerEditorWithMarker.annotate(ECE.A00(631), str2);
                    markerEditorWithMarker.annotate(AnonymousClass000.A00(297), c48168MvA.A00);
                    markerEditorWithMarker.annotate(AbstractC93724aA.A00(335), Long.toString(SystemClock.uptimeMillis()));
                }
                markerEditorWithMarker.markerEditingCompleted();
            }
            FbVoltronModuleLoader fbVoltronModuleLoader = c48134MuM.A03;
            C49185Nir c49185Nir = new C49185Nir(c48134MuM, c48168MvA, settableFutureA0f, str, atomicInteger);
            C24750yX.A0G(str, 0);
            C46945MXm c46945MXmA00 = fbVoltronModuleLoader.A00(str);
            C49183Nip c49183Nip = new C49183Nip(c49185Nir, str);
            synchronized (c46945MXmA00) {
                if (c46945MXmA00.A04 != null) {
                    c49183Nip.onSuccess(c46945MXmA00.A04);
                } else {
                    C48304Myx c48304Myx = c46945MXmA00.A00;
                    C60842pM c60842pM = c46945MXmA00.A01;
                    String str3 = c46945MXmA00.A02;
                    C49184Niq c49184Niq = new C49184Niq(c46945MXmA00, c49183Nip);
                    Executor executor = c46945MXmA00.A03;
                    synchronized (c48304Myx) {
                        C47487Miw c47487MiwA00 = c48304Myx.A00(str3);
                        if (c47487MiwA00 != null) {
                            c49184Niq.onSuccess(c47487MiwA00);
                        } else {
                            Map map2 = c48304Myx.A01;
                            C60942pY c60942pYA0N = (C60942pY) map2.get(str3);
                            if (c60942pYA0N == null) {
                                c60942pYA0N = AbstractC44811L6q.A0N(new C2pS(c60842pM, EnumC60882pR.A04), str3);
                                map2.put(str3, c60942pYA0N);
                            }
                            c60942pYA0N.A06(new C49834O0m(c48304Myx, c49184Niq, str3), executor);
                        }
                    }
                }
            }
        }
        return settableFutureA0f;
    }
}
