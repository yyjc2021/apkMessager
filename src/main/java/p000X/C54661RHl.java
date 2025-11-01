package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54661RHl implements InterfaceC55963RtL {
    public InterfaceC55963RtL A00 = new C54670RHu();

    public C54661RHl() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A00.BTS(interfaceC56085Rva);
    }

    @Override // p000X.InterfaceC55963RtL
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) {
        return this.A00.Ckh(interfaceC56108Rw8, c53417QGi);
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A00.CuT(j, j2);
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        return this.A00.DBG(interfaceC56108Rw8);
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
        this.A00.release();
    }
}
