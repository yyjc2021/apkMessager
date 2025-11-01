package p000X;

/* loaded from: classes10.dex */
public final class RSH implements Runnable {
    public static final String __redex_internal_original_name = "RenderThread$removeInput$1";
    public final /* synthetic */ AbstractC54591RCk A00;
    public final /* synthetic */ HandlerThreadC51365Orl A01;

    public RSH(AbstractC54591RCk abstractC54591RCk, HandlerThreadC51365Orl handlerThreadC51365Orl) {
        this.A01 = handlerThreadC51365Orl;
        this.A00 = abstractC54591RCk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HandlerThreadC51365Orl handlerThreadC51365Orl = this.A01;
        AbstractC54591RCk abstractC54591RCk = this.A00;
        if (AbstractC165637oT.A1W(handlerThreadC51365Orl.getLooper())) {
            handlerThreadC51365Orl.A06.remove(abstractC54591RCk);
        } else {
            handlerThreadC51365Orl.A01().post(new RSH(abstractC54591RCk, handlerThreadC51365Orl));
        }
    }
}
