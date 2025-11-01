package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.3ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81113ph extends HTB {
    public final C273418w A00;
    public final int A01;
    public final LightweightQuickPerformanceLogger A02;
    public final Integer A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C81113ph(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, Integer num, String str, int i) {
        super(lightweightQuickPerformanceLogger, str, i);
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        C24750yX.A0G(str, 3);
        this.A02 = lightweightQuickPerformanceLogger;
        this.A01 = i;
        this.A04 = str;
        this.A03 = num;
        this.A00 = C273518x.A00(16795);
    }

    @Override // p000X.HTB, p000X.InterfaceC164147lf
    public void C0j() {
        String string;
        C0M4 c0m4 = this.A00.A00;
        if (((C2TX) c0m4.get()).A00().isPresent()) {
            string = ((C2TX) c0m4.get()).A00().get().toString();
            if (string == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        } else {
            string = XplatRemoteAsset.UNKNOWN;
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i = this.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(i, "endpoint", string);
        lightweightQuickPerformanceLogger.markerAnnotate(i, "module", this.A04);
        lightweightQuickPerformanceLogger.markerEnd(i, (short) 2);
        Integer num = this.A03;
        if (num != null) {
            lightweightQuickPerformanceLogger.markerEnd(num.intValue(), (short) 2);
        }
    }

    @Override // p000X.HTB, p000X.InterfaceC164147lf
    public void C2n() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        lightweightQuickPerformanceLogger.markerStart(this.A01);
        Integer num = this.A03;
        if (num != null) {
            lightweightQuickPerformanceLogger.markerStart(num.intValue());
        }
    }
}
