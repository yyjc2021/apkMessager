package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EGE {
    public int A00;
    public final C0AF A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C4H8 A05;

    public EGE(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A04 = C273518x.A00(16426);
        this.A03 = AbstractC93734aB.A0W();
        this.A05 = new FDJ(this, 5);
        this.A01 = new C0AF(10);
    }

    public static final void A00(EGE ege, int i, boolean z) {
        C0AF c0af = ege.A01;
        FXp fXp = (FXp) AbstractC07690Bw.A00(c0af, i);
        if (fXp != null) {
            c0af.A07(i);
            if (z) {
                fXp.A02.cancel(false);
            }
            fXp.A00.run();
            if (c0af.A00() == 0) {
                ((InterfaceC89804Gu) AbstractC29061Hl.A06(ege.A02, 65714)).Coy(ege.A05);
            }
        }
    }

    public static final boolean A01(List list) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA00 = C8MF.A00((C8MC) it.next());
                if (strA00 == null || strA00.length() == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void A02() {
        ((C1CI) this.A03.A00.get()).A01();
        C0AF c0af = this.A01;
        int iA00 = c0af.A00();
        for (int i = 0; i < iA00; i++) {
            FXp fXp = (FXp) c0af.A05(i);
            if (fXp != null) {
                fXp.A02.cancel(false);
            }
        }
        c0af.A06();
        ((InterfaceC89804Gu) AbstractC29061Hl.A06(this.A02, 65714)).Coy(this.A05);
    }

    public final void A03(Runnable runnable, List list) {
        ECI.A1M(this.A03);
        if (A01(list)) {
            runnable.run();
            return;
        }
        int i = this.A00;
        this.A00 = i + 1;
        ScheduledFuture<?> scheduledFutureSchedule = AbstractC93754aD.A0z(this.A04).schedule(new RunnableC36042HCk(this, i), 2000L, TimeUnit.MILLISECONDS);
        C0AF c0af = this.A01;
        if (c0af.A00() == 0) {
            ((InterfaceC89804Gu) AbstractC29061Hl.A06(this.A02, 65714)).A6Q(this.A05);
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C8MC) it.next()).A03.A03);
        }
        Set setA0x = AbstractC12100Xa.A0x(arrayListA1R);
        C24750yX.A0F(scheduledFutureSchedule);
        C18P.A1J(setA0x, scheduledFutureSchedule);
        FXp fXp = new FXp();
        fXp.A01 = setA0x;
        fXp.A00 = runnable;
        fXp.A02 = scheduledFutureSchedule;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0af.A08(i, fXp);
    }
}
