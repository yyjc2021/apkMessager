package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class NsB implements MailboxCallback {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ C71L A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public NsB(ThreadKey threadKey, C71L c71l, SettableFuture settableFuture, String str, boolean z) {
        this.A01 = c71l;
        this.A03 = str;
        this.A04 = z;
        this.A00 = threadKey;
        this.A02 = settableFuture;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C71L c71l;
        ECS ecs = (ECS) AbstractC22359AkK.A0z(obj);
        if (ecs == null || C18N.A04(ecs) == 0) {
            c71l = this.A01;
        } else {
            int iA04 = C18N.A04(ecs);
            for (int i = 0; i < iA04; i++) {
                int integer = ecs.mResultSet.getInteger(i, 2);
                c71l = this.A01;
                if (integer == c71l.A06) {
                    if (ecs.mResultSet.getInteger(i, 1) == 1) {
                        FbUserSession fbUserSession = c71l.A09;
                        String str = this.A03;
                        SettableFuture settableFuture = this.A02;
                        C71L.A04(fbUserSession, c71l);
                        C46255Lv7 c46255Lv7 = new C46255Lv7(fbUserSession, c71l, settableFuture, str);
                        c71l.A00 = c46255Lv7;
                        AbstractC45281yp.A00(c46255Lv7, AbstractC22357AkI.A0a(fbUserSession));
                        return;
                    }
                    if (ecs.mResultSet.getInteger(i, 1) == 2 && !this.A04) {
                        C71L.A05(c71l.A09, c71l, this.A02, this.A03);
                        return;
                    }
                }
            }
            c71l = this.A01;
        }
        FbUserSession fbUserSession2 = c71l.A09;
        String str2 = this.A03;
        boolean z = this.A04;
        ThreadKey threadKey = this.A00;
        SettableFuture settableFuture2 = this.A02;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 66926);
        String strValueOf = c71l.A0G;
        if (strValueOf == null) {
            C6XG c6xg = c71l.A0C;
            strValueOf = String.valueOf(c6xg != null ? c6xg.A00 : null);
        }
        GRJ.A02(c71l.A08, fbUserSession2, threadKey, new OP8(fbUserSession2, c273418wA02, threadKey, c71l, settableFuture2, str2, strValueOf, z));
    }
}
