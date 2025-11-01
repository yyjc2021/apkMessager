package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public abstract class GM2 {
    public static final String A00(Bitmap.CompressFormat compressFormat, Bitmap bitmap, C37781kC c37781kC, int i) {
        C24750yX.A0G(c37781kC, 1);
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, i, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray != null) {
            return (String) c37781kC.A0B(byteArray).get();
        }
        return null;
    }

    public static final String A01(Uri uri, C37781kC c37781kC) {
        String path;
        C24750yX.A0G(c37781kC, 1);
        if (uri != null && (path = uri.getPath()) != null && AnonymousClass001.A1V(path)) {
            String strA00 = AbstractC156077Tt.A00(path);
            if (strA00.startsWith("image/") || strA00.startsWith("video/") || strA00.startsWith("audio/") || "application/pdf".equals(strA00)) {
                return (String) c37781kC.A07(path).get();
            }
        }
        return null;
    }

    public static final String A02(Uri uri, C37781kC c37781kC) {
        String path;
        C24750yX.A0G(c37781kC, 1);
        if (uri != null && (path = uri.getPath()) != null) {
            if (!AnonymousClass001.A1V(path)) {
                throw C18O.A0W("Can't send message for file that does not exist ", uri.getPath());
            }
            String strA00 = AbstractC156077Tt.A00(path);
            if (strA00.startsWith("image/") || strA00.startsWith("video/") || strA00.startsWith("audio/") || "application/pdf".equals(strA00)) {
                return (String) ECF.A1D(c37781kC.A07(path));
            }
        }
        return "";
    }
}
