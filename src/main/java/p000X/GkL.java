package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class GkL implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f1857$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public GkL(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1857$t = i;
        this.A02 = obj;
        this.A00 = obj3;
        this.A04 = obj2;
        this.A03 = obj4;
        this.A01 = obj5;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws NumberFormatException {
        if (this.f1857$t != 0) {
            if (user == null) {
                ((Function1) this.A00).invoke(this.A01);
                return;
            }
            SettableFuture settableFutureA04 = ((C112695Px) AbstractC165617oR.A0o(this.A03)).A04((FbUserSession) this.A02, user, false);
            C273418w.A0J(((F1S) this.A04).A06, ED8.A00(this.A01, this.A00, 40), settableFutureA04);
            return;
        }
        if (user != null) {
            C34424GQq c34424GQq = (C34424GQq) C273318u.A05((Context) this.A02, 99573);
            FNA fna = FNA.A0D;
            AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) this.A00;
            C0X0 c0x0 = ((LD7) abstractC36523HXa).A02;
            MigColorScheme migColorScheme = abstractC36523HXa.A02.A01;
            c34424GQq.A05(c0x0, (FbUserSession) this.A04, null, fna, EnumC32502FMu.A0J, null, new C35602Gvd(this.A03, this.A01, 0), migColorScheme, null, user, true);
        }
    }
}
