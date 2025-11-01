package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.File;

/* renamed from: X.1Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28891Gs {
    public static final File A00(Context context) {
        String str;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null && (str = applicationInfo.dataDir) != null && str.length() != 0) {
            return new File(str);
        }
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            return cacheDir.getParentFile();
        }
        throw AnonymousClass001.A0P("Path Factory initialised without a valid path");
    }

    public final synchronized C28871Gq A01(Context context) {
        C28871Gq c28871Gq;
        c28871Gq = C28871Gq.A03;
        if (c28871Gq == null) {
            c28871Gq = new C28871Gq(context);
            C28871Gq.A03 = c28871Gq;
        }
        return c28871Gq;
    }
}
