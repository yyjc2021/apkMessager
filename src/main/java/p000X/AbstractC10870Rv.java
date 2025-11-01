package p000X;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* renamed from: X.0Rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC10870Rv {
    public static final String A00(InterfaceC10890Ry interfaceC10890Ry) {
        if (interfaceC10890Ry instanceof C0S0) {
            return "image/*";
        }
        if (interfaceC10890Ry instanceof C0Rz) {
            return null;
        }
        throw new C0zg();
    }

    public static final boolean A01() {
        int i = Build.VERSION.SDK_INT;
        return i >= 33 || (i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2);
    }
}
