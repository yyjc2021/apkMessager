package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.Czt */
/* loaded from: classes6.dex */
public final class C27684Czt {
    public static final File A00(FbUserSession fbUserSession, C2D2 c2d2) throws IOException {
        C24750yX.A0G(fbUserSession, 0);
        File fileA01 = ((N22) C1C7.A05(fbUserSession, 114893)).A01("cropped", ".jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(fileA01);
        Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2);
        if (bitmapA0D != null) {
            bitmapA0D.compress(Bitmap.CompressFormat.JPEG, 30, fileOutputStream);
        }
        fileOutputStream.close();
        c2d2.close();
        return fileA01;
    }
}
