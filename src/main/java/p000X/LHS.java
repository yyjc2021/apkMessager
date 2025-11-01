package p000X;

import android.media.projection.MediaProjection;

/* loaded from: classes9.dex */
public final class LHS extends MediaProjection.Callback {
    public final /* synthetic */ MediaProjection A00;

    public LHS(MediaProjection mediaProjection) {
        this.A00 = mediaProjection;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public void onStop() {
        this.A00.unregisterCallback(this);
    }
}
