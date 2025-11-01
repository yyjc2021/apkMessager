package p000X;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.4xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC105624xc {
    public static final String[] A00;

    static {
        int i = Build.VERSION.SDK_INT;
        A00 = i >= 34 ? new String[0] : i >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"} : new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    public static final String[] A00(Context context, String[] strArr) {
        if (Build.VERSION.SDK_INT < 33 || context == null || context.getApplicationInfo().targetSdkVersion < 33) {
            return strArr;
        }
        int length = strArr.length;
        return AbstractC16250gj.A1H(Arrays.copyOf(strArr, length)).contains("android.permission.CAMERA") ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.CAMERA"} : AbstractC16250gj.A1H(Arrays.copyOf(strArr, length)).contains("android.permission.READ_MEDIA_AUDIO") ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"} : new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
    }

    public static final String[] A01(Context context, String[] strArr, boolean z) {
        String[] strArrA00 = A00(context, strArr);
        ArrayList arrayListA0v = AnonymousClass001.A0v(AbstractC16250gj.A1H(Arrays.copyOf(strArrA00, strArrA00.length)));
        if (Build.VERSION.SDK_INT >= 34 && z) {
            arrayListA0v.add(AbstractC22351AkC.A00(0));
        }
        return (String[]) arrayListA0v.toArray(new String[0]);
    }
}
