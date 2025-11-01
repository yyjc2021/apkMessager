package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1hU */
/* loaded from: classes2.dex */
public final class C36271hU implements C4KW {
    public static final String __redex_internal_original_name = "MsysMontageListLoader";
    public C4G2 A00;
    public final Context A01;
    public final C1Ae A02;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C36291hW A08;
    public final ExecutorService A09 = (ExecutorService) C272118f.A01(16422);
    public final C273418w A03 = C273518x.A00(284);

    public C36271hU(C1Ae c1Ae) {
        this.A02 = c1Ae;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A04 = C273318u.A03(interfaceC76673fl, 65657);
        this.A07 = C273518x.A00(98440);
        this.A08 = (C36291hW) C272118f.A01(68038);
        this.A06 = C273318u.A03(interfaceC76673fl, 16672);
        this.A05 = C273518x.A00(68201);
    }

    public static final String A00(C36271hU c36271hU, Long l, String str, String str2) {
        C0C9 c0c9 = (C0C9) c36271hU.A03.A00.get();
        return l != null ? c0c9.A04(l, str, str2, false) : c0c9.A04(null, str, str2, false);
    }

    @Override // p000X.C4EX
    public void AEA() {
    }

    @Override // p000X.C4KW
    public void BeG(FbUserSession fbUserSession, C4GB c4gb, Executor executor) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList immutableListBuild;
        C24750yX.A0G(executor, 1);
        C24750yX.A0G(fbUserSession, 2);
        C62942t2 c62942t2 = new C62942t2(3, fbUserSession, c4gb, this);
        C476727y c476727y = new C476727y((C4GJ) C1C7.A01(null, this.A02.A00.A00, fbUserSession, 16585));
        this.A05.A00.get();
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324836229797821L);
        if (zAc4) {
            C36641i6 c36641i6 = (C36641i6) C273418w.A0D(this.A06);
            EnumC38231l6 enumC38231l6 = EnumC38231l6.A07;
            ImmutableList.Builder builder = ImmutableList.builder();
            try {
                SQLiteDatabase sQLiteDatabase = c36641i6.A03.get();
                String[] strArr = C36671i9.A01;
                C38171l0 c38171l0 = new C38171l0("entity_type", String.valueOf(enumC38231l6.dbValue));
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC36691iB.A04);
                Cursor cursorQuery = sQLiteDatabase.query(true, "contact_scores", strArr, c38171l0.A01(), c38171l0.A02(), null, null, AnonymousClass001.A0e(" DESC", sbA0k), null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            String strA01 = AbstractC36691iB.A06.A01(cursorQuery);
                            if (strA01 != null) {
                                builder.add((Object) strA01);
                            }
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                } finally {
                }
            } catch (Exception e) {
                C18N.A0I(c36641i6.A01).softReport("MessagingContactsRankingStoreHelper_exception_getting_request_time_for_contact_score_type", e);
            }
            immutableListBuild = builder.build();
        } else {
            immutableListBuild = ImmutableList.builder().build();
        }
        if (immutableListBuild == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        Boolean boolValueOf = Boolean.valueOf(zAc4);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c476727y.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C56241Ryq(3, c476727y, boolValueOf, mailboxFutureImpl, immutableListBuild))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback(executor, c62942t2);
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A00 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        C476327u c476327u = (C476327u) obj;
        C24750yX.A0G(c476327u, 0);
        C02M.A05("MsysMontageListLoader.startLoad", -994606092);
        try {
            C02M.A05("MsysMontageListLoader.startLoad", -1187071269);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A02.A00.A00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            BeG(c476327u.A00, new C4GB() { // from class: X.27x
                public final /* synthetic */ C36271hU A01;

                @NeverInline
                public C476627x(C36271hU this) {
                    c36271hU = this;
                }

                @Override // p000X.C4GB
                public final void CBu(C36171hI c36171hI) {
                    C476327u c476327u2 = c476327u;
                    if (!c476327u2.A02) {
                        C81053pb c81053pb = (C81053pb) c36271hU.A04.A00.get();
                        EnumC476227t enumC476227t = c476327u2.A01;
                        ImmutableList immutableList = c36171hI.A00;
                        C24750yX.A0B(immutableList);
                        FbUserSession fbUserSession2 = c476327u2.A00;
                        C24750yX.A0G(enumC476227t, 0);
                        if (EnumC476227t.A02 != enumC476227t && !immutableList.isEmpty()) {
                            ImmutableList immutableListA00 = AbstractC33196FlX.A00(immutableList);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            C4GG c4ggA0e = C18N.A0e(immutableListA00);
                            while (c4ggA0e.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(c4ggA0e);
                                try {
                                    C24750yX.A0F(strA0h);
                                    builder.add((Object) C18O.A0c(strA0h));
                                } catch (NumberFormatException unused) {
                                }
                            }
                            C81053pb.A00(fbUserSession2, enumC476227t, c81053pb, C1C4.A01(builder));
                        }
                    }
                    C4G2 c4g2 = c36271hU.A00;
                    if (c4g2 != null) {
                        c4g2.CHR(c476327u2, c36171hI);
                    }
                }
            }, this.A09);
            C02M.A00(953179654);
            C02M.A00(831967519);
        } catch (Throwable th) {
            C02M.A00(-428069427);
            throw th;
        }
    }
}
