package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* renamed from: X.5UK */
/* loaded from: classes4.dex */
public final class C5UK {
    public static final ImmutableList A0Y = ImmutableList.m412of((Object) C1CQ.CAN_REQUEST, (Object) C1CQ.OUTGOING_REQUEST);
    public int A00;
    public int A01;
    public int A02;
    public EEZ A03;
    public FbUserSession A04;
    public InterfaceC76673fl A05;
    public DataSourceIdentifier A06;
    public C51b A07;
    public FN5 A08;
    public ImmutableList A09;
    public Boolean A0A;
    public Boolean A0B;
    public Integer A0C;
    public Long A0D;
    public Long A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public boolean A0L;
    public boolean A0M;
    public InterfaceC36423HSd A0N;
    public String A0O;
    public boolean A0P;
    public final C0M4 A0R;
    public final C0M4 A0S;
    public final C0M4 A0U;
    public final boolean A0W;
    public final boolean A0X;
    public final InterfaceC12540aG A0Q = (InterfaceC12540aG) C272118f.A01(16518);
    public final C0M4 A0V = new C271818c(66086);
    public final InterfaceC17960lN A0T = (InterfaceC17960lN) C272118f.A01(131160);

    public C5UK(C45U c45u) {
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 66272);
        this.A0U = c271918d;
        this.A0S = new C271918d((InterfaceC76673fl) null, 68349);
        this.A0R = new C271918d((InterfaceC76673fl) null, 81982);
        this.A02 = -1;
        this.A0H = "";
        this.A09 = null;
        this.A07 = null;
        this.A0C = null;
        this.A0A = false;
        this.A0F = null;
        this.A0D = null;
        this.A0B = null;
        this.A06 = null;
        this.A01 = 0;
        this.A0J = null;
        this.A0N = null;
        this.A00 = Integer.MIN_VALUE;
        this.A0P = false;
        this.A0L = false;
        this.A05 = c45u.BBz();
        AbstractC272018e.A09(null, 67493);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
        this.A0X = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318664362309644L);
        this.A0W = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318664362637327L);
        UserKey userKey = (UserKey) c271918d.get();
        C2BR c2br = (C2BR) AbstractC272018e.A09(null, 66826);
        if (userKey != null) {
            c2br.A01(userKey).A01(new C187978st(this, 0));
        } else {
            this.A0M = true;
        }
    }

    public static int A00(FN5 fn5) {
        if (fn5 != null) {
            AbstractC33020Fhy abstractC33020Fhy = AbstractC33020Fhy.$redex_init_class;
            switch (fn5.ordinal()) {
                case 3:
                    return 1;
                case 5:
                    return 2;
                case 7:
                    return 4;
                case 8:
                    return 5;
                case 9:
                    return 7;
                case 10:
                    return 3;
            }
        }
        return Integer.MIN_VALUE;
    }

    public static EnumC30381EKo A01(DataSourceIdentifier dataSourceIdentifier) {
        if (dataSourceIdentifier == null) {
            return null;
        }
        String strAxF = dataSourceIdentifier.AxF();
        if (strAxF.contains("dsq1")) {
            return EnumC30381EKo.SERVER_ENTITIES_NAMED_DSQ1;
        }
        if (strAxF.contains("dsq2")) {
            return EnumC30381EKo.SERVER_ENTITIES_NAMED_DSQ2;
        }
        if (dataSourceIdentifier instanceof ClientDataSourceIdentifier) {
            return EnumC30381EKo.LOCAL_BLENDED;
        }
        return null;
    }

    public static EnumC32519FNv A02(Integer num) {
        AbstractC33020Fhy abstractC33020Fhy = AbstractC33020Fhy.$redex_init_class;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC32519FNv.CITY;
        }
        if (iIntValue == 1) {
            return EnumC32519FNv.EDUCATION;
        }
        if (iIntValue != 2) {
            return null;
        }
        return EnumC32519FNv.FRIENDS;
    }

    public static FOE A03(EnumC30391EKz enumC30391EKz) {
        switch (enumC30391EKz) {
            case A09:
                return FOE.UNKNOWN;
            case A01:
                return FOE.BIRTHDAY;
            case A0B:
                return FOE.WORK;
            case A03:
                return FOE.EDUCATION;
            case A02:
                return FOE.CURRENT_CITY;
            case A04:
                return FOE.MUTUAL_COMMUNITIES;
            case A05:
                return FOE.MUTUAL_CONTACTS;
            case A06:
                return FOE.MUTUAL_FRIENDS;
            case A08:
                return FOE.MUTUAL_GROUP_THREADS;
            case A07:
                return FOE.MUTUAL_GROUPS;
            case A0A:
                return FOE.FB_USERNAME;
            default:
                return null;
        }
    }

    public static EnumC65112xA A04(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        return iIntValue != 1 ? iIntValue != 2 ? EnumC65112xA.OPEN_THREAD : EnumC65112xA.ARMADILLO : EnumC65112xA.TINCAN;
    }

    public static FO0 A05(int i) {
        if (i == 0) {
            return null;
        }
        if (i == 1) {
            return FO0.IMAGE;
        }
        if (i == 2) {
            return FO0.TEXT;
        }
        if (i == 5) {
            return FO0.SUMMARY_ACTIVITIES;
        }
        if (i == 6) {
            return FO0.SUMMARY_PROFILE;
        }
        return null;
    }

    private ArrayList A06(String str) {
        Long lA0c;
        if (str != null && !str.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (String str2 : str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
                try {
                    lA0c = C18O.A0c(str2);
                } catch (NumberFormatException e) {
                    AbstractC19000nL.A04("UnifiedUniversalSearchLogger", "Failed to parse long value", e);
                    lA0c = null;
                }
                if (lA0c != null) {
                    C18N.A1R(arrayListA0t, Long.parseLong(str2));
                }
            }
            if (!arrayListA0t.isEmpty()) {
                return arrayListA0t;
            }
        }
        return null;
    }

    public static void A07(EnumC1722082m enumC1722082m, C5UK c5uk, Map map) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) c5uk.A0Q, C1OD.A02, "universal_search_downstream_action");
        long jNow = c5uk.A0E != null ? c5uk.A0T.now() - c5uk.A0E.longValue() : 0L;
        if (c62112rgA00.isSampled()) {
            ArrayList arrayList = new ArrayList();
            String str = c5uk.A0O;
            c62112rgA00.A6X("consistent_thread_fbid", Long.valueOf(str == null ? -1L : EEY.A05(str).longValue()));
            c62112rgA00.A5q(enumC1722082m, "downstream_action");
            String str2 = c5uk.A0O;
            c62112rgA00.A6X("result_fbid", Long.valueOf(str2 != null ? EEY.A05(str2).longValue() : -1L));
            EEZ eez = c5uk.A03;
            if (eez == null) {
                eez = EEZ.A0H;
            }
            c62112rgA00.A5q(eez, "result_type");
            c62112rgA00.A6Z("send_content_types", map);
            c62112rgA00.A7u("send_message_ids", arrayList);
            c62112rgA00.A6X("sender_id", 0L);
            String str3 = c5uk.A0I;
            if (str3 == null) {
                str3 = "";
            }
            c62112rgA00.A7f("session_id", str3);
            c62112rgA00.A6X("time_spent_ms", Long.valueOf(jNow));
            c62112rgA00.Beo();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0220 A[PHI: r0
      0x0220: PHI (r0v19 com.google.common.collect.ImmutableList) = (r0v18 com.google.common.collect.ImmutableList), (r0v20 com.google.common.collect.ImmutableList) binds: [B:193:0x021a, B:195:0x021e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(C4SM c4sm, C5UK c5uk, FN5 fn5, ImmutableList immutableList, List list) {
        Long l;
        FN5 fn52 = fn5;
        ((GK3) C272118f.A01(99235)).A01();
        if (c5uk.A0K != null) {
            C62112rg c62112rgA0A = C18O.A0A(c5uk.A0Q, C18M.A00(2188));
            if (c62112rgA0A.isSampled()) {
                boolean z = false;
                C51b c51b = c5uk.A07;
                if (c51b != null && c51b.equals(C51b.A0f)) {
                    z = true;
                }
                C34436GRv c34436GRv = (C34436GRv) AbstractC272018e.A09(c5uk.A05, 98699);
                if (c5uk.A0P && c5uk.A0L) {
                    C0M4 c0m4 = c34436GRv.A01.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                    C28061Ce c28061Ce = C1DM.A5e;
                    int iA05 = C18N.A05(fbSharedPreferencesA0R, c28061Ce);
                    if (C18N.A1X(C41321rL.A01(C34436GRv.A00(c34436GRv)), 36320652933677701L) && iA05 <= C18N.A08(C41321rL.A01(C34436GRv.A00(c34436GRv)), 36602127910443133L)) {
                        C18O.A1H(C18P.A0U(c0m4), c28061Ce, iA05);
                    }
                }
                HashSet hashSetA0x = AnonymousClass001.A0x();
                String str = c5uk.A0F;
                if (str != null) {
                    hashSetA0x.add(str);
                } else {
                    ImmutableList immutableList2 = c5uk.A09;
                    if (immutableList2 == null) {
                        immutableList2 = immutableList;
                        if (immutableList != null) {
                            hashSetA0x.addAll(immutableList2);
                        }
                    }
                }
                EnumC30381EKo enumC30381EKoA01 = A01(c5uk.A06);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (enumC30381EKoA01 != null) {
                    arrayListA0t.add(enumC30381EKoA01);
                }
                hashSetA0x.add(((UserKey) c5uk.A0U.get()).f3830id);
                AbstractC93734aB.A1L(c62112rgA0A, c5uk.A0K);
                c62112rgA0A.A5q(c5uk.A00 == 1 ? C4SM.ADD_FRIEND : c4sm, "end_action");
                c62112rgA0A.A7u("data_sources", arrayListA0t);
                C51b c51b2 = c5uk.A07;
                c62112rgA0A.A5q(c51b2 == null ? null : EEY.A00(c51b2, "search_end:undefined"), "result_type");
                c62112rgA0A.A5q(z ? null : A04(c5uk.A0C), TraceFieldType.TransportType);
                c62112rgA0A.A7u("recipient_ids", EEY.A04(ImmutableList.copyOf((Collection) hashSetA0x)));
                c62112rgA0A.A7u("subfilter_name_list", list);
                c62112rgA0A.A6X(ECE.A00(674), Long.valueOf(c5uk.A0H == null ? 0L : r0.length()));
                if (fn5 == null) {
                    fn52 = c5uk.A08;
                }
                int iA00 = A00(fn52);
                if (iA00 != Integer.MIN_VALUE) {
                    C62112rg.A07(c62112rgA0A, "folder_name", iA00);
                } else {
                    c62112rgA0A.A7f("folder_name", null);
                }
                c62112rgA0A.A0H("search_mode");
                c62112rgA0A.A7f("suggested_prompt_id", c5uk.A0J);
                AbstractC93764aE.A0u(c62112rgA0A);
                int i = c5uk.A02;
                if (i != -1 && (c4sm == C4SM.DWELL || c4sm == C4SM.JOIN)) {
                    c62112rgA0A.A6X("ui_section_rank_index", C18N.A0l(i));
                }
                C51b c51b3 = c5uk.A07;
                if ((c51b3 == C51b.A05 || c51b3 == C51b.A0e || c51b3 == C51b.A0B || c51b3 == C51b.A0C || c51b3 == C51b.A09 || c51b3 == C51b.A0A) && (l = c5uk.A0D) != null && c5uk.A0F != null) {
                    c62112rgA0A.A6X("cm_group_id", l);
                    c62112rgA0A.A6X(C18M.A00(1127), C18O.A0c(c5uk.A0F));
                }
                if (c5uk.A0X && !z) {
                    c62112rgA0A.A5N("with_story_ring", c5uk.A0B);
                }
                int i2 = c5uk.A00;
                if (i2 != Integer.MIN_VALUE) {
                    C62112rg.A07(c62112rgA0A, "friending_status", i2);
                }
                if (c4sm != C4SM.ABANDON) {
                    c62112rgA0A.A7f("bot_response_id", c5uk.A0G);
                    c62112rgA0A.A5q(A05(c5uk.A01), "suggested_prompt_type");
                }
                c62112rgA0A.Beo();
            }
            c5uk.A0K = null;
            if (c5uk.A04 != null) {
                C81393qD c81393qD = (C81393qD) c5uk.A0R.get();
                String str2 = c5uk.A0O;
                c81393qD.A04(c4sm, c5uk.A04, null, c5uk.A07, c5uk.A08, c5uk.A0N, c5uk.A0H, str2 == null ? -1L : EEY.A05(str2).longValue());
            }
            c5uk.A09 = null;
            c5uk.A07 = null;
            c5uk.A0C = null;
            c5uk.A0A = false;
            c5uk.A0F = null;
            c5uk.A0D = null;
            c5uk.A02 = -1;
            c5uk.A0B = null;
            c5uk.A06 = null;
            c5uk.A01 = 0;
            c5uk.A0J = null;
            c5uk.A00 = Integer.MIN_VALUE;
            c5uk.A0G = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(C5UK c5uk, RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, InterfaceC36423HSd interfaceC36423HSd2, ImmutableList immutableList, Integer num, Integer num2, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        boolean z4;
        String str9;
        if (c5uk.A0K != null) {
            C62112rg c62112rgA00 = C1NF.A00((C1NF) c5uk.A0Q, C1OD.A02, "universal_search_impression");
            if (c62112rgA00.isSampled()) {
                boolean zEquals = c51b.equals(C51b.A0f);
                EnumC30390EKy enumC30390EKyA02 = EEY.A02(EG7.A00(interfaceC36423HSd2));
                EnumC65112xA enumC65112xAA04 = str4 == null ? null : A04(C7BK.A00(str4));
                if (c51b == C51b.A0K && fn5 == FN5.A04) {
                    c5uk.A0P = true;
                }
                C153047Dp c153047Dp = new C153047Dp();
                c153047Dp.A01(EEY.A00(c51b, "impression:undefined"), "result_type");
                if (enumC65112xAA04 == null || !enumC65112xAA04.equals(EnumC65112xA.ARMADILLO)) {
                    z4 = c51b != C51b.A03;
                }
                c153047Dp.A06("result_fbid", z4 ? EEY.A05(str3) : null);
                c153047Dp.A07("query_string", str);
                if (enumC30390EKyA02 != EnumC30390EKy.A09 && i != -1) {
                    c153047Dp.A06("result_index", Long.valueOf(i));
                }
                EnumC30381EKo enumC30381EKoA01 = A01(dataSourceIdentifier);
                ArrayList arrayList = new ArrayList();
                if (enumC30381EKoA01 != null) {
                    arrayList.add(enumC30381EKoA01);
                }
                c62112rgA00.A7h(c153047Dp, "search_result");
                c62112rgA00.A5q(enumC30390EKyA02, "ui_section");
                c62112rgA00.A7f("session_id", c5uk.A0K);
                c62112rgA00.A7u("data_sources", arrayList);
                c62112rgA00.A5N("impression_selected", Boolean.valueOf(AbstractC29281Ij.A0B(str2, str3) && interfaceC36423HSd == interfaceC36423HSd2));
                c62112rgA00.A5N("is_clickable", Boolean.valueOf(z3));
                c62112rgA00.A6X("ui_section_index", Long.valueOf(i2));
                if (zEquals) {
                    enumC65112xAA04 = null;
                }
                c62112rgA00.A5q(enumC65112xAA04, TraceFieldType.TransportType);
                c62112rgA00.A69("search_mode", 1);
                c62112rgA00.A5N("with_context_line", zEquals ? null : Boolean.valueOf(z2));
                int iA00 = A00(fn5);
                if (iA00 != Integer.MIN_VALUE) {
                    c62112rgA00.A69("folder_name", Integer.valueOf(iA00));
                } else {
                    c62112rgA00.A7f("folder_name", null);
                }
                c62112rgA00.A5q(A05(i3), "suggested_prompt_type");
                c62112rgA00.A7f("suggested_prompt_id", str5);
                c62112rgA00.A7f("bot_response_id", str6);
                c62112rgA00.A7f("referred_session_id", str7);
                c62112rgA00.A7u("feature_tags", EEY.A03());
                c62112rgA00.A7f("carrier_id", ((AbstractC90794Lp) C272118f.A01(114734)).A0E());
                c62112rgA00.A7u("context_line_types", c5uk.A06(str8));
                c62112rgA00.A7u("subfilter_name_list", list);
                if (rankingLoggingItem != null && (str9 = rankingLoggingItem.A03) != null) {
                    C30598ETz c30598ETz = new C30598ETz();
                    c30598ETz.A07(TraceFieldType.RequestID, str9);
                    c30598ETz.A04("final_score", Double.valueOf(rankingLoggingItem.A00));
                    c62112rgA00.A7h(c30598ETz, "mnet_request");
                }
                if (immutableList != null) {
                    c62112rgA00.A7u("recipient_ids", EEY.A04(ImmutableList.copyOf((Collection) immutableList)));
                }
                if (l != null) {
                    c62112rgA00.A6X("cm_group_id", l);
                }
                if (c5uk.A0X) {
                    c62112rgA00.A5N("with_story_ring", Boolean.valueOf(z));
                }
                if (num != null && interfaceC36423HSd2 != null && (interfaceC36423HSd2 == EL0.A0f || interfaceC36423HSd2.AxF().contains("sdk_server_entities_named_dsq1_non_contact"))) {
                    ImmutableList immutableList2 = A0Y;
                    int iIntValue = num.intValue();
                    C1CQ c1cq = iIntValue == 0 ? C1CQ.CANNOT_REQUEST : iIntValue == 1 ? C1CQ.ARE_FRIENDS : iIntValue == 2 ? C1CQ.INCOMING_REQUEST : iIntValue == 3 ? C1CQ.OUTGOING_REQUEST : iIntValue == 4 ? C1CQ.CAN_REQUEST : C1CQ.UNKNOWN;
                    if (immutableList2.contains(c1cq)) {
                        int iOrdinal = c1cq.ordinal();
                        int i4 = 1;
                        if (iOrdinal != 5) {
                            i4 = 2;
                            if (iOrdinal != 4) {
                                i4 = Integer.MIN_VALUE;
                            }
                        }
                        if (i4 != Integer.MIN_VALUE) {
                            C62112rg.A07(c62112rgA00, "friending_status", i4);
                        } else {
                            c62112rgA00.A7f("friending_status", null);
                        }
                    }
                }
                EnumC30391EKz enumC30391EKzA00 = EnumC30391EKz.A00(num2);
                if (enumC30391EKzA00 != null) {
                    c62112rgA00.A5q(A03(enumC30391EKzA00), "context_line_type");
                }
                c62112rgA00.Beo();
            }
        }
    }

    public void A0A() {
        if (this.A0I != null) {
            A07(EnumC1722082m.DWELL, this, AnonymousClass001.A0w());
            this.A0I = null;
            this.A03 = null;
            this.A0E = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0244 A[PHI: r1
      0x0244: PHI (r1v18 int) = (r1v17 int), (r1v19 int), (r1v20 int) binds: [B:153:0x01c0, B:155:0x01c4, B:157:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(EEZ eez, FbUserSession fbUserSession, RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, EnumC30391EKz enumC30391EKz, C1CQ c1cq, ImmutableList immutableList, Integer num, Integer num2, Long l, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        boolean z4;
        String str7;
        EEZ eezA00 = eez;
        if (this.A0K != null) {
            this.A09 = immutableList;
            this.A07 = c51b;
            this.A0C = num;
            this.A0A = Boolean.valueOf(z);
            Boolean boolValueOf = Boolean.valueOf(z2);
            this.A0B = boolValueOf;
            Boolean boolValueOf2 = Boolean.valueOf(z3);
            this.A08 = fn5;
            this.A06 = dataSourceIdentifier;
            this.A04 = fbUserSession;
            this.A0O = str;
            this.A0N = interfaceC36423HSd;
            this.A0J = str4;
            this.A01 = i4;
            this.A0G = str5;
            if (l != null) {
                this.A0F = str;
                this.A0D = l;
            }
            EnumC30390EKy enumC30390EKyA02 = EEY.A02(EG7.A00(interfaceC36423HSd));
            C62112rg c62112rgA0A = C18O.A0A(this.A0Q, C18M.A00(2193));
            if (c62112rgA0A.isSampled()) {
                if (c51b != null) {
                    z4 = c51b.equals(C51b.A0f);
                }
                C153057Dq c153057Dq = new C153057Dq();
                c153057Dq.A01(eez == null ? EEY.A00(c51b, str3) : eezA00, "result_type");
                c153057Dq.A07("query_string", str2);
                c153057Dq.A06("result_fbid", EEY.A05(str));
                if (enumC30390EKyA02 != EnumC30390EKy.A09 && i != -1) {
                    c153057Dq.A06("result_index", C18N.A0l(i));
                }
                EnumC30381EKo enumC30381EKoA01 = A01(dataSourceIdentifier);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (enumC30381EKoA01 != null) {
                    arrayListA0t.add(enumC30381EKoA01);
                }
                c62112rgA0A.A7h(c153057Dq, "search_result");
                c62112rgA0A.A5q(enumC30390EKyA02, "ui_section");
                AbstractC93734aB.A1L(c62112rgA0A, this.A0K);
                c62112rgA0A.A7u("data_sources", arrayListA0t);
                c62112rgA0A.A6X("ui_section_index", C18N.A0l(i2));
                c62112rgA0A.A5q(z4 ? null : A04(num), TraceFieldType.TransportType);
                c62112rgA0A.A0H("search_mode");
                if (z4) {
                    boolValueOf2 = null;
                }
                c62112rgA0A.A5N("with_context_line", boolValueOf2);
                int iA00 = A00(this.A08);
                if (iA00 != Integer.MIN_VALUE) {
                    C62112rg.A07(c62112rgA0A, "folder_name", iA00);
                } else {
                    c62112rgA0A.A7f("folder_name", null);
                }
                c62112rgA0A.A5q(A05(i4), "suggested_prompt_type");
                String str8 = null;
                if (AbstractC29281Ij.A0A(this.A0H)) {
                    str8 = str4;
                }
                c62112rgA0A.A7f("suggested_prompt_id", str8);
                AbstractC93764aE.A0u(c62112rgA0A);
                c62112rgA0A.A7f("bot_response_id", str5);
                c62112rgA0A.A7u("context_line_types", A06(str6));
                c62112rgA0A.A7u("subfilter_name_list", list);
                this.A0V.get();
                if (C18N.A1X(AbstractC93734aB.A0o(this.A04, 0), 72343308147369798L)) {
                    this.A0I = this.A0K;
                    if (eez == null) {
                        eezA00 = EEY.A00(c51b, str3);
                    }
                    this.A03 = eezA00;
                    this.A0E = Long.valueOf(this.A0T.now());
                }
                if (rankingLoggingItem != null && (str7 = rankingLoggingItem.A03) != null) {
                    C30598ETz c30598ETz = new C30598ETz();
                    c30598ETz.A07(TraceFieldType.RequestID, str7);
                    c30598ETz.A04("final_score", Double.valueOf(rankingLoggingItem.A00));
                    c62112rgA0A.A7h(c30598ETz, "mnet_request");
                }
                this.A02 = i3;
                if (i3 != -1) {
                    c62112rgA0A.A6X("ui_section_rank_index", C18N.A0l(i3));
                }
                if (this.A0X) {
                    c62112rgA0A.A5N("with_story_ring", boolValueOf);
                }
                if (this.A0W && num2 != null) {
                    int iIntValue = num2.intValue();
                    int i5 = 1;
                    if (iIntValue != 0) {
                        i5 = 2;
                        if (iIntValue != 1) {
                            i5 = 3;
                            if (iIntValue == 2) {
                                C62112rg.A07(c62112rgA0A, "with_long_press", i5);
                            }
                        }
                    }
                }
                if (c51b == C51b.A0d || c51b == C51b.A0H) {
                    c62112rgA0A.A7f("thread_id", null);
                    c62112rgA0A.A7u("recipient_ids", null);
                }
                if (c51b == C51b.A0B || c51b == C51b.A0C) {
                    c62112rgA0A.A7f("thread_id", null);
                    c62112rgA0A.A7u("recipient_ids", null);
                }
                if (c1cq != null) {
                    int iOrdinal = c1cq.ordinal();
                    int i6 = 1;
                    if (iOrdinal != 5) {
                        i6 = 2;
                        if (iOrdinal != 4) {
                            i6 = Integer.MIN_VALUE;
                        }
                    }
                    this.A00 = i6;
                    if (i6 != Integer.MIN_VALUE) {
                        C62112rg.A07(c62112rgA0A, "friending_status", i6);
                    } else {
                        c62112rgA0A.A7f("friending_status", null);
                    }
                }
                if (enumC30391EKz != null) {
                    c62112rgA0A.A5q(A03(enumC30391EKz), "context_line_type");
                }
                c62112rgA0A.Beo();
                ((C81393qD) this.A0R.get()).A04(null, fbUserSession, rankingLoggingItem, c51b, fn5, interfaceC36423HSd, str2, str == null ? -1L : EEY.A05(str).longValue());
            }
        }
    }
}
