package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* renamed from: X.9kJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203169kJ {
    public static final Uri A00(Context context, String str) {
        C24750yX.A0G(context, 0);
        Uri uriA04 = null;
        if (str == null) {
            return null;
        }
        String path = context.getCacheDir().getPath();
        C24750yX.A0C(path);
        if (AbstractC18130li.A0V(str, path, false)) {
            return Uri.fromFile(new File(str));
        }
        try {
            uriA04 = C0C4.A04(str);
            return uriA04;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return uriA04;
        }
    }
}
