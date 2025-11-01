package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.Executor;

/* renamed from: X.74P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74P implements InterfaceC30531Og {
    public final C4EB A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C49Y A05;

    public C74P(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC21955AdE interfaceC21955AdE) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(interfaceC21955AdE, 4);
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A02 = threadKey;
        C49Y c49y = (C49Y) C28231Dh.A01(context, 65619);
        this.A05 = c49y;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65743);
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(new C187698sN(this, interfaceC21955AdE, 3), "MONTAGE_MESSAGE_UPDATED_FOR_UI");
        this.A00 = c1Dq.A02();
    }

    public static final void A00(C74P c74p) {
        C5Rw.A01(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), (C5Rw) C273318u.A05(c74p.A03, 99300), c74p.A02, false, false).A03(new C8s4(c74p, 0));
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode != -2099842703) {
            if (iHashCode != -609719278) {
                if (iHashCode == -564819010 && str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated")) {
                    Executor executor = (Executor) C272118f.A01(16436);
                    if (C272118f.A01(131141) == C02P.A0D) {
                        executor.execute(new APV(this));
                        return;
                    } else {
                        if (this.A02.A1B()) {
                            A00(this);
                            return;
                        }
                        return;
                    }
                }
            } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
                C4EB c4eb = this.A00;
                if (c4eb.BaV()) {
                    return;
                }
                c4eb.Cm1();
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
            C4EB c4eb2 = this.A00;
            if (c4eb2.BaV()) {
                c4eb2.DGl();
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
