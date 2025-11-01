package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.GlL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35146GlL implements HQ1 {

    /* renamed from: $t */
    public final int f1863$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C35146GlL(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1863$t = i;
        this.A03 = obj4;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    @Override // p000X.HQ1
    public void BxL() {
        if (2 - this.f1863$t == 0) {
            GSk gSk = (GSk) C273418w.A0D(((C32762Fb8) this.A03).A01);
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b((ThreadSummary) this.A02);
            FOX fox = (FOX) this.A00;
            C24750yX.A0G(fox, 2);
            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1780)), 143);
            if (C0JZ.A00(c56332fOA0I)) {
                ETP etp = new ETP();
                String strA01 = GSk.A01(etp, threadKeyA0b, null);
                ETO eto = new ETO();
                ECG.A1E(eto, strA01, -1L);
                ECJ.A0u(c56332fOA0I, GSk.A00(fox, null, fbUserSession, threadKeyA0b, gSk, ""), etp, eto);
            }
        }
    }

    @Override // p000X.HQ1
    public void C4K() {
        Context context;
        int i;
        switch (this.f1863$t) {
            case 0:
                context = ((C41681s6) this.A00).A0C;
                i = 2132020898;
                break;
            case 1:
                context = ((C41681s6) this.A00).A0C;
                i = 2132020899;
                break;
            default:
                return;
        }
        AbstractC165607oQ.A1D(context, i, 0);
    }

    @Override // p000X.HQ1
    public void onSuccess() {
        C41681s6 c41681s6;
        C2MG c2mg;
        switch (this.f1863$t) {
            case 0:
                C34225GDi c34225GDi = (C34225GDi) this.A01;
                c34225GDi.A03(((User) this.A03).A17, "profile_in_messenger_thread_action");
                c34225GDi.A02 = "make_admin_success";
                c34225GDi.A01();
                c41681s6 = (C41681s6) this.A00;
                c2mg = C2MG.A05;
                break;
            case 1:
                C34225GDi c34225GDi2 = (C34225GDi) this.A01;
                c34225GDi2.A03(((User) this.A03).A17, "profile_in_messenger_thread_action");
                c34225GDi2.A02 = "remove_admin_success";
                c34225GDi2.A01();
                c41681s6 = (C41681s6) this.A00;
                c2mg = C2MG.A04;
                break;
            default:
                return;
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(c2mg), "updateState:ThreadActionsMenuListComponent.updateAdminThreadAction");
        }
    }
}
