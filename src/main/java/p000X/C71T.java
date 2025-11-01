package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.StickerCapabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.71T */
/* loaded from: classes4.dex */
public final class C71T {
    public final C273418w A01 = C273518x.A00(49534);
    public final C273418w A03 = C273518x.A00(16963);
    public final C273418w A00 = C273518x.A00(131881);
    public final C273418w A02 = C273518x.A00(16494);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00fa A[Catch: Exception -> 0x0150, TryCatch #0 {Exception -> 0x0150, blocks: (B:99:0x0085, B:101:0x0092, B:103:0x00a8, B:104:0x00b2, B:117:0x00fa, B:123:0x0108, B:124:0x010c, B:127:0x012c, B:106:0x00b9, B:108:0x00bd, B:110:0x00d7, B:111:0x00e2, B:113:0x00e6), top: B:149:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0102 A[PHI: r2 r7 r9
      0x0102: PHI (r2v14 java.lang.String) = (r2v6 java.lang.String), (r2v17 java.lang.String) binds: [B:118:0x00ff, B:116:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String) binds: [B:118:0x00ff, B:116:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r9v3 java.lang.String) = (r9v0 java.lang.String), (r9v5 java.lang.String) binds: [B:118:0x00ff, B:116:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x015f A[PHI: r4
      0x015f: PHI (r4v1 X.Pgy) = (r4v0 X.Pgy), (r4v6 X.Pgy), (r4v6 X.Pgy) binds: [B:132:0x015b, B:88:0x003d, B:90:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0081  */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BTP A00(C71T c71t, Object obj, String str) {
        EnumC52235Pgy enumC52235Pgy;
        String strA0t;
        HT4 ht4A0J;
        ImmutableList immutableListA0a;
        ?? A0t;
        Iterator it;
        String str2;
        String strA0n;
        String strA0m;
        String strA0s;
        String strA0o;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        boolean z = obj instanceof C45828Lkq;
        if (!z || (ht4A0J4 = C18N.A0J((HT4) obj, C7I3.class, 25667638, -1103475365)) == null || (ht4A0J5 = C18N.A0J(ht4A0J4, C7I0.class, 96784904, -1313219614)) == null) {
            enumC52235Pgy = null;
            if (!z) {
                strA0t = null;
                if (z) {
                    ht4A0J2 = C18N.A0J((HT4) obj, C7I3.class, 25667638, -1103475365);
                    if (ht4A0J2 != null) {
                        immutableListA0a = ht4A0J2.A0c(1531715286, C7I2.class, -2108502377);
                        C24750yX.A0C(immutableListA0a);
                        A0t = AnonymousClass001.A0t();
                        it = immutableListA0a.iterator();
                        while (it.hasNext()) {
                        }
                    }
                    A0t = C17700kr.A00;
                } else if (obj instanceof C154127Hz) {
                    HT4 ht4A0J6 = C18N.A0J((HT4) obj, C154117Hy.class, 1959494868, -1288929259);
                    if (ht4A0J6 != null) {
                        immutableListA0a = ht4A0J6.A0a(1233269841, C154107Hx.class);
                        C24750yX.A0C(immutableListA0a);
                        A0t = AnonymousClass001.A0t();
                        it = immutableListA0a.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            try {
                                C273418w.A0G(c71t.A01);
                                str2 = str;
                            } catch (Exception e) {
                                C18960nH.A0H("GeneratedStickersFetcher", "Error parsing generated sticker", e);
                            }
                            if (next instanceof C7I2) {
                                C7I2 c7i2 = (C7I2) next;
                                strA0o = c7i2.A0o();
                                strA0n = ((C7I1) c7i2.A0L(-1421463617, C7I1.class, -383226919)) != null ? ((C7I1) c7i2.A0L(-1421463617, C7I1.class, -383226919)).A0n() : null;
                                strA0m = c7i2.A0m();
                            } else if (next instanceof C154107Hx) {
                                C154107Hx c154107Hx = (C154107Hx) next;
                                strA0m = c154107Hx.A0m();
                                strA0o = c154107Hx.A0o();
                                strA0n = ((C154097Hw) c154107Hx.A0L(-1421463617, C154097Hw.class, 897914669)) != null ? ((C154097Hw) c154107Hx.A0L(-1421463617, C154097Hw.class, 897914669)).A0n() : null;
                            } else if (next instanceof C154067Ht) {
                                C154067Ht c154067Ht = (C154067Ht) next;
                                strA0m = c154067Ht.A0m();
                                strA0o = c154067Ht.A0o();
                                strA0s = c154067Ht.A0s();
                                strA0n = null;
                                Uri uriA04 = strA0o == null ? C0C4.A04(strA0o) : null;
                                Uri uriA042 = strA0n != null ? C0C4.A04(strA0n) : null;
                                Preconditions.checkNotNull(strA0m);
                                Preconditions.checkNotNull(uriA04);
                                C143476nB c143476nB = new C143476nB();
                                C24750yX.A0G(strA0m, 0);
                                c143476nB.A0D = strA0m;
                                c143476nB.A0A = EnumC143496nE.PAIR_AI_GENERATED;
                                c143476nB.A0F = AbstractC165597oP.A00(185);
                                if (strA0s != null) {
                                    str2 = strA0s;
                                }
                                c143476nB.A0E = str2;
                                c143476nB.A08 = uriA04;
                                c143476nB.A01 = uriA042;
                                TriState triState = TriState.NO;
                                c143476nB.A03(new StickerCapabilities(triState, triState, TriState.YES, triState, triState, triState, triState));
                                A0t.add(c143476nB.A00());
                            } else {
                                strA0n = null;
                                strA0m = null;
                                strA0s = null;
                                if (strA0n != null) {
                                }
                                Preconditions.checkNotNull(strA0m);
                                Preconditions.checkNotNull(uriA04);
                                C143476nB c143476nB2 = new C143476nB();
                                C24750yX.A0G(strA0m, 0);
                                c143476nB2.A0D = strA0m;
                                c143476nB2.A0A = EnumC143496nE.PAIR_AI_GENERATED;
                                c143476nB2.A0F = AbstractC165597oP.A00(185);
                                if (strA0s != null) {
                                }
                                c143476nB2.A0E = str2;
                                c143476nB2.A08 = uriA04;
                                c143476nB2.A01 = uriA042;
                                TriState triState2 = TriState.NO;
                                c143476nB2.A03(new StickerCapabilities(triState2, triState2, TriState.YES, triState2, triState2, triState2, triState2));
                                A0t.add(c143476nB2.A00());
                            }
                            strA0s = null;
                            if (strA0o == null) {
                            }
                            if (strA0n != null) {
                            }
                            Preconditions.checkNotNull(strA0m);
                            Preconditions.checkNotNull(uriA04);
                            C143476nB c143476nB22 = new C143476nB();
                            C24750yX.A0G(strA0m, 0);
                            c143476nB22.A0D = strA0m;
                            c143476nB22.A0A = EnumC143496nE.PAIR_AI_GENERATED;
                            c143476nB22.A0F = AbstractC165597oP.A00(185);
                            if (strA0s != null) {
                            }
                            c143476nB22.A0E = str2;
                            c143476nB22.A08 = uriA04;
                            c143476nB22.A01 = uriA042;
                            TriState triState22 = TriState.NO;
                            c143476nB22.A03(new StickerCapabilities(triState22, triState22, TriState.YES, triState22, triState22, triState22, triState22));
                            A0t.add(c143476nB22.A00());
                        }
                    }
                    A0t = C17700kr.A00;
                } else {
                    if ((obj instanceof C154087Hv) && (ht4A0J = C18N.A0J((HT4) obj, C154077Hu.class, -1571217106, 1836473882)) != null) {
                        immutableListA0a = ht4A0J.A0a(-116803507, C154067Ht.class);
                        C24750yX.A0C(immutableListA0a);
                        A0t = AnonymousClass001.A0t();
                        it = immutableListA0a.iterator();
                        while (it.hasNext()) {
                        }
                    }
                    A0t = C17700kr.A00;
                }
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) A0t);
            C24750yX.A0F(immutableListCopyOf);
            return new BTP(enumC52235Pgy, immutableListCopyOf, strA0t, 12);
        }
        enumC52235Pgy = (EnumC52235Pgy) ht4A0J5.A0g(EnumC52235Pgy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        HT4 ht4A0J7 = C18N.A0J((HT4) obj, C7I3.class, 25667638, -1103475365);
        if (ht4A0J7 != null && (ht4A0J3 = C18N.A0J(ht4A0J7, C7I0.class, 96784904, -1313219614)) != null) {
            strA0t = ht4A0J3.A0t(-2109951279);
        }
        ht4A0J2 = C18N.A0J((HT4) obj, C7I3.class, 25667638, -1103475365);
        if (ht4A0J2 != null) {
        }
        A0t = C17700kr.A00;
        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) A0t);
        C24750yX.A0F(immutableListCopyOf2);
        return new BTP(enumC52235Pgy, immutableListCopyOf2, strA0t, 12);
    }

    public static final void A01(FbUserSession fbUserSession, String str) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("sticker_id", str);
        C84803wu c84803wu = new C84803wu(C154057Hs.class, "AddUserGeneratedAiStickers", null, null, "fbandroid", -337909499, 0, 3568578065L, 3568578065L, false, zA0Q);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(110746355);
        c1f6.build();
        ((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(new C99824lL(c84803wu));
    }

    public final C2AH A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return C2AA.A02(new O45(new C187868si(this, 28), 4), ((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C154127Hz.class, null, "FetchUserGeneratedAiStickers", null, "fbandroid", null, -522832517, 0, 1220168884L, 1220168884L, false, true))), C273418w.A0E(this.A03));
    }

    public final C2AH A03(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05("limit", 19);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C154087Hv.class, null, "FetchTrendingGeneratedAiStickers", null, "fbandroid", null, -1785500046, 0, 3896339652L, 3896339652L, false, true));
        c84793wtA0F.A0C(j);
        return C2AA.A02(new O45(new C187868si(this, 29), 4), ((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(c84793wtA0F), C273418w.A0E(this.A03));
    }

    public final SettableFuture A04(FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, String str, String str2, String str3, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        Context contextA00 = FbInjector.A00();
        SettableFuture settableFutureA0f = C18N.A0f();
        C24750yX.A0F(contextA00);
        GRJ.A02(contextA00, fbUserSession, threadKey, new OP7(fbUserSession, this, immutableList, settableFutureA0f, str, str2, str3, z));
        return settableFutureA0f;
    }
}
