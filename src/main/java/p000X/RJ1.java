package p000X;

import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class RJ1 implements InterfaceC55947Rt1 {
    public int A00;
    public long A01;
    public String A02;
    public List A03;
    public boolean A04;
    public InterfaceC56102Rvs[] A05;
    public int A06;

    @Override // p000X.InterfaceC55947Rt1
    public void AHt(C6OJ c6oj) {
        boolean z = this.A04;
        if (z) {
            int i = this.A00;
            if (i == 2) {
                if (c6oj.A05() == 0) {
                    return;
                }
                if (c6oj.A0B() != 32) {
                    this.A04 = false;
                    z = false;
                }
                this.A00 = 1;
                i = 1;
                if (!z) {
                    return;
                }
            }
            if (i == 1) {
                if (c6oj.A05() == 0) {
                    return;
                }
                if (c6oj.A0B() != 0) {
                    this.A04 = false;
                    z = false;
                }
                this.A00 = 0;
                if (!z) {
                    return;
                }
            }
            int i2 = c6oj.A01;
            int iA05 = c6oj.A05();
            for (InterfaceC56102Rvs interfaceC56102Rvs : this.A05) {
                c6oj.A0X(i2);
                interfaceC56102Rvs.CtJ(c6oj, iA05);
            }
            this.A06 += iA05;
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        int i = 0;
        while (true) {
            InterfaceC56102Rvs[] interfaceC56102RvsArr = this.A05;
            if (i >= interfaceC56102RvsArr.length) {
                return;
            }
            C52507PoZ c52507PoZ = (C52507PoZ) this.A03.get(i);
            c53979QkH.A03();
            C53979QkH.A02(c53979QkH);
            InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(c53979QkH.A00, 3);
            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
            C53979QkH.A02(c53979QkH);
            c133136NoA0M.A0W = c53979QkH.A01;
            c133136NoA0M.A01(this.A02);
            c133136NoA0M.A02("application/dvbsubs");
            c133136NoA0M.A0a = Collections.singletonList(c52507PoZ.A01);
            c133136NoA0M.A0Y = c52507PoZ.A00;
            InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102RvsDFQ);
            interfaceC56102RvsArr[i] = interfaceC56102RvsDFQ;
            i++;
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
        if (this.A04) {
            AbstractC116205dI.A06(AnonymousClass001.A1N((this.A01 > (-9223372036854775807L) ? 1 : (this.A01 == (-9223372036854775807L) ? 0 : -1))));
            for (InterfaceC56102Rvs interfaceC56102Rvs : this.A05) {
                InterfaceC56102Rvs.A01(interfaceC56102Rvs, this.A06, this.A01);
            }
            this.A04 = false;
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        if ((i & 4) != 0) {
            this.A04 = true;
            this.A01 = j;
            this.A06 = 0;
            this.A00 = 2;
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A04 = false;
        this.A01 = -9223372036854775807L;
    }
}
