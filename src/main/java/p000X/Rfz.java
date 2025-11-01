package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlUtil;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Rfz extends C0RQ implements Function1 {
    public static final Rfz A00 = new Rfz();

    public Rfz() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C52654Pr2 c52654Pr2 = (C52654Pr2) obj;
        C24750yX.A0G(c52654Pr2, 0);
        C51861P6u c51861P6u = new C51861P6u();
        c51861P6u.A05 = c52654Pr2;
        c51861P6u.A09 = AbstractC50863Ofy.A1Y();
        c51861P6u.A06 = new QOM();
        if (!C24750yX.areEqual(Thread.currentThread(), c52654Pr2.A04)) {
            WarpLog.Companion.m486w("HeraSurfaceVideoInputImpl", "current thread is not renderThread.", (Throwable) null);
            throw AbstractC50864Ofz.A0q(C0Es.A00);
        }
        c52654Pr2.A00.makeCurrent();
        int iGenerateTexture = GlUtil.generateTexture(36197);
        c51861P6u.A00 = iGenerateTexture;
        SurfaceTexture surfaceTexture = new SurfaceTexture(iGenerateTexture);
        surfaceTexture.setOnFrameAvailableListener(new C51049OjB(c51861P6u, 4));
        c51861P6u.A03 = surfaceTexture;
        c51861P6u.A04 = new Surface(surfaceTexture);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51861P6u;
    }
}
