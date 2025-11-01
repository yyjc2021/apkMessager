package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public final class NKH {
    public static final A4k A00 = new A4k();

    public static final String A00(Context context, Uri uri) {
        C24750yX.A0G(context, 1);
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            byte[] bArr = new byte[inputStreamOpenInputStream.available()];
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                C24750yX.A0C(messageDigest);
                while (true) {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i <= 0) {
                        return AbstractC44811L6q.A0n(messageDigest.digest(), 2);
                    }
                    messageDigest.update(bArr, 0, i);
                }
            } catch (NoSuchAlgorithmException e) {
                throw AnonymousClass001.A0J(e);
            }
        } catch (IOException e2) {
            C18960nH.A0H(AbstractC93724aA.A00(117), "Error creating hash", e2);
            return null;
        }
    }
}
