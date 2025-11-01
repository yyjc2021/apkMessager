package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.D2c */
/* loaded from: classes6.dex */
public final class C27741D2c {
    public final C273418w A00 = C273518x.A00(32821);

    public static final Uri A00(FbUserSession fbUserSession, C2D2 c2d2) throws IOException {
        Bitmap bitmapA0D;
        File fileA01 = ((N22) C1C7.A05(fbUserSession, 114893)).A01("cropped", ".jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(fileA01);
        if (c2d2 != null && (bitmapA0D = AbstractC22353AkE.A0D(c2d2)) != null) {
            bitmapA0D.compress(Bitmap.CompressFormat.JPEG, 30, fileOutputStream);
        }
        fileOutputStream.close();
        if (c2d2 != null) {
            c2d2.close();
        }
        Uri uriFromFile = Uri.fromFile(fileA01);
        C24750yX.A0C(uriFromFile);
        return uriFromFile;
    }
}
