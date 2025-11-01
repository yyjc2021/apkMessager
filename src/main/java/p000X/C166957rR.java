package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7rR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166957rR implements InterfaceC22133AgJ {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final FbUserSession A04;

    public C166957rR(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = threadKey;
        this.A04 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67913);
        this.A02 = C273318u.A00(82347);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 82163);
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* bridge */ /* synthetic */ boolean BWl(Object obj) {
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!C18N.A1X(((C1XH) C273418w.A0D(this.A01)).A00, 36315726625908860L) || !((C27494Cw4) C273418w.A0D(this.A02)).A00() || ((InterfaceC89114Dn) ((C21y) C273418w.A0D(this.A00)).A06().getValue()).BeV() != C21n.A04) {
            return false;
        }
        ThreadKey threadKey = this.A03;
        return (threadKey.A1A() || !threadKey.A1B() || interfaceC164647mX.AzT() == C5W3.A0W) ? false : true;
    }
}
