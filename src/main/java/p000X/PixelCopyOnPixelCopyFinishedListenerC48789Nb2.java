package p000X;

import android.graphics.Bitmap;
import android.os.HandlerThread;
import android.view.PixelCopy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: X.Nb2 */
/* loaded from: classes9.dex */
public final class PixelCopyOnPixelCopyFinishedListenerC48789Nb2 implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: $t */
    public final int f2824$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public PixelCopyOnPixelCopyFinishedListenerC48789Nb2(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2824$t = i;
        this.A00 = obj4;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        if (this.f2824$t != 0) {
            ((HandlerThread) this.A03).quitSafely();
            InterfaceC50484OUw interfaceC50484OUw = (InterfaceC50484OUw) this.A02;
            if (i != 0) {
                C46447M1v.A08(interfaceC50484OUw, ((C47985Mra) this.A00).A01);
                return;
            }
            C49823O0b c49823O0b = (C49823O0b) interfaceC50484OUw;
            c49823O0b.A01.A00.A01(c49823O0b.A02, this.A01);
            c49823O0b.A03.countDown();
            return;
        }
        final LV0 lv0 = (LV0) this.A00;
        final MUF muf = (MUF) this.A01;
        final Bitmap bitmap = (Bitmap) this.A02;
        final Integer num = (Integer) this.A03;
        if (i != 0) {
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            LV0.A01(lv0);
            return;
        }
        Executor executorNewSingleThreadExecutor = lv0.A0E;
        if (executorNewSingleThreadExecutor == null) {
            executorNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC44817L6y(3));
            lv0.A0E = executorNewSingleThreadExecutor;
        }
        executorNewSingleThreadExecutor.execute(new Runnable() { // from class: X.OEZ
            public static final String __redex_internal_original_name = "IntegrityLoggingController$$ExternalSyntheticLambda0";

            /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() throws Throwable {
                FileOutputStream fileOutputStreamA0b;
                LV0 lv02 = lv0;
                MUF muf2 = muf;
                Bitmap bitmap2 = bitmap;
                Integer num2 = num;
                try {
                    File fileA0F = AnonymousClass001.A0F(muf2.A02.getFilesDir(), "iab_integrity_screenshot.jpg");
                    lv02.A03 = fileA0F;
                    if (fileA0F.exists()) {
                        lv02.A03.delete();
                    }
                    fileOutputStreamA0b = AbstractC44810L6p.A0b(lv02.A03);
                } catch (IOException | Exception unused) {
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bitmap2.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStreamA0b);
                    fileOutputStreamA0b.flush();
                    C48214Mw3 c48214Mw3 = lv02.A01;
                    c48214Mw3.A0B = lv02.A03.getCanonicalPath();
                    c48214Mw3.A03 = num2;
                    try {
                        fileOutputStreamA0b.close();
                    } catch (IOException unused2) {
                    }
                } catch (Exception unused3) {
                    fileOutputStreamA0b.close();
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                    }
                    LV0.A01(lv02);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        fileOutputStreamA0b.close();
                    } catch (IOException unused4) {
                    }
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    LV0.A01(lv02);
                    throw th;
                }
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                LV0.A01(lv02);
            }
        });
    }
}
