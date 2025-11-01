package p000X;

import android.graphics.Bitmap;
import java.io.File;

/* renamed from: X.RVo */
/* loaded from: classes10.dex */
public final class RunnableC54981RVo implements Runnable {
    public static final String __redex_internal_original_name = "PhotoCaptureControllerImpl$takePhoto$1$onBitmapReady$1";
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ JU6 A01;
    public final /* synthetic */ InterfaceC55791Rph A02;
    public final /* synthetic */ C52437PnJ A03;
    public final /* synthetic */ InterfaceC55792Rpi A04;
    public final /* synthetic */ C51667OxK A05;
    public final /* synthetic */ File A06;

    public RunnableC54981RVo(Bitmap bitmap, JU6 ju6, InterfaceC55791Rph interfaceC55791Rph, C52437PnJ c52437PnJ, InterfaceC55792Rpi interfaceC55792Rpi, C51667OxK c51667OxK, File file) {
        this.A05 = c51667OxK;
        this.A01 = ju6;
        this.A00 = bitmap;
        this.A03 = c52437PnJ;
        this.A06 = file;
        this.A02 = interfaceC55791Rph;
        this.A04 = interfaceC55792Rpi;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x003a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Bitmap bitmapA00;
        C51667OxK c51667OxK = this.A05;
        Bitmap bitmapA002 = this.A00;
        int i = c51667OxK.A00;
        C52437PnJ c52437PnJ = this.A03;
        File file = this.A06;
        InterfaceC55791Rph interfaceC55791Rph = this.A02;
        InterfaceC55792Rpi interfaceC55792Rpi = this.A04;
        if (Thread.currentThread() == AbstractC36437HSs.A15()) {
            throw AnonymousClass001.A0T("Method handlePreviewPhotoTaken must be invoked on a background thread");
        }
        L6K l6k = c51667OxK.A01;
        C24750yX.A0F(l6k);
        if (((AbstractC51679OxY) l6k).A00 == 1) {
            Boolean bool = true;
            z = bool.equals(null);
        }
        if (i == 0 && !z) {
            C51667OxK.A00(bitmapA002, interfaceC55791Rph, c52437PnJ, interfaceC55792Rpi, c51667OxK, file);
            return;
        }
        if (i != 0) {
            bitmapA002 = AbstractC53946Qjc.A00(bitmapA002, null, i, false);
        }
        if (bitmapA002 == null) {
            C51667OxK.A01(c51667OxK);
            C54138Qq1.A03(interfaceC55791Rph, AnonymousClass001.A0L("Failed to process photo."));
            return;
        }
        if (!z || (bitmapA00 = AbstractC53946Qjc.A00(bitmapA002, null, 0, true)) == null || bitmapA00.equals(bitmapA002)) {
            bitmapA00 = bitmapA002;
        } else {
            bitmapA002.recycle();
        }
        C51667OxK.A00(bitmapA00, interfaceC55791Rph, c52437PnJ, interfaceC55792Rpi, c51667OxK, file);
    }
}
