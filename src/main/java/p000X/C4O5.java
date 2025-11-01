package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4O5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4O5 extends AbstractC89014Dc {
    public final long A00;
    public final C4E5 A01;
    public final String A02;
    public final AbstractC89014Dc A03;

    @NeverInline
    public C4O5(AbstractC89014Dc abstractC89014Dc) {
        super(abstractC89014Dc.A04);
        this.A03 = abstractC89014Dc;
        this.A00 = abstractC89014Dc.A0M();
        this.A01 = abstractC89014Dc.A0N();
        this.A02 = abstractC89014Dc.A09();
    }

    @Override // p000X.AbstractC89014Dc
    public void A0C(AbstractC56240Ryp abstractC56240Ryp, C50382Ju c50382Ju, C42191tD c42191tD, C20Z c20z, AbstractC89014Dc abstractC89014Dc, Object obj, Object obj2, Object obj3, boolean z) {
        C24750yX.A0H(c42191tD, 0, abstractC89014Dc);
        C24750yX.A0G(c50382Ju, 6);
        this.A03.A0C(abstractC56240Ryp, c50382Ju, c42191tD, c20z, ((C4O5) abstractC89014Dc).A03, obj, obj2, obj3, z);
        super.A0C(abstractC56240Ryp, c50382Ju, c42191tD, c20z, abstractC89014Dc, obj, obj2, obj3, z);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0D(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C18O.A1L(c42191tD, 0, c50382Ju);
        this.A03.A0D(c50382Ju, c42191tD, obj, obj2);
        super.A0D(c50382Ju, c42191tD, obj, obj2);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0E(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C18O.A1L(c42191tD, 0, c50382Ju);
        super.A0E(c50382Ju, c42191tD, obj, obj2);
        this.A03.A0E(c50382Ju, c42191tD, obj, obj2);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0F(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C24750yX.A0I(c42191tD, obj);
        C24750yX.A0G(c50382Ju, 3);
        this.A03.A0F(c50382Ju, c42191tD, obj, obj2);
        super.A0F(c50382Ju, c42191tD, obj, obj2);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0G(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) throws Throwable {
        C18O.A1L(c42191tD, 0, c50382Ju);
        super.A0G(c50382Ju, c42191tD, obj, obj2);
        this.A03.A0G(c50382Ju, c42191tD, obj, obj2);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0H(C49452Fw c49452Fw) {
        C24750yX.A0G(c49452Fw, 0);
        AbstractC89014Dc abstractC89014Dc = this.A03;
        if (abstractC89014Dc.A0K(c49452Fw)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Binder ", c49452Fw.A00.Ajd(), " already exists in the wrapped ", abstractC89014Dc.A09()));
        }
        super.A0H(c49452Fw);
    }

    @Override // p000X.AbstractC89014Dc
    public void A0I(C49452Fw c49452Fw) {
        C24750yX.A0G(c49452Fw, 0);
        AbstractC89014Dc abstractC89014Dc = this.A03;
        if (abstractC89014Dc.A0L(c49452Fw)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Binder ", c49452Fw.A00.Ajd(), " already exists in the wrapped ", abstractC89014Dc.A09()));
        }
        super.A0I(c49452Fw);
    }

    @Override // p000X.AbstractC89014Dc
    public boolean A0J() {
        return this.A03.A0J();
    }
}
