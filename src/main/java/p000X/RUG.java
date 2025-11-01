package p000X;

import com.meta.wearable.warp.core.utils.logging.WarpLog;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class RUG implements Runnable {
    public static final String __redex_internal_original_name = "RenderThread$addInput$2$1";
    public final /* synthetic */ HandlerThreadC51365Orl A00;
    public final /* synthetic */ Function1 A01;
    public final /* synthetic */ InterfaceC89104Dm A02;

    public RUG(HandlerThreadC51365Orl handlerThreadC51365Orl, Function1 function1, InterfaceC89104Dm interfaceC89104Dm) {
        this.A01 = function1;
        this.A00 = handlerThreadC51365Orl;
        this.A02 = interfaceC89104Dm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1 = this.A01;
        HandlerThreadC51365Orl handlerThreadC51365Orl = this.A00;
        Object objInvoke = function1.invoke(handlerThreadC51365Orl.A02);
        if (!handlerThreadC51365Orl.A06.add(objInvoke)) {
            WarpLog.Companion.m481e(handlerThreadC51365Orl.A04, "Failed to add input!", new String[0]);
        }
        this.A02.CsZ(new C22611AoV(objInvoke, 4), objInvoke);
    }
}
