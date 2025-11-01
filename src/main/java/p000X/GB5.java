package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GB5 {
    public static final String A06;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public FXG A03;
    public GTF A04;
    public C6GH A05;

    static {
        String name = GB5.class.getName();
        C24750yX.A0C(name);
        A06 = name;
    }

    public final Message A00(C32423FJq c32423FJq) {
        C24750yX.A0G(c32423FJq, 0);
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C32421FJo c32421FJoA0C = c32423FJq.A0C();
        if (c32421FJoA0C == null) {
            throw AnonymousClass001.A0O();
        }
        return this.A04.A0I(fbUserSession, ThreadKey.A0E(GFB.A00(fbUserSession, c32421FJoA0C)), c32423FJq);
    }
}
