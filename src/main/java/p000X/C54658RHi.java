package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.RHi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54658RHi implements InterfaceC55963RtL {
    public C132756Mc A00;

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(0, 3);
        RIS.A00(interfaceC56085Rva);
        interfaceC56085Rva.ARX();
        C132756Mc c132756Mc = this.A00;
        C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
        c133136NoA0N.A02("text/x-unknown");
        c133136NoA0N.A0U = c132756Mc.A0b;
        InterfaceC56102Rvs.A00(c133136NoA0N, interfaceC56102RvsDFQ);
    }

    @Override // p000X.InterfaceC55963RtL
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) {
        return interfaceC56108Rw8.DB0(Integer.MAX_VALUE) != -1 ? 0 : -1;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        return true;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
