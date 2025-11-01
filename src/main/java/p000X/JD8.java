package p000X;

import android.text.TextUtils;
import android.view.View;

/* loaded from: classes8.dex */
public abstract class JD8 {
    @Deprecated
    public static View A00(View view, String str) {
        if (view == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return view.findViewWithTag(str);
    }
}
