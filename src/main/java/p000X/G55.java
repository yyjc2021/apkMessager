package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.blocknux.NotReadyToBlockRestrictNuxFragment;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class G55 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C31761EsB A04;
    public NotReadyToBlockRestrictNuxFragment A05;
    public User A06;

    public static final void A00(G55 g55, C08T c08t) {
        FbUserSession fbUserSession = g55.A01;
        C31761EsB c31761EsB = g55.A04;
        c08t.invoke(fbUserSession, "", c31761EsB.A03, Long.valueOf(AbstractC22358AkJ.A0B(g55.A06)), c31761EsB.A01, c31761EsB.A02, null);
    }
}
