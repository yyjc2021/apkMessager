package p000X;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class GQ4 {
    public static final GQ4 A00 = new GQ4();

    public static final String A00(String str) {
        String str2;
        switch (str.hashCode()) {
            case -1487394660:
                str2 = "image/jpeg";
                break;
            case -1487018032:
                return str.equals("image/webp") ? ".webp" : ".png";
            case -879264467:
                str2 = "image/jpg";
                break;
            default:
                return ".png";
        }
        return str.equals(str2) ? AbstractC50862Ofx.A00(12) : ".png";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:6:0x0025, B:7:0x0029, B:8:0x002c, B:9:0x002e, B:12:0x0039, B:14:0x003f, B:15:0x0042, B:17:0x004a), top: B:26:0x0025, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:6:0x0025, B:7:0x0029, B:8:0x002c, B:9:0x002e, B:12:0x0039, B:14:0x003f, B:15:0x0042, B:17:0x004a), top: B:26:0x0025, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File A01(Bitmap bitmap, String str, String str2, String str3) throws IOException {
        Bitmap.CompressFormat compressFormat;
        String str4;
        C18Q.A0W(bitmap, str, str2);
        File fileA08 = ((L9S) C272118f.A01(131280)).A08(C0RG.A00, AbstractC10760Rg.A0k(str3, "_", str), A00(str2));
        if (fileA08 == null) {
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA08);
            try {
                switch (str2.hashCode()) {
                    case -1487394660:
                        str4 = "image/jpeg";
                        if (!str2.equals(str4)) {
                            compressFormat = Bitmap.CompressFormat.JPEG;
                            break;
                        } else {
                            compressFormat = Bitmap.CompressFormat.PNG;
                            break;
                        }
                    case -1487018032:
                        if (str2.equals("image/webp")) {
                            compressFormat = Bitmap.CompressFormat.WEBP;
                            break;
                        }
                        break;
                    case -879264467:
                        str4 = "image/jpg";
                        if (!str2.equals(str4)) {
                        }
                        break;
                }
                bitmap.compress(compressFormat, 100, fileOutputStream);
                fileOutputStream.close();
                return fileA08;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
