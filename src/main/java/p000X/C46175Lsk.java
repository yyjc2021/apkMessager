package p000X;

import android.os.Handler;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Lsk */
/* loaded from: classes9.dex */
public final class C46175Lsk extends NPn {
    public Handler A00;
    public C48202Mvr A01;
    public O2E A02;
    public MWO A03;
    public L7H A04;
    public ExecutorService A05;
    public boolean A06;

    public static void A00(C46175Lsk c46175Lsk, boolean z) {
        c46175Lsk.A06 = false;
        c46175Lsk.A01 = null;
        L7H l7h = c46175Lsk.A04;
        if (l7h != null) {
            O2E o2e = c46175Lsk.A02;
            l7h.A09(o2e);
            c46175Lsk.A04.A0A(o2e);
            if (z) {
                c46175Lsk.A04.A08();
            }
            c46175Lsk.A04 = null;
        }
    }
}
