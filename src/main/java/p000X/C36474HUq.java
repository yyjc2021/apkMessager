package p000X;

import android.view.Display;

/* renamed from: X.HUq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36474HUq {
    public final C0M4 A04 = C271818c.A00(285);
    public int A02 = 0;
    public float A00 = 0.0f;
    public float A01 = 0.0f;
    public boolean A03 = false;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[PHI: r1
      0x0044: PHI (r1v2 float) = (r1v1 float), (r1v3 float) binds: [B:17:0x003c, B:19:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C36474HUq c36474HUq) {
        float refreshRate;
        if (c36474HUq.A03) {
            return;
        }
        C113595Um c113595UmA00 = C18560mS.A00((C18560mS) c36474HUq.A04.get());
        synchronized (c113595UmA00) {
            Display display = ((HTD) c113595UmA00).A04;
            AnonymousClass066.A00(display);
            refreshRate = display.getRefreshRate();
        }
        c36474HUq.A00 = refreshRate;
        if (refreshRate <= 0.0f) {
            refreshRate = 60.0f;
        } else {
            float f = 30.0f;
            if (refreshRate >= 30.0f) {
                f = 120.0f;
                if (refreshRate > 120.0f) {
                    refreshRate = f;
                }
            }
        }
        c36474HUq.A01 = refreshRate;
        c36474HUq.A02 = AbstractC36435HSq.A07(1000.0f / refreshRate);
        c36474HUq.A03 = true;
    }
}
