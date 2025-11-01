package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: X.LBb */
/* loaded from: classes9.dex */
public abstract class AbstractC44900LBb {
    @NeverInline
    public static final Uri A00(Uri uri) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        C24750yX.A0G(uri, 0);
        String strA00 = C44899LBa.A00(new LBc(uri), C44899LBa.A01);
        return strA00 != null ? AbstractC93734aB.A0F(strA00) : uri;
    }

    @NeverInline
    public static final Uri A01(Uri uri, boolean z) {
        C24750yX.A0G(uri, 0);
        C44899LBa c44899LBa = C44899LBa.A01;
        String strA01 = C44899LBa.A01(new LBc(uri), z);
        return strA01 != null ? AbstractC93734aB.A0F(strA01) : uri;
    }
}
