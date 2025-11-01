package p000X;

import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;

/* loaded from: classes8.dex */
public final class KTK implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceI420Renderer$onFrame$frame$1";
    public final /* synthetic */ IManagedBufferPool.IManagedBuffer A00;

    public KTK(IManagedBufferPool.IManagedBuffer iManagedBuffer) {
        this.A00 = iManagedBuffer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.dispose();
    }
}
