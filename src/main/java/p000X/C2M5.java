package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.2M5 */
/* loaded from: classes2.dex */
public final class C2M5 {
    public final C273418w A00;
    public final C273418w A01;

    public C2M5(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 66058);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 16773);
    }

    public final C45G A00(int i) {
        C273418w c273418w;
        if (i == 4096) {
            c273418w = this.A00;
        } else {
            if (i != 0) {
                throw AnonymousClass001.A0q(AbstractC10760Rg.A0V("no translator for mailboxType ", i));
            }
            c273418w = this.A01;
        }
        return (C45G) c273418w.A00.get();
    }

    public final C45G A01(ThreadKey threadKey) {
        C273418w c273418w;
        if (threadKey.A19()) {
            c273418w = this.A00;
        } else {
            if (!ThreadKey.A0r(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0j(threadKey) && !threadKey.A1K() && !ThreadKey.A0Z(threadKey)) {
                throw C18P.A0r(threadKey, "no translator for threadKey type ", AnonymousClass001.A0k());
            }
            c273418w = this.A01;
        }
        return (C45G) c273418w.A00.get();
    }
}
