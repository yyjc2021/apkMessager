package p000X;

/* loaded from: classes10.dex */
public final class RQ6 implements Runnable {
    public static final String __redex_internal_original_name = "CaptureProcessingCoordinator$17";
    public final /* synthetic */ C54352R1z A00;
    public final /* synthetic */ C52586Ppt A01;

    public RQ6(C54352R1z c54352R1z, C52586Ppt c52586Ppt) {
        this.A00 = c54352R1z;
        this.A01 = c52586Ppt;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54352R1z c54352R1z = this.A00;
        C174648Di c174648Di = c54352R1z.A03;
        if (c174648Di != null) {
            C8D2.A05(c174648Di.A00);
            c54352R1z.A03 = null;
        }
    }
}
