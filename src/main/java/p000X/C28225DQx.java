package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.DQx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28225DQx implements InterfaceC164247lp {

    /* renamed from: $t */
    public final int f1278$t;
    public final Object A00;

    public C28225DQx(Object obj, int i) {
        this.f1278$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC164247lp
    public void Bs1(User user) throws NumberFormatException {
        int i = this.f1278$t;
        Object obj = this.A00;
        if (i != 0) {
            B63 b63 = (B63) obj;
            C34424GQq c34424GQq = (C34424GQq) AbstractC165617oR.A0l(b63, 99573);
            FNA fna = FNA.A0R;
            EnumC32520FNw enumC32520FNw = EnumC32520FNw.CHANNELS;
            C0X0 c0x0A09 = AbstractC22352AkD.A09(b63);
            FbUserSession fbUserSession = b63.A01;
            if (fbUserSession != null) {
                c34424GQq.A03(c0x0A09, enumC32520FNw, fbUserSession, b63.A05, fna, null, user);
                return;
            }
        } else {
            C23338B4i c23338B4i = (C23338B4i) obj;
            C34424GQq c34424GQq2 = (C34424GQq) AbstractC165617oR.A0l(c23338B4i, 99573);
            FNA fna2 = FNA.A0R;
            EnumC32520FNw enumC32520FNw2 = EnumC32520FNw.CMSG;
            C0X0 c0x0A092 = AbstractC22352AkD.A09(c23338B4i);
            FbUserSession fbUserSession2 = c23338B4i.A02;
            if (fbUserSession2 != null) {
                c34424GQq2.A03(c0x0A092, enumC32520FNw2, fbUserSession2, null, fna2, null, user);
                return;
            }
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164247lp
    public void CBT() {
    }

    @Override // p000X.InterfaceC164247lp
    public void CIP(User user) {
        if (this.f1278$t != 0) {
            B63.A01((B63) this.A00, user);
        }
    }
}
