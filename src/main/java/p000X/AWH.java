package p000X;

import android.content.Context;
import org.webrtc.legacy.videoengine.OneShotDrawListener;

/* loaded from: classes5.dex */
public final class AWH implements OneShotDrawListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C200249dm A01;

    public AWH(Context context, C200249dm c200249dm) {
        this.A01 = c200249dm;
        this.A00 = context;
    }

    @Override // org.webrtc.legacy.videoengine.OneShotDrawListener
    public final void onDraw() {
        C200249dm c200249dm = this.A01;
        C207089s1 c207089s1 = c200249dm.A02;
        synchronized (c207089s1) {
            InterfaceC140006gt interfaceC140006gt = c207089s1.A00;
            if (interfaceC140006gt != null) {
                interfaceC140006gt.BlB("PEER_VIDEO_RENDER_TRACE_QUERY", true);
            }
            c207089s1.A00 = null;
        }
        C8oM.A00(c200249dm.A01).BKZ(((C40531pn) ((C49W) AbstractC29061Hl.A04(this.A00, c200249dm.A00, 65713))).A0A).AHB("remote_first_frame_rendered");
    }
}
