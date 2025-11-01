package p000X;

import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.86K */
/* loaded from: classes5.dex */
public final class C86K extends C1H4 {
    public final HeterogeneousMap A00;
    public final C86I A01;
    public final InterfaceC22053Aep A02;
    public final InterfaceC164647mX A03;
    public final int A04;
    public final C1GB A05;
    public final C44101wk A06;
    public final C6BA A07;
    public final List A08;
    public final boolean A09;

    public C86K(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, HeterogeneousMap heterogeneousMap, C86I c86i, InterfaceC22053Aep interfaceC22053Aep, InterfaceC164647mX interfaceC164647mX, List list, int i, boolean z) {
        C24750yX.A0G(heterogeneousMap, 4);
        C24750yX.A0G(c86i, 9);
        this.A06 = c44101wk;
        this.A07 = c6ba;
        this.A03 = interfaceC164647mX;
        this.A00 = heterogeneousMap;
        this.A05 = c1gb;
        this.A04 = i;
        this.A08 = list;
        this.A02 = interfaceC22053Aep;
        this.A01 = c86i;
        this.A09 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C168337u4 c168337u4 = (C168337u4) C2J4.A00(c479229a, new C186578qG(this, 43), new Object[]{this.A02});
        C86I c86i = this.A01;
        InterfaceC164647mX interfaceC164647mX = this.A03;
        Object objA00 = C2J4.A00(c479229a, new C186578qG(this, 42), new Object[]{c86i, interfaceC164647mX});
        C1GB c1gbA00 = AbstractC169227va.A00(this.A06, this.A07, (C131016Ek) C2J4.A00(c479229a, new C186698qT(11, objA00, this), new Object[]{interfaceC164647mX, objA00}), c168337u4, this.A08, this.A04);
        InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(C1297669b.A00);
        if (interfaceC118405heB09 == null) {
            throw C18N.A0j();
        }
        C28u c28u = (!((C130816Dl) interfaceC118405heB09).A02 || this.A09) ? C28u.FLEX_START : C28u.FLEX_END;
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61672qw(C0RG.A0N, 100.0f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C2GO c2goA00 = C2GL.A00(c2h4.A00);
        c2goA00.A2P(c1gbA00);
        c2goA00.A1z(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19011d);
        c2h4.A00(c2goA00.A2N());
        c2h4.A00(this.A05);
        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, c28u, null, null, false);
    }
}
