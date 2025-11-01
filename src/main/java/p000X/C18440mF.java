package p000X;

import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;

/* renamed from: X.0mF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18440mF implements InterfaceC16460iL {
    @Override // p000X.InterfaceC16460iL
    public void AF5(String str) {
        C24750yX.A0G(str, 0);
        ClassTracingLogger.beginClassLoad(str);
    }

    @Override // p000X.InterfaceC16460iL
    public void AF3(String str, Class cls) {
        C24750yX.A0F(cls);
        ClassTracingLogger.classLoaded(cls);
    }

    @Override // p000X.InterfaceC16460iL
    public void AF4(String str) {
        ClassTracingLogger.classNotFound();
    }
}
