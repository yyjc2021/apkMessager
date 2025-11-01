package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class EXv extends AbstractC49287NlN {
    public final AnonymousClass497 A00 = (AnonymousClass497) C272118f.A01(65648);
    public final C117635fx A01 = (C117635fx) AbstractC272018e.A05(131646);
    public final C34932Ghl A02 = new C34932Ghl(this);

    @Override // p000X.OWB
    public C4ZB AbL(FbUserSession fbUserSession) {
        return this.A02;
    }

    @Override // p000X.OWB
    public long B0X() {
        User userAwz = this.A00.Awz();
        return (userAwz == null || !userAwz.A1f) ? 604800000L : 86400000L;
    }
}
