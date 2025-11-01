package p000X;

import android.app.ActivityManager;
import com.facebook.common.dextricks.OdexSchemeArtXdex;

/* renamed from: X.50B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C50B implements InterfaceC161997i1 {
    public ActivityManager A00;

    @Override // p000X.InterfaceC161997i1
    public /* bridge */ /* synthetic */ C7N1 B0N() {
        C50A c50a = new C50A();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.A00.getMemoryInfo(memoryInfo);
        c50a.A05 = memoryInfo.lowMemory;
        c50a.A04 = memoryInfo.threshold / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        c50a.A00 = runningAppProcessInfo.importance;
        c50a.A01 = runningAppProcessInfo.importanceReasonCode;
        c50a.A02 = runningAppProcessInfo.lastTrimLevel;
        c50a.A03 = runningAppProcessInfo.lru;
        return c50a;
    }
}
