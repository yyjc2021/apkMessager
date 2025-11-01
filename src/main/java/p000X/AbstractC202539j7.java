package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.User;

/* renamed from: X.9j7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202539j7 {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, User user) {
        C24750yX.A0G(fbUserSession, 0);
        C271918d c271918dA00 = C271918d.A00(67944);
        if (user != null) {
            C1CQ c1cq = user.A0e;
            if (!c1cq.equals(C1CQ.ARE_FRIENDS)) {
                if (c1cq != C1CQ.CANNOT_REQUEST) {
                    boolean z = user.A05 ? false : true;
                    if (!user.A0r.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) && ((C8VE) c271918dA00.get()).A00(fbUserSession, user) && z && !user.A05 && !user.A1z) {
                        if (!((C1YA) C272118f.A01(67656)).A00()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
