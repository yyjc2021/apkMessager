package p000X;

import android.os.Handler;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.xplat.effectmanager.AREngineMaskEffectAdapter;
import com.facebook.cameracore.ardelivery.xplat.models.XplatEffectManagerCompletionCallback;
import com.facebook.cameracore.ardelivery.xplat.models.XplatModelPaths;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LVx extends XplatEffectManagerCompletionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Handler A01;
    public final /* synthetic */ OW7 A02;
    public final /* synthetic */ ARRequestAsset A03;
    public final /* synthetic */ AREngineMaskEffectAdapter A04;
    public final /* synthetic */ NjK A05;
    public final /* synthetic */ C48168MvA A06;
    public final /* synthetic */ ListenableFuture A07;
    public final /* synthetic */ C0CN A08;

    public LVx(Handler handler, OW7 ow7, ARRequestAsset aRRequestAsset, AREngineMaskEffectAdapter aREngineMaskEffectAdapter, NjK njK, C48168MvA c48168MvA, ListenableFuture listenableFuture, C0CN c0cn, int i) {
        this.A07 = listenableFuture;
        this.A06 = c48168MvA;
        this.A05 = njK;
        this.A02 = ow7;
        this.A01 = handler;
        this.A08 = c0cn;
        this.A00 = i;
        this.A04 = aREngineMaskEffectAdapter;
        this.A03 = aRRequestAsset;
    }

    public final void A00(XplatModelPaths xplatModelPaths, C48168MvA c48168MvA, File file, List list, List list2) {
        Object obj;
        if (!c48168MvA.A04) {
            NjK njK = this.A05;
            njK.A00 = null;
            njK.A0C = null;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (obj2 != null && (obj = list2.get(i)) != null) {
                mapA0w.put(obj2, obj);
            }
            i = i2;
        }
        AREngineMaskEffectAdapter aREngineMaskEffectAdapter = this.A04;
        ARRequestAsset aRRequestAsset = this.A03;
        C52436PnH c52436PnH = new C52436PnH();
        c52436PnH.A00 = mapA0w;
        c52436PnH.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = c48168MvA.A01;
        C24750yX.A0C(str);
        String str2 = c48168MvA.A00;
        C24750yX.A0C(str2);
        C52788PtO aREngineEffect = aREngineMaskEffectAdapter.toAREngineEffect(file, xplatModelPaths, c52436PnH, aRRequestAsset, str, str2);
        NjK njK2 = this.A05;
        C48089MtR c48089MtR = njK2.A03;
        if (!c48168MvA.A04) {
            C48089MtR.A00(c48089MtR);
            InterfaceC22251AiW interfaceC22251AiW = c48089MtR.A02;
            if (interfaceC22251AiW != null) {
                String str3 = c48168MvA.A00;
                interfaceC22251AiW.markPoint(interfaceC22251AiW.getInstanceIdWithString(16321564, str3), 1, str3);
            }
        }
        QuickPerformanceLogger quickPerformanceLogger = njK2.A0B;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(404359357, this.A00, (short) 2);
        }
        McS.A00(this.A01, new RunnableC50058OAw(this.A02, aREngineEffect));
    }

    @Override // com.facebook.cameracore.ardelivery.xplat.models.XplatEffectManagerCompletionCallback
    public void onFail(String str) {
        NjK njK = this.A05;
        QuickPerformanceLogger quickPerformanceLogger = njK.A0B;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(404361354, this.A08.element, (short) 3);
            quickPerformanceLogger.markerEnd(404359357, this.A00, (short) 3);
        }
        McS.A00(this.A01, new RunnableC50145OEf(this.A02, njK, this.A06, str));
    }

    @Override // com.facebook.cameracore.ardelivery.xplat.models.XplatEffectManagerCompletionCallback
    public void onSuccess(String str, XplatModelPaths xplatModelPaths, List list, List list2) {
        List list3 = list2;
        List list4 = list;
        C24750yX.A0I(str, xplatModelPaths);
        File fileA0G = AnonymousClass001.A0G(str);
        if (!fileA0G.exists()) {
            onFail("[ARD][%s] Effect file not found after successful xplat fetch completion.");
            return;
        }
        try {
            ListenableFuture listenableFuture = this.A07;
            if (listenableFuture.isDone() && AnonymousClass001.A1U(listenableFuture.get())) {
                if (list == null) {
                    list4 = C17700kr.A00;
                }
                if (list2 == null) {
                    list3 = C17700kr.A00;
                }
                A00(xplatModelPaths, this.A06, fileA0G, list4, list3);
                return;
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            NjK njK = this.A05;
            ScheduledExecutorService scheduledExecutorService = njK.A0H;
            C1E6.A0E(new O52(this.A01, this.A02, this, njK, xplatModelPaths, this.A06, fileA0G, list4, list3), C1E6.A08(listenableFuture, scheduledExecutorService, timeUnit, 20L), scheduledExecutorService);
        } catch (InterruptedException | ExecutionException e) {
            NjK njK2 = this.A05;
            OW7 ow7 = this.A02;
            C48168MvA c48168MvA = this.A06;
            C48338MzY c48338MzY = new C48338MzY();
            c48338MzY.A00 = EnumC46609MHr.VOLTRON_MODULE_FAILURE;
            c48338MzY.A02 = e;
            NjK.A01(ow7, c48338MzY.A00(), njK2, c48168MvA);
        }
    }
}
