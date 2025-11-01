package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.RHo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54664RHo implements InterfaceC55963RtL {
    public final C6OJ A00 = AbstractC50863Ofy.A0R(4);
    public final C54668RHs A01 = new C54668RHs(-1, -1, "image/heif");

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A01.BTS(interfaceC56085Rva);
    }

    @Override // p000X.InterfaceC55963RtL
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) {
        return this.A01.Ckh(interfaceC56108Rw8, c53417QGi);
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A01.CuT(j, j2);
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        interfaceC56108Rw8.A81(4);
        C6OJ c6oj = this.A00;
        boolean zA03 = InterfaceC56108Rw8.A03(c6oj, interfaceC56108Rw8, 4);
        if (c6oj.A0L() != 1718909296) {
            return zA03;
        }
        InterfaceC56108Rw8.A02(c6oj, interfaceC56108Rw8, 4, zA03 ? 1 : 0);
        if (c6oj.A0L() == 1751476579) {
            return true;
        }
        return zA03;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
