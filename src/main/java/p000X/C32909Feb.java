package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Feb */
/* loaded from: classes7.dex */
public final class C32909Feb {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:121:0x0148 A[Catch: IllegalArgumentException | NullPointerException -> 0x01dc, InterruptedException | ExecutionException -> 0x01e1, InterruptedException | ExecutionException -> 0x01e1, TryCatch #1 {IllegalArgumentException | NullPointerException -> 0x01dc, blocks: (B:86:0x0069, B:88:0x006f, B:90:0x0075, B:92:0x0080, B:94:0x008e, B:96:0x009d, B:98:0x00a3, B:100:0x00ae, B:102:0x00bc, B:104:0x00ca, B:105:0x00d3, B:106:0x00d7, B:108:0x00dd, B:110:0x00ef, B:112:0x0100, B:114:0x0109, B:116:0x0112, B:118:0x011d, B:120:0x0126, B:122:0x014d, B:136:0x01db, B:136:0x01db, B:135:0x01d7, B:135:0x01d7, B:123:0x0153, B:131:0x01cb, B:131:0x01cb, B:134:0x01d0, B:134:0x01d0, B:121:0x0148), top: B:145:0x0069 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(FbUserSession fbUserSession) {
        ImmutableList immutableListA0c;
        int i;
        HT4 ht4A0O;
        HT4 ht4;
        HT4 ht4A0F;
        HT4 ht4A0J;
        HT4 ht4A0G;
        HT4 ht4A0N;
        HT4 ht4A0J2;
        HT4 ht4A0K;
        C24750yX.A0G(fbUserSession, 0);
        ((G10) C273418w.A0D(this.A02)).A01.clear();
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) C18M.A00(787));
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A07("rank_types", immutableListM411of);
        graphQlQueryParamSetA0U.A05("num_ranks", ECH.A0s(immutableListM411of));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31324Ekj.class, null, "SearchContextLineQuery", null, "fbandroid", null, 1066208570, 0, 2852709288L, 2852709288L, false, true));
        try {
            C273418w.A0G(this.A01);
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) AbstractC93744aC.A0T(fbUserSession, c84793wtA0F).get();
            try {
                ImmutableList.Builder builder = ImmutableList.builder();
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, C31323Eki.class, 277495055)) == null || (ht4A0J = C18N.A0J(ht4A0F, C31322Ekh.class, 1432815320, -1164010843)) == null) {
                    immutableListA0c = C18N.A0c();
                } else {
                    ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J, C31321Ekg.class, 1410490655);
                    if (!immutableListA0q.isEmpty() && (ht4A0G = AbstractC165607oQ.A0G(immutableListA0q, 0)) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0G, C31320Ekf.class, -893946768)) != null && (ht4A0J2 = C18N.A0J(ht4A0N, C31319Eke.class, 100526016, 719154609)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J2, C31318Ekd.class, -252629254, -1420590425)) != null) {
                        immutableListA0c = AbstractC22354AkF.A0q(ht4A0K, C31317Ekc.class, -210647278);
                    }
                }
                C4GG c4ggA0e = C18N.A0e(immutableListA0c);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    C24750yX.A0F(ht4A0V);
                    HT4 ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V, C31316Ekb.class, -1020420562);
                    if (ht4A0N2 != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0N2, C31315Eka.class, -358245106, -728264925, -1637513166)) != null && ht4A0O.A0t(-147132913) != null && ht4A0O.A0t(1116694660) != null) {
                        String strA0t = ht4A0O.A0t(-147132913);
                        if (strA0t == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0t2 = ht4A0O.A0t(1116694660);
                        if (strA0t2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0v = ht4A0O.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(256), 1568838165);
                        FXu fXu = new FXu();
                        fXu.A02 = strA0t;
                        fXu.A00 = strA0t2;
                        fXu.A01 = strA0v;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) fXu);
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                GIL gil = (GIL) C273418w.A0D(this.A03);
                ECF.A0M(gil.A00).A09("SearchContextLineStoreHelper must not be called on the main thread");
                C7E3 c7e3 = gil.A01;
                SQLiteDatabase sQLiteDatabase = c7e3.get();
                AbstractC058503g.A01(sQLiteDatabase, 1435935879);
                try {
                    try {
                        sQLiteDatabase.delete("search_context_lines", null, null);
                        C4GG it = immutableListA01.iterator();
                        while (it.hasNext()) {
                            FXu fXu2 = (FXu) it.next();
                            SQLiteDatabase sQLiteDatabase2 = c7e3.get();
                            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                            contentValuesA0A.put("fbid", fXu2.A02);
                            contentValuesA0A.put("context_line", fXu2.A00);
                            contentValuesA0A.put("context_line_type", fXu2.A01);
                            AbstractC058503g.A00(-1597190342);
                            sQLiteDatabase2.insertWithOnConflict("search_context_lines", null, contentValuesA0A, 5);
                            AbstractC058503g.A00(329277399);
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        i = 2071866095;
                    } catch (Throwable th) {
                        AbstractC058503g.A03(sQLiteDatabase, 1896998135);
                        throw th;
                    }
                } catch (Exception e) {
                    C18960nH.A0J("SearchContextLineStoreHelper", "#replaceContextLines Exception when replacing context lines", e);
                    i = -114201042;
                }
                AbstractC058503g.A03(sQLiteDatabase, i);
                return true;
            } catch (IllegalArgumentException | NullPointerException e2) {
                C18960nH.A0S("SearchContextLineFetcher", e2, "SearchContextLineQueryResponse parse error");
                return true;
            }
        } catch (InterruptedException | ExecutionException e3) {
            C18960nH.A0S("SearchContextLineFetcher", e3, "fetchAndUpdateContextLines error");
            return false;
        }
    }
}
