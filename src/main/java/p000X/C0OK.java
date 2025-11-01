package p000X;

import android.content.Context;
import com.facebook.common.build.BuildConstants;
import java.io.File;

/* renamed from: X.0OK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0OK {
    public static volatile Boolean A00;

    public static boolean A01(Context context) {
        if (A00 == null) {
            A00 = Boolean.valueOf(C0w6.A04(context, "mdcd_multiprocess_enable"));
        }
        return A00.booleanValue();
    }

    public static File A00(Context context) {
        File cacheDir = context.getCacheDir();
        C24750yX.A0G(cacheDir, 0);
        File file = new File(new File(cacheDir, "ClassTraces/"), AbstractC10760Rg.A0i("v", "/", BuildConstants.A01()));
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }
}
