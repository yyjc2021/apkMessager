package p000X;

/* loaded from: classes11.dex */
public final class Tw4 implements Runnable {
    public static final String __redex_internal_original_name = "PutEffect$1";
    public final /* synthetic */ U8b A00;
    public final /* synthetic */ TEd A01;
    public final /* synthetic */ C59331TmP A02;

    public Tw4(U8b u8b, TEd tEd, C59331TmP c59331TmP) {
        this.A02 = c59331TmP;
        this.A01 = tEd;
        this.A00 = u8b;
    }

    @Override // java.lang.Runnable
    public void run() {
        TEd tEd = this.A01;
        tEd.A00.A01.AOu(this.A02.A00);
        this.A00.C2c(null);
    }
}
