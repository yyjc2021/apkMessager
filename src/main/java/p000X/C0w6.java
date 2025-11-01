package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0w6, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0w6 {
    public static int A00(Context context, String str, int i) {
        C0w9 c0w9 = new C0w9();
        c0w9.A00 = context;
        return AbstractC23830wA.A00(c0w9, str, i);
    }

    public static void A01(Context context, String str, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C0w9 c0w9;
        if (context == null) {
            c0w9 = null;
        } else {
            c0w9 = new C0w9();
            c0w9.A00 = context;
        }
        AbstractC23830wA.A03(c0w9, str, i);
    }

    @Deprecated
    public static void A02(Context context, String str, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C0w9 c0w9 = new C0w9();
        c0w9.A00 = context;
        AbstractC23830wA.A03(c0w9, str, z ? 1 : 0);
    }

    public static boolean A03(Context context, String str) {
        C0w9 c0w9 = new C0w9();
        c0w9.A00 = context;
        try {
            return AbstractC23830wA.A00(c0w9, str, 0) == 1;
        } finally {
            AbstractC23830wA.A02(c0w9, str);
        }
    }

    @Deprecated
    public static boolean A04(Context context, String str) {
        C0w9 c0w9 = new C0w9();
        c0w9.A00 = context;
        return AbstractC23830wA.A00(c0w9, str, 0) == 1;
    }

    public static boolean A05(ApplicationInfo applicationInfo, String str, boolean z) {
        C0w8 c0w8 = new C0w8();
        c0w8.A00 = applicationInfo;
        try {
            return AbstractC23830wA.A00(c0w8, str, z ? 1 : 0) == 1;
        } finally {
            AbstractC23830wA.A02(c0w8, str);
        }
    }
}
