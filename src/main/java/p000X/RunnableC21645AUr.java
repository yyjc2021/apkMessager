package p000X;

import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.AUr */
/* loaded from: classes5.dex */
public final class RunnableC21645AUr implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$GrootPlayerListenerImpl$onVideoSizeUpdated$2";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C167327sI A03;

    public RunnableC21645AUr(C167327sI c167327sI, float f, int i, int i2) {
        this.A03 = c167327sI;
        this.A00 = f;
        this.A02 = i;
        this.A01 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011f A[PHI: r8
      0x011f: PHI (r8v3 java.lang.Double) = (r8v2 java.lang.Double), (r8v7 java.lang.Double) binds: [B:115:0x011b, B:90:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0124 A[PHI: r8 r9
      0x0124: PHI (r8v4 java.lang.Double) = (r8v3 java.lang.Double), (r8v6 java.lang.Double) binds: [B:118:0x0120, B:93:0x009a] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r9v2 java.lang.Double) = (r9v1 java.lang.Double), (r9v4 java.lang.Double) binds: [B:118:0x0120, B:93:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00a6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Double dValueOf;
        Double dValueOf2;
        C209599xv c209599xvA00;
        boolean z;
        VideoPlayerParams videoPlayerParams;
        C167327sI c167327sI = this.A03;
        ViewGroup viewGroup = c167327sI.A04;
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
        View viewB6O = interfaceC22337AjyA0a != null ? interfaceC22337AjyA0a.B6O() : null;
        if (viewGroup == null || viewB6O == null) {
            return;
        }
        C6J9 c6j9BB3 = c167327sI.BB3();
        AtomicReference atomicReference = c167327sI.A22;
        if (atomicReference.get() != null && c6j9BB3 != null) {
            C167227rv c167227rvA07 = c167327sI.A1E.A07((PlayerOrigin) AbstractC165617oR.A0p(atomicReference), c6j9BB3.A03());
            Integer numValueOf = Integer.valueOf(AbstractC165637oT.A02(viewGroup));
            Integer numValueOf2 = Integer.valueOf(AbstractC165637oT.A03(viewGroup));
            c167227rvA07.A0R = numValueOf;
            c167227rvA07.A0S = numValueOf2;
        }
        double d = (Math.abs(((double) this.A00) - 1.0d) <= 0.01d || c6j9BB3 == null) ? this.A02 / this.A01 : c6j9BB3.A00;
        if (!c167327sI.A0d) {
            FrameLayout.LayoutParams layoutParamsA02 = C167327sI.A02(viewGroup, c167327sI);
            boolean z2 = c167327sI.A1l.get();
            boolean z3 = c167327sI.A1n.get();
            AtomicBoolean atomicBoolean = c167327sI.A1k;
            int iA00 = (!z3 || atomicBoolean.get()) ? AbstractC165627oS.A00(z2 ? 1 : 0) : 3;
            boolean z4 = atomicBoolean.get();
            if (c6j9BB3 == null || (videoPlayerParams = c6j9BB3.A03) == null) {
                dValueOf = null;
                if (c6j9BB3 == null) {
                    dValueOf2 = null;
                    if (c6j9BB3 != null) {
                        ImmutableMap immutableMap = c6j9BB3.A04;
                        Object obj = immutableMap == null ? immutableMap.get("video_ui_vertical_offset") : null;
                        c209599xvA00 = AbstractC203919mC.A00(dValueOf, dValueOf2, obj instanceof Integer ? (Integer) obj : null, z4);
                        if (c6j9BB3 == null && c6j9BB3.A03.A2G) {
                            z = true;
                            if (!(viewB6O instanceof SurfaceView)) {
                            }
                            AbstractC203969mH.A00(viewB6O, layoutParamsA02, c209599xvA00, new C03R(-1L, -1L), d, AbstractC165637oT.A03(viewGroup), AbstractC165637oT.A02(viewGroup), iA00, z);
                        } else {
                            z = false;
                            AbstractC203969mH.A00(viewB6O, layoutParamsA02, c209599xvA00, new C03R(-1L, -1L), d, AbstractC165637oT.A03(viewGroup), AbstractC165637oT.A02(viewGroup), iA00, z);
                        }
                    }
                }
            } else {
                dValueOf = Double.valueOf(videoPlayerParams.A01);
            }
            VideoPlayerParams videoPlayerParams2 = c6j9BB3.A03;
            if (videoPlayerParams2 != null) {
                dValueOf2 = Double.valueOf(videoPlayerParams2.A02);
            }
            ImmutableMap immutableMap2 = c6j9BB3.A04;
            if (immutableMap2 == null) {
            }
            c209599xvA00 = AbstractC203919mC.A00(dValueOf, dValueOf2, obj instanceof Integer ? (Integer) obj : null, z4);
            if (c6j9BB3 == null) {
                z = false;
                AbstractC203969mH.A00(viewB6O, layoutParamsA02, c209599xvA00, new C03R(-1L, -1L), d, AbstractC165637oT.A03(viewGroup), AbstractC165637oT.A02(viewGroup), iA00, z);
            }
        }
        C188798v6 c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
        if (c188798v6A0Y != null) {
            c188798v6A0Y.A01 = this.A02;
            c188798v6A0Y.A00 = this.A01;
        }
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        if (c50977OhxA0Z != null) {
            c50977OhxA0Z.A0A(viewB6O.getWidth(), viewB6O.getHeight());
        }
        C1735888s c1735888s = c167327sI.A1N;
        int width = viewB6O.getWidth();
        int height = viewB6O.getHeight();
        C6Jh c6Jh = new C6Jh();
        c6Jh.A06("view_height", C18N.A0l(height));
        c6Jh.A06("view_width", C18N.A0l(width));
        c1735888s.A01(c6Jh);
        C167327sI.A0S(c167327sI);
    }
}
