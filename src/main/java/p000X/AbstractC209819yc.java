package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9yc */
/* loaded from: classes5.dex */
public abstract class AbstractC209819yc {
    public static final MediaViewerTheme A00(Context context, InterfaceC22290AjA interfaceC22290AjA) {
        List listAqR = interfaceC22290AjA.AqR(context);
        return new MediaViewerTheme((Integer) AbstractC12100Xa.A0X(listAqR), interfaceC22290AjA.BHC(context), interfaceC22290AjA.BHC(context), (listAqR == null || listAqR.isEmpty()) ? interfaceC22290AjA.BHM(context) : AnonymousClass001.A01(AbstractC12100Xa.A0U(listAqR)));
    }

    public static final void A01(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, Function1 function1) {
        C24750yX.A0G(migColorScheme, 1);
        C113045Rr c113045Rr = (C113045Rr) C1C7.A05(fbUserSession, 66234);
        C33291be c33291be = new C33291be();
        c33291be.A01 = 1;
        c33291be.A00 = 2;
        int iA01 = AnonymousClass001.A01(migColorScheme.CsK(c33291be.A00()));
        Executor executorA1F = AbstractC93734aB.A1F(16398);
        long jA0x = threadKey.A0x();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c113045Rr.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new AF0(5, jA0x, c113045Rr, mailboxFutureImplA04), false);
        mailboxFutureImplA04.addResultCallback(executorA1F, new AF5(fbUserSession, migColorScheme, c113045Rr, executorA1F, function1, iA01));
    }
}
