package p000X;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public final class RW8 implements Runnable {
    public static final String __redex_internal_original_name = "PhotoCaptureControllerImpl$takePhoto$photoCaptureCallback$1$onPhotoTaken$processPhotoRunnable$1";
    public final /* synthetic */ InterfaceC55791Rph A00;
    public final /* synthetic */ QHF A01;
    public final /* synthetic */ C51667OxK A02;
    public final /* synthetic */ C53992Qki A03;
    public final /* synthetic */ C53732QZv A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public RW8(InterfaceC55791Rph interfaceC55791Rph, QHF qhf, C51667OxK c51667OxK, C53992Qki c53992Qki, C53732QZv c53732QZv, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A02 = c51667OxK;
        this.A04 = c53732QZv;
        this.A03 = c53992Qki;
        this.A06 = z;
        this.A08 = z2;
        this.A00 = interfaceC55791Rph;
        this.A01 = qhf;
        this.A05 = z3;
        this.A07 = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51667OxK c51667OxK = this.A02;
        C53732QZv c53732QZv = this.A04;
        Object objA01 = c53732QZv.A01(C53732QZv.A0a);
        C24750yX.A0F(objA01);
        byte[] bArr = (byte[]) objA01;
        C53992Qki c53992Qki = this.A03;
        boolean z = this.A06;
        boolean z2 = this.A08;
        InterfaceC55791Rph interfaceC55791Rph = this.A00;
        QHF qhf = this.A01;
        if (Thread.currentThread() == AbstractC36437HSs.A15()) {
            throw AnonymousClass001.A0T("Method handleNativePhotoTakenOnBackground must be invoked on a background thread");
        }
        C53992Qki c53992Qki2 = z2 ? c53992Qki : null;
        if (AbstractC53946Qjc.A03()) {
            throw AnonymousClass001.A0T("Method processJpegToBitmap must be invoked on a background thread");
        }
        Bitmap bitmapA01 = AbstractC53946Qjc.A01(c53992Qki2, c53992Qki, bArr, z);
        if (bitmapA01 != null) {
            C52437PnJ c52437PnJA00 = AbstractC53609QSh.A00(c53732QZv);
            C51667OxK.A01(c51667OxK);
            C54138Qq1.A01(bitmapA01, interfaceC55791Rph, c52437PnJA00, qhf);
        } else {
            C51667OxK.A01(c51667OxK);
            C54138Qq1.A03(interfaceC55791Rph, AnonymousClass001.A0T("Failed to generate photo bitmap."));
        }
        InterfaceC56152Rwr interfaceC56152Rwr = c51667OxK.A03;
        if (interfaceC56152Rwr != null && this.A05 && this.A07) {
            interfaceC56152Rwr.D3P(true);
        }
    }
}
