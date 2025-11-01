package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5Sd */
/* loaded from: classes4.dex */
public final class C113105Sd {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public C113105Sd(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 66681);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 49280);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 49279);
        this.A02 = C273518x.A00(68032);
    }

    public final AbstractMsysMessagesCollectionTranslator A00(ThreadKey threadKey) {
        C273418w c273418w;
        if (threadKey.A19()) {
            c273418w = this.A00;
        } else {
            boolean zA0a = ThreadKey.A0a(threadKey);
            if ((zA0a || ThreadKey.A0j(threadKey)) && ((MobileConfigUnsafeContext) C1OH.A00((C1OH) this.A02.A00.get())).Ac4(36317667929371399L)) {
                c273418w = this.A01;
            } else {
                if (!ThreadKey.A0r(threadKey) && !zA0a && !ThreadKey.A0j(threadKey) && !ThreadKey.A0Z(threadKey)) {
                    throw AnonymousClass001.A0q("No MessagesCollection translator available for the thread.");
                }
                c273418w = this.A03;
            }
        }
        return (AbstractMsysMessagesCollectionTranslator) c273418w.A00.get();
    }
}
