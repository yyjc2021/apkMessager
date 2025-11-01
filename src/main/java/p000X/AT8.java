package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AT8 implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerObserversManager$postUpdate$1";
    public final /* synthetic */ C89L A00;
    public final /* synthetic */ Function1 A01;

    public AT8(C89L c89l, Function1 function1) {
        this.A00 = c89l;
        this.A01 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C89L.A00(this.A00, this.A01);
    }
}
