package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class JW8 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41958JsT A01;

    public JW8(FbUserSession fbUserSession, C41958JsT c41958JsT) {
        this.A01 = c41958JsT;
        this.A00 = fbUserSession;
    }

    public void A00() {
        C41958JsT c41958JsT = this.A01;
        ((JZT) c41958JsT.A0E.get()).A01();
        C7TC c7tc = c41958JsT.A0L;
        if (c7tc != null) {
            C40221J5k c40221J5kA00 = c7tc.A00();
            if (c40221J5kA00.A05) {
                return;
            }
            c40221J5kA00.A05 = true;
            String str = c40221J5kA00.A04;
            if (str != null) {
                Message message = c41958JsT.A0N;
                ThreadKey threadKey = message.A0V;
                FbUserSession fbUserSession = this.A00;
                C180898f8 c180898f8 = (C180898f8) C1C7.A04(fbUserSession, 66664);
                C2S9 c2s9 = (C2S9) C1C7.A04(fbUserSession, 65705);
                if (!str.equals(message.A1f) || AbstractC209799ya.A00(message) == EphemeralMediaState.UNSEEN) {
                    if (((C54182bI) c41958JsT.A06.get()).A00(threadKey)) {
                        Preconditions.checkNotNull(threadKey);
                        String strA02 = c40221J5kA00.A03.A02();
                        Preconditions.checkNotNull(strA02);
                        Long lValueOf = Long.valueOf(threadKey.A0x());
                        Integer numValueOf = Integer.valueOf(AbstractC209799ya.A00(message).ordinal());
                        Long lValueOf2 = Long.valueOf(C18P.A0D(c41958JsT.A05));
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2s9.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C35686Gyj(c2s9, mailboxFutureImpl, lValueOf, numValueOf, lValueOf2, str, strA02, 0), false);
                    } else {
                        C138226de.A00(fbUserSession, (C138226de) c41958JsT.A0C.get(), str, "SEEN");
                    }
                    c41958JsT.A0T.add((Object) str);
                    c180898f8.A03.add(str);
                    return;
                }
                if (AbstractC209799ya.A00(message) == EphemeralMediaState.SEEN) {
                    if (((C54182bI) c41958JsT.A06.get()).A00(threadKey)) {
                        Preconditions.checkNotNull(threadKey);
                        String strA022 = c40221J5kA00.A03.A02();
                        Preconditions.checkNotNull(strA022);
                        Long lValueOf3 = Long.valueOf(threadKey.A0x());
                        Integer numValueOf2 = Integer.valueOf(AbstractC209799ya.A00(message).ordinal());
                        Long lValueOf4 = Long.valueOf(C18P.A0D(c41958JsT.A05));
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c2s9.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                        C18P.A1A(mailboxFutureImpl2, interfaceExecutorC879147rARm2, new C35686Gyj(c2s9, mailboxFutureImpl2, lValueOf3, numValueOf2, lValueOf4, str, strA022, 1), false);
                    } else {
                        C138226de.A00(fbUserSession, (C138226de) c41958JsT.A0C.get(), str, "REPLAY");
                    }
                    c41958JsT.A0S.add((Object) str);
                    c180898f8.A03.remove(str);
                }
            }
        }
    }
}
