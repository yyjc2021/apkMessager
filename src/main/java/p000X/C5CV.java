package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.5CV */
/* loaded from: classes4.dex */
public final class C5CV implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C57C c57c = (C57C) e7d;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c57c, 2);
        C22976Aun c22976Aun = new C22976Aun(c41681s6, new C22975Aum());
        C22975Aum c22975Aum = c22976Aun.A01;
        c22975Aum.A00 = fbUserSession;
        BitSet bitSet = c22976Aun.A02;
        bitSet.set(0);
        c22975Aum.A01 = c57c;
        bitSet.set(1);
        return c22976Aun.A2N();
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C57C.class;
    }
}
