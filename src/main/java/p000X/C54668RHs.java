package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54668RHs implements InterfaceC55963RtL {
    public int A00;
    public int A01;
    public InterfaceC56085Rva A02;
    public InterfaceC56102Rvs A03;
    public final int A04;
    public final int A05;
    public final String A06;

    public C54668RHs(int i, int i2, String str) {
        this.A04 = i;
        this.A05 = i2;
        this.A06 = str;
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A02 = interfaceC56085Rva;
        String str = this.A06;
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(1024, 4);
        this.A03 = interfaceC56102RvsDFQ;
        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
        c133136NoA0M.A01(str);
        c133136NoA0M.A02(str);
        InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102RvsDFQ);
        this.A02.ARX();
        InterfaceC56085Rva interfaceC56085Rva2 = this.A02;
        RIJ rij = new RIJ();
        rij.A00 = -9223372036854775807L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC56085Rva2.CuW(rij);
        this.A01 = 1;
    }

    @Override // p000X.InterfaceC55963RtL
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) {
        int i;
        int i2 = this.A01;
        if (i2 != 1) {
            if (i2 == 2) {
                return -1;
            }
            throw AbstractC50863Ofy.A0g();
        }
        InterfaceC56102Rvs interfaceC56102Rvs = this.A03;
        AbstractC116205dI.A01(interfaceC56102Rvs);
        int iCtI = interfaceC56102Rvs.CtI(interfaceC56108Rw8, 1024, true);
        if (iCtI == -1) {
            this.A01 = 2;
            i = 0;
            this.A03.CtU(null, 1, this.A00, 0, 0L);
        } else {
            i = this.A00 + iCtI;
        }
        this.A00 = i;
        return 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        if (j == 0 || this.A01 == 1) {
            this.A01 = 1;
            this.A00 = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        boolean z;
        int i = this.A04;
        if (i != -1) {
            z = this.A05 != -1;
        }
        AbstractC116205dI.A06(z);
        int i2 = this.A05;
        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(i2);
        InterfaceC56108Rw8.A01(c6ojA0R, interfaceC56108Rw8, i2);
        return c6ojA0R.A0G() == i;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
