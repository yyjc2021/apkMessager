package p000X;

import android.net.Uri;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public abstract class GHH {
    public static final Pattern A00 = Pattern.compile("^/world/\\d+/?$");

    public static final boolean A00(Uri uri) {
        if (uri == null || !C24750yX.areEqual(uri.getHost(), AbstractC93724aA.A00(363))) {
            return false;
        }
        Pattern pattern = A00;
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        return C18O.A1V(path, pattern);
    }
}
