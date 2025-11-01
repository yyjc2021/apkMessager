package p000X;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class K32 implements InterfaceC12370Yv {
    public int A00;
    public int A01;
    public WeakReference A02;

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
        this.A00 = this.A01;
        this.A01 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019 A[PHI: r1
      0x0019: PHI (r1v3 boolean) = (r1v0 boolean), (r1v4 boolean) binds: [B:9:0x0017, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[PHI: r1
      0x001d: PHI (r1v2 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:9:0x0017, B:11:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // p000X.InterfaceC12370Yv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CJ5(int i, float f, int i2) {
        boolean z;
        boolean z2;
        TabLayout tabLayout = (TabLayout) this.A02.get();
        if (tabLayout != null) {
            int i3 = this.A01;
            if (i3 == 2) {
                z = false;
                if (this.A00 == 1) {
                    z = true;
                    if (i3 == 2) {
                        z2 = this.A00 != 0;
                    }
                }
            }
            tabLayout.A05(f, i, z, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    @Override // p000X.InterfaceC12370Yv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CJ6(int i) {
        JT0 jt0;
        TabLayout tabLayout = (TabLayout) this.A02.get();
        if (tabLayout != null) {
            JT0 jt02 = tabLayout.A0L;
            if ((jt02 != null ? jt02.A00 : -1) == i || i >= tabLayout.A0b.size()) {
                return;
            }
            int i2 = this.A01;
            boolean z = i2 == 0 || (i2 == 2 && this.A00 == 0);
            if (i >= 0) {
                ArrayList arrayList = tabLayout.A0b;
                jt0 = i < arrayList.size() ? (JT0) arrayList.get(i) : null;
            }
            tabLayout.A07(jt0, z);
        }
    }
}
