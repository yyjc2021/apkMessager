package p000X;

import android.app.ActivityManager;
import android.content.Context;

/* renamed from: X.0p0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19960p0 implements InterfaceC13230bV {
    public Context A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0H;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        ActivityManager activityManager = (ActivityManager) this.A00.getSystemService("activity");
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            C19700oY.A02(AbstractC19630oQ.A2L, c19700oY, memoryInfo.threshold);
            C19700oY.A02(AbstractC19630oQ.A1R, c19700oY, memoryInfo.availMem);
            C19700oY.A02(AbstractC19630oQ.A3d, c19700oY, memoryInfo.totalMem);
            c19700oY.A07(AbstractC19630oQ.A0S, memoryInfo.lowMemory);
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
