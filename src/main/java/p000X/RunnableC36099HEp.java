package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.HEp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36099HEp implements Runnable {
    public static final String __redex_internal_original_name = "FetchStickerCoordinator$fetchSticker$fetchStickerRunnable$1";
    public final /* synthetic */ C143066mV A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ Runnable A02;
    public final /* synthetic */ String A03;

    public RunnableC36099HEp(C143066mV c143066mV, SettableFuture settableFuture, Runnable runnable, String str) {
        this.A00 = c143066mV;
        this.A03 = str;
        this.A01 = settableFuture;
        this.A02 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C143066mV c143066mV = this.A00;
        String str = this.A03;
        SettableFuture settableFuture = this.A01;
        C24750yX.A0F(settableFuture);
        C143066mV.A00(c143066mV, settableFuture, this.A02, str);
    }
}
