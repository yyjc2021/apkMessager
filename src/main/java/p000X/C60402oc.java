package p000X;

import android.content.Context;

/* renamed from: X.2oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60402oc {
    public static C60412od A00;

    public static final synchronized C60412od A00(Context context) {
        C60412od c60412od;
        c60412od = A00;
        if (c60412od == null) {
            c60412od = new C60412od(context);
            A00 = c60412od;
        }
        return c60412od;
    }
}
