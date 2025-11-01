package p000X;

import android.app.ActivityManager;

/* renamed from: X.04J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04J implements InterfaceC13230bV {
    public InterfaceC12750aj A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0s;
    }

    @Override // p000X.InterfaceC13230bV
    public boolean BRP(Integer num) {
        return num == C0RG.A00;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        RunnableC23440v6 runnableC23440v6 = (RunnableC23440v6) this.A00.get();
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = runnableC23440v6.A02;
        synchronized (runningAppProcessInfo2) {
            if (runnableC23440v6.A02() || runnableC23440v6.A00 > 0) {
                runningAppProcessInfo.importance = runningAppProcessInfo2.importance;
                RunnableC23440v6.A00(runningAppProcessInfo2, runningAppProcessInfo);
            }
        }
        C19700oY.A02(AbstractC19630oQ.A2J, c19700oY, runningAppProcessInfo.importance);
        C19700oY.A02(AbstractC19630oQ.A2K, c19700oY, A00(runningAppProcessInfo));
    }

    public static int A00(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        return runningAppProcessInfo.lastTrimLevel;
    }
}
