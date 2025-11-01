package p000X;

import android.content.Context;
import android.view.OrientationEventListener;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* renamed from: X.Orv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51375Orv extends OrientationEventListener {

    /* renamed from: $t */
    public final int f3099$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51375Orv(Context context, Object obj, int i) {
        super(context);
        this.f3099$t = i;
        this.A00 = obj;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        if (this.f3099$t == 0) {
            ((TextureViewSurfaceTextureListenerC51385OsA) this.A00).A0Q.CIj(i);
        } else {
            ((C54043Qmt) this.A00).A0O.CIj(((((i + 45) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / 90) % 4) * 90);
        }
    }
}
