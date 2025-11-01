package p000X;

import android.os.Handler;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.4ax */
/* loaded from: classes4.dex */
public final class C94184ax {
    public int A00;
    public boolean A01;
    public final Handler A02;
    public final C94164av A03;
    public final C94154au A04;
    public final QuickPerformanceLogger A05;
    public final C94174aw A06;

    public C94184ax(Handler handler, C94174aw c94174aw, C94164av c94164av, C94154au c94154au, QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(handler, 1);
        C24750yX.A0G(quickPerformanceLogger, 2);
        this.A02 = handler;
        this.A05 = quickPerformanceLogger;
        this.A04 = c94154au;
        this.A03 = c94164av;
        this.A06 = c94174aw;
        this.A00 = 0;
    }

    public static final String A00(C94184ax c94184ax) {
        C0M4 c0m4 = c94184ax.A06.A00.A02.A00;
        return ((C2TX) c0m4.get()).A00().isPresent() ? ((C2TX) c0m4.get()).A00().get().toString() : XplatRemoteAsset.UNKNOWN;
    }
}
