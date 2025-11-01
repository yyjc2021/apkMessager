package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public final class RUJ implements Runnable {
    public static final String __redex_internal_original_name = "RenderThread$updateZOrder$1";
    public final /* synthetic */ AbstractC54591RCk A00;
    public final /* synthetic */ HandlerThreadC51365Orl A01;
    public final /* synthetic */ Function0 A02;

    public RUJ(AbstractC54591RCk abstractC54591RCk, HandlerThreadC51365Orl handlerThreadC51365Orl, Function0 function0) {
        this.A01 = handlerThreadC51365Orl;
        this.A00 = abstractC54591RCk;
        this.A02 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A04(this.A00, this.A02);
    }
}
