package p000X;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: X.HYh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36554HYh extends AbstractC08530Ft {
    public static void A06(Activity activity, String[] strArr, int i) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i2 = 0;
        while (true) {
            int length = strArr.length;
            if (i2 >= length) {
                int size = hashSetA0x.size();
                if (size > 0) {
                    if (size == length) {
                        return;
                    }
                    for (int i3 = 0; i3 < length; i3++) {
                        hashSetA0x.contains(Integer.valueOf(i3));
                    }
                }
                activity.requestPermissions(strArr, i);
                return;
            }
            if (TextUtils.isEmpty(strArr[i2])) {
                throw C18O.A0S("Permission request for permissions ", Arrays.toString(strArr), " must not contain null or empty values");
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], AnonymousClass000.A00(6))) {
                AnonymousClass001.A1J(hashSetA0x, i2);
            }
            i2++;
        }
    }

    public static boolean A07(Activity activity, String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            if (TextUtils.equals(AnonymousClass000.A00(6), str)) {
                return false;
            }
            if (i < 32) {
                return i == 31 ? JBJ.A00(activity, str) : activity.shouldShowRequestPermissionRationale(str);
            }
        }
        return AbstractC36560HYn.A00(activity, str);
    }
}
