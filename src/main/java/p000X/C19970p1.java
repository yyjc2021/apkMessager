package p000X;

import android.app.ActivityManager;
import android.content.Context;

/* renamed from: X.0p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19970p1 implements InterfaceC13230bV {
    public Context A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0L;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        if (((ActivityManager) this.A00.getSystemService("activity")) != null) {
            C19700oY.A02(AbstractC19630oQ.A2O, c19700oY, r3.getMemoryClass());
            C19700oY.A02(AbstractC19630oQ.A21, c19700oY, r3.getLargeMemoryClass());
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
