package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.58q */
/* loaded from: classes4.dex */
public final class C1086958q implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C24063BZk c24063BZkA05 = C25376Bvc.A05(c41681s6);
        C25376Bvc c25376Bvc = c24063BZkA05.A01;
        c25376Bvc.A00 = fbUserSession;
        BitSet bitSet = c24063BZkA05.A02;
        bitSet.set(0);
        c25376Bvc.A01 = (C1087058r) interfaceC163557ke;
        bitSet.set(1);
        return c24063BZkA05.A2N();
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1087058r.class;
    }
}
