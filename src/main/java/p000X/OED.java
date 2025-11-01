package p000X;

/* loaded from: classes9.dex */
public final class OED implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceHelper$1";
    public final /* synthetic */ InterfaceC78153k7 A00;
    public final /* synthetic */ NQ2 A01;
    public final /* synthetic */ Integer A02;

    public OED(InterfaceC78153k7 interfaceC78153k7, NQ2 nq2, Integer num) {
        this.A01 = nq2;
        this.A00 = interfaceC78153k7;
        this.A02 = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.Bki(this.A02);
    }
}
