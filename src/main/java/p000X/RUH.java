package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RUH implements Runnable {
    public static final String __redex_internal_original_name = "RenderThread$handleAggregatedSinkParams$1";
    public final /* synthetic */ HandlerThreadC51365Orl A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ List A02;

    public RUH(HandlerThreadC51365Orl handlerThreadC51365Orl, Integer num, List list) {
        this.A00 = handlerThreadC51365Orl;
        this.A01 = num;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HandlerThreadC51365Orl.A00(this.A00, this.A01, this.A02);
    }
}
