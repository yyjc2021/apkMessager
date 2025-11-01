package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dhd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28840Dhd implements Runnable {
    public static final String __redex_internal_original_name = "RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1";
    public final /* synthetic */ C79B A00;
    public final /* synthetic */ InterfaceC09530Lf A01;
    public final /* synthetic */ Function2 A02;
    public final /* synthetic */ InterfaceC89104Dm A03;

    public RunnableC28840Dhd(C79B c79b, InterfaceC09530Lf interfaceC09530Lf, Function2 function2, InterfaceC89104Dm interfaceC89104Dm) {
        this.A01 = interfaceC09530Lf;
        this.A03 = interfaceC89104Dm;
        this.A00 = c79b;
        this.A02 = function2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC102924rJ.A00(this.A01.minusKey(C17K.A00), new C22561Ang(this.A02, this.A00, this.A03, null, 6));
        } catch (Throwable th) {
            this.A03.ADx(th);
        }
    }
}
