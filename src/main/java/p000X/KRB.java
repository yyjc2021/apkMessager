package p000X;

/* loaded from: classes8.dex */
public final class KRB implements Runnable {
    public static final String __redex_internal_original_name = "FbKeyframesController$1";
    public final /* synthetic */ C55J A00;

    public KRB(C55J c55j) {
        this.A00 = c55j;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6QO c6qo = this.A00.A01;
        if (c6qo != null) {
            c6qo.pause();
        }
    }
}
