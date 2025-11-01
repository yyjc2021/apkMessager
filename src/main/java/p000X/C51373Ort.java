package p000X;

import android.view.OrientationEventListener;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.Ort, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51373Ort extends OrientationEventListener {
    public WeakReference A00;

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        P2U p2u = (P2U) this.A00.get();
        if (p2u != null) {
            int i2 = ((((i + 45) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / 90) % 4) * 90;
            int iA00 = p2u.A01;
            if (!p2u.A07) {
                iA00 = P2U.A00(p2u);
            }
            if (p2u.A00 == i2 && p2u.A01 == iA00) {
                return;
            }
            p2u.A00 = i2;
            p2u.A01 = iA00;
            List list = p2u.A04.A00;
            int iA0F = AbstractC50863Ofy.A0F(list);
            for (int i3 = 0; i3 < iA0F; i3++) {
                ((InterfaceC55632Rlu) list.get(i3)).CIk(p2u.A01, p2u.A00);
            }
        }
    }
}
