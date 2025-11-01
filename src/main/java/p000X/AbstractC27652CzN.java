package p000X;

import android.content.Intent;
import android.os.Build;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.CzN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27652CzN {
    @NeverInline
    public static Object A00(Intent intent, Class cls, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC27810D5l.A01(intent, cls, str);
        }
        Parcelable parcelableExtra = intent.getParcelableExtra(str);
        if (cls.isInstance(parcelableExtra)) {
            return parcelableExtra;
        }
        return null;
    }

    public static ArrayList A01(Intent intent, Class cls, String str) {
        return Build.VERSION.SDK_INT >= 34 ? AbstractC27810D5l.A02(intent, cls, str) : intent.getParcelableArrayListExtra(str);
    }
}
