package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DaN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28430DaN implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    @NeverInline
    public C28430DaN(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66588);
        this.A01 = C273518x.A00(82586);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0V = C24750yX.A0V(interfaceC872644c, str);
        if (!AbstractC22353AkE.A1b(str)) {
            throw C18P.A0c(str);
        }
        ((InterfaceC22346Ak7) C273418w.A0D(this.A02)).B8q(new C28464DbF(this, zA0V ? 1 : 0));
    }
}
