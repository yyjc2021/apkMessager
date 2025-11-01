package p000X;

import java.util.ArrayList;

/* renamed from: X.ROd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54811ROd implements Runnable {
    public static final String __redex_internal_original_name = "WifiScanOperation$1$1";
    public final /* synthetic */ Oqu A00;

    public RunnableC54811ROd(Oqu oqu) {
        this.A00 = oqu;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51717Oym c51717Oym = (C51717Oym) this.A00.A00;
        synchronized (c51717Oym) {
            if (c51717Oym.A0A) {
                ArrayList arrayListA04 = c51717Oym.A04.A04(false);
                c51717Oym.A07.A00(arrayListA04);
                long j = c51717Oym.A06.A00;
                C0Js c0Js = c51717Oym.A03;
                ArrayList arrayListA00 = C4TY.A00(arrayListA04, j, c0Js.now());
                if (arrayListA00 == null) {
                    arrayListA00 = AnonymousClass001.A0t();
                }
                ArrayList arrayListA002 = C4UK.A00(c51717Oym.A02, c0Js, arrayListA00);
                C51717Oym.A00(c51717Oym);
                c51717Oym.A03(arrayListA002);
            }
        }
    }
}
