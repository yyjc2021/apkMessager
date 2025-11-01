package com.facebook.common.dextricks;

import android.util.Log;
import com.facebook.common.dextricks.DalvikInternals;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import p000X.AbstractC17240jy;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public final class ClassFailureStapler extends DalvikInternals.ClassInitFailureHook {
    public static final String TAG = "ClassFailureStapler";
    public final HashMap mSeenFailures = AnonymousClass001.A0w();

    @Override // com.facebook.common.dextricks.DalvikInternals.ClassInitFailureHook
    public synchronized void onClassInitFailure(Class cls, Throwable th) {
        if (th instanceof NoClassDefFoundError) {
            Throwable th2 = (Throwable) this.mSeenFailures.get(cls);
            if (th2 != null) {
                th.initCause(th2);
            }
        } else {
            this.mSeenFailures.put(cls, th);
        }
    }

    @NeverInline
    public static void install() {
        DalvikInternals.setClassInitFailureHook(new ClassFailureStapler());
    }

    public static void tryInstall() {
        if (AbstractC17240jy.A00) {
            return;
        }
        try {
            install();
        } catch (Throwable th) {
            Log.w(TAG, "failed to install class failure stapler; proceeding", th);
        }
    }
}
