package p000X;

/* loaded from: classes10.dex */
public final class RUI implements Runnable {
    public static final String __redex_internal_original_name = "RenderThread$handleFrameAvailable$1";
    public final /* synthetic */ AbstractC54591RCk A00;
    public final /* synthetic */ HandlerThreadC51365Orl A01;
    public final /* synthetic */ boolean A02;

    public RUI(AbstractC54591RCk abstractC54591RCk, HandlerThreadC51365Orl handlerThreadC51365Orl, boolean z) {
        this.A01 = handlerThreadC51365Orl;
        this.A00 = abstractC54591RCk;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A05(this.A00, this.A02);
    }
}
