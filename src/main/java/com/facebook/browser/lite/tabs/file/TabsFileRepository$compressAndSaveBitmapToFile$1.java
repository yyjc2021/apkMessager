package com.facebook.browser.lite.tabs.file;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC11090Sv;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18960nH;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.browser.lite.tabs.file.TabsFileRepository$compressAndSaveBitmapToFile$1", m489f = "TabsFileRepository.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class TabsFileRepository$compressAndSaveBitmapToFile$1 extends C0NU implements Function2 {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ File $file;
    public final /* synthetic */ Bitmap.CompressFormat $format;
    public final /* synthetic */ float $scale;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabsFileRepository$compressAndSaveBitmapToFile$1(Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file, InterfaceC09350Kg interfaceC09350Kg, float f) {
        super(2, interfaceC09350Kg);
        this.$bitmap = bitmap;
        this.$scale = f;
        this.$file = file;
        this.$format = compressFormat;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Bitmap bitmap = this.$bitmap;
        float f = this.$scale;
        return new TabsFileRepository$compressAndSaveBitmapToFile$1(this.$format, bitmap, this.$file, interfaceC09350Kg, f);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((TabsFileRepository$compressAndSaveBitmapToFile$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078 A[EXC_TOP_SPLITTER, PHI: r5
      0x0078: PHI (r5v9 java.io.FileOutputStream) = (r5v7 java.io.FileOutputStream), (r5v10 java.io.FileOutputStream) binds: [B:27:0x0076, B:7:0x004d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.graphics.Bitmap, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        FileOutputStream fileOutputStream;
        Bitmap bitmap;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        int iRint = (int) Math.rint(this.$bitmap.getWidth() * this.$scale);
        int iRint2 = (int) Math.rint(this.$bitmap.getHeight() * this.$scale);
        ?? CreateScaledBitmap = 0;
        CreateScaledBitmap = 0;
        CreateScaledBitmap = 0;
        CreateScaledBitmap = 0;
        CreateScaledBitmap = 0;
        CreateScaledBitmap = 0;
        try {
            try {
                fileOutputStream = new FileOutputStream(this.$file.getCanonicalPath());
            } catch (FileNotFoundException e) {
                e = e;
                fileOutputStream = null;
            } catch (IOException e2) {
                e = e2;
                fileOutputStream = null;
            } catch (CancellationException e3) {
                e = e3;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                }
                if (0 != 0) {
                }
            }
            try {
                Bitmap bitmap2 = this.$bitmap;
                AbstractC11090Sv.A00(bitmap2);
                CreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, iRint, iRint2, true);
                CreateScaledBitmap.compress(this.$format, 50, fileOutputStream);
                fileOutputStream.flush();
                CreateScaledBitmap.recycle();
            } catch (FileNotFoundException e4) {
                e = e4;
                C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "File not found", e);
                bitmap = CreateScaledBitmap;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                return C0Es.A00;
            } catch (IOException e5) {
                e = e5;
                C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "Error saving image", e);
                bitmap = CreateScaledBitmap;
                if (bitmap != null) {
                }
                if (fileOutputStream != null) {
                }
                return C0Es.A00;
            } catch (CancellationException e6) {
                e = e6;
                C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "Operation cancelled", e);
                bitmap = CreateScaledBitmap;
                if (bitmap != null) {
                }
                if (fileOutputStream != null) {
                }
                return C0Es.A00;
            }
            try {
                fileOutputStream.close();
            } catch (IOException e7) {
                C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "Error closing output stream", e7);
            }
            return C0Es.A00;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                CreateScaledBitmap.recycle();
            }
            if (0 != 0) {
                throw th;
            }
            try {
                CreateScaledBitmap.close();
                throw th;
            } catch (IOException e8) {
                C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "Error closing output stream", e8);
                throw th;
            }
        }
    }
}
