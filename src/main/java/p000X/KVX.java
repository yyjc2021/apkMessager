package p000X;

import android.app.Activity;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KVX implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFlexController$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C55R A01;

    public KVX(FbUserSession fbUserSession, C55R c55r) {
        this.A01 = c55r;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C0M4 c0m4;
        Activity activityA0C;
        C55R c55r = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (!AbstractC93734aB.A0t(c55r.A03).A05(C18M.A00(187)) || (activityA0C = AbstractC93754aD.A0C((c0m4 = c55r.A01))) == null || ((InterfaceC76493fQ) c55r.A06.get()).D8b(fbUserSession)) {
            return;
        }
        C28991He c28991He = (C28991He) AbstractC272018e.A05(69206);
        C0M4 c0m42 = c55r.A02;
        if (C18N.A1W(C18N.A0Q(c0m42), C18N.A0T(c28991He.A0B)) || C18O.A06(C18N.A0Q(c0m42), C18N.A0T(c28991He.A0K)) <= C18P.A0D(c55r.A00)) {
            C48c c48cA0V = C18P.A0V(c0m42);
            c48cA0V.CkB(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0K), C18P.A0D(c55r.A00) + (C18N.A0B(C1CO.A08(), 36592107754226172L) * 60000));
            c48cA0V.commit();
            AbstractC93734aB.A0S(c0m4).A0M(null, AbstractC41811sK.A00(C0RG.A0I));
            if (C18N.A1X(C1CO.A08(), 36310632776336312L)) {
                c0m4.get();
            }
            try {
                ((Handler) c55r.A04.get()).post(new KY8(activityA0C, fbUserSession, new K9Q(c55r), c55r));
            } catch (RuntimeException | Exception e) {
                e.toString();
            }
        }
    }
}
