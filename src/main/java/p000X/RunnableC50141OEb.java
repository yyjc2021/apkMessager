package p000X;

import android.content.Context;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.OEb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50141OEb implements Runnable {
    public static final String __redex_internal_original_name = "MediaFileDownloader$downloadMedia$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C48683NKe A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;

    public RunnableC50141OEb(Context context, C48683NKe c48683NKe, SettableFuture settableFuture, String str) {
        this.A02 = settableFuture;
        this.A01 = c48683NKe;
        this.A03 = str;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.set(C48683NKe.A00(this.A00, this.A01, this.A03));
    }
}
