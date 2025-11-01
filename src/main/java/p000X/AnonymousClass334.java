package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.334 */
/* loaded from: classes2.dex */
public final class AnonymousClass334 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2KA A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2O(FbUserSession fbUserSession) {
        this.A01.A02 = fbUserSession;
        this.A02.set(0);
    }

    public void A2P(InterfaceC78183kB interfaceC78183kB) {
        this.A01.A03 = interfaceC78183kB;
        this.A02.set(1);
    }
}
