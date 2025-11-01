package p000X;

/* loaded from: classes10.dex */
public abstract class PN0 extends AbstractC54611RDt {
    public PNC A00;
    public final PNC A01;

    public PN0(PNC pnc) {
        this.A01 = pnc;
        if (pnc.A0R()) {
            throw AnonymousClass001.A0L("Default instance must be immutable.");
        }
        this.A00 = pnc.A0L();
    }

    @Override // p000X.AbstractC54611RDt
    /* renamed from: A00 */
    public final PN0 clone() {
        PN0 pn0 = (PN0) this.A01.A0M(5);
        pn0.A00 = A05();
        return pn0;
    }

    /* renamed from: A01 */
    public PNC A05() {
        PNC pnc = this.A00;
        if (pnc.A0R()) {
            pnc.A0N();
        }
        return this.A00;
    }

    private void A02() {
        PNC pncA0L = this.A01.A0L();
        A03(pncA0L, this.A00);
        this.A00 = pncA0L;
    }

    public static void A03(Object obj, Object obj2) {
        AbstractC50864Ofz.A0f(obj).DOL(obj, obj2);
    }

    public final PNC A04() {
        PNC pncA05 = A05();
        if (pncA05.A0Q()) {
            return pncA05;
        }
        throw new C55185Rc5();
    }

    public final void A06() {
        if (this.A00.A0R()) {
            return;
        }
        A02();
    }

    public final void A07(PNC pnc) {
        if (this.A01.equals(pnc)) {
            return;
        }
        if (!this.A00.A0R()) {
            A02();
        }
        A03(this.A00, pnc);
    }

    @Override // p000X.InterfaceC55748Rns
    public final /* bridge */ /* synthetic */ InterfaceC56188Rxm DOP() {
        throw C0RU.createAndThrow();
    }
}
