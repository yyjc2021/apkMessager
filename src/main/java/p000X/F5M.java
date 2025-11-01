package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class F5M extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;

    public Bundle A0g(ImmutableList immutableList) {
        C34684Gdc c34684Gdc = (C34684Gdc) this.A08.get();
        C24750yX.A0G(immutableList, 0);
        C34684Gdc.A02(new C6GI("thread_key", immutableList), c34684Gdc);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            FZO fzo = (FZO) this.A06.get();
            C273418w.A0G(fzo.A03);
            if (threadKeyA0m != null && threadKeyA0m.A1Q()) {
                C100654n3 c100654n3 = (C100654n3) C273418w.A0D(fzo.A02);
                c100654n3.A0E.get();
                C101154nt c101154nt = new C101154nt();
                String string = threadKeyA0m.toString();
                String strA00 = AbstractC76793hO.A00(190);
                AbstractC93744aC.A1C(c101154nt, strA00, string);
                AbstractC93744aC.A1C(c101154nt, "folder", EnumC28011By.A0M.dbName);
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                contentValuesA0A.putNull(strA00);
                AbstractC93754aD.A0F(c100654n3.A0F).update("threads", contentValuesA0A, c101154nt.A01(), c101154nt.A02());
                C101024nf c101024nf = c100654n3.A0I;
                long j = threadKeyA0m.A04;
                SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c101024nf.A01);
                try {
                    try {
                        try {
                            AbstractC058503g.A01(sQLiteDatabaseA0F, 267606741);
                            ContentValues contentValuesA0A2 = AbstractC93734aB.A0A();
                            AbstractC93744aC.A15(contentValuesA0A2, "montage_thread_fbid", 0L);
                            sQLiteDatabaseA0F.update("thread_users", contentValuesA0A2, "montage_thread_fbid=?", new String[]{Long.toString(j)});
                            sQLiteDatabaseA0F.setTransactionSuccessful();
                        } catch (SQLException e) {
                            C18960nH.A05(C101024nf.class, "SQLException", e);
                            throw e;
                        }
                    } catch (IllegalStateException e2) {
                        C18O.A0D().softReport("threads db closed", e2);
                    }
                } finally {
                    C101024nf.A00(sQLiteDatabaseA0F);
                }
            }
            ECJ.A0H(this.A03).A0R(threadKeyA0m);
            ((C45E) this.A07.get()).AFz(threadKeyA0m, AbstractC93724aA.A00(277));
        }
        return C18N.A0G();
    }

    public void A0h(ImmutableList immutableList) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            FZO fzo = (FZO) this.A06.get();
            C273418w.A0G(fzo.A03);
            if (threadKeyA0m != null && threadKeyA0m.A1Q()) {
                C101144ns c101144ns = (C101144ns) C273418w.A0D(fzo.A01);
                c101144ns.A01.get();
                FbUserSession fbUserSession = c101144ns.A00;
                Iterator it2 = Collections.unmodifiableCollection(((C48332Ba) C1C7.A04(fbUserSession, 65744)).A00.values()).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    User userA0Z = C18N.A0Z(it2);
                    if (threadKeyA0m.A04 == userA0Z.A0R) {
                        C48332Ba c48332Ba = (C48332Ba) C1C7.A04(fbUserSession, 65744);
                        C1CP c1cpA0j = ECH.A0j(userA0Z);
                        c1cpA0j.A0K = 0L;
                        c48332Ba.A04(ImmutableList.m411of((Object) ECF.A11(c1cpA0j)), true);
                        break;
                    }
                }
                C101074nl c101074nl = c101144ns.A03;
                C101104no c101104noA05 = C101074nl.A05(c101074nl);
                try {
                    ThreadSummary threadSummaryA07 = C101074nl.A07(c101074nl, threadKeyA0m);
                    if (threadSummaryA07 != null) {
                        C2MQ c2mqA0n = ECF.A0n(threadSummaryA07);
                        c2mqA0n.A0m = null;
                        c2mqA0n.A0f = null;
                        ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
                        C101074nl.A0K(c101074nl, threadSummaryA0q.A0c, threadSummaryA0q.A0g, threadSummaryA0q);
                        if (c101104noA05 != null) {
                            c101104noA05.close();
                        }
                        ThreadKey threadKey = threadSummaryA0q.A0i;
                        if (threadKey != null) {
                            C34589Gc0.A00(threadKey, (C34589Gc0) this.A04.get());
                        }
                    } else if (c101104noA05 != null) {
                        c101104noA05.close();
                    }
                } catch (Throwable th) {
                    if (c101104noA05 != null) {
                        try {
                            c101104noA05.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
            C0M4 c0m4 = this.A01;
            ECF.A0g(c0m4).A03(EnumC28011By.A0M, ImmutableList.m411of((Object) threadKeyA0m));
            ECF.A0g(c0m4).A03(EnumC28011By.A09, ImmutableList.m411of((Object) threadKeyA0m));
            ECF.A0g(c0m4).A03(EnumC28011By.A0Q, ImmutableList.m411of((Object) threadKeyA0m));
            ECF.A0g(c0m4).A03(EnumC28011By.A0V, ImmutableList.m411of((Object) threadKeyA0m));
        }
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
        H3R h3r = (H3R) C32394FEw.A00(c32394FEw, 7);
        C0M4 c0m4 = this.A09;
        A0h(ECJ.A0O(c0m4).A02(h3r.threadKeys));
        if (AbstractC35722Gzq.A0X(this.A02)) {
            AbstractC35722Gzq.A0U(this.A05, (ThreadKey) C18N.A0p(ECJ.A0O(c0m4).A02(h3r.threadKeys)), c32394FEw);
        }
    }
}
