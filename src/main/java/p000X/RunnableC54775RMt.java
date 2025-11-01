package p000X;

import java.util.List;

/* renamed from: X.RMt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54775RMt implements Runnable {
    public static final String __redex_internal_original_name = "RendererSurfacePipeComponent$1";
    public final /* synthetic */ C51776P2h A00;

    public RunnableC54775RMt(C51776P2h c51776P2h) {
        this.A00 = c51776P2h;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51776P2h c51776P2h = this.A00;
        C54110QpV c54110QpV = c51776P2h.A0K;
        C51776P2h.A02(c54110QpV, c51776P2h.A0M);
        List list = c51776P2h.A0E.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C51776P2h.A02(c54110QpV, (C53777Qau) list.get(i));
        }
        C54110QpV c54110QpV2 = c51776P2h.A0K;
        if (c54110QpV2 != null) {
            if (c51776P2h.A0G) {
                c51776P2h.A0K = null;
                c54110QpV2.A01();
            } else {
                c54110QpV2.A00();
            }
        }
        C53777Qau c53777Qau = c51776P2h.A0L;
        c51776P2h.A0L = null;
        if (c53777Qau != null) {
            c53777Qau.A01();
        }
        C53777Qau c53777Qau2 = c51776P2h.A0M;
        c51776P2h.A0M = null;
        if (c53777Qau2 != null) {
            c53777Qau2.A01();
        }
    }
}
