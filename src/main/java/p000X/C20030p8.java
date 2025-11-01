package p000X;

import android.os.Process;

/* renamed from: X.0p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20030p8 implements InterfaceC13230bV {
    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalArgumentException {
        C24750yX.A0G(c19700oY, 0);
        C19700oY.A02(AbstractC19630oQ.A3m, c19700oY, Process.getThreadPriority(Process.myPid()));
    }

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A1J;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
