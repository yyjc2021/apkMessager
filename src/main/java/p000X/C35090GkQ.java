package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.GkQ */
/* loaded from: classes7.dex */
public final class C35090GkQ implements InterfaceC75793dd {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ FNA A02;
    public final /* synthetic */ EnumC32502FMu A03;
    public final /* synthetic */ HO9 A04;
    public final /* synthetic */ C34424GQq A05;
    public final /* synthetic */ InterfaceC36385HQk A06;
    public final /* synthetic */ User A07;

    public C35090GkQ(C0X0 c0x0, FbUserSession fbUserSession, FNA fna, EnumC32502FMu enumC32502FMu, HO9 ho9, C34424GQq c34424GQq, InterfaceC36385HQk interfaceC36385HQk, User user) {
        this.A05 = c34424GQq;
        this.A01 = fbUserSession;
        this.A07 = user;
        this.A02 = fna;
        this.A03 = enumC32502FMu;
        this.A00 = c0x0;
        this.A06 = interfaceC36385HQk;
        this.A04 = ho9;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws NumberFormatException {
        C34424GQq c34424GQq = this.A05;
        FbUserSession fbUserSession = this.A01;
        User user2 = user;
        if (user == null) {
            user2 = this.A07;
        }
        FNA fna = this.A02;
        EnumC32502FMu enumC32502FMu = this.A03;
        c34424GQq.A08(this.A00, fbUserSession, fna, enumC32502FMu, null, this.A04, this.A06, user2);
    }
}
