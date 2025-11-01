package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* renamed from: X.2BJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2BJ {
    public String A00;
    public boolean A01;
    public String A02;
    public final C0M4 A03;
    public final C273418w A04;
    public final C273418w A05;
    public final boolean A06;
    public final boolean A07;
    public final Context A08;
    public final FbUserSession A09;
    public final C273418w A0A;
    public final C2BL A0B;
    public final C2BM A0C;
    public final C2BO A0D;

    public C2BJ(Context context, FbUserSession fbUserSession, C2B8 c2b8) {
        C24750yX.A0G(c2b8, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(context, 3);
        this.A09 = fbUserSession;
        this.A08 = context;
        this.A0A = C273518x.A00(67795);
        this.A0B = new C2BL(this);
        this.A0C = new C2BM(this);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 49244);
        this.A04 = C273318u.A01(context, 99848);
        this.A00 = "";
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 67334);
        this.A04.A00.get();
        this.A0D = new C2BO(fbUserSession, new WeakReference(context));
        this.A07 = c2b8 != C2B8.A03;
        this.A06 = AbstractC31971Xk.A00(context);
        this.A01 = false;
    }

    public static C2BP A00(C2BJ c2bj) {
        return (C2BP) c2bj.A03.get();
    }

    @NeverInline
    public static final C82l A01(C2BJ c2bj) {
        return (C82l) c2bj.A0A.A00.get();
    }

    public final void A02() {
        if (this.A07) {
            C2BP.A00(EnumC1722082m.CALL, A00(this), C05A.A0E());
            A01(this).A01();
            this.A01 = true;
        }
    }

    public final void A03() {
        if (this.A07) {
            C2BP.A00(EnumC1722082m.VIEW_PROFILE, A00(this), C05A.A0E());
            A01(this).A01();
            this.A01 = true;
        }
    }

    public final void A04() {
        if (!this.A07 || ((FbUserSessionImpl) this.A09).A04) {
            return;
        }
        C2BP c2bp = (C2BP) this.A03.get();
        c2bp.A0F = null;
        c2bp.A02 = null;
        c2bp.A00 = null;
        c2bp.A01 = null;
    }

    public final void A05(FO9 fo9) {
        if (this.A07) {
            if (this.A00 == null) {
                throw AnonymousClass001.A0O();
            }
            C2BP c2bpA00 = A00(this);
            String str = this.A00;
            String str2 = c2bpA00.A04;
            if (str2 != null) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "omnipicker_search_error_state");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("session_id", str2);
                    c62112rgA0A.A7f("query_string", str);
                    c62112rgA0A.A5q(fo9, "error_state");
                    c62112rgA0A.Beo();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(RankingLoggingItem rankingLoggingItem, ThreadSummary threadSummary, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, Integer num, Integer num2, Long l, String str, String str2, String str3, String str4, boolean z) {
        boolean z2;
        C24750yX.A0G(c51b, 1);
        if (this.A07) {
            C2BP c2bp = (C2BP) this.A03.get();
            String str5 = c2bp.A04;
            if (str5 != null) {
                Long lA05 = EEY.A05(str);
                FbUserSession fbUserSession = c2bp.A07;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "omnipicker_search_result_selected");
                if (c62112rgA0A.isSampled()) {
                    C30K c30k = new C30K();
                    c30k.A01(EEY.A00(c51b, "omnipicker_selected:undefinded"), "result_type");
                    c30k.A06("result_fbid", lA05);
                    c30k.A07("query_string", str2);
                    c30k.A06("result_index", num != null ? C18O.A0b(num) : null);
                    EnumC32522FNy enumC32522FNyA01 = GER.A01(dataSourceIdentifier);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (enumC32522FNyA01 != null) {
                        arrayListA0t.add(enumC32522FNyA01);
                    }
                    if (str2 != null && str2.length() == 0) {
                        c2bp.A03 = null;
                    }
                    C62112rg.A02(c30k, c62112rgA0A, c51b, interfaceC36423HSd);
                    c62112rgA0A.A7f("session_id", str5);
                    c62112rgA0A.A7u(AbstractC93724aA.A00(142), arrayListA0t);
                    c62112rgA0A.A0E("is_interop_thread");
                    c62112rgA0A.A7u("preselected_items", c2bp.A0C);
                    c62112rgA0A.A6X("ui_section_index", num2 != null ? C18O.A0b(num2) : null);
                    if (str4 != null && C2wZ.A00(c2bp.A0B, str2, str4)) {
                        c62112rgA0A.A5q(FOE.FB_USERNAME, AbstractC93724aA.A00(1079));
                    }
                    if (C18N.A1X(C1CO.A03(), 72343308148156242L) || C18N.A1X(C1CO.A03(), 72343308147959631L) || C18N.A1X(C1CO.A03(), 72343308148090705L) || C18N.A1X(C1CO.A03(), 72343308147894094L) || C18N.A1X(C1CO.A03(), 72343308148025168L)) {
                        c2bp.A0F = str5;
                        c2bp.A00 = EEY.A00(c51b, "omnipicker_selected:undefinded");
                        c2bp.A01 = lA05;
                        c2bp.A02 = Long.valueOf(c2bp.A08.now());
                    }
                    c62112rgA0A.A7f("query_session_id", c2bp.A03);
                    C18Q.A0N(c62112rgA0A, rankingLoggingItem);
                    if (l != null) {
                        c62112rgA0A.A6X("cm_group_id", l);
                    }
                    if (lA05 != null) {
                        C81393qD c81393qD = (C81393qD) C273418w.A0D(c2bp.A09);
                        long jLongValue = lA05.longValue();
                        if (C18N.A1X(C104234uA.A00(C81393qD.A01(c81393qD)), 72341444131625884L)) {
                            C81393qD.A02(fbUserSession, c81393qD, "omnipicker", AbstractC93724aA.A00(180), str5, 4, -1, 3, jLongValue);
                        }
                    }
                    c2bp.A03 = null;
                    c62112rgA0A.Beo();
                }
                c2bp.A0C.add(lA05);
            }
            this.A02 = null;
        }
        if (dataSourceIdentifier == null || interfaceC36423HSd == null) {
            return;
        }
        C2BL c2bl = this.A0B;
        C24750yX.A0G(C7BK.A00(dataSourceIdentifier.BJC()), 1);
        C2BJ c2bj = c2bl.A00;
        if (c2bj.A07) {
            C82l c82lA01 = A01(c2bj);
            boolean z3 = c2bj.A06;
            if (z) {
                c82lA01.A02 = threadSummary;
                c82lA01.A05 = str3;
                c82lA01.A04 = c51b;
                boolean z4 = true;
                if (threadSummary == null || !threadSummary.A0i.A1C()) {
                    z2 = false;
                } else {
                    z2 = true;
                    if (threadSummary.A1s == null) {
                    }
                }
                c82lA01.A08 = z2;
                if (threadSummary == null && !z3) {
                    z4 = false;
                }
                c82lA01.A06 = z4;
                c82lA01.A09 = z3;
                c82lA01.A07 = false;
                C0M4 c0m4 = c82lA01.A0B.A00;
                ((Handler) c0m4.get()).removeCallbacks(new C3WM(c82lA01));
                ((Handler) c0m4.get()).postDelayed(new C3WM(c82lA01), 2000L);
                ((Handler) c0m4.get()).removeCallbacks(new C3WL(c82lA01));
                ((Handler) c0m4.get()).postDelayed(new C3WL(c82lA01), c82lA01.A00 * 1000);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(ThreadSummary threadSummary, C51b c51b, ImmutableList immutableList, String str, boolean z, boolean z2) {
        Long lValueOf;
        Long lValueOf2;
        C2BM c2bm;
        if (this.A07) {
            C82l c82lA01 = A01(this);
            if (threadSummary != null) {
                lValueOf = Long.valueOf(threadSummary.A06);
                ThreadKey threadKey = threadSummary.A0i;
                if (threadKey != null) {
                    lValueOf2 = Long.valueOf(threadKey.A04);
                }
                c2bm = c82lA01.A01;
                if (c2bm != null && A00(c2bm.A00).A04 != null) {
                    c2bm.A00(c51b, !c82lA01.A07 ? C4SQ.A09 : C4SQ.A02, immutableList, lValueOf, lValueOf2, str, z, z2);
                }
                if (!this.A01) {
                    C2BP c2bp = (C2BP) this.A03.get();
                    C2BP.A00(EnumC1722082m.DWELL, c2bp, C05A.A0E());
                    c2bp.A0F = null;
                    c2bp.A02 = null;
                    c2bp.A00 = null;
                    c2bp.A01 = null;
                }
                this.A01 = false;
                A04();
            }
            lValueOf = null;
            lValueOf2 = null;
            c2bm = c82lA01.A01;
            if (c2bm != null) {
                c2bm.A00(c51b, !c82lA01.A07 ? C4SQ.A09 : C4SQ.A02, immutableList, lValueOf, lValueOf2, str, z, z2);
            }
            if (!this.A01) {
            }
            this.A01 = false;
            A04();
        }
    }

    public final void A08(ThreadSummary threadSummary, boolean z) {
        C2BO c2bo = this.A0D;
        A07(threadSummary, c2bo.A04(threadSummary), c2bo.A05(threadSummary), C2BO.A00(threadSummary != null ? threadSummary.A0i : null), z, ((C1072752b) this.A05.A00.get()).A04(threadSummary));
    }

    public final void A09(ThreadSummary threadSummary, boolean z) {
        String strA00;
        ImmutableList immutableListA0c;
        if (this.A07) {
            C82l c82lA01 = A01(this);
            ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
            C2BM c2bm = c82lA01.A01;
            if (threadKey == null || c2bm == null || A00(c2bm.A00).A04 == null) {
                return;
            }
            if (!c82lA01.A07) {
                c82lA01.A06 = true;
                c82lA01.A02 = threadSummary;
                c82lA01.A08 = z;
                return;
            }
            C4SQ c4sq = C4SQ.A09;
            C2BO c2bo = c82lA01.A03;
            if (c2bo != null) {
                strA00 = C2BO.A00(threadKey);
                immutableListA0c = c2bo.A05(threadSummary);
            } else {
                strA00 = "";
                immutableListA0c = C18N.A0c();
            }
            C2BO c2bo2 = c82lA01.A03;
            C51b c51bA04 = c2bo2 != null ? c2bo2.A04(threadSummary) : null;
            C1072752b c1072752b = (C1072752b) AbstractC29061Hl.A06(C1BN.A03(), 49244);
            c2bm.A00(c51bA04, c4sq, immutableListA0c, null, null, strA00, z, c1072752b != null ? c1072752b.A04(threadSummary) : false);
        }
    }

    public final void A0A(C51b c51b, InterfaceC36423HSd interfaceC36423HSd, String str, int i, int i2) {
        C24750yX.A0H(str, 0, c51b);
        A0B(c51b, interfaceC36423HSd, str, this.A00, i, i2);
    }

    public final void A0B(C51b c51b, InterfaceC36423HSd interfaceC36423HSd, String str, String str2, int i, int i2) {
        C24750yX.A0G(str, 0);
        if (!this.A07 || str.equals(this.A02)) {
            return;
        }
        C2BP c2bp = (C2BP) this.A03.get();
        String str3 = c2bp.A04;
        if (str3 != null) {
            Long lA05 = EEY.A05(str);
            List list = c2bp.A0C;
            list.remove(lA05);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "omnipicker_search_result_unselected");
            if (c62112rgA0A.isSampled()) {
                C30L c30l = new C30L();
                c30l.A06("result_index", C18N.A0l(i));
                c30l.A01(EEY.A00(c51b, "omnipicker_unselected:undefinded"), "result_type");
                c30l.A07("query_string", str2);
                c30l.A06("result_fbid", lA05);
                C62112rg.A02(c30l, c62112rgA0A, c51b, interfaceC36423HSd);
                c62112rgA0A.A6X("ui_section_index", C18N.A0l(i2));
                c62112rgA0A.A7f("session_id", str3);
                c62112rgA0A.A7u("preselected_items", list);
                c62112rgA0A.Beo();
            }
        }
        this.A02 = str;
    }

    public final void A0C(C51b c51b, C4SQ c4sq, ImmutableList immutableList, Long l, String str, boolean z, boolean z2) {
        if (!this.A07 || c4sq == C4SQ.A04 || c4sq == C4SQ.A0A) {
            return;
        }
        A00(this).A01(c51b, c4sq, immutableList, l, null, str, z, z2);
        A01(this).A00();
    }

    public final void A0D(EnumC32536FOm enumC32536FOm) {
        int i;
        int i2;
        C24750yX.A0G(enumC32536FOm, 0);
        if (this.A07) {
            C82l c82lA01 = A01(this);
            C2BM c2bm = this.A0C;
            FbUserSession fbUserSession = this.A09;
            Context context = this.A08;
            AbstractC272018e.A05(99848);
            c82lA01.A03 = new C2BO(fbUserSession, new WeakReference(context));
            C273418w.A0G(c82lA01.A0A);
            c82lA01.A00 = C18N.A08(C1CO.A03(), 72624783125186260L);
            c82lA01.A01 = c2bm;
            C2BP c2bpA00 = A00(this);
            c2bpA00.A04 = String.valueOf(((Random) C273418w.A0D(c2bpA00.A0A)).nextInt());
            c2bpA00.A0C.clear();
            c2bpA00.A06 = false;
            AbstractC33018Fhw abstractC33018Fhw = AbstractC33018Fhw.$redex_init_class;
            switch (enumC32536FOm.ordinal()) {
                case 1:
                    i = 1;
                    i2 = 1;
                    break;
                case 2:
                case 3:
                case 5:
                case 6:
                case 10:
                case 11:
                default:
                    i = 7;
                    i2 = 2;
                    break;
                case 4:
                case 8:
                    i = 4;
                    i2 = 2;
                    break;
                case 7:
                    i = 3;
                    i2 = 2;
                    break;
                case 9:
                    i = 2;
                    i2 = 2;
                    break;
                case 12:
                    i = 5;
                    i2 = 2;
                    break;
                case 13:
                    i = 6;
                    i2 = 2;
                    break;
            }
            String str = c2bpA00.A04;
            if (str != null) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "omnipicker_search_start");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("session_id", str);
                    C62112rg.A07(c62112rgA0A, AbstractC93724aA.A00(77), i);
                    C62112rg.A07(c62112rgA0A, "omnipicker_type", i2);
                    c62112rgA0A.Beo();
                }
            }
            if (C18N.A1X(C1CO.A03(), 72343308148156242L) || C18N.A1X(C1CO.A03(), 72343308147959631L) || C18N.A1X(C1CO.A03(), 72343308148090705L) || C18N.A1X(C1CO.A03(), 72343308147894094L) || C18N.A1X(C1CO.A03(), 72343308148025168L)) {
                c2bpA00.A0F = null;
                c2bpA00.A02 = null;
                c2bpA00.A00 = null;
                c2bpA00.A01 = null;
            }
        }
    }

    public final void A0E(Integer num) {
        int i;
        C24750yX.A0G(num, 0);
        C2BP c2bpA00 = A00(this);
        String str = c2bpA00.A04;
        if (str != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "omnipicker_search_create");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("session_id", str);
                AbstractC33018Fhw abstractC33018Fhw = AbstractC33018Fhw.$redex_init_class;
                switch (num.intValue()) {
                    case 0:
                        i = 3;
                        break;
                    case 1:
                        i = 5;
                        break;
                    case 2:
                        i = 2;
                        break;
                    case 3:
                        i = 1;
                        break;
                    case 4:
                        i = 4;
                        break;
                    default:
                        i = 6;
                        break;
                }
                C62112rg.A07(c62112rgA0A, "entry_point", i);
                C34781ei.A02((C34781ei) C272118f.A01(67762));
                c62112rgA0A.A7f("ai_home_version", C18N.A1V(C1DO.A0A, C1CO.A03(), 72340211476140510L) ? "ai_studio_v1.5" : "ai_home");
                c62112rgA0A.Beo();
            }
            c2bpA00.A06 = C18O.A1W(num, C0RG.A0j);
        }
    }

    public final void A0F(String str) {
        C2BP c2bpA00;
        String str2;
        if (C24750yX.areEqual(str, this.A00)) {
            return;
        }
        if (this.A07 && (str2 = (c2bpA00 = A00(this)).A04) != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "omnipicker_search_query_changed");
            if (c2bpA00.A03 == null) {
                c2bpA00.A03 = String.valueOf(((Random) C273418w.A0D(c2bpA00.A0A)).nextInt());
            }
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("session_id", str2);
                c62112rgA0A.A7f("query_session_id", c2bpA00.A03);
                c62112rgA0A.A7f("query_string", str);
                c62112rgA0A.A6X("query_length", Long.valueOf(str == null ? 0L : str.length()));
                c62112rgA0A.Beo();
            }
        }
        this.A00 = str;
    }

    public final boolean A0G() {
        return this.A07 && ((C2BP) this.A03.get()).A0F != null;
    }

    public final boolean A0H() {
        return A00(this).A04 != null;
    }
}
