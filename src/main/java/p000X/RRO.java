package p000X;

import com.facebook.stash.core.Stash;

/* loaded from: classes10.dex */
public final class RRO implements Runnable {
    public static final String __redex_internal_original_name = "CacheInstrumentationEventHandler$removeKeyFromCache$1";
    public final /* synthetic */ C111215Jj A00;
    public final /* synthetic */ String A01;

    public RRO(C111215Jj c111215Jj, String str) {
        this.A00 = c111215Jj;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Stash stash;
        C0M4 c0m4 = this.A00.A01;
        if (c0m4 == null || (stash = (Stash) c0m4.get()) == null) {
            return;
        }
        stash.remove(this.A01);
    }
}
