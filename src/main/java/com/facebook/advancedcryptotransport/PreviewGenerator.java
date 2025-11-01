package com.facebook.advancedcryptotransport;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import java.io.File;
import java.io.FileOutputStream;
import p000X.AnonymousClass001;
import p000X.C1X5;

/* loaded from: classes2.dex */
public class PreviewGenerator {
    static {
        C1X5.A00();
    }

    public static boolean generatePreviewFromFullVideoContent(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, 1);
        if (bitmapCreateVideoThumbnail == null) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            File fileA0G = AnonymousClass001.A0G(str2);
            fileA0G.createNewFile();
            fileOutputStream = new FileOutputStream(fileA0G);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            bitmapCreateVideoThumbnail.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
            fileOutputStream.flush();
            bitmapCreateVideoThumbnail.recycle();
            try {
                fileOutputStream.close();
            } catch (Exception unused2) {
            }
            return true;
        } catch (Exception unused3) {
            fileOutputStream2 = fileOutputStream;
            bitmapCreateVideoThumbnail.recycle();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused4) {
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            bitmapCreateVideoThumbnail.recycle();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused5) {
                }
            }
            throw th;
        }
    }
}
