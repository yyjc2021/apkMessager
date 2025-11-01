package p000X;

import android.view.View;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25039BpU extends C1H4 {
    public int A00;
    public View.OnClickListener A01;
    public View.OnFocusChangeListener A02;
    public CharSequence A03;
    public List A04;
    public List A05;
    public boolean A06;

    public C25039BpU() {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 6);
        this.A03 = null;
        this.A06 = false;
        this.A00 = 0;
        this.A04 = c17700kr;
        this.A05 = c17700kr;
        this.A01 = null;
        this.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C169057vI c169057vIA05 = C169037vG.A05(AbstractC22352AkD.A0N(c479229a), 0);
        c169057vIA05.A29("BaseInputKey");
        c169057vIA05.A2X(this.A03);
        c169057vIA05.A2Y(null);
        boolean z = this.A06;
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A0h = z;
        c169037vG.A04 = this.A00;
        c169037vG.A02 = 0;
        c169057vIA05.A2Z(this.A04);
        c169057vIA05.A2a(this.A05);
        AbstractC165617oR.A1L(c169057vIA05, new C43772Kku(20, this, c479229a));
        c169057vIA05.A1b(AbstractC165607oQ.A0b(new C43772Kku(21, this, c479229a)));
        C169037vG c169037vGA2O = c169057vIA05.A2O();
        C24750yX.A0C(c169037vGA2O);
        return c169037vGA2O;
    }
}
