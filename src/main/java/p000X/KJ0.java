package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class KJ0 implements Function {
    public final FbUserSession A00;
    public final N22 A01;
    public final C40825JUc A02;
    public final /* synthetic */ JTO A03;

    public KJ0(FbUserSession fbUserSession, N22 n22, JTO jto, C40825JUc c40825JUc) {
        this.A03 = jto;
        this.A02 = c40825JUc;
        this.A01 = n22;
        this.A00 = fbUserSession;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmap = (Bitmap) obj;
        Preconditions.checkNotNull(bitmap);
        JTO jto = this.A03;
        jto.A01.A00();
        File fileA01 = this.A01.A01("orca-image-", ".jpg");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA01);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
                fileOutputStream.close();
                return JTO.A00(Uri.fromFile(fileA01), this.A00, jto, this.A02, "image/jpeg");
            } finally {
            }
        } catch (IOException e) {
            jto.A00.DBI("QuickCamPopup", "Probably not enough space to make a temp file");
            Throwables.propagate(e);
            throw C0RU.createAndThrow();
        }
    }
}
