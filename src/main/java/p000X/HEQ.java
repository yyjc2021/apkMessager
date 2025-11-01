package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HEQ implements Runnable {
    public static final String __redex_internal_original_name = "ThreadOpeningHelper$openThreadViewForUser$1$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ C1289265n A01;
    public final /* synthetic */ String A02;

    public HEQ(ThreadKey threadKey, C1289265n c1289265n, String str) {
        this.A01 = c1289265n;
        this.A00 = threadKey;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A06(this.A00, this.A02);
    }
}
