package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class D43 {
    public static final D43 A00 = new D43();

    public final void A00(FbUserSession fbUserSession, String str, Function1 function1, long j) {
        C22388Ako c22388Ako;
        Executor executorA1F;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxCallback c28276DSw;
        AbstractC22356AkH.A1T(str, 1);
        if (C18N.A1X(C1CO.A08(), 2342167643581470493L)) {
            c22388Ako = new C22388Ako(function1, 105);
            executorA1F = AbstractC93734aB.A1F(16398);
            MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82432);
            z = false;
            interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            c28276DSw = new C28286DTg(mailboxFeatureA0Z, mailboxFutureImplA04, str, 0);
        } else {
            c22388Ako = new C22388Ako(function1, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
            executorA1F = AbstractC93734aB.A1F(16398);
            MailboxFeature mailboxFeatureA0Z2 = AbstractC22355AkG.A0Z(fbUserSession, 82432);
            z = false;
            interfaceExecutorC879147rARm = mailboxFeatureA0Z2.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            c28276DSw = new C28276DSw(0, j, mailboxFeatureA0Z2, mailboxFutureImplA04);
        }
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, c28276DSw, z);
        mailboxFutureImplA04.addResultCallback(executorA1F, c22388Ako);
    }
}
