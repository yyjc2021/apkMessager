package p000X;

/* renamed from: X.1Mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30221Mr implements C45B {
    public C1UG A00;
    public C1PK A01;
    public String A02;
    public boolean A03;
    public final InterfaceC877246m A04;
    public final C1MS A05;
    public final C4L1 A06;
    public final boolean A07;
    public final boolean A08;

    public C30221Mr(InterfaceC877246m interfaceC877246m, C1MS c1ms, C4L1 c4l1, boolean z, boolean z2) {
        this.A06 = c4l1;
        this.A04 = interfaceC877246m;
        this.A07 = z;
        this.A05 = c1ms;
        this.A08 = z2;
    }

    private synchronized void A00() {
        this.A04.DCT(this.A00);
    }

    private synchronized void A01() {
        if (!this.A03) {
            throw AnonymousClass001.A0P("SessionDelegate should have called bootstrapIfNeeded");
        }
    }

    public static void A02(C30221Mr c30221Mr) {
        c30221Mr.A02 = c30221Mr.A05.A01();
        c30221Mr.A03(null);
        c30221Mr.A00();
    }

    private void A03(Boolean bool) {
        boolean zEquals = Boolean.TRUE.equals(bool);
        C1PK c1pk = this.A01;
        String str = this.A02;
        this.A00 = zEquals ? new C1UG(c1pk, str, true) : new C1UG(c1pk, str);
    }

    @Override // p000X.C45B
    public void DK7() {
        A01();
        A00();
    }

    @Override // p000X.C45B
    public void DK8(C1PK c1pk) {
        A01();
        this.A01 = c1pk;
        if (this.A07) {
            A02(this);
        } else {
            A03(null);
            A00();
        }
        if (this.A08) {
            this.A04.DFy();
        }
    }

    @Override // p000X.C45B
    public void DK9() {
        A01();
        this.A04.Bmn(this.A01);
        this.A01 = null;
        if (this.A07) {
            A02(this);
        } else {
            A03(null);
            A00();
        }
    }

    @Override // p000X.C45B
    public void onBackground() {
        A01();
        this.A02 = this.A05.A01();
        A03(true);
        A00();
    }

    @Override // p000X.C45B
    public void onForeground() {
        A01();
        A02(this);
    }
}
