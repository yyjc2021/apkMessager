package p000X;

import android.content.Context;
import android.content.res.Configuration;

/* loaded from: classes8.dex */
public abstract class JBD {
    public static int A00(Context context) {
        Configuration configurationA0A = AbstractC165617oR.A0A(context);
        int i = configurationA0A.screenWidthDp;
        int i2 = configurationA0A.screenHeightDp;
        if (configurationA0A.smallestScreenWidthDp > 600 || i > 600) {
            return 5;
        }
        if (i < 500) {
            return i > 480 ? i2 > 640 ? 4 : 3 : i < 360 ? 2 : 3;
        }
        return 4;
    }
}
