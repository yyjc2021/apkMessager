package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.G8r */
/* loaded from: classes7.dex */
public final class C34140G8r {
    public final /* synthetic */ C34111G5x A00;

    public C34140G8r(C34111G5x c34111G5x) {
        this.A00 = c34111G5x;
    }

    public void A00(User user) throws NumberFormatException {
        EVb eVb = this.A00.A0A;
        C34424GQq c34424GQq = (C34424GQq) AbstractC165617oR.A0l(eVb, 99573);
        FbUserSession fbUserSession = eVb.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        FNA fna = FNA.A02;
        EnumC32502FMu enumC32502FMu = EnumC32502FMu.A02;
        C0X0 c0x0 = eVb.mFragmentManager;
        C24750yX.A0C(c0x0);
        c34424GQq.A08(c0x0, fbUserSession, fna, enumC32502FMu, null, null, null, user);
    }
}
