package p000X;

import com.facebook.common.dextricks.ClassLoadingStatsHolder;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.common.dextricks.stats.ClassLoadingStats;

/* renamed from: X.0iM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16470iM implements InterfaceC16460iL {
    public static final C16470iM A00 = new C16470iM();
    public static final ClassLoadingStats A01;
    public static final C18440mF A02;

    @Override // p000X.InterfaceC16460iL
    public void AF3(String str, Class cls) {
        C24750yX.A0G(str, 0);
        C24750yX.A0F(cls);
        ClassTracingLogger.classLoaded(cls);
    }

    @Override // p000X.InterfaceC16460iL
    public void AF4(String str) {
        C24750yX.A0G(str, 0);
        ClassTracingLogger.classNotFound();
        A01.incrementClassLoadsFailed();
    }

    @Override // p000X.InterfaceC16460iL
    public void AF5(String str) {
        C24750yX.A0G(str, 0);
        ClassTracingLogger.beginClassLoad(str);
        A01.incrementClassLoadsAttempted();
    }

    static {
        ClassLoadingStats classLoadingStats = ClassLoadingStatsHolder.sClassLoadingStats;
        C24750yX.A0C(classLoadingStats);
        A01 = classLoadingStats;
        A02 = new C18440mF();
    }
}
