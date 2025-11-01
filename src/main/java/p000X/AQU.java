package p000X;

import androidx.lifecycle.LiveData;

/* loaded from: classes5.dex */
public final class AQU implements Runnable {
    public static final String __redex_internal_original_name = "SecretConversationOpenThreadBannerDataSource$requestFetch$1";
    public final /* synthetic */ C171167ys A00;

    public AQU(C171167ys c171167ys) {
        this.A00 = c171167ys;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C171167ys c171167ys = this.A00;
        AnonymousClass289 anonymousClass289 = C171167ys.A0G;
        LiveData liveDataAU8 = ((E9N) C273418w.A0D(c171167ys.A09)).AU8(c171167ys.A01, c171167ys.A0B);
        liveDataAU8.observeForever(new C48897Nct(c171167ys, liveDataAU8, 3));
    }
}
