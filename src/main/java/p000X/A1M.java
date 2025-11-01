package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes5.dex */
public final class A1M {
    public static final A1M A00 = new A1M();

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, User user, Capabilities capabilities) {
        boolean z;
        User userA0Y = C18P.A0Y();
        if (user != null && userA0Y != null) {
            C271918d c271918dA00 = C271918d.A00(67775);
            boolean zA0q = ThreadKey.A0q(threadSummary != null ? threadSummary.A0i : null);
            boolean zA1W = C18O.A1W(user.A0e, C1CQ.ARE_FRIENDS);
            if (!user.A0r.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)) {
                if (((C41321rL) C272118f.A01(66086)).A0A(fbUserSession) && zA0q && !zA1W) {
                    z = true;
                    if (user.A0B()) {
                    }
                    boolean zA00 = threadSummary == null ? ((C182648ig) c271918dA00.get()).A00(threadSummary, user) : false;
                    if (!user.A05 && !((C1YA) C272118f.A01(67656)).A00() && !userA0Y.A1z && !user.A1z && ((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 48) && !zA00 && z && capabilities.A00(8)) {
                        Object objA01 = C272118f.A01(67762);
                        if (capabilities.A00(243)) {
                            return true;
                        }
                        if (objA01 == null) {
                            objA01 = C272118f.A01(67762);
                        }
                        if (((C34781ei) objA01).A1S(capabilities)) {
                            return true;
                        }
                    }
                }
            }
            z = false;
            if (threadSummary == null) {
            }
            if (!user.A05) {
                Object objA012 = C272118f.A01(67762);
                if (capabilities.A00(243)) {
                }
            }
        }
        return false;
    }
}
