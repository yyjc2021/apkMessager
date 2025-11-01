package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public abstract class GLz {
    public static void A00(Context context, C62112rg c62112rg) {
        c62112rg.A5N(AbstractC165597oP.A00(580), Boolean.valueOf(A02(context)));
    }

    @NeverInline
    public static boolean A01(Context context) {
        if (context.getPackageManager() == null) {
            return false;
        }
        return new C60002nv(context, context.getPackageManager()).A01(16);
    }

    @NeverInline
    public static boolean A02(Context context) {
        C60152oA c60152oAA00 = new C60002nv(context, context.getPackageManager()).A00();
        return c60152oAA00.A06 && c60152oAA00.A05;
    }
}
