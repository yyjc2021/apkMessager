package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.5t2 */
/* loaded from: classes4.dex */
public final class C5t2 extends C4C0 {
    public C273418w A00;
    public AtomicReference A01;
    public InterfaceC880948m A02;

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        if (this.A02 == null) {
            this.A02 = AbstractC42681u7.A02(null, null, new C22429AlT(this, null, 47), AbstractC43061un.A01(AbstractC43031uk.A00()), 3);
        }
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        InterfaceC880948m interfaceC880948m = this.A02;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A02 = null;
    }
}
