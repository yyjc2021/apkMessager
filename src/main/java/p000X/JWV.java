package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class JWV {
    public final C2IN A02 = (C2IN) C272118f.A01(65842);
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C02P A00 = (C02P) AbstractC93734aB.A11();

    /* JADX WARN: Removed duplicated region for block: B:22:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(FbUserSession fbUserSession) {
        boolean z;
        C2Vc c2Vc = (C2Vc) C1C7.A04(fbUserSession, 66676);
        if (this.A00 != C02P.A0Q || c2Vc.A00().isPresent()) {
            z = false;
        } else {
            z = true;
            if (C18N.A0Q(this.A01).Ac7(JK3.A02, false)) {
            }
        }
        return C18N.A0Q(this.A01).Ac7(JK3.A01, false) || z;
    }
}
