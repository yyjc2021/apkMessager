package com.facebook.common.jit.common;

import android.app.Application;
import android.content.pm.PackageManager;
import android.text.SpannedString;
import com.facebook.common.dextricks.Constants;
import p000X.C14280dL;

/* loaded from: classes.dex */
public final class JitDisabledChecker {
    public static final JitDisabledChecker INSTANCE = new JitDisabledChecker();
    public static final boolean VM_SAFE_MODE_ENABLED;
    public static final boolean sIsJitDisabled;

    static {
        Application applicationA00 = C14280dL.A00();
        boolean z = false;
        try {
            if (applicationA00.getPackageManager() != null) {
                if ((applicationA00.getPackageManager().getApplicationInfo(applicationA00.getPackageName(), 0).flags & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                    z = true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        VM_SAFE_MODE_ENABLED = z;
        sIsJitDisabled = z;
    }

    public static final boolean testCompileMethod(int i) {
        return new SpannedString("Test").length() > i;
    }
}
