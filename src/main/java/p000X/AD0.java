package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public abstract class AD0 implements InterfaceC22286Aj6 {
    @Override // p000X.InterfaceC22286Aj6
    public boolean BVB() {
        return (this instanceof C9R8) || (this instanceof C9R9);
    }

    @Override // p000X.InterfaceC22286Aj6
    public boolean BY0() {
        return false;
    }

    @Override // p000X.InterfaceC22286Aj6
    public boolean BY1() {
        if (this instanceof C1918592c) {
            C273418w.A0G(((C1918592c) this).A00);
            return true;
        }
        if (this instanceof C189678wb) {
            C273418w.A0G(((C189678wb) this).A02);
            return true;
        }
        if (!(this instanceof C1918692d)) {
            return false;
        }
        C273418w.A0G(((C1918692d) this).A00);
        return true;
    }

    @Override // p000X.InterfaceC22286Aj6
    public boolean D7q(FbUserSession fbUserSession) {
        if (this instanceof C1918692d) {
            return !(((C8II) C1C7.A05(fbUserSession, 65974)).A0J.size() <= 1);
        }
        return false;
    }
}
