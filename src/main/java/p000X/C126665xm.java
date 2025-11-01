package p000X;

/* renamed from: X.5xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126665xm extends C4L0 {
    public int A00;
    public C2D2 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C4Hb A05;
    public final InterfaceC90394Jt A06;
    public final C4ZN A07;
    public final /* synthetic */ C126635xj A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C126665xm(InterfaceC877346o interfaceC877346o, C126635xj c126635xj, C4Hb c4Hb, InterfaceC90394Jt interfaceC90394Jt, C4ZN c4zn) {
        super(interfaceC877346o);
        this.A08 = c126635xj;
        this.A01 = null;
        this.A00 = 0;
        this.A03 = false;
        this.A04 = false;
        this.A06 = interfaceC90394Jt;
        this.A07 = c4zn;
        this.A05 = c4Hb;
        c4Hb.A5V(new C4QB(this, c126635xj, 1));
    }

    public static void A00(C2D2 c2d2, C126665xm c126665xm, int i) {
        boolean z;
        if ((i & 1) != 1) {
            synchronized (c126665xm) {
                z = c126665xm.A02;
            }
            if (z) {
                return;
            }
        } else if (!A01(c126665xm)) {
            return;
        }
        ((C4L0) c126665xm).A00.CHQ(c2d2, i);
    }

    public static boolean A01(C126665xm c126665xm) {
        synchronized (c126665xm) {
            if (c126665xm.A02) {
                return false;
            }
            C2D2 c2d2 = c126665xm.A01;
            c126665xm.A01 = null;
            c126665xm.A02 = true;
            C2D2.A04(c2d2);
            return true;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.5xm) */
    public static synchronized boolean A02(C126665xm c126665xm) {
        synchronized (c126665xm) {
            if (c126665xm.A02 || !c126665xm.A03 || c126665xm.A04 || !C2D2.A06(c126665xm.A01)) {
                return false;
            }
            c126665xm.A04 = true;
            return true;
        }
    }

    @Override // p000X.C4EF
    public void A03() {
        if (A01(this)) {
            ((C4L0) this).A00.BtI();
        }
    }

    @Override // p000X.C4EF
    public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
        C2D2 c2d2 = (C2D2) obj;
        if (!C2D2.A06(c2d2)) {
            if ((i & 1) == 1) {
                A00(null, this, i);
                return;
            }
            return;
        }
        synchronized (this) {
            if (this.A02) {
                return;
            }
            C2D2 c2d22 = this.A01;
            this.A01 = C2D2.A02(c2d2);
            this.A00 = i;
            this.A03 = true;
            boolean zA02 = A02(this);
            C2D2.A04(c2d22);
            if (zA02) {
                this.A08.A02.execute(new C49L(this));
            }
        }
    }

    @Override // p000X.C4EF
    public void A06(Throwable th) {
        if (A01(this)) {
            ((C4L0) this).A00.onFailure(th);
        }
    }
}
