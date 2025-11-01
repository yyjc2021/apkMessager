package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class EXw extends AbstractC49287NlN {
    public final C3QB A02 = (C3QB) AbstractC272018e.A05(101098);
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public long A00 = 24;

    @Override // p000X.OWB
    public C4ZB AbL(FbUserSession fbUserSession) {
        return new C34933Ghm(fbUserSession, this);
    }

    @Override // p000X.OWB
    public long B0X() {
        return this.A00 * 3600000;
    }
}
