package p000X;

import android.opengl.GLSurfaceView;
import android.view.View;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;

/* loaded from: classes8.dex */
public final class KHV implements InterfaceC76003eL {

    /* renamed from: $t */
    public final int f2423$t;
    public final Object A00;

    public KHV(Object obj, int i) {
        this.f2423$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76003eL
    public /* bridge */ /* synthetic */ void C98(View view) {
        if (this.f2423$t != 0) {
            C24750yX.A0G(view, 0);
            view.addOnLayoutChangeListener(new K0I((C53779Qay) this.A00));
        } else {
            ((J7F) this.A00).A01 = (ColorAdjustmentGLSurfaceView) ((GLSurfaceView) view);
        }
    }
}
