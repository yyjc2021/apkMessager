package p000X;

/* loaded from: classes10.dex */
public final class RSI implements Runnable {
    public static final String __redex_internal_original_name = "RenderThread$setOutputRotation$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ HandlerThreadC51365Orl A01;

    public RSI(HandlerThreadC51365Orl handlerThreadC51365Orl, int i) {
        this.A01 = handlerThreadC51365Orl;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A03(this.A00);
    }
}
