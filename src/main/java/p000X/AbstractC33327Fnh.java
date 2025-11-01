package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Fnh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33327Fnh {
    public static void A00(Context context, FbUserSession fbUserSession, C273418w c273418w, C273418w c273418w2, C273418w c273418w3, C273418w c273418w4, C2B8 c2b8) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Long lValueOf;
        String str;
        C62112rg c62112rgA0A;
        Cursor cursorA00;
        Cursor cursorQuery;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C273318u.A05(context, 164204);
        new GJ3(fbUserSession, context);
        try {
            Cursor cursorA002 = ((C100924nV) C273418w.A0D(c273418w4)).A03.A00(fbUserSession, "", false);
            InterfaceC36432HSm interfaceC36432HSmA00 = cursorA002 == null ? InterfaceC36432HSm.A00 : C100924nV.A00(cursorA002, fbUserSession);
            while (true) {
                ThreadSummary threadSummaryBlU = interfaceC36432HSmA00.BlU();
                if (threadSummaryBlU == null) {
                    break;
                } else if (threadSummaryBlU.A1B.size() >= 3) {
                    arrayListA0t.add(threadSummaryBlU);
                }
            }
            C4GG c4ggA0e = C18N.A0e(((GT2) C273418w.A0D(c273418w3)).A07(fbUserSession, new SingletonImmutableSet(EnumC32503FMv.A09), "", -1));
            while (c4ggA0e.hasNext()) {
                C34181GBe c34181GBe = (C34181GBe) c4ggA0e.next();
                GRd gRd = (GRd) C273418w.A0D(c273418w);
                C24750yX.A0F(c34181GBe);
                ThreadSummary threadSummaryA03 = gRd.A03(c34181GBe);
                if (threadSummaryA03 != null) {
                    arrayListA0t.add(threadSummaryA03);
                }
            }
            arrayListA0t.size();
            C0M4 c0m4 = c273418w2.A00;
            C36621i4 c36621i4 = (C36621i4) c0m4.get();
            EnumC36231hP enumC36231hP = EnumC36231hP.A0A;
            C36641i6 c36641i6 = (C36641i6) C273418w.A0D(c36621i4.A00);
            try {
                SQLiteDatabase sQLiteDatabase = c36641i6.A03.get();
                C38171l0 c38171l0 = new C38171l0("score_type", String.valueOf(enumC36231hP.dbValue));
                cursorQuery = sQLiteDatabase.query(true, C18M.A00(1185), C36751iI.A01, c38171l0.A01(), c38171l0.A02(), null, null, null, ConstantsKt.CAMERA_ID_BACK);
            } catch (Exception e) {
                C18N.A0I(c36641i6.A01).softReport("MessagingContactsRankingStoreHelper_exception_getting_request_time_for_score_type", e);
                lValueOf = null;
            }
            try {
                lValueOf = cursorQuery.moveToFirst() ? Long.valueOf(ECH.A02(cursorQuery, C18M.A00(237))) : null;
                cursorQuery.close();
                Iterator it = arrayListA0t.iterator();
                int i = 0;
                int i2 = 0;
                while (it.hasNext()) {
                    ThreadSummary threadSummaryA0M = C18N.A0M(it);
                    if (threadSummaryA0M != null) {
                        String strA0g = C18O.A0g(threadSummaryA0M.A0i);
                        if (lValueOf == null || threadSummaryA0M.A0N <= lValueOf.longValue()) {
                            C36641i6 c36641i62 = (C36641i6) C273418w.A0D(((C36621i4) c0m4.get()).A00);
                            try {
                                cursorA00 = C36641i6.A00(c36641i62.A03.get(), enumC36231hP, ImmutableList.m411of((Object) strA0g), null, C36671i9.A02);
                            } catch (Exception e2) {
                                C18N.A0I(c36641i62.A01).softReport("MessagingContactsRankingStoreHelper_exception_getting_score_for_fbid", e2);
                            }
                            try {
                                if (cursorA00.moveToFirst()) {
                                    C36641i6.A02(cursorA00, enumC36231hP);
                                    cursorA00.close();
                                } else {
                                    cursorA00.close();
                                    i++;
                                }
                            } catch (Throwable th) {
                                if (cursorA00 != null) {
                                    try {
                                        cursorA00.close();
                                    } catch (Throwable th2) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    }
                                }
                                throw th;
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                if (c2b8 == C2B8.A0S) {
                    C5TV c5tv = (C5TV) AbstractC29061Hl.A04(context, fbUserSession, 49281);
                    int size = arrayListA0t.size();
                    C5UK c5ukA01 = C5TV.A01(c5tv);
                    if (c5ukA01.A0K == null) {
                        return;
                    }
                    c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2191));
                    if (!c62112rgA0A.isSampled()) {
                        return;
                    }
                    AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
                    c62112rgA0A.A6X("total_group_threads_count", ECH.A0t(c62112rgA0A, ECH.A0t(c62112rgA0A, C18N.A0l(i), "missing_score_group_threads_count", i2), "recent_group_threads_count", size));
                    AbstractC93764aE.A0u(c62112rgA0A);
                } else {
                    C273318u.A05(context, 67335);
                    C2BJ c2bjA00 = C2B3.A00(context, fbUserSession, c2b8);
                    int size2 = arrayListA0t.size();
                    if (!c2bjA00.A07 || (str = C2BJ.A00(c2bjA00).A04) == null) {
                        return;
                    }
                    c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1934));
                    if (!c62112rgA0A.isSampled()) {
                        return;
                    }
                    AbstractC93734aB.A1L(c62112rgA0A, str);
                    c62112rgA0A.A6X("total_group_threads_count", ECH.A0t(c62112rgA0A, ECH.A0t(c62112rgA0A, C18N.A0l(i), "missing_score_group_threads_count", i2), "recent_group_threads_count", size2));
                }
                c62112rgA0A.Beo();
            } finally {
            }
        } catch (Exception e3) {
            C18960nH.A0I("GroupMnetScoreStateFetcher", "exception with retrieving groups", e3);
        }
    }
}
