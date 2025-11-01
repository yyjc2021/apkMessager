package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class RSJ implements Runnable {
    public static final String __redex_internal_original_name = "IOLinkPipeline$sendWith$1";
    public final /* synthetic */ C53999QlK A00;
    public final /* synthetic */ Function1 A01;

    public RSJ(C53999QlK c53999QlK, Function1 function1) {
        this.A00 = c53999QlK;
        this.A01 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C53999QlK c53999QlK = this.A00;
            QPz qPz = c53999QlK.A07;
            qPz.A03.set(true);
            if (qPz.A05.get() == qPz.A00) {
                Object obj = qPz.A01;
                synchronized (obj) {
                    obj.notify();
                }
            }
            this.A01.invoke(c53999QlK);
            qPz.A03.set(false);
        } catch (Throwable th) {
            this.A00.A07.A03.set(false);
            throw th;
        }
    }
}
