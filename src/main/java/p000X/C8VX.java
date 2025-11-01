package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;

/* renamed from: X.8VX */
/* loaded from: classes5.dex */
public final class C8VX {
    public final FbUserSession A00;
    public final C273418w A01;
    public final HashMap A02;

    public C8VX(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(16587);
        this.A02 = new HashMap();
    }

    public final void A00(ThreadKey threadKey, String str) {
        this.A02.remove(str);
        ((C1OF) C273418w.A0D(this.A01)).A09(this.A00, threadKey, ECE.A00(368));
    }
}
