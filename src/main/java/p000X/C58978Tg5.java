package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tg5, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58978Tg5 implements InterfaceC22257Aid {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public boolean A04;

    @Override // p000X.InterfaceC22257Aid
    public int B4b() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4d() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4e() {
        if (this.A04) {
            float fB4g = B4g();
            int i = AbstractC58313T9a.A09;
            return (int) (fB4g * 1.6666666f);
        }
        int i2 = this.A02;
        if (i2 != 0) {
            return B4j() / i2;
        }
        C78343kV.A03.A09("RtcMediaGridPipLayoutHelper", "NumParticipants is 0 when calculating height for CoWatch Participant", new Object[0]);
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4f() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4g() {
        boolean z = this.A04;
        int i = this.A02;
        if (z) {
            return this.A01 / Math.max(3, i);
        }
        int iB4e = B4e();
        if (i > 3) {
            return iB4e;
        }
        float f = iB4e;
        int i2 = AbstractC58313T9a.A09;
        return (int) (f / 1.6666666f);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4h(int i, int i2, int i3, boolean z) {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4i() {
        return this.A04 ? 80 : 8388629;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4j() {
        if (!this.A04) {
            return this.A00;
        }
        float f = this.A01 / 3;
        int i = AbstractC58313T9a.A09;
        return (int) (f * 1.6666666f);
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4k() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4l() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4m() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B4n() {
        if (this.A04) {
            return -1;
        }
        return B4g();
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6A() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6B() {
        return this.A04 ? 49 : 8388627;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6C() {
        if (this.A04) {
            return this.A00 - B4e();
        }
        return -1;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6D() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6E() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6F() {
        return 0;
    }

    @Override // p000X.InterfaceC22257Aid
    public int B6G() {
        if (this.A04) {
            return -1;
        }
        return this.A01 - B4g();
    }
}
