package p000X;

import android.content.Context;

/* renamed from: X.2GR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2GR {
    public final int A00(Context context) {
        return ((context.getApplicationInfo().flags & 4194304) == 0 || context.getResources().getConfiguration().getLayoutDirection() != 1) ? 0 : 1;
    }
}
