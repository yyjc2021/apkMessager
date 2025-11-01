package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DJQ implements C47X {
    public static final C2SY A07 = new C2SX().A00();
    public static final E7C A08 = new DJS();
    public E7C A04;
    public int A01 = 2;
    public int A02 = 1;
    public boolean A05 = false;
    public boolean A06 = false;
    public int A00 = 0;
    public C2SY A03 = A07;

    @NeverInline
    public DJQ() {
    }

    @Override // p000X.C47X
    /* renamed from: A00 */
    public DJR ACS() {
        int i = this.A01;
        int i2 = this.A02;
        boolean z = this.A05;
        boolean z2 = this.A06;
        int i3 = this.A00;
        C2SY c2sy = this.A03;
        E7C e7c = this.A04;
        DJR djr = new DJR();
        djr.A01 = i;
        djr.A02 = i2;
        djr.A05 = z;
        djr.A06 = z2;
        djr.A00 = i3;
        djr.A03 = c2sy;
        if (e7c == null) {
            e7c = A08;
        }
        djr.A04 = e7c;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return djr;
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void CgJ(int i) {
        this.A02 = i;
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void Clj(C2SY c2sy) {
        this.A03 = c2sy;
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void Cso() {
        this.A05 = false;
    }
}
