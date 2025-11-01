package p000X;

import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;

/* loaded from: classes11.dex */
public final class S75 extends AbstractC56408S5c implements UCT, UCP {
    public U7J A00;
    public U7J A01;
    public InterfaceC60044U5e A02;
    public UBN A03;
    public InterfaceC60047U5h A04;
    public EnumC56735STs A05;
    public S4A A06;
    public InterfaceC60138UAd A07;
    public InterfaceC60160UBq A08;
    public U6A A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static final void A00(S75 s75) {
        U6A u6a = s75.A09;
        if (u6a != null) {
            if (((AbstractC58722TbZ) u6a).A03.A09) {
                return;
            }
            s75.A0F(u6a);
            return;
        }
        if (s75.A0D) {
            AbstractC57411Smp.A00(s75, C59819TyB.A00(s75, 10));
        }
        U7J u7j = s75.A0D ? s75.A00 : s75.A01;
        if (u7j != null) {
            U6A u6a2 = ((AndroidEdgeEffectOverscrollEffect) u7j).A06;
            if (((AbstractC58722TbZ) u6a2).A03.A09) {
                return;
            }
            s75.A0F(u6a2);
            s75.A09 = u6a2;
        }
    }

    public static final boolean A01(S75 s75) {
        EnumC56738STv enumC56738STv = EnumC56738STv.A02;
        if (((AbstractC58722TbZ) s75).A09) {
            enumC56738STv = TVU.A02(s75).A0I;
        }
        EnumC56735STs enumC56735STs = s75.A05;
        boolean z = !s75.A0B;
        return (enumC56738STv != EnumC56738STv.A03 || enumC56735STs == EnumC56735STs.A03) ? z : !z;
    }

    public final void A0H(U7J u7j, UBN ubn, InterfaceC60047U5h interfaceC60047U5h, EnumC56735STs enumC56735STs, InterfaceC60138UAd interfaceC60138UAd, InterfaceC60160UBq interfaceC60160UBq, boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.A07 = interfaceC60138UAd;
        this.A05 = enumC56735STs;
        boolean z5 = true;
        if (this.A0D != z) {
            this.A0D = z;
            z4 = true;
        } else {
            z4 = false;
        }
        if (C24750yX.areEqual(this.A01, u7j)) {
            z5 = false;
        } else {
            this.A01 = u7j;
        }
        if (z4 || (z5 && !z)) {
            U6A u6a = this.A09;
            if (u6a != null) {
                A0G(u6a);
            }
            this.A09 = null;
            A00(this);
        }
        this.A0A = z2;
        this.A0B = z3;
        this.A04 = interfaceC60047U5h;
        this.A08 = interfaceC60160UBq;
        this.A03 = ubn;
        boolean zA01 = A01(this);
        this.A0C = zA01;
        S4A s4a = this.A06;
        if (s4a != null) {
            s4a.A0K(this.A0D ? this.A00 : this.A01, ubn, interfaceC60047U5h, enumC56735STs, interfaceC60138UAd, interfaceC60160UBq, z2, zA01);
        }
    }

    @Override // p000X.UCT
    public void CIA() {
        InterfaceC60044U5e interfaceC60044U5e = (InterfaceC60044U5e) AbstractC57405Smj.A00(TIZ.A00, this);
        if (C24750yX.areEqual(interfaceC60044U5e, this.A02)) {
            return;
        }
        this.A02 = interfaceC60044U5e;
        this.A00 = null;
        U6A u6a = this.A09;
        if (u6a != null) {
            A0G(u6a);
        }
        this.A09 = null;
        A00(this);
        S4A s4a = this.A06;
        if (s4a != null) {
            InterfaceC60138UAd interfaceC60138UAd = this.A07;
            EnumC56735STs enumC56735STs = this.A05;
            U7J u7j = this.A0D ? this.A00 : this.A01;
            s4a.A0K(u7j, this.A03, this.A04, enumC56735STs, interfaceC60138UAd, this.A08, this.A0A, this.A0C);
        }
    }
}
