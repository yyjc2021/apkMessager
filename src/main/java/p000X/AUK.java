package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AUK implements Runnable {
    public static final String __redex_internal_original_name = "PrefetchMiddleware$handleAction$preFetchRunnable$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ ImmutableList A02;

    public AUK(Context context, C273418w c273418w, ImmutableList immutableList) {
        this.A00 = context;
        this.A02 = immutableList;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C21S c21s = (C21S) C273418w.A0D(this.A01);
        Context context = this.A00;
        C24750yX.A0F(context);
        ImmutableList immutableList = this.A02;
        C24750yX.A0F(immutableList);
        c21s.A01(context, immutableList);
    }
}
