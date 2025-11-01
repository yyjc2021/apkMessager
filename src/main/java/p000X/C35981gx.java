package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.1gx */
/* loaded from: classes2.dex */
public final class C35981gx {
    public static final Function A09 = new C62682sc(9);
    public InterfaceC76673fl A00;
    public final C0M4 A03 = new C271918d((InterfaceC76673fl) null, 99367);
    public final C0M4 A08 = new C271918d((InterfaceC76673fl) null, 16672);
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 66044);
    public final C0M4 A05 = new C271818c(65723);
    public final C0M4 A02 = new C271818c(99368);
    public final C0M4 A06 = new C271918d((InterfaceC76673fl) null, 99346);
    public final C0M4 A01 = new C271818c(131160);
    public final C0M4 A07 = new C271818c(68690);

    public C35981gx(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0032, code lost:
    
        r0 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(AbstractC62122ri abstractC62122ri, GraphQLResult graphQLResult, EnumC36231hP enumC36231hP, ImmutableList immutableList, Exception exc, Exception exc2, Exception exc3, Object obj, String str, int i) {
        int size;
        ImmutableList immutableListA02;
        abstractC62122ri.A09(AbstractC36434HSp.A00(119), str);
        abstractC62122ri.A05(immutableList, "graphql_score_types");
        abstractC62122ri.A0A("graphql_result_is_null", AnonymousClass001.A1T(graphQLResult));
        try {
            Preconditions.checkNotNull(graphQLResult);
            immutableListA02 = GSR.A02(graphQLResult);
        } catch (Exception unused) {
        }
        int size2 = enumC36231hP == null ? immutableListA02.size() : GSR.A00(enumC36231hP, immutableListA02) != null ? 1 : -1;
        abstractC62122ri.A07("graphql_result_edge_count", size2);
        try {
            Preconditions.checkNotNull(graphQLResult);
            ImmutableList immutableListA022 = GSR.A02(graphQLResult);
            if (enumC36231hP != null) {
                size = GSR.A03(enumC36231hP, immutableListA022).size();
            } else {
                C4GG it = immutableListA022.iterator();
                size = 0;
                while (it.hasNext()) {
                    C31642Eq5 c31642Eq5 = (C31642Eq5) ((C30891Edg) it.next()).A0T(C31642Eq5.class, -212466043);
                    if (c31642Eq5 != null && c31642Eq5.A0w() != null) {
                        size += c31642Eq5.A0w().A0w().A0w().size();
                    }
                }
            }
        } catch (Exception unused2) {
            size = -1;
        }
        abstractC62122ri.A07("graphql_result_all_items_count", size);
        abstractC62122ri.A05(exc, "graphql_exception");
        abstractC62122ri.A0A("parsed_result_is_null", obj == null);
        abstractC62122ri.A07("parsed_result_count", i);
        abstractC62122ri.A05(exc2, "parse_exception");
        abstractC62122ri.A05(exc3, "store_exception");
    }

    public static void A01(C68623Br c68623Br, C35981gx c35981gx, Exception exc, boolean z) {
        AbstractC62122ri abstractC62122riA3q = C66362zQ.A00((C35291fi) c35981gx.A05.get()).A00.A3q("android_messenger_ranking_sync");
        if (abstractC62122riA3q.A0C()) {
            C3IA c3ia = c68623Br.A02;
            String str = c3ia != null ? c3ia.A03 : null;
            EnumC36231hP enumC36231hP = c68623Br.A01;
            abstractC62122riA3q.A07("contact_score_type", enumC36231hP.dbValue);
            ImmutableList immutableList = c68623Br.A03;
            GraphQLResult graphQLResult = c68623Br.A00;
            Exception exc2 = c68623Br.A04;
            int size = c3ia == null ? -1 : c3ia.A02.size();
            A00(abstractC62122riA3q, graphQLResult, z ? enumC36231hP : null, immutableList, exc2, c68623Br.A05, exc, c3ia, str, size);
            abstractC62122riA3q.A03();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:337:0x039d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A02(FbUserSession fbUserSession, ImmutableSet immutableSet) {
        ImmutableList immutableListBuild;
        C68613Bq c68613Bq;
        Exception e;
        boolean z;
        int size;
        C3IA c3ia;
        String strValueOf;
        C0M4 c0m4 = this.A07;
        C111475Kp c111475Kp = (C111475Kp) c0m4.get();
        EnumEntries enumEntries = EnumC36231hP.A01;
        C24750yX.A0G(immutableSet, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableSet);
        while (c4ggA0e.hasNext()) {
            arrayListA0t.add(String.valueOf(((EnumC36231hP) c4ggA0e.next()).dbValue));
        }
        String[] strArrA1b = C18O.A1b(arrayListA0t, 0);
        String strA06 = AbstractC29281Ij.A06("|", Arrays.copyOf(strArrA1b, strArrA1b.length));
        C24750yX.A0C(strA06);
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m42 = c111475Kp.A00.A00;
        if (C18N.A0W(c0m42).isMarkerOn(913972818)) {
            C18N.A0W(c0m42).markerPoint(913972818, "ranking_sync_requested");
            C18N.A0W(c0m42).markerAnnotate(913972818, ECE.A00(199), strA06);
            C18N.A0W(c0m42).markerAnnotate(913972818, "sync_type", "gql");
        }
        C0M4 c0m43 = this.A02;
        ((C3MN) c0m43.get()).A02(fbUserSession, immutableSet);
        C34333GIp c34333GIp = (C34333GIp) this.A03.get();
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableSet.iterator();
        while (it.hasNext()) {
            builder.add((Object) C3KB.A01((EnumC36231hP) it.next()));
        }
        ImmutableList immutableListBuild2 = builder.build();
        GraphQLResult graphQLResult = null;
        if (C34333GIp.A01(c34333GIp)) {
            Exception exc = new Exception("Blocked in the background during peak");
            c68613Bq = new C68613Bq();
            c68613Bq.A03 = immutableSet;
            c68613Bq.A01 = immutableListBuild2;
            c68613Bq.A00 = null;
            c68613Bq.A04 = exc;
            c68613Bq.A02 = null;
            c68613Bq.A05 = null;
        } else {
            C3MN c3mn = c34333GIp.A04;
            c3mn.A03(fbUserSession, immutableSet);
            Exception exc2 = null;
            try {
                c34333GIp.A02.get();
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                C84793wt c84793wtA00 = C34333GIp.A00(immutableListBuild2);
                c84793wtA00.A07 = new C53582a8(802523197203077L);
                e = null;
                graphQLResult = (GraphQLResult) c1obA02.A06(c84793wtA00).get();
            } catch (Exception e2) {
                e = e2;
            }
            boolean z2 = true;
            boolean zA1S = AnonymousClass001.A1S(e);
            C4GG c4ggA0e2 = C18N.A0e(immutableSet);
            while (c4ggA0e2.hasNext()) {
                C3MN.A00(c3mn, (EnumC36231hP) c4ggA0e2.next(), zA1S ? "finishGraphQL_with_exception:" : "finishGraphQL:");
            }
            if (graphQLResult != null) {
                c3mn.A04(fbUserSession, immutableSet);
                long jA0D = C18P.A0D(c34333GIp.A00);
                try {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C1F6 c1f6 = new C1F6();
                    C1F6 c1f62 = new C1F6();
                    ImmutableList immutableListA02 = GSR.A02(graphQLResult);
                    C4GG it2 = immutableSet.iterator();
                    while (it2.hasNext()) {
                        EnumC36231hP enumC36231hP = (EnumC36231hP) it2.next();
                        try {
                            builder2.add((Object) GSR.A01(enumC36231hP, GSR.A03(enumC36231hP, immutableListA02), GSR.A04(enumC36231hP, immutableListA02), jA0D));
                            c1f6.A08(enumC36231hP);
                        } catch (C79323mO e3) {
                            C18960nH.A0M("MessagingContactsScoreParser", "Exception when parsing contact scores: %s. Result for %s is invalid", e3, e3.getMessage(), enumC36231hP.toString());
                            c1f62.A08(enumC36231hP);
                        }
                    }
                    immutableListBuild = builder2.build();
                    ImmutableSet immutableSetBuild = c1f6.build();
                    ImmutableSet immutableSetBuild2 = c1f62.build();
                    C24750yX.A0G(immutableListBuild, 1);
                    C24750yX.A0J(immutableSetBuild, immutableSetBuild2);
                    z2 = false;
                } catch (Exception e4) {
                    immutableListBuild = null;
                    exc2 = e4;
                }
                C4GG c4ggA0e3 = C18N.A0e(immutableSet);
                while (c4ggA0e3.hasNext()) {
                    C3MN.A00(c3mn, (EnumC36231hP) c4ggA0e3.next(), z2 ? "finishParse_with_exception:" : "finishParse:");
                }
            } else {
                immutableListBuild = null;
            }
            c68613Bq = new C68613Bq();
            c68613Bq.A03 = immutableSet;
            c68613Bq.A01 = immutableListBuild2;
            c68613Bq.A00 = graphQLResult;
            c68613Bq.A04 = e;
            c68613Bq.A02 = immutableListBuild;
            c68613Bq.A05 = exc2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableList = c68613Bq.A02;
        boolean z3 = true;
        if (immutableList != null) {
            ((C3MN) c0m43.get()).A05(fbUserSession, immutableSet);
            C36641i6 c36641i6 = (C36641i6) this.A08.get();
            ((C1CI) c36641i6.A00.get()).A09("MessagingContactsRankingStoreHelper must not be called on the main thread");
            SQLiteDatabase sQLiteDatabase = c36641i6.A03.get();
            AbstractC058503g.A01(sQLiteDatabase, 2019800466);
            try {
                try {
                    C4GG it3 = immutableList.iterator();
                    while (it3.hasNext()) {
                        C3IA c3ia2 = (C3IA) it3.next();
                        C0M4 c0m44 = c36641i6.A02;
                        if ((C18N.A1X(C31991Xn.A01((C31991Xn) c0m44.get()), 72340009620541318L) && c3ia2.A01 == EnumC36231hP.A0J) || (C18N.A1X(C31991Xn.A01((C31991Xn) c0m44.get()), 72340009621917590L) && c3ia2.A01 == EnumC36231hP.A0I)) {
                            EnumC36231hP enumC36231hP2 = EnumC36231hP.A0B;
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            C4GG c4ggA0e4 = C18N.A0e(c3ia2.A02);
                            while (c4ggA0e4.hasNext()) {
                                C4LD c4ld = (C4LD) c4ggA0e4.next();
                                arrayListA0t2.add(new C4LD(c4ld.A02, enumC36231hP2, c4ld.A04, c4ld.A00, c4ld.A01));
                            }
                            c3ia2 = new C3IA(enumC36231hP2, C18N.A0d(arrayListA0t2), c3ia2.A03, c3ia2.A00);
                        }
                        C36641i6.A04(sQLiteDatabase, c3ia2);
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    C4GG it4 = immutableList.iterator();
                    while (it4.hasNext()) {
                        C3IA c3ia3 = (C3IA) it4.next();
                        C36241hQ c36241hQ = (C36241hQ) C1C7.A04(fbUserSession, 67889);
                        C0M4 c0m45 = c36641i6.A02;
                        if ((C18N.A1X(C31991Xn.A01((C31991Xn) c0m45.get()), 72340009620541318L) && c3ia3.A01 == EnumC36231hP.A0J) || (C18N.A1X(C31991Xn.A01((C31991Xn) c0m45.get()), 72340009621917590L) && c3ia3.A01 == EnumC36231hP.A0I)) {
                            c36241hQ.A01.remove(EnumC36231hP.A0B);
                        } else {
                            c36241hQ.A01.remove(c3ia3.A01);
                        }
                    }
                    AbstractC058503g.A03(sQLiteDatabase, 304356859);
                    e = null;
                } catch (Exception e5) {
                    e = e5;
                    C18N.A0I(c36641i6.A01).softReport("MessagingContactsRankingStoreHelper_exception_replacing_multiple_contact_scores", e);
                    AbstractC058503g.A03(sQLiteDatabase, -892342496);
                }
                C3MN c3mn2 = (C3MN) c0m43.get();
                boolean zA1S2 = AnonymousClass001.A1S(e);
                C4GG c4ggA0e5 = C18N.A0e(immutableSet);
                while (c4ggA0e5.hasNext()) {
                    C3MN.A00(c3mn2, (EnumC36231hP) c4ggA0e5.next(), zA1S2 ? "finishStore_with_exception:" : "finishStore:");
                }
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabase, -135220500);
                throw th;
            }
        } else {
            e = null;
        }
        C111475Kp c111475Kp2 = (C111475Kp) c0m4.get();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        ImmutableList immutableList2 = c68613Bq.A02;
        C4GG it5 = c68613Bq.A03.iterator();
        while (it5.hasNext()) {
            EnumC36231hP enumC36231hP3 = (EnumC36231hP) it5.next();
            if (immutableList2 != null) {
                C4GG it6 = immutableList2.iterator();
                while (it6.hasNext()) {
                    C3IA c3ia4 = (C3IA) it6.next();
                    if (c3ia4.A01 == enumC36231hP3) {
                        strValueOf = String.valueOf(c3ia4.A02.size());
                        break;
                    }
                }
                strValueOf = StrictModeDI.empty;
            } else {
                strValueOf = StrictModeDI.empty;
            }
            arrayListA0t3.add(AbstractC10760Rg.A0k(String.valueOf(enumC36231hP3.dbValue), "/", strValueOf));
        }
        String[] strArrA1b2 = C18O.A1b(arrayListA0t3, 0);
        Exception exc3 = c68613Bq.A04;
        if (exc3 == null && c68613Bq.A05 == null) {
            z = true;
            if (e != null) {
            }
        } else {
            z = false;
        }
        C0M4 c0m46 = c111475Kp2.A00.A00;
        if (C18N.A0W(c0m46).isMarkerOn(913972818)) {
            C18N.A0W(c0m46).markerPoint(913972818, "ranking_sync_results_received");
            C18N.A0W(c0m46).markerAnnotate(913972818, "ranking_results", strArrA1b2);
            C18N.A0W(c0m46).markerEnd(913972818, z ? (short) 2 : (short) 3);
        }
        try {
            AbstractC62122ri abstractC62122riA3q = C66362zQ.A00((C35291fi) this.A05.get()).A00.A3q("android_messenger_ranking_sync");
            if (abstractC62122riA3q.A0C()) {
                ImmutableSet immutableSet2 = c68613Bq.A03;
                abstractC62122riA3q.A05(new C36721iF(A09, immutableSet2), "contact_score_types");
                ImmutableList immutableList3 = c68613Bq.A02;
                String str = C0DB.A01(immutableList3) ? null : ((C3IA) immutableList3.get(0)).A03;
                ImmutableList immutableList4 = c68613Bq.A01;
                GraphQLResult graphQLResult2 = c68613Bq.A00;
                Exception exc4 = c68613Bq.A04;
                ImmutableList immutableList5 = c68613Bq.A02;
                if (immutableList5 == null) {
                    size = -1;
                } else {
                    C4GG it7 = immutableList5.iterator();
                    size = 0;
                    while (it7.hasNext()) {
                        size += ((C3IA) it7.next()).A02.size();
                    }
                }
                A00(abstractC62122riA3q, graphQLResult2, null, immutableList4, exc4, c68613Bq.A05, e, immutableList5, str, size);
                abstractC62122riA3q.A03();
                C4GG it8 = immutableSet2.iterator();
                while (it8.hasNext()) {
                    EnumC36231hP enumC36231hP4 = (EnumC36231hP) it8.next();
                    if (immutableList5 != null) {
                        C4GG it9 = immutableList5.iterator();
                        while (it9.hasNext()) {
                            c3ia = (C3IA) it9.next();
                            if (c3ia.A01 == enumC36231hP4) {
                                break;
                            }
                        }
                        c3ia = null;
                    } else {
                        c3ia = null;
                    }
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) C3KB.A01(enumC36231hP4));
                    GraphQLResult graphQLResult3 = c68613Bq.A00;
                    Exception exc5 = c68613Bq.A04;
                    Exception exc6 = c68613Bq.A05;
                    C68623Br c68623Br = new C68623Br();
                    c68623Br.A01 = enumC36231hP4;
                    c68623Br.A03 = immutableListM411of;
                    c68623Br.A00 = graphQLResult3;
                    c68623Br.A04 = exc5;
                    c68623Br.A02 = c3ia;
                    c68623Br.A05 = exc6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A01(c68623Br, this, e, true);
                }
            }
        } catch (Exception e6) {
            C18960nH.A0J("RankingSyncHelper", "Exception logging multiple status event", e6);
        }
        C3MN c3mn3 = (C3MN) c0m43.get();
        if (exc3 == null && c68613Bq.A05 == null && e == null) {
            z3 = false;
        }
        C4GG c4ggA0e6 = C18N.A0e(immutableSet);
        while (c4ggA0e6.hasNext()) {
            C3MN.A00(c3mn3, (EnumC36231hP) c4ggA0e6.next(), z3 ? "finish_with_exception:" : "finish:");
        }
        return immutableList;
    }
}
