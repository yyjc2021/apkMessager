package p000X;

import android.os.SystemClock;

/* renamed from: X.0p7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20020p7 implements InterfaceC13230bV {
    public long A00;
    public Integer A01;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0f;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        C19610oM c19610oM;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.A00;
        Integer num = this.A01;
        if (num == C0RG.A00) {
            C19700oY.A02(AbstractC19630oQ.A39, c19700oY, jCurrentTimeMillis);
            c19610oM = AbstractC19630oQ.A3B;
        } else {
            if (num != C0RG.A01) {
                return;
            }
            C19700oY.A02(AbstractC19630oQ.A2G, c19700oY, jCurrentTimeMillis);
            c19610oM = AbstractC19630oQ.A2H;
        }
        C19700oY.A02(c19610oM, c19700oY, jUptimeMillis);
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
