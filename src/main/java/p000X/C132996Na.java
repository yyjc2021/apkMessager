package p000X;

import java.io.IOException;

/* renamed from: X.6Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132996Na implements InterfaceC164757mi, InterfaceC55929Rsf {
    public C6N2 A00;
    public C6N1 A01;
    public final Object A02;
    public final /* synthetic */ AbstractC51021Oif A03;

    public C132996Na(AbstractC51021Oif abstractC51021Oif, Object obj) {
        this.A03 = abstractC51021Oif;
        this.A01 = new C6N1(null, abstractC51021Oif.A04.A02, 0, 0L);
        this.A00 = new C6N2(null, abstractC51021Oif.A03.A02, 0);
        this.A02 = obj;
    }

    private C6O3 A00(C6O3 c6o3) {
        long j = c6o3.A04;
        long j2 = c6o3.A03;
        if (j == j && j2 == j2) {
            return c6o3;
        }
        int i = c6o3.A00;
        int i2 = c6o3.A02;
        return new C6O3(c6o3.A05, c6o3.A06, i, i2, c6o3.A01, j, j2);
    }

    private boolean A01(C132726Lz c132726Lz, int i) {
        C132726Lz c132726LzA0D;
        if (c132726Lz != null) {
            c132726LzA0D = this.A03.A0D(c132726Lz, this.A02);
            if (c132726LzA0D == null) {
                return false;
            }
        } else {
            c132726LzA0D = null;
        }
        AbstractC51021Oif abstractC51021Oif = this.A03;
        C6N1 c6n1 = this.A01;
        if (c6n1.A00 != i || !AbstractC57752iI.A00(c6n1.A01, c132726LzA0D)) {
            this.A01 = new C6N1(c132726LzA0D, abstractC51021Oif.A04.A02, i, 0L);
        }
        C6N2 c6n2 = this.A00;
        if (c6n2.A00 == i && AbstractC57752iI.A00(c6n2.A01, c132726LzA0D)) {
            return true;
        }
        this.A00 = new C6N2(c132726LzA0D, abstractC51021Oif.A03.A02, i);
        return true;
    }

    @Override // p000X.InterfaceC164757mi
    public void C1q(C6O3 c6o3, C132726Lz c132726Lz, int i) {
        if (A01(c132726Lz, i)) {
            this.A01.A0B(A00(c6o3));
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2B(C132726Lz c132726Lz, int i) {
        if (A01(c132726Lz, i)) {
            this.A00.A00();
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2C(C132726Lz c132726Lz, int i) {
        if (A01(c132726Lz, i)) {
            this.A00.A01();
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2D(C132726Lz c132726Lz, int i, int i2) {
        if (A01(c132726Lz, i)) {
            this.A00.A03(i2);
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2E(C132726Lz c132726Lz, Exception exc, int i) {
        if (A01(c132726Lz, i)) {
            this.A00.A04(exc);
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2G(C132726Lz c132726Lz, int i) {
        if (A01(c132726Lz, i)) {
            this.A00.A02();
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CC1(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) {
        if (A01(c132726Lz, i)) {
            this.A01.A07(c6o1, A00(c6o3));
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CC7(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) {
        if (A01(c132726Lz, i)) {
            this.A01.A08(c6o1, A00(c6o3));
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CCD(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, IOException iOException, int i, boolean z) {
        if (A01(c132726Lz, i)) {
            this.A01.A0A(c6o1, A00(c6o3), iOException, z);
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CCe(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) {
        if (A01(c132726Lz, i)) {
            this.A01.A09(c6o1, A00(c6o3));
        }
    }

    @Override // p000X.InterfaceC164757mi
    public /* synthetic */ void CCf(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i, int i2) {
    }

    @Override // p000X.InterfaceC164757mi
    public void Ccm(C6O3 c6o3, C132726Lz c132726Lz, int i) {
        if (A01(c132726Lz, i)) {
            this.A01.A0C(A00(c6o3));
        }
    }
}
