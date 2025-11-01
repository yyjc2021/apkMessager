package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class OB9 implements Runnable {
    public static final String __redex_internal_original_name = "FetchFileExecutor$2";
    public final /* synthetic */ C54642c5 A00;
    public final /* synthetic */ C1I5 A01;

    @NeverInline
    public OB9(C54642c5 c54642c5, C1I5 c1i5) {
        this.A01 = c1i5;
        this.A00 = c54642c5;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1I5 c1i5 = this.A01;
        C54642c5 c54642c5 = this.A00;
        C1I5.A00(c54642c5, c1i5);
        AbstractC54662c7.A00.remove(c54642c5);
    }
}
