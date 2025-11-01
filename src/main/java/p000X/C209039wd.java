package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Calendar;
import java.util.Set;

/* renamed from: X.9wd */
/* loaded from: classes5.dex */
public final class C209039wd {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public Set A03;

    public static final FbSharedPreferences A00(C209039wd c209039wd) {
        return C273418w.A0B(c209039wd.A02);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(ThreadKey threadKey) {
        boolean z;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        if (C18N.A1V(c1do, interfaceC90164IoA08, 36318441023879021L)) {
            z = C9ZC.A07.A01(threadKey, C273418w.A0B(this.A02)) + C18N.A0A(c1do, C1CO.A08(), 36599916000646316L) < Calendar.getInstance().getTimeInMillis();
        }
        if (!C18N.A1X(C1CO.A08(), 36318441023485804L) || !z) {
            return false;
        }
        C9ZC c9zc = C9ZC.A07;
        return c9zc.A02(threadKey, C273418w.A0B(this.A02)) < C18N.A0B(C1CO.A08(), 36599916000253099L) && c9zc.A02(null, C273418w.A0B(this.A02)) < C18N.A0B(C1CO.A08(), 36599916000711853L);
    }
}
