package p000X;

/* loaded from: classes10.dex */
public final class RSM implements Runnable {
    public static final String __redex_internal_original_name = "FOASignalStore$addListener$1";
    public final /* synthetic */ QXV A00;
    public final /* synthetic */ C52832PuB A01;

    public RSM(QXV qxv, C52832PuB c52832PuB) {
        this.A01 = c52832PuB;
        this.A00 = qxv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A04.add(this.A00);
    }
}
