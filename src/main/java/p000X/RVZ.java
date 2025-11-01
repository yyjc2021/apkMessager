package p000X;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class RVZ implements Runnable {
    public static final String __redex_internal_original_name = "PhotoCaptureControllerImpl$getTriggerFileProcessingListener$processFileRunnable$1";
    public final /* synthetic */ InterfaceC55792Rpi A00;
    public final /* synthetic */ C53992Qki A01;
    public final /* synthetic */ File A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ byte[] A05;

    public RVZ(InterfaceC55792Rpi interfaceC55792Rpi, C53992Qki c53992Qki, File file, byte[] bArr, boolean z, boolean z2) {
        this.A03 = z;
        this.A05 = bArr;
        this.A02 = file;
        this.A01 = c53992Qki;
        this.A04 = z2;
        this.A00 = interfaceC55792Rpi;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        File file;
        Exception e;
        boolean z = this.A03;
        byte[] bArr = this.A05;
        if (z) {
            C24750yX.A0F(bArr);
            file = this.A02;
            if (AbstractC53946Qjc.A03()) {
                throw AnonymousClass001.A0T("Method processJpegToJpegFile must be invoked on a background thread");
            }
            e = null;
            try {
                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
                try {
                    fileOutputStreamA0b.write(bArr, 0, bArr.length);
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th) {
                    try {
                        fileOutputStreamA0b.close();
                        throw th;
                    } catch (IOException unused) {
                        throw th;
                    }
                }
                try {
                    fileOutputStreamA0b.close();
                } catch (IOException unused2) {
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            C24750yX.A0F(bArr);
            C53992Qki c53992Qki = this.A01;
            boolean z2 = this.A04;
            file = this.A02;
            if (AbstractC53946Qjc.A03()) {
                throw AnonymousClass001.A0T("Method processJpegToBitmapFile must be invoked on a background thread");
            }
            Bitmap bitmapA01 = AbstractC53946Qjc.A01(null, c53992Qki, bArr, z2);
            e = bitmapA01 == null ? AnonymousClass001.A0T("Failed to generate bitmap.") : AbstractC53946Qjc.A02(bitmapA01, file);
        }
        C54138Qq1.A04(this.A00, file, e);
    }
}
