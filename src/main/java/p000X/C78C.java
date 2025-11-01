package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.78C, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C78C implements InterfaceC44631Kzp {
    public final ThreadKey A00;

    public C78C(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        return ((C131016Ek) interfaceC21908AcS).A01.A06 && ((C1280261g) new C271918d(68561).get()).A03(this.A00);
    }
}
