package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Fd6 */
/* loaded from: classes7.dex */
public final class C32839Fd6 {
    public Context A00;

    public final void A00(FbUserSession fbUserSession, Function1 function1, int[] iArr, long j, boolean z, boolean z2, boolean z3) {
        GnU gnU = new GnU(fbUserSession, this, function1, iArr, z3, z, z2);
        C114295Yt c114295Yt = new C114295Yt(fbUserSession);
        String str = EnumC28011By.A0E.dbName;
        C24750yX.A0C(str);
        Long lValueOf = Long.valueOf(j);
        C1TG c1tg = (C1TG) C273418w.A0D(c114295Yt.A00);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1tg, 1);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new EKE(mailboxFutureImplA04, c1tg, lValueOf, null, str, null, null, Integer.MAX_VALUE, true, false, false, false, false, true, false, false, false, false, false, false, false, false, false), false);
        mailboxFutureImplA04.addResultCallback(new ED3(new C186618qK(gnU, 8), 7));
    }
}
