package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.io.File;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M1W extends O0O implements InterfaceC89724Gl, InterfaceC883849v {
    public final C273418w A00;

    public M1W() {
        C32411Zu c32411Zu = (C32411Zu) AbstractC272018e.A05(67165);
        C24750yX.A0G(c32411Zu, 1);
        this.A01 = c32411Zu;
        super.A00 = c32411Zu.A01(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = C273518x.A00(131128);
    }

    @Override // p000X.InterfaceC883849v
    public /* bridge */ /* synthetic */ void CJJ(C1S5 c1s5, C4KT c4kt, File file) {
        C1S8 c1s8 = (C1S8) c4kt;
        boolean zA0V = C24750yX.A0V(c1s5, c1s8);
        C24750yX.A0G(file, 2);
        try {
            C0M4 c0m4 = this.A00.A00;
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(38469637);
            if (((LightweightQuickPerformanceLogger) c0m4.get()).isMarkerOn(38469637, zA0V)) {
                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(38469637, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, c1s5.A03);
                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(38469637, "plugin", DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
            }
            this.A01.A03(C0RG.A00).execute(new OEC(this, c1s8, file));
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(38469637, (short) 2);
        } catch (Throwable th) {
            ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A00)).markerEnd(38469637, (short) 2);
            throw th;
        }
    }
}
