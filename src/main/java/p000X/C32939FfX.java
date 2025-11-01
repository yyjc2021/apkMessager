package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FfX */
/* loaded from: classes7.dex */
public final class C32939FfX {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public ImmutableList A06;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A00(FbUserSession fbUserSession) {
        User userA00;
        ImmutableList immutableList = this.A06;
        if (immutableList.size() == 1) {
            C273418w.A0G(this.A05);
            ThreadKey threadKey = (ThreadKey) immutableList.get(0);
            if (ThreadKey.A0q(threadKey) && !threadKey.A1W() && (userA00 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(AbstractC93744aC.A0P(threadKey.A02))) != null && !userA00.A0D() && C18N.A1X(C273418w.A09(this.A04), 36312084472074667L)) {
                return true;
            }
        }
        return false;
    }
}
