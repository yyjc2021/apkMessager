package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Or */
/* loaded from: classes.dex */
public abstract class AbstractC10200Or {
    public static ComponentName A00(Context context, Intent intent) {
        return C09a.A00().A05().A0E(context, intent);
    }

    public static void A01(Context context, Intent intent) {
        C09a.A00().A09().A0B(context, intent);
    }

    @Deprecated
    public static void A02(Context context, Intent intent) {
        C09a.A00().A0A().A0B(context, intent);
    }

    public static void A03(Context context, Intent intent, Bundle bundle) {
        C09a.A00().A05().A0K(context, intent, bundle);
    }

    public static void A04(Intent intent, Fragment fragment, int i) {
        C09a.A00().A05().A0D(intent, fragment, i);
    }

    public static void A05(Intent intent, Fragment fragment, int i) {
        C09a.A00().A06().A0D(intent, fragment, i);
    }

    @NeverInline
    public static boolean A06(Activity activity, Intent intent, int i) {
        return C09a.A00().A05().A0A(activity, intent, i);
    }

    public static boolean A07(Activity activity, Intent intent, int i) {
        return C09a.A00().A06().A0A(activity, intent, i);
    }

    public static boolean A08(Context context, Intent intent) {
        return C09a.A00().A0C().A0B(context, intent);
    }

    @NeverInline
    public static boolean A09(Context context, Intent intent) {
        return C09a.A00().A05().A0B(context, intent);
    }

    public static boolean A0A(Context context, Intent intent) {
        return C09a.A00().A0E().A0B(context, intent);
    }

    @NeverInline
    public static boolean A0B(Context context, Intent intent) {
        return C09a.A00().A06().A0B(context, intent);
    }
}
