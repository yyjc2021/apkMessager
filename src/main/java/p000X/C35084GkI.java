package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GkI */
/* loaded from: classes7.dex */
public final class C35084GkI implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f1855$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C35084GkI(int i, Object obj, Object obj2, Object obj3) {
        this.f1855$t = i;
        this.A01 = obj3;
        this.A00 = obj2;
        this.A02 = obj;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws Resources.NotFoundException {
        switch (this.f1855$t) {
            case 0:
                if (user != null) {
                    C113665Uw c113665Uw = (C113665Uw) this.A02;
                    SettableFuture settableFutureA04 = ((C112695Px) C273418w.A0D(c113665Uw.A05)).A04(C273418w.A05(c113665Uw.A02), user, true);
                    C273418w.A0J(c113665Uw.A03, new C59393Tna(0, this.A00, c113665Uw, this.A01), settableFutureA04);
                    return;
                }
                return;
            case 1:
                C27638Cz5 c27638Cz5 = (C27638Cz5) this.A02;
                C136646ar c136646ar = (C136646ar) this.A01;
                Capabilities capabilities = Capabilities.A02;
                c136646ar.A1t(null, c27638Cz5.A0E, null, user, capabilities, C60V.A00, AbstractC22351AkC.A00(595), false);
                return;
            case 2:
                if (user != null) {
                    C1CQ c1cq = (C1CQ) this.A01;
                    GKH gkh = (GKH) this.A00;
                    View view = (View) this.A02;
                    int iOrdinal = c1cq.ordinal();
                    if (iOrdinal != 5) {
                        if (iOrdinal == 4) {
                            gkh.A01(view, user);
                            return;
                        }
                        if (iOrdinal == 3) {
                            DAU dau = (DAU) C273418w.A0D(gkh.A03);
                            FbUserSession fbUserSession = gkh.A02;
                            dau.A08(gkh.A01, GHO.A00, GHO.A01, GHO.A02, fbUserSession, null, new C35253Gom(gkh.A00, view, gkh, 3), user, null, false);
                            return;
                        }
                        return;
                    }
                    FbUserSession fbUserSession2 = gkh.A02;
                    C5TV c5tv = (C5TV) AbstractC29061Hl.A06(fbUserSession2, 49281);
                    C272118f.A01(66086);
                    if (c5tv.A0P() && C18N.A1X(C1CO.A03(), 72343308147631946L)) {
                        c5tv.A03();
                    }
                    DAU dau2 = (DAU) C273418w.A0D(gkh.A03);
                    Context context = gkh.A00;
                    C35252Gol c35252Gol = new C35252Gol(0, context, view, gkh, user);
                    dau2.A05(context, GHO.A01, GHO.A02, fbUserSession2, gkh.A04, null, c35252Gol, user, GHO.A00.toString(), false);
                    return;
                }
                return;
            default:
                Fragment fragment = (Fragment) this.A02;
                C273418w c273418w = (C273418w) this.A00;
                int i = EWH.A08;
                C273418w.A0G(c273418w);
                if (user == null) {
                    throw AnonymousClass001.A0O();
                }
                BlockUserFragment blockUserFragmentA00 = GGH.A00((ThreadSummary) this.A01, FNA.A0c, null, user);
                blockUserFragmentA00.A09 = null;
                C0A7 c0a7A0L = AbstractC22358AkJ.A0L(fragment);
                c0a7A0L.A0O(blockUserFragmentA00, EWH.A08);
                c0a7A0L.A06();
                return;
        }
    }
}
