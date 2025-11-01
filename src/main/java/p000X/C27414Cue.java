package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;

/* renamed from: X.Cue */
/* loaded from: classes6.dex */
public final class C27414Cue {
    public SettableFuture A00(FbUserSession fbUserSession, long j) {
        C112715Pz c112715Pz;
        MailboxCallback mailboxCallbackA00;
        SettableFuture settableFutureA0f = C18N.A0f();
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66406);
        if (C18N.A1X(C1CO.A08(), 36325068158031949L)) {
            C26115CSm c26115CSm = (C26115CSm) C1C7.A05(fbUserSession, 83144);
            SettableFuture settableFutureA0f2 = C18N.A0f();
            Map map = c26115CSm.A01;
            Long lValueOf = Long.valueOf(j);
            if (map.get(lValueOf) != null) {
                Object obj = c26115CSm.A01.get(lValueOf);
                if (obj == null) {
                    obj = null;
                }
                settableFutureA0f2.set(obj);
                return settableFutureA0f;
            }
            c112715Pz = (C112715Pz) C273418w.A0D(c273418wA02);
            mailboxCallbackA00 = new C28276DSw(19, j, settableFutureA0f2, c26115CSm);
        } else {
            c112715Pz = (C112715Pz) C273418w.A0D(c273418wA02);
            mailboxCallbackA00 = C22388Ako.A00(settableFutureA0f, 117);
        }
        C24750yX.A0F(c112715Pz.A00(mailboxCallbackA00, j));
        return settableFutureA0f;
    }
}
