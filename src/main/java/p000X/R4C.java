package p000X;

import java.io.IOException;
import java.util.List;

/* loaded from: classes10.dex */
public final class R4C implements InterfaceC165187nV {
    public C52529Pow A00;
    public InterfaceC55707Rn8 A01;
    public RDO A02;
    public C6OB A03;

    private final void A00(long j, long j2) {
        for (int i = this.A00.A00; j2 > j && i > 0; i--) {
            RDO rdo = this.A02;
            if (rdo != null && j2 > j) {
                AbstractC93734aB.A1T(Long.valueOf(j), rdo.A0e, j2);
            }
            j++;
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void C64(EnumC139586g8 enumC139586g8, long j, long j2, long j3) {
    }

    @Override // p000X.InterfaceC165187nV
    public void C65(long j, long j2) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CPp() {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbC() {
        this.A03 = null;
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        C24750yX.A0G(c6ob, 1);
        RDO rdo = this.A02;
        if (rdo != null) {
            InterfaceC55897Rrz interfaceC55897Rrz = rdo.A0I;
            if (interfaceC55897Rrz != null && rdo.A07 == 2) {
                interfaceC55897Rrz.CbD(null, null, true);
            }
            if (c6ob.A07 != null) {
                C6OD c6odA00 = C6OD.A00(c6ob);
                String str = c6odA00 != null ? c6odA00.A0M : null;
                C132856Mm c132856Mm = rdo.A0S.A01;
                if (c132856Mm != null) {
                    C24750yX.A0G(str, 0);
                    C132176Jv c132176Jv = c132856Mm.A00.A0U;
                    String str2 = c132176Jv.A07;
                    if (str2 == null || !str.equals(str2)) {
                        c132176Jv.A07 = str;
                        c132176Jv.A06();
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void CbE(IOException iOException) throws NumberFormatException {
        C6OB c6ob;
        List listA0y;
        C24750yX.A0G(iOException, 0);
        if (this.A00.A02 && this.A02 != null && (iOException instanceof C127345zI) && (c6ob = this.A03) != null) {
            C127345zI c127345zI = (C127345zI) iOException;
            if (c127345zI.headerFields != null) {
                try {
                    C6OD c6odA00 = C6OD.A00(c6ob);
                    if (c6odA00 != null && c6odA00.A0C > 0 && (listA0y = AbstractC44810L6p.A0y("x-fb-next-valid-segment-id", c127345zI.headerFields)) != null && listA0y.size() > 0) {
                        long j = Long.parseLong((String) AbstractC93744aC.A0g(listA0y, 0));
                        C6OD c6odA002 = C6OD.A00(this.A03);
                        A00(c6odA002 != null ? c6odA002.A0C : 0L, j);
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.A03 = null;
    }

    @Override // p000X.InterfaceC162857jV
    public void CbH(String str, Object obj) throws NumberFormatException {
        C6OB c6ob;
        C6OD c6odA00;
        C24750yX.A0I(str, obj);
        if (this.A00.A01 && str.equals("x-fb-next-valid-segment-id") && (c6ob = this.A03) != null) {
            try {
                long j = Long.parseLong((String) obj);
                if (c6ob.A07 == null || (c6odA00 = C6OD.A00(c6ob)) == null) {
                    return;
                }
                long j2 = c6odA00.A0C;
                if (j2 > 0) {
                    A00(j2, j);
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbJ(C6OB c6ob, EnumC139586g8 enumC139586g8) {
        C24750yX.A0G(c6ob, 0);
        this.A03 = c6ob;
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void Cxk(long j) {
    }

    @Override // p000X.InterfaceC165187nV
    public void Cyb(String str) {
    }

    @Override // p000X.InterfaceC165187nV
    public void D5W(int i) {
    }
}
