package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.1dh */
/* loaded from: classes2.dex */
public final class C34281dh {
    public final C1Ae A00;

    public C34281dh(C1Ae c1Ae) {
        this.A00 = c1Ae;
    }

    public final void A00(Fragment fragment, FbUserSession fbUserSession, final C4CP c4cp) throws Throwable {
        C24750yX.A0G(fbUserSession, 0);
        if (fragment instanceof C34291di) {
            C34291di c34291di = (C34291di) fragment;
            InterfaceC36344HOv interfaceC36344HOv = new InterfaceC36344HOv() { // from class: X.3Re
                @Override // p000X.InterfaceC36344HOv
                public void ARw() {
                }

                @Override // p000X.InterfaceC36344HOv
                public void ASn() {
                    c4cp.AGQ();
                }
            };
            InterfaceC36343HOu interfaceC36343HOu = new InterfaceC36343HOu() { // from class: X.3Rd
                @Override // p000X.InterfaceC36343HOu
                public boolean Bac() {
                    return true;
                }

                @Override // p000X.InterfaceC36343HOu
                public void CPm(NavigationTrigger navigationTrigger, User user) {
                    Context context = (Context) AbstractC272018e.A05(66026);
                    C24750yX.A0G(context, 1);
                    C51S c51s = (C51S) C28231Dh.A01(context, 65901);
                    UserKey userKey = user.A0n;
                    C24750yX.A0C(userKey);
                    ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
                    if (threadKeyA00 != null) {
                        C4CP c4cp2 = c4cp;
                        C141006ie c141006ie = new C141006ie();
                        c141006ie.A08 = threadKeyA00;
                        c141006ie.A09 = navigationTrigger;
                        c141006ie.A02(EnumC28021Bz.A0m);
                        c4cp2.Cg8(new ThreadViewParams(c141006ie));
                    }
                }
            };
            InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
            AbstractC272018e.A08(null, interfaceC76673fl, 99745);
            Fh4 fh4A00 = C34245GEo.A00((Context) AbstractC272018e.A08(null, interfaceC76673fl, 66026), c34291di.mFragmentManager, fbUserSession, interfaceC36343HOu, interfaceC36344HOv);
            c34291di.A06 = fh4A00;
            fh4A00.A02(fbUserSession, "people_subtab_search_tap");
        }
    }
}
