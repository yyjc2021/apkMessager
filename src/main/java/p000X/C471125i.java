package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.inject.FbInjector;

/* renamed from: X.25i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C471125i {
    public final C18U A00 = FbInjector.A00;

    public final boolean A00() {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        Context context = FbInjector.A02;
        C24750yX.A0C(context);
        return context.getApplicationInfo().targetSdkVersion >= 33;
    }
}
