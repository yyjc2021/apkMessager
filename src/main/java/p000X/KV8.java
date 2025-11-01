package p000X;

import com.facebook.rsys.netobject.gen.NetObjectSession;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KV8 implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$ensureSessionInit$1";
    public final /* synthetic */ NetObjectSession A00;
    public final /* synthetic */ Function1 A01;

    public KV8(NetObjectSession netObjectSession, Function1 function1) {
        this.A01 = function1;
        this.A00 = netObjectSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1 = this.A01;
        if (function1 != null) {
            function1.invoke(this.A00);
        }
    }
}
