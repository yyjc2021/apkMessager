package p000X;

/* loaded from: classes5.dex */
public final class AT2 implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$GrootPlayerListenerImpl$onSurfaceDestroyed$1";
    public final /* synthetic */ C1736388x A00;
    public final /* synthetic */ C167327sI A01;

    public AT2(C1736388x c1736388x, C167327sI c167327sI) {
        this.A00 = c1736388x;
        this.A01 = c167327sI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C167327sI c167327sI = this.A00.A00;
        if (c167327sI.ignoreSurfaceDestroy.get()) {
            c167327sI.ignoreSurfaceDestroy.set(false);
            return;
        }
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        if (c50977OhxA0Z != null) {
            c50977OhxA0Z.A16 = EnumC105054wK.A2V;
        }
        C167327sI.A0N(EnumC105054wK.A2V, c167327sI);
    }
}
