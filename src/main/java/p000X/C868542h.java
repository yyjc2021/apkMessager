package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.42h */
/* loaded from: classes3.dex */
public final class C868542h {
    public boolean A00;
    public final C273418w A03 = C273518x.A00(16436);
    public final C273418w A04 = C273518x.A00(16398);
    public final C28291Dn A02 = (C28291Dn) C272118f.A01(131200);
    public final AnonymousClass497 A01 = (AnonymousClass497) C272118f.A01(65648);
    public final C868642i A05 = (C868642i) C272118f.A01(100655);

    /* JADX WARN: Removed duplicated region for block: B:30:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        AnonymousClass497 anonymousClass497 = this.A01;
        User userAwz = anonymousClass497.Awz();
        if (userAwz != null) {
            long j2 = userAwz.A0R;
            if (j2 != 0 && j2 != j) {
                throw C18N.A0k();
            }
            if (j2 == 0) {
                User userAwz2 = anonymousClass497.Awz();
                if (userAwz2 == null) {
                    return false;
                }
                C1CP c1cp = new C1CP();
                c1cp.A02(userAwz2);
                c1cp.A0K = j;
                anonymousClass497.Ctl(new User(c1cp));
                this.A02.A02(new Intent("com.facebook.orca.ACTION_MY_MONTAGE_FBID_ACQUIRED"));
            }
        }
        return true;
    }
}
