package p000X;

import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class G6O {
    public final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        return Build.VERSION.SDK_INT >= 30 && C18N.A1X(C1CO.A03(), 72339477036533199L) && (C18N.A0B(C1CO.A03(), 72620952013373685L) > ((long) threadSummary.A1B.size()) || !C18N.A1X(C1CO.A03(), 72339477036729808L));
    }
}
