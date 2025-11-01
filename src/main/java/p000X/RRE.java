package p000X;

/* loaded from: classes10.dex */
public final class RRE implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraFragment$onPreviewFrame$1";
    public final /* synthetic */ C52720PsD A00;
    public final /* synthetic */ C51407Osf A01;

    public RRE(C52720PsD c52720PsD, C51407Osf c51407Osf) {
        this.A01 = c51407Osf;
        this.A00 = c52720PsD;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51407Osf c51407Osf = this.A01;
        C51387OsF c51387OsF = c51407Osf.A04;
        if (c51387OsF == null) {
            C24750yX.A0O("cameraViewWrapper");
            throw C0RU.createAndThrow();
        }
        C52720PsD c52720PsD = this.A00;
        int i = c52720PsD.A03;
        int i2 = c52720PsD.A00;
        c51387OsF.A03 = i;
        c51387OsF.A02 = i2;
        c51387OsF.A01 = c52720PsD.A02;
        c51387OsF.requestLayout();
        c51407Osf.A09 = true;
    }
}
