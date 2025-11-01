package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.5D1 */
/* loaded from: classes4.dex */
public final class C5D1 implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C5D2 c5d2 = (C5D2) e7d;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c41681s6, c5d2, c79793nF);
        BY1 by1A05 = C25407Bw7.A05(c41681s6);
        C25407Bw7 c25407Bw7 = by1A05.A01;
        c25407Bw7.A01 = fbUserSession;
        by1A05.A02.set(0);
        c25407Bw7.A00 = ((AbstractC88894Cm) by1A05).A02.A01(c79793nF.A00);
        by1A05.A01.A02 = c5d2;
        BitSet bitSet = by1A05.A02;
        bitSet.set(1);
        AbstractC88894Cm.A00(bitSet, by1A05.A03);
        by1A05.A0D();
        C25407Bw7 c25407Bw72 = by1A05.A01;
        C24750yX.A0C(c25407Bw72);
        return c25407Bw72;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C5D2.class;
    }
}
