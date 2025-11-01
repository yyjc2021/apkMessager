package p000X;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* renamed from: X.1pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC40451pf {
    public static final String A00(Context context) throws IOException {
        C24750yX.A0G(context, 0);
        try {
            File parentFile = context.getFilesDir().getParentFile();
            if (parentFile == null) {
                return null;
            }
            String canonicalPath = parentFile.getCanonicalPath();
            if (canonicalPath != null) {
                return AbstractC10760Rg.A0Z(canonicalPath, "/databases/");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
