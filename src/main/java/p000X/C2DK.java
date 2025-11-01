package p000X;

import android.app.ActivityManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2DK */
/* loaded from: classes2.dex */
public final class C2DK implements InterfaceC90384Js, C0JR, C0KZ {
    public final long A01;
    public final C2DE A02;
    public final InterfaceC90164Io A03 = C1CO.A08();
    public C04O A00 = C04O.GREEN;

    public C2DK(ActivityManager activityManager, C2DE c2de) {
        int iAkJ;
        InterfaceC90164Io interfaceC90164Io;
        long j;
        this.A02 = c2de;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            activityManager.getMemoryInfo(memoryInfo);
            long j2 = memoryInfo.totalMem;
            double d = j2 / 1.073741824E9d;
            if (d <= 1.0d) {
                interfaceC90164Io = this.A03;
                j = 37158364829450661L;
            } else if (d <= 2.0d) {
                interfaceC90164Io = this.A03;
                j = 37158364829581735L;
            } else if (d <= 3.0d) {
                interfaceC90164Io = this.A03;
                j = 37158364829319587L;
            } else {
                interfaceC90164Io = this.A03;
                j = d <= 4.0d ? 37158364829254050L : 37158364829516198L;
            }
            iAkJ = (int) (j2 * ((MobileConfigUnsafeContext) interfaceC90164Io).AkJ(j));
        } catch (NullPointerException unused) {
            iAkJ = -1;
        }
        this.A01 = iAkJ;
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
    }

    @Override // p000X.C0KZ
    public void CZ6(C04O c04o) {
        this.A00 = c04o;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    @Override // p000X.InterfaceC90384Js
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object get() {
        C2DR c2dr = this.A02.get();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A03;
        if (!mobileConfigUnsafeContext.Ac4(36313939898146767L)) {
            return c2dr;
        }
        int iAkJ = c2dr.A02;
        long j = this.A01;
        if (j > 0) {
            if (mobileConfigUnsafeContext.Ac4(36313939899654102L)) {
                int iOrdinal = this.A00.ordinal();
                iAkJ = (int) (j * mobileConfigUnsafeContext.AkJ(iOrdinal != 1 ? iOrdinal != 2 ? 37158364829122976L : 37158364829188513L : 37158364828991903L));
                if (iAkJ <= 0) {
                }
            } else {
                iAkJ = (int) j;
            }
        }
        return new C2DR(c2dr.A05, iAkJ, 256, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
}
