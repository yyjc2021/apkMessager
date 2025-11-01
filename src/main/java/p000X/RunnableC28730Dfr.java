package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;

/* renamed from: X.Dfr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28730Dfr implements Runnable {
    public static final String __redex_internal_original_name = "HighlightsTabTamImageHelper$processImagesForXMA$2";
    public final /* synthetic */ SettableFuture A00;
    public final /* synthetic */ HashMap A01;

    public RunnableC28730Dfr(SettableFuture settableFuture, HashMap map) {
        this.A00 = settableFuture;
        this.A01 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.set(this.A01);
    }
}
