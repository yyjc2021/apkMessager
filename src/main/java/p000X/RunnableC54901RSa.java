package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import java.util.UUID;

/* renamed from: X.RSa */
/* loaded from: classes10.dex */
public final class RunnableC54901RSa implements Runnable {
    public static final String __redex_internal_original_name = "EglRenderer$EglSurfaceCreation";
    public Object A00;
    public final /* synthetic */ SurfaceHolderCallbackC54154QxH A01;

    public RunnableC54901RSa(SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH) {
        this.A01 = surfaceHolderCallbackC54154QxH;
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        Object obj = this.A00;
        if (obj != null) {
            SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = this.A01;
            UUID uuid = SurfaceHolderCallbackC54154QxH.A0X;
            InterfaceC56097Rvm interfaceC56097Rvm = surfaceHolderCallbackC54154QxH.A0N;
            if (interfaceC56097Rvm != null && !interfaceC56097Rvm.hasSurface()) {
                if (obj instanceof Surface) {
                    interfaceC56097Rvm.createSurface((Surface) obj);
                } else {
                    if (!(obj instanceof SurfaceTexture)) {
                        throw C18P.A0d(obj, "Invalid surface: ", AnonymousClass001.A0k());
                    }
                    interfaceC56097Rvm.createSurface((SurfaceTexture) obj);
                }
                surfaceHolderCallbackC54154QxH.A0N.makeCurrent();
                GLES20.glPixelStorei(3317, 1);
            }
        }
    }
}
