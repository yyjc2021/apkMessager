package p000X;

import android.content.Context;
import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;

/* renamed from: X.0cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC13880cZ {
    public final Context A00;
    public final ClassLoader A01;

    public AbstractC13880cZ(Context context, boolean z) {
        ClassLoader pathClassLoader;
        this.A00 = context;
        File fileA0G = AnonymousClass001.A0G("/system/framework/services.jar");
        ClassLoader classLoader = null;
        if (fileA0G.exists()) {
            try {
                if (fileA0G.canRead()) {
                    try {
                        pathClassLoader = new PathClassLoader("/system/framework/services.jar", null);
                    } catch (Throwable unused) {
                        pathClassLoader = new PathClassLoader("/system/framework/services.jar", getClass().getClassLoader());
                    }
                    try {
                        pathClassLoader.loadClass("com.android.server.am.ActivityManagerService");
                    } catch (Throwable unused2) {
                        if (z) {
                            File fileA0F = AnonymousClass001.A0F(this.A00.getCacheDir(), "temp_service_jar_dex");
                            if (!fileA0F.exists()) {
                                fileA0F.mkdir();
                            }
                            pathClassLoader = new DexClassLoader("/system/framework/services.jar", fileA0F.getCanonicalPath(), null, AbstractC13880cZ.class.getClassLoader());
                            pathClassLoader.loadClass("com.android.server.am.ActivityManagerService");
                        }
                    }
                    classLoader = pathClassLoader;
                }
            } catch (Throwable unused3) {
            }
        }
        this.A01 = classLoader;
    }
}
