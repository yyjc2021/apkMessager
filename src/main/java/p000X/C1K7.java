package p000X;

import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLoggerNativeHolder;

/* renamed from: X.1K7 */
/* loaded from: classes2.dex */
public final class C1K7 extends C4I6 implements InterfaceC09520Lc {
    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        return ClassTracingLogger.A01 ? new AnonymousClass055(new int[]{-1}, null) : AnonymousClass055.A03;
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "dead_code";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        int markerId = interfaceC09780Mr.getMarkerId();
        if (ClassTracingLogger.A03) {
            ClassTracingLoggerNativeHolder.classLoadStarted(null);
            ClassTracingLoggerNativeHolder.classLoaded((markerId << 32) | 1505373456);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        int markerId = interfaceC09780Mr.getMarkerId();
        if (ClassTracingLogger.A03) {
            ClassTracingLoggerNativeHolder.classLoadStarted(null);
            ClassTracingLoggerNativeHolder.classLoaded((markerId << 32) | 1215735889);
        }
    }
}
