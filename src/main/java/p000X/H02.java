package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.sync.analytics.FullRefreshReason;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class H02 implements InterfaceC36361HPm {
    public final /* synthetic */ CallerContext A00;
    public final /* synthetic */ C5RR A01;
    public final /* synthetic */ FullRefreshReason A02;

    public H02(CallerContext callerContext, C5RR c5rr, FullRefreshReason fullRefreshReason) {
        this.A01 = c5rr;
        this.A00 = callerContext;
        this.A02 = fullRefreshReason;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC36361HPm
    public C34038G1g ASe() throws IllegalAccessException, InterruptedException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        Long lValueOf;
        C5RR c5rr;
        CallerContext callerContext;
        int i;
        short s;
        try {
            c5rr = this.A01;
            callerContext = this.A00;
            i = 250;
            s = 1;
        } catch (C79183m8 | FQI e) {
            C18960nH.A0I("MessagesSyncConnectionHandler", "doInitialFetch", e);
        }
        do {
            C34680GdY c34680GdY = (C34680GdY) c5rr.A09.get();
            ((C1XE) c34680GdY.A09.get()).A04(C28Q.A08, "fetchThreadList (Sync)");
            FetchThreadListResult fetchThreadListResultA00 = ((C32912Fef) c34680GdY.A0J.get()).A00(callerContext, new FetchThreadListParams(null, RequestPriority.A00, EnumC28011By.A0M, EnumC28201Db.A02, null, null, C0RG.A00, null, C18N.A08(C1CO.A08(), 36595213011192474L), 0));
            AnonymousClass066.A00(fetchThreadListResultA00);
            H97 h97Ben = ((InterfaceC36387HQm) c34680GdY.A0F.get()).Ben(callerContext);
            try {
                C32717Fa2 c32717Fa2 = (C32717Fa2) c34680GdY.A0K.get();
                AnonymousClass066.A04(((InterfaceC36387HQm) c32717Fa2.A03.get()).BYu());
                c32717Fa2.A00++;
                C100654n3 c100654n3A0H = ECJ.A0H(c34680GdY.A08);
                C0M4 c0m4 = c100654n3A0H.A0F;
                SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c0m4);
                AbstractC058503g.A01(sQLiteDatabaseA0F, 1571401826);
                try {
                    C0M4 c0m42 = c100654n3A0H.A06;
                    GE5 ge5 = (GE5) c0m42.get();
                    sQLiteDatabaseA0F.delete("folders", null, null);
                    ge5.A02(AbstractC101554oX.A01);
                    if (sQLiteDatabaseA0F.delete("threads", ConstantsKt.CAMERA_ID_BACK, null) == 0) {
                        c100654n3A0H.A08.get();
                    } else {
                        c100654n3A0H.A08.get();
                    }
                    C6GI c6gi = new C6GI(TraceFieldType.MsgType, Arrays.asList(Integer.toString(C2A9.A0M.dbKeyValue), Integer.toString(C2A9.A0A.dbKeyValue)));
                    ImmutableList.Builder builder = ImmutableList.builder();
                    ImmutableList immutableList = fetchThreadListResultA00.A07.A01;
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        builder.add((Object) C18N.A0M(it).A0i.A0z());
                    }
                    EYS eys = new EYS(AbstractC105354x7.A00(c6gi, new C6GI("thread_key", builder.build())));
                    builder.build();
                    int iDelete = sQLiteDatabaseA0F.delete("messages", eys.A01(), eys.A02());
                    C101084nm c101084nm = (C101084nm) c100654n3A0H.A0D.get();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("DbInsertThreadsHandler, ");
                    String strA0b = AnonymousClass001.A0b(eys.A02(), sbA0k);
                    synchronized (c101084nm) {
                        try {
                            if (AbstractC93764aE.A1F()) {
                                c101084nm.A01.clear();
                                C101084nm.A04(C101084nm.A01(null, c101084nm, null, "deleteAllThreadMessagesInDb", AbstractC10760Rg.A0h(strA0b, ", count=", iDelete)), c101084nm);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabaseA0F2 = AbstractC93754aD.A0F(c0m4);
                    AbstractC058503g.A01(sQLiteDatabaseA0F2, 451785660);
                    try {
                        try {
                            sQLiteDatabaseA0F2.delete(AbstractC76793hO.A00(695), "", new String[0]);
                            sQLiteDatabaseA0F2.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseA0F2, 1672936967);
                            for (EnumC57382hd enumC57382hd : EnumC57382hd.values()) {
                                ((GE5) c0m42.get()).A02((C101534oV) AbstractC101554oX.A06.A06("virtual_folders/").A06(enumC57382hd.dbName).A06(AbstractC93724aA.A00(227)));
                            }
                            ((GE5) c0m42.get()).A02(AbstractC101554oX.A01(EnumC28011By.A0Q));
                            c100654n3A0H.A0T(fetchThreadListResultA00);
                            sQLiteDatabaseA0F.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseA0F, -1049529670);
                            C0M4 c0m43 = c34680GdY.A03;
                            ECF.A0g(c0m43).A03.A0W();
                            ECF.A0g(c0m43).A08(fetchThreadListResultA00);
                            c34680GdY.A07.get();
                            h97Ben.close();
                            ECF.A0e(c34680GdY.A0E).A0L(C34680GdY.__redex_internal_original_name);
                            ((GSF) c34680GdY.A0I.get()).A06(c34680GdY.A00, immutableList, "FETCH_THREAD_LIST");
                            C32719Fa4 c32719Fa4 = ((GD6) c34680GdY.A0H.get()).A08;
                            c32719Fa4.A00.A00();
                            if (!immutableList.isEmpty()) {
                                long j = ((ThreadSummary) AbstractC93744aC.A0g(immutableList, 0)).A0N;
                                if (c32719Fa4.A03.compareAndSet(-1L, j)) {
                                    c32719Fa4.A01.A03(GHV.A01, Long.toString(j));
                                }
                            }
                            long j2 = fetchThreadListResultA00.A01;
                            if (immutableList.size() > 0) {
                                String strA0t = AbstractC10760Rg.A0t("Initial fetch finished, mid=", ((ThreadSummary) immutableList.get(0)).A1p, ", sid=", j2);
                                C18960nH.A0F("MessagesSyncConnectionHandler", strA0t);
                                c5rr.A0B.A0E(strA0t);
                            } else {
                                C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31392Elr.class, null, "InitialThreadListDataQuery", null, "fbandroid", null, -1891230360, 0, 2164040020L, 2164040020L, false, true));
                                FbUserSession fbUserSession = c5rr.A01;
                                c84793wtA0F.A00 = C1CL.A02(fbUserSession);
                                c5rr.A05.get();
                                C1OB c1obA02 = C1O9.A02(fbUserSession);
                                AbstractC93734aB.A1N(c84793wtA0F, 798981217579266L);
                                Object obj = c1obA02.A03(c84793wtA0F).get();
                                Preconditions.checkNotNull(obj);
                                Object obj2 = ((AbstractC1519679d) obj).A03;
                                Preconditions.checkNotNull(obj2);
                                HT4 ht4A0F = AbstractC165607oQ.A0F((HT4) obj2, C31391Elq.class, -1195216881);
                                Preconditions.checkNotNull(ht4A0F);
                                HT4 ht4A0J = C18N.A0J(ht4A0F, C31390Elp.class, 1754948465, 1533503818);
                                Preconditions.checkNotNull(ht4A0J);
                                String strA0t2 = ht4A0J.A0t(-1037975883);
                                Preconditions.checkNotNull(strA0t2);
                                j2 = Long.parseLong(strA0t2);
                                if (AbstractC22354AkF.A01(ht4A0J) != 0) {
                                    Thread.sleep(i);
                                    i *= 2;
                                    s = (short) (((short) (s + 1)) + 1);
                                }
                            }
                            if (j2 >= 0) {
                                z = false;
                                lValueOf = Long.valueOf(j2);
                            } else {
                                z = true;
                                lValueOf = null;
                            }
                            return new C34038G1g(z, lValueOf);
                        } catch (SQLException e2) {
                            C100654n3.A08(e2);
                            throw C0RU.createAndThrow();
                        }
                    } catch (Throwable th2) {
                        AbstractC058503g.A03(sQLiteDatabaseA0F2, -1029794086);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    AbstractC058503g.A03(sQLiteDatabaseA0F, 1643633429);
                    throw th3;
                }
            } catch (Throwable th4) {
                try {
                    h97Ben.close();
                } catch (Throwable th5) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th4, th5);
                }
                throw th4;
            }
        } while (s <= 3);
        z = true;
        lValueOf = null;
        return new C34038G1g(z, lValueOf);
    }

    @Override // p000X.InterfaceC36361HPm
    public void C4N(long j) {
        C18960nH.A0O("MessagesSyncConnectionHandler", "Failed to do initial fetch, backing off by %d ms.", C18N.A1a(j));
    }
}
