package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.6Wa */
/* loaded from: classes4.dex */
public final class C135306Wa {
    public final C273418w A00 = C273518x.A00(68315);

    public final ThreadViewColorScheme A00(InterfaceC187048r6 interfaceC187048r6) {
        ThreadViewColorScheme threadViewColorSchemeAf5;
        return (interfaceC187048r6 == null || (threadViewColorSchemeAf5 = interfaceC187048r6.Af5()) == null) ? ((C84443wC) C273418w.A0D(this.A00)).A01() : threadViewColorSchemeAf5;
    }

    public final MigColorScheme A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        MigColorScheme migColorScheme;
        AbstractC93754aD.A1K(fbUserSession, context);
        ThreadViewColorScheme threadViewColorSchemeA00 = ((C181208fs) C1Y5.A00(C18M.A00(376), "All", new Object[]{fbUserSession, context, threadSummary.A0i, null, null, null})).A00();
        if (threadViewColorSchemeA00 != null && (migColorScheme = threadViewColorSchemeA00.A0E) != null) {
            return migColorScheme;
        }
        MigColorScheme migColorScheme2 = ((C84443wC) C273418w.A0D(this.A00)).A01().A0E;
        C24750yX.A0C(migColorScheme2);
        return migColorScheme2;
    }

    public final MigColorScheme A02(InterfaceC187048r6 interfaceC187048r6) {
        MigColorScheme migColorScheme = A00(interfaceC187048r6).A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme;
    }
}
