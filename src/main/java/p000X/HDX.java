package p000X;

import com.facebook.fxcal.upsell.common.FxFbAppBackgroundedNativeAuthLoggingUtil;

/* loaded from: classes7.dex */
public final class HDX implements Runnable {
    public static final String __redex_internal_original_name = "FxFbAppBackgroundedNativeAuthLoggingUtil$coldStartInit$1";
    public final /* synthetic */ FxFbAppBackgroundedNativeAuthLoggingUtil A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;

    public HDX(FxFbAppBackgroundedNativeAuthLoggingUtil fxFbAppBackgroundedNativeAuthLoggingUtil, C273418w c273418w, C273418w c273418w2) {
        this.A00 = fxFbAppBackgroundedNativeAuthLoggingUtil;
        this.A02 = c273418w;
        this.A01 = c273418w2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((GRZ) C273418w.A0D(this.A02)).A04(C273418w.A05(this.A01), this.A00.A00);
    }
}
