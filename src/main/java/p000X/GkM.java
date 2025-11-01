package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class GkM implements InterfaceC75793dd {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C125125um A04;
    public final /* synthetic */ boolean A05;

    public GkM(Context context, FbUserSession fbUserSession, C273418w c273418w, C125125um c125125um, long j, boolean z) {
        this.A02 = fbUserSession;
        this.A03 = c273418w;
        this.A04 = c125125um;
        this.A01 = context;
        this.A00 = j;
        this.A05 = z;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        if (user != null) {
            FbUserSession fbUserSession = this.A02;
            C273418w c273418w = this.A03;
            C125125um c125125um = this.A04;
            Context context = this.A01;
            long j = this.A00;
            boolean z = this.A05;
            SettableFuture settableFutureA04 = ((C112695Px) C273418w.A0D(c273418w)).A04(fbUserSession, user, false);
            settableFutureA04.addListener(new HFG(context, fbUserSession, c125125um, settableFutureA04, j, z), ECI.A17());
        }
    }
}
