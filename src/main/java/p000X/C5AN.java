package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.5AN */
/* loaded from: classes4.dex */
public final class C5AN implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        IHI ihiA06 = C38699IVo.A06(c41681s6);
        C38699IVo c38699IVo = ihiA06.A01;
        c38699IVo.A00 = fbUserSession;
        BitSet bitSet = ihiA06.A02;
        bitSet.set(0);
        c38699IVo.A01 = (C5AO) interfaceC163557ke;
        bitSet.set(1);
        AbstractC88894Cm.A00(bitSet, ihiA06.A03);
        ihiA06.A0D();
        return ihiA06.A01;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AO.class;
    }
}
