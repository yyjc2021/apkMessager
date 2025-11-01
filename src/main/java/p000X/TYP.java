package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYP implements L0C {
    public final float A00;
    public final float A01;
    public final Object A02;

    public TYP(Object obj, float f, float f2) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = obj;
    }

    @Override // p000X.U7F
    public /* bridge */ /* synthetic */ InterfaceC60137UAc DKH(InterfaceC60042U5c interfaceC60042U5c) {
        float f = this.A00;
        float f2 = this.A01;
        Object obj = this.A02;
        AbstractC57330SlU abstractC57330SlU = obj == null ? null : (AbstractC57330SlU) ((TYT) interfaceC60042U5c).A01.invoke(obj);
        C58318T9k c58318T9k = T9A.A00;
        U7G tyg = abstractC57330SlU != null ? new TYG(abstractC57330SlU, f, f2) : new TYH(f, f2);
        TYU tyu = new TYU();
        TYW tyw = new TYW();
        tyw.A00 = tyg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tyu.A00 = tyw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tyu;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TYP)) {
            return false;
        }
        TYP typ = (TYP) obj;
        return typ.A00 == this.A00 && typ.A01 == this.A01 && C24750yX.areEqual(typ.A02, this.A02);
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(AnonymousClass001.A03(this.A02) * 31, this.A00), this.A01);
    }

    public TYP() {
        this(null, 1.0f, 1500.0f);
    }
}
