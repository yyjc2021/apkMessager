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
public final class KJ2 implements Function {
    public String A00;
    public final FbUserSession A01;
    public final N22 A02;
    public final C40825JUc A03;
    public final /* synthetic */ JTO A04;

    public KJ2(FbUserSession fbUserSession, N22 n22, JTO jto, C40825JUc c40825JUc, String str) {
        this.A04 = jto;
        this.A01 = fbUserSession;
        this.A03 = c40825JUc;
        this.A00 = str;
        this.A02 = n22;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmap = (Bitmap) obj;
        Preconditions.checkNotNull(bitmap);
        JTO jto = this.A04;
        jto.A01.A00();
        String str = this.A00;
        boolean zIsEmpty = str.isEmpty();
        String strA00 = AbstractC50862Ofx.A00(12);
        N22 n22 = this.A02;
        File fileA02 = !zIsEmpty ? n22.A02("orca-image-", strA00, str) : n22.A01("orca-image-", strA00);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA02);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
                fileOutputStream.close();
                return JTO.A00(Uri.fromFile(fileA02), this.A01, jto, this.A03, "image/jpeg");
            } finally {
            }
        } catch (IOException e) {
            jto.A00.DBI("QuickCamPopup", "Probably not enough space to make a temp file");
            Throwables.propagate(e);
            throw C0RU.createAndThrow();
        }
    }
}
