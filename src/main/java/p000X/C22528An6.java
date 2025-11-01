package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.An6 */
/* loaded from: classes6.dex */
public final class C22528An6 extends AbstractC64162vT implements InterfaceC1079254u {

    @Comparable(type = 3)
    public boolean A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (A9F(c52122Sr) != null) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // p000X.InterfaceC1079254u
    public AbstractC51872Rq A9F(C52122Sr c52122Sr) {
        C51932Rw c51932RwA02;
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 != 0) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(this.A00);
        float fA00 = C18N.A00(objArr[0]);
        InterfaceC30142EAc interfaceC30142EAc = (InterfaceC30142EAc) objArr[1];
        boolean zA1b = AbstractC165617oR.A1b(objArr, 2);
        C24750yX.A0G(interfaceC30142EAc, 2);
        if (C24750yX.areEqual(boolValueOf, true)) {
            c51932RwA02 = null;
        } else {
            boolValueOf = true;
            interfaceC30142EAc.AOp();
            c51932RwA02 = AbstractC51872Rq.A02("ACTION_DRAWER_TRANSITION_KEY");
            if (zA1b) {
                AbstractC22352AkD.A1L(c51932RwA02);
                AbstractC165607oQ.A1R(c51932RwA02, 50);
                fA00 = 0.0f;
            } else {
                c51932RwA02.A03(C2IU.A08);
                AbstractC165607oQ.A1R(c51932RwA02, 250);
            }
            c51932RwA02.A02(fA00);
        }
        this.A00 = boolValueOf.booleanValue();
        return c51932RwA02;
    }
}
