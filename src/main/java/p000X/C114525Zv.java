package p000X;

import android.app.ActivityManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5Zv */
/* loaded from: classes4.dex */
public final class C114525Zv implements InterfaceC90384Js, C0JR, C0KZ {
    public C04O A00;
    public C04O A01;
    public final InterfaceC90164Io A02;
    public final int A03;
    public final ActivityManager A04;

    public C114525Zv(ActivityManager activityManager) {
        C24750yX.A0G(activityManager, 1);
        this.A04 = activityManager;
        this.A02 = C1CO.A08();
        C04O c04o = C04O.GREEN;
        this.A00 = c04o;
        this.A01 = c04o;
        activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
        this.A03 = (int) (r0.totalMem * 0.01f);
    }

    @Override // p000X.InterfaceC90384Js
    /* renamed from: A00 */
    public C2DR get() {
        InterfaceC90164Io interfaceC90164Io;
        long j;
        long j2;
        int i = this.A03;
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == 0) {
            interfaceC90164Io = this.A02;
            j = 37158016935788940L;
        } else if (iOrdinal == 1) {
            interfaceC90164Io = this.A02;
            j = 37158016935723403L;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            interfaceC90164Io = this.A02;
            j = 37158016935657866L;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
        double dAkJ = mobileConfigUnsafeContext.AkJ(j);
        int iOrdinal2 = this.A01.ordinal();
        if (iOrdinal2 == 0) {
            j2 = 37158016935788940L;
        } else if (iOrdinal2 == 1) {
            j2 = 37158016935920014L;
        } else {
            if (iOrdinal2 != 2) {
                throw C18N.A16();
            }
            j2 = 37158016935854477L;
        }
        return new C2DR(mobileConfigUnsafeContext.AxI(36595066982173311L), (int) (i * Math.min(dAkJ, mobileConfigUnsafeContext.AkJ(j2))), 256, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        C24750yX.A0G(c04o, 0);
        this.A00 = c04o;
    }

    @Override // p000X.C0KZ
    public void CZ6(C04O c04o) {
        C24750yX.A0G(c04o, 0);
        this.A01 = c04o;
    }
}
