package p000X;

import android.content.Context;

/* renamed from: X.42A, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42A {
    public final Context A00;

    public C42A(Context context) {
        this.A00 = context;
    }

    public static boolean A00(C42A c42a) {
        Context context = c42a.A00;
        return (context.getApplicationInfo().targetSdkVersion < 26 && context.checkCallingOrSelfPermission(AnonymousClass000.A00(13)) == 0) || context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
    }
}
