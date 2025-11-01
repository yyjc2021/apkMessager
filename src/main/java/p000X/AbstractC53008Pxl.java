package p000X;

import com.facebook.media.upload.photo.model.UploadFile;
import java.io.File;

/* renamed from: X.Pxl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53008Pxl {
    public static final String A00(UploadFile uploadFile) {
        C24750yX.A0G(uploadFile, 0);
        String str = uploadFile.A02;
        AnonymousClass001.A0G(str).length();
        File fileA0G = AnonymousClass001.A0G(str);
        if (!fileA0G.exists() || fileA0G.length() <= 0 || !fileA0G.canRead()) {
            String str2 = uploadFile.A00;
            File fileA0G2 = AnonymousClass001.A0G(str2);
            C273418w c273418wA0b = AbstractC93734aB.A0b();
            if (fileA0G2.exists() && fileA0G2.length() > 0 && fileA0G2.canRead() && C18N.A1X(AbstractC93744aC.A0L(c273418wA0b), 36310804582368733L)) {
                str = str2;
            } else {
                String str3 = uploadFile.A01;
                if (str3 != null) {
                    return str3;
                }
            }
        }
        C24750yX.A0C(str);
        return str;
    }
}
