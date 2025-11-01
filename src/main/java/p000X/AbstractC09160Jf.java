package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;

/* renamed from: X.0Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09160Jf {
    @Deprecated
    public static Fragment A00(Context context, String str) {
        return Fragment.instantiate(context, str, null);
    }

    public abstract View A01(int i);

    public abstract boolean A02();
}
