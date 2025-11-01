package p000X;

import android.graphics.Point;

/* loaded from: classes5.dex */
public final class APQ implements Runnable {
    public static final String __redex_internal_original_name = "ScreenSharingViewCoordinatorImpl$sendLastFrameRunnable$1";
    public final /* synthetic */ C21155AAl A00;

    public APQ(C21155AAl c21155AAl) {
        this.A00 = c21155AAl;
    }

    @Override // java.lang.Runnable
    public void run() {
        C21155AAl c21155AAl = this.A00;
        synchronized (c21155AAl) {
            if (c21155AAl.A0T.get() && c21155AAl.A04 != 0) {
                C9HE c9he = c21155AAl.A0C;
                if (c9he != null && c21155AAl.A07 != null && !c21155AAl.A07() && C273418w.A01(c21155AAl.A0E) > c21155AAl.A03 + c21155AAl.A04) {
                    InterfaceC22235AiE interfaceC22235AiE = c21155AAl.A0Q;
                    if (interfaceC22235AiE != null) {
                        Point point = c21155AAl.A07;
                        if (point == null) {
                            C24750yX.A0O("size");
                            throw C0RU.createAndThrow();
                        }
                        interfaceC22235AiE.onCapturedFrameTex(point.x, point.y, c9he.A02, c9he.A00, c9he.A01, true);
                    }
                    c21155AAl.A03 = C273418w.A01(c21155AAl.A0E);
                }
                ((C4C8) C273418w.A0D(c21155AAl.A0I)).Cht(this, c21155AAl.A04);
            }
        }
    }
}
