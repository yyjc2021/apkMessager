package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.GkN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35087GkN implements InterfaceC75793dd {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C40829JUg A03;
    public final /* synthetic */ UserKey A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ Function1 A06;

    public C35087GkN(FbUserSession fbUserSession, C273418w c273418w, ThreadKey threadKey, C40829JUg c40829JUg, UserKey userKey, String str, Function1 function1) {
        this.A04 = userKey;
        this.A00 = fbUserSession;
        this.A03 = c40829JUg;
        this.A01 = c273418w;
        this.A05 = str;
        this.A06 = function1;
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        if (user == null) {
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A04(this.A04.f3830id);
            c1cpA0g.A1w = true;
            user = ECF.A11(c1cpA0g);
        }
        C112695Px c112695Px = (C112695Px) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A00;
        SettableFuture settableFutureA04 = c112695Px.A04(fbUserSession, user, true);
        C40829JUg c40829JUg = this.A03;
        String str = this.A05;
        UserKey userKey = this.A04;
        C273418w.A0J(c40829JUg.A04, new C35940H8e(fbUserSession, this.A02, this.A06, userKey, c40829JUg, str, 1), settableFutureA04);
    }
}
