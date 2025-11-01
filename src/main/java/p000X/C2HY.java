package p000X;

import android.util.SparseArray;

/* renamed from: X.2HY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HY extends AbstractC63602uL {
    public final C49462Fx A00;
    public final C4E5 A01;
    public final String A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2HY(SparseArray sparseArray, C1GB c1gb, C41681s6 c41681s6, C42051so c42051so, C49462Fx c49462Fx, int i, int i2) {
        C49402Fq c49402Fq = c49462Fx.A01;
        super(sparseArray, c1gb, c41681s6, c42051so, c49462Fx.A04, i, i2, c49402Fq.A00);
        this.A00 = c49462Fx;
        this.A01 = c49402Fq.A01;
        this.A02 = c49462Fx.A09();
    }

    @Override // p000X.AbstractC89014Dc
    public C4H0 A07(InterfaceC90814Lr interfaceC90814Lr) {
        return this.A00.A07(interfaceC90814Lr);
    }

    @Override // p000X.AbstractC89014Dc
    public String A09() {
        return this.A02;
    }

    @Override // p000X.AbstractC89014Dc
    public void A0C(AbstractC56240Ryp abstractC56240Ryp, C50382Ju c50382Ju, C42191tD c42191tD, C20Z c20z, AbstractC89014Dc abstractC89014Dc, Object obj, Object obj2, Object obj3, boolean z) {
        C49902Hr c49902Hr;
        C49902Hr c49902Hr2;
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(abstractC89014Dc, 2);
        C24750yX.A0G(c50382Ju, 6);
        C49462Fx c49462Fx = this.A00;
        C49462Fx c49462Fx2 = ((C2HY) abstractC89014Dc).A00;
        Object obj4 = null;
        Object obj5 = (!(obj2 instanceof C49902Hr) || (c49902Hr2 = (C49902Hr) obj2) == null) ? null : c49902Hr2.A06;
        if ((obj3 instanceof C49902Hr) && (c49902Hr = (C49902Hr) obj3) != null) {
            obj4 = c49902Hr.A06;
        }
        c49462Fx.A0C(abstractC56240Ryp, c50382Ju, c42191tD, c20z, c49462Fx2, obj, obj5, obj4, z);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0D(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C49902Hr c49902Hr;
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(c50382Ju, 3);
        C49462Fx c49462Fx = this.A00;
        Object obj3 = null;
        if ((obj2 instanceof C49902Hr) && (c49902Hr = (C49902Hr) obj2) != null) {
            obj3 = c49902Hr.A06;
        }
        c49462Fx.A0D(c50382Ju, c42191tD, obj, obj3);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0E(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C49902Hr c49902Hr;
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(c50382Ju, 3);
        C49462Fx c49462Fx = this.A00;
        Object obj3 = null;
        if ((obj2 instanceof C49902Hr) && (c49902Hr = (C49902Hr) obj2) != null) {
            obj3 = c49902Hr.A06;
        }
        c49462Fx.A0E(c50382Ju, c42191tD, obj, obj3);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0F(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C49902Hr c49902Hr;
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(c50382Ju, 3);
        C49462Fx c49462Fx = this.A00;
        Object obj3 = null;
        if ((obj2 instanceof C49902Hr) && (c49902Hr = (C49902Hr) obj2) != null) {
            obj3 = c49902Hr.A06;
        }
        c49462Fx.A0F(c50382Ju, c42191tD, obj, obj3);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0G(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) throws Throwable {
        C49902Hr c49902Hr;
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(c50382Ju, 3);
        C49462Fx c49462Fx = this.A00;
        Object obj3 = null;
        if ((obj2 instanceof C49902Hr) && (c49902Hr = (C49902Hr) obj2) != null) {
            obj3 = c49902Hr.A06;
        }
        c49462Fx.A0G(c50382Ju, c42191tD, obj, obj3);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0I(C49452Fw c49452Fw) {
        C24750yX.A0G(c49452Fw, 0);
        this.A00.A0I(c49452Fw);
    }

    @Override // p000X.AbstractC89014Dc
    public boolean A0J() {
        return this.A00.A00;
    }

    @Override // p000X.AbstractC89014Dc
    public boolean A0K(C49452Fw c49452Fw) {
        return this.A00.A0K(c49452Fw);
    }

    @Override // p000X.AbstractC89014Dc
    public boolean A0L(C49452Fw c49452Fw) {
        return this.A00.A0L(c49452Fw);
    }

    @Override // p000X.AbstractC89014Dc
    public C4E5 A0N() {
        return this.A01;
    }
}
