package p000X;

import com.facebook.distribgw.client.DGWClient;

/* renamed from: X.1VO */
/* loaded from: classes2.dex */
public final class C1VO {
    public final C273418w A00 = C273518x.A00(66295);

    public DGWClient A00() {
        DGWClient dGWClientA00;
        C1VP c1vp = (C1VP) this.A00.A00.get();
        synchronized (c1vp.A05) {
            dGWClientA00 = c1vp.A07;
            if (dGWClientA00 == null) {
                dGWClientA00 = C1VP.A00(c1vp);
            }
        }
        return dGWClientA00;
    }

    public DGWClient A01() {
        C1VP c1vp = (C1VP) this.A00.A00.get();
        if (c1vp.A07 == null && c1vp.A06.compareAndSet(false, true)) {
            ((C1VQ) c1vp.A02.A00.get()).A00().execute(new Runnable() { // from class: X.1VU
                public static final String __redex_internal_original_name = "MNSDGWClientBuilder$getDgwClientIfReady$1";

                public C1VU() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C02M.A05("MNSDGWClientProviderGetDGWClient", -721816811);
                        C1VP c1vp2 = c1vp;
                        synchronized (c1vp2.A05) {
                            if (c1vp2.A07 == null) {
                                C1VP.A00(c1vp2);
                            }
                        }
                        C02M.A00(1058725979);
                    } catch (Throwable th) {
                        C02M.A00(417560469);
                        throw th;
                    }
                }
            });
        }
        return c1vp.A07;
    }
}
