package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.search.universal.qpllatency.QPLSearchLatencyLoggingJni;
import com.facebook.messaging.analytics.search.universal.qplnullstatelatency.QPLSearchNullStateLatencyLoggingJni;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.5TV */
/* loaded from: classes4.dex */
public final class C5TV {
    public int A00;
    public QPLSearchLatencyLoggingJni A01;
    public QPLSearchNullStateLatencyLoggingJni A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07 = false;
    public boolean A08;
    public final FbUserSession A09;
    public final AnonymousClass061 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C113275Td A0G;
    public final C5TY A0H;
    public final C41321rL A0I;
    public final boolean A0J;
    public final InterfaceC36271HLx A0K;
    public final C5TW A0L;

    public C5TV(FbUserSession fbUserSession) {
        C5TW c5tw = new C5TW(this);
        this.A0L = c5tw;
        this.A0K = new InterfaceC36271HLx() { // from class: X.5TX
            public C5TX() {
            }
        };
        this.A0H = new C5TY(this);
        this.A0A = new AnonymousClass061();
        C271918d c271918d = new C271918d(67493);
        this.A0C = new C271918d(FbInjector.A00(), 98601);
        this.A0B = new C271918d(99197);
        this.A0E = new C271918d(FbInjector.A00(), 49546);
        this.A0F = new C271918d(98543);
        this.A0I = (C41321rL) C272118f.A01(66086);
        this.A03 = null;
        this.A06 = false;
        this.A00 = -1;
        this.A08 = false;
        this.A04 = false;
        this.A05 = false;
        C4MP c4mp = (C4MP) AbstractC272018e.A05(65541);
        Integer num = C1C7.A00;
        this.A0D = new C29931Lm(fbUserSession, 49244);
        this.A01 = new QPLSearchLatencyLoggingJni();
        this.A02 = new QPLSearchNullStateLatencyLoggingJni();
        this.A09 = fbUserSession;
        Context contextA00 = FbInjector.A00();
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni = this.A01;
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni = this.A02;
        AbstractC272018e.A0F(c4mp);
        try {
            C113275Td c113275Td = new C113275Td(contextA00, fbUserSession, c5tw, qPLSearchLatencyLoggingJni, qPLSearchNullStateLatencyLoggingJni);
            AbstractC272018e.A0D();
            this.A0G = c113275Td;
            c271918d.get();
            C24750yX.A0G(fbUserSession, 0);
            this.A0J = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318664362637327L);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static FOH A00(FLC flc) {
        switch (flc.ordinal()) {
            case 0:
                return FOH.PAPER_AIRPLANE_SEND;
            case 1:
                return FOH.KEYBOARD_SEND;
            case 2:
            default:
                return FOH.META_AI_RING;
            case 3:
                return FOH.META_AI_VOICE;
            case 4:
                return FOH.CLEAR_SEARCH;
            case 5:
                return FOH.COPY;
            case 6:
                return FOH.THUMB_UP;
            case 7:
                return FOH.THUMB_DOWN;
            case 8:
                return FOH.FORWARD;
            case 9:
                return FOH.THREE_DOT_MENU;
            case 10:
                return FOH.SEE_MORE_WITH_SNIPPET;
            case 11:
                return FOH.SEARCH;
            case 12:
                return FOH.ERROR_STATE_TRY_AGAIN;
            case 13:
                return FOH.SUMMARY_PILL;
        }
    }

    public static C5UK A01(C5TV c5tv) {
        return (C5UK) c5tv.A0E.get();
    }

    @NeverInline
    public void A02() {
        if (!this.A08) {
            A01(this).A0A();
        }
        C5UK c5ukA01 = A01(this);
        c5ukA01.A0I = null;
        c5ukA01.A03 = null;
        c5ukA01.A0E = null;
        this.A08 = false;
    }

    public void A03() {
        C5UK c5ukA01 = A01(this);
        if (c5ukA01.A0I != null) {
            C5UK.A07(EnumC1722082m.ADD_FRIEND, c5ukA01, AnonymousClass001.A0w());
        }
        ((EFF) this.A0F.get()).A02();
        this.A08 = true;
    }

    public void A04() {
        C5UK c5uk = (C5UK) this.A0E.get();
        if (c5uk.A0I != null) {
            C5UK.A07(EnumC1722082m.CALL, c5uk, new HashMap());
        }
        ((EFF) this.A0F.get()).A02();
        this.A08 = true;
    }

    public void A05() {
        C5UK c5ukA01 = A01(this);
        if (c5ukA01.A0I != null) {
            C5UK.A07(EnumC1722082m.VIEW_PROFILE, c5ukA01, AnonymousClass001.A0w());
        }
        ((EFF) this.A0F.get()).A02();
        this.A08 = true;
    }

    @NeverInline
    public void A06() {
        if (this.A0G.A02 == null || this.A06) {
            return;
        }
        EFF eff = (EFF) this.A0F.get();
        eff.A05 = false;
        EFF.A00(eff);
    }

    public void A07() {
        EFF eff = (EFF) this.A0F.get();
        eff.A05 = false;
        EFF.A00(eff);
    }

    public final void A08(int i) {
        C113275Td c113275Td = this.A0G;
        if (c113275Td.A02 != null) {
            this.A06 = true;
            this.A00 = i;
            QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni = this.A01;
            if (qPLSearchLatencyLoggingJni != null) {
                qPLSearchLatencyLoggingJni.endCurrentFlow("onClick");
            }
            c113275Td.A03 = true;
            c113275Td.A04 = true;
        }
    }

    public void A09(FO9 fo9, String str, String str2) {
        C5UK c5ukA01 = A01(this);
        if (c5ukA01.A0K != null) {
            C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2189));
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
                c62112rgA0A.A7f("query_string", str);
                c62112rgA0A.A5q(fo9, C18M.A00(180));
                c62112rgA0A.A7f("referred_session_id", str2);
                AbstractC93764aE.A0u(c62112rgA0A);
                c62112rgA0A.Beo();
            }
        }
    }

    public void A0A(EEZ eez, RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, ImmutableList immutableList, String str, String str2, int i, int i2, int i3, boolean z) {
        C113275Td c113275Td = this.A0G;
        if (c113275Td.A02 != null) {
            this.A06 = true;
            this.A00 = i3;
            QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni = this.A01;
            if (qPLSearchLatencyLoggingJni != null) {
                qPLSearchLatencyLoggingJni.endCurrentFlow("onClick");
            }
            A01(this).A0B(eez, this.A09, rankingLoggingItem, dataSourceIdentifier, c51b, fn5, interfaceC36423HSd, null, null, immutableList, C0RG.A00, null, null, str2, str, "null_key_on_message_select", null, null, null, null, i, i2, i3, 0, z, false, false);
            ((EFF) this.A0F.get()).A03(c51b, immutableList, null);
            c113275Td.A03 = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(RankingLoggingItem rankingLoggingItem, ThreadKey threadKey, ThreadSummary threadSummary, DataSourceIdentifier dataSourceIdentifier, C51b c51b, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, EnumC32529FOf enumC32529FOf, C1CQ c1cq, ImmutableList immutableList, Boolean bool, Integer num, Long l, String str, String str2, String str3, String str4, String str5, List list, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        boolean z3;
        int i5;
        boolean z4;
        String string;
        ImmutableList immutableListM410of;
        EnumC30391EKz enumC30391EKz;
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni;
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni;
        C51b c51bA00 = c51b;
        String strA0g = str;
        if (str2 == null || str2.length() < 2 || c51bA00 == C51b.A03 || c51bA00 == C51b.A0P || c51bA00 == C51b.A0N || c51bA00 == C51b.A0O || c51bA00 == C51b.A06) {
            z3 = false;
        } else {
            z3 = true;
            if (c51bA00 == C51b.A0b) {
            }
        }
        this.A07 = z3;
        if (enumC32529FOf != EnumC32529FOf.A03 || (i5 = this.A00) == -1) {
            i5 = i3;
        }
        if (bool != null) {
            z4 = bool.booleanValue();
        }
        if (this.A0G.A02 != null) {
            if (c51bA00 != C51b.A0T || threadKey == null) {
                if (threadKey == null) {
                    string = "null_key_on_result_select";
                }
                Integer num2 = (threadKey == null && threadKey.A15()) ? C0RG.A0C : C0RG.A00;
                if (threadSummary == null) {
                    immutableListM410of = C1072752b.A00((C1072752b) this.A0D.get(), threadSummary, false);
                } else if (immutableList == null || immutableList.isEmpty()) {
                    immutableListM410of = str == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) strA0g);
                } else {
                    C1072752b c1072752b = (C1072752b) this.A0D.get();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        String str6 = ((User) it.next()).A17;
                        if (str6 != null && !Objects.equal(c1072752b.A01.f3830id, str6)) {
                            builder.add((Object) str6);
                        }
                    }
                    immutableListM410of = builder.build();
                }
                if (threadKey != null) {
                    if (threadKey.A12() && !immutableListM410of.isEmpty()) {
                        strA0g = C18N.A0w(immutableListM410of, 0);
                    } else if (threadKey.A11()) {
                        strA0g = C18O.A0g(threadKey);
                    }
                }
                if (immutableList == null) {
                    enumC30391EKz = null;
                } else if (immutableList.size() == 1 && ((User) immutableList.get(0)).A0d != null) {
                    enumC30391EKz = ((User) immutableList.get(0)).A0d;
                } else if (immutableList.size() == 1 && ((User) immutableList.get(0)).A1S != null && C2wZ.A00(this.A0I, str2, ((User) immutableList.get(0)).A1S)) {
                    enumC30391EKz = EnumC30391EKz.A0A;
                }
                qPLSearchLatencyLoggingJni = this.A01;
                if (qPLSearchLatencyLoggingJni != null) {
                    qPLSearchLatencyLoggingJni.endCurrentFlow("onClick");
                }
                qPLSearchNullStateLatencyLoggingJni = this.A02;
                if (qPLSearchNullStateLatencyLoggingJni != null) {
                    qPLSearchNullStateLatencyLoggingJni.endCurrentFlow("onClick");
                }
                ((C5UK) this.A0E.get()).A0B(null, this.A09, rankingLoggingItem, dataSourceIdentifier, c51bA00, fn5, interfaceC36423HSd, enumC30391EKz, c1cq, immutableListM410of, num2, num, l, strA0g, str2, string, str3, str4, str5, list, i, i2, i5, i4, z4, z, z2);
                if (z && c1cq != C1CQ.CAN_REQUEST) {
                    ((EFF) this.A0F.get()).A03(c51bA00, immutableListM410of, list);
                    return;
                }
                EFF eff = (EFF) this.A0F.get();
                eff.A05 = true;
                EFF.A00(eff);
            }
            c51bA00 = C1070551c.A00(threadKey);
            string = threadKey.A06.toString();
            if (threadKey == null) {
            }
            if (threadSummary == null) {
            }
            if (threadKey != null) {
            }
            if (immutableList == null) {
            }
            qPLSearchLatencyLoggingJni = this.A01;
            if (qPLSearchLatencyLoggingJni != null) {
            }
            qPLSearchNullStateLatencyLoggingJni = this.A02;
            if (qPLSearchNullStateLatencyLoggingJni != null) {
            }
            ((C5UK) this.A0E.get()).A0B(null, this.A09, rankingLoggingItem, dataSourceIdentifier, c51bA00, fn5, interfaceC36423HSd, enumC30391EKz, c1cq, immutableListM410of, num2, num, l, strA0g, str2, string, str3, str4, str5, list, i, i2, i5, i4, z4, z, z2);
            if (z) {
            }
            EFF eff2 = (EFF) this.A0F.get();
            eff2.A05 = true;
            EFF.A00(eff2);
        }
    }

    public void A0C(C51b c51b) {
        if (A0R()) {
            switch (c51b.ordinal()) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 14:
                case 15:
                case 16:
                case 19:
                case 20:
                case 21:
                case 22:
                case 26:
                    C5UK c5ukA01 = A01(this);
                    C5UK.A08(C4SM.JOIN, c5ukA01, c5ukA01.A08, null, null);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0D(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2) {
        boolean z;
        String str3;
        if (this.A0G.A02 != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                C30244EEs c30244EEs = (C30244EEs) it.next();
                if (c30244EEs.A08 == EL0.A0f && c30244EEs.A0D != null) {
                    Long lValueOf = Long.valueOf(c30244EEs.A0I);
                    Long lA0l = C18N.A0l(c30244EEs.A02);
                    C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), C18M.A00(558));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A6X("pymk_id", lValueOf);
                        c62112rgA0A.A7f(AbstractC22351AkC.A00(697), ECE.A00(197));
                        c62112rgA0A.A7f(AbstractC22351AkC.A00(699), null);
                        c62112rgA0A.A6X("pymk_position", lA0l);
                        c62112rgA0A.Beo();
                    }
                }
            }
            C5UK c5uk = (C5UK) this.A0E.get();
            FbUserSession fbUserSession = this.A09;
            if (c5uk.A08 == null) {
                c5uk.A08 = fn5;
            }
            if (c5uk.A04 == null) {
                c5uk.A04 = fbUserSession;
            }
            C4GG it2 = immutableList.iterator();
            while (it2.hasNext()) {
                C30244EEs c30244EEs2 = (C30244EEs) it2.next();
                if (immutableList2 != null) {
                    z = immutableList2.contains(c30244EEs2.A0I);
                }
                String str4 = c30244EEs2.A0I;
                Long l = c30244EEs2.A0E;
                C51b c51b = c30244EEs2.A07;
                String str5 = c30244EEs2.A0L;
                int i = c30244EEs2.A03;
                C5UK.A09(c5uk, c30244EEs2.A05, c30244EEs2.A06, c51b, fn5, interfaceC36423HSd, c30244EEs2.A08, c30244EEs2.A0B, c30244EEs2.A0D, c30244EEs2.A0C, l, str, str2, str4, str5, c30244EEs2.A0F, c30244EEs2.A0G, c30244EEs2.A0K, c30244EEs2.A0H, c30244EEs2.A0M, i, c30244EEs2.A02, c30244EEs2.A00, z, c30244EEs2.A0Q, c30244EEs2.A0O);
                if (str4.length() != 0 && !str4.contains(":") && !str4.equals(StrictModeDI.empty)) {
                    C81393qD c81393qD = (C81393qD) c5uk.A0R.get();
                    long j = Long.parseLong(str4);
                    String str6 = str;
                    C24750yX.A0G(fbUserSession, 6);
                    if (((MobileConfigUnsafeContext) C104234uA.A00(C81393qD.A01(c81393qD))).Ac4(72341444131625884L)) {
                        if (fn5 == null) {
                            str3 = "null_state";
                            if (str != null && str.length() != 0) {
                                str3 = "query_session";
                            }
                        } else {
                            str3 = fn5.loggingName;
                        }
                        C81393qD.A02(fbUserSession, c81393qD, str3, "messenger_search", null, 3, 1, 3, j);
                        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                        builder.put("product", "messenger_search");
                        builder.put("surface", str3);
                        builder.put("target_id", Long.valueOf(j));
                        builder.put("timestamp_ms", Long.valueOf(((InterfaceC17960lN) c81393qD.A00.A00.get()).now()));
                        builder.put("ranking_request_id", 0L);
                        builder.put("rank_section", interfaceC36423HSd == null ? XplatRemoteAsset.UNKNOWN : EG7.A00(interfaceC36423HSd).loggingName);
                        builder.put("thread_fbid", -1);
                        builder.put("session_id", -1);
                        String str7 = "null_state";
                        if (str != null && str.length() != 0) {
                            str7 = "query_session";
                        }
                        builder.put(TraceFieldType.SessionType, str7);
                        if (str == null) {
                            str6 = "";
                        }
                        builder.put("query_string", str6);
                        builder.put("result_type", c51b == null ? XplatRemoteAsset.UNKNOWN : c51b == C51b.A07 ? "contact" : c51b == C51b.A0F ? "group" : c51b.loggingName);
                        builder.put("num", 1);
                        ImmutableMap immutableMapBuild = builder.build();
                        C24750yX.A0C(immutableMapBuild);
                        C81393qD.A03(fbUserSession, immutableMapBuild, 26);
                    }
                }
            }
        }
    }

    public void A0E(FN5 fn5, ImmutableList immutableList, ImmutableList immutableList2, String str) {
        if (this.A0G.A02 != null) {
            A0D(fn5, EL0.A11, immutableList, immutableList2, str, null);
        }
    }

    public void A0F(FN5 fn5, List list) {
        C3IL c3il = (C3IL) this.A0C.get();
        C113275Td c113275Td = this.A0G;
        String strValueOf = String.valueOf(c113275Td.A02);
        C24750yX.A0G(strValueOf, 0);
        c3il.A00 = strValueOf;
        if (A0R()) {
            C5UK.A08(C4SM.ABANDON, A01(this), fn5, null, list);
        }
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni = this.A01;
        if (qPLSearchLatencyLoggingJni != null) {
            qPLSearchLatencyLoggingJni.endCurrentFlow("abandon");
        }
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni = this.A02;
        if (qPLSearchNullStateLatencyLoggingJni != null) {
            qPLSearchNullStateLatencyLoggingJni.endCurrentFlow("abandon");
        }
        if (c113275Td.A02 != null) {
            c113275Td.A02 = null;
            c113275Td.A03 = false;
            c113275Td.A04 = false;
            c113275Td.A08.CzR(null);
        }
    }

    public void A0G(InterfaceC36423HSd interfaceC36423HSd, FLC flc, EnumC681038m enumC681038m, Long l, String str, String str2, int i) {
        if (flc != null) {
            C0M4 c0m4 = this.A0E;
            C5UK c5uk = (C5UK) c0m4.get();
            if (c5uk.A0K != null) {
                C62112rg c62112rgA0A = C18O.A0A(c5uk.A0Q, C18M.A00(2186));
                if (c62112rgA0A.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A, c5uk.A0K);
                    c62112rgA0A.A5q(A00(flc), "button_name");
                    c62112rgA0A.A6X(C18M.A00(109), l);
                    AbstractC93764aE.A0u(c62112rgA0A);
                    c62112rgA0A.A5q(EEY.A02(EG7.A00(interfaceC36423HSd)), "ui_section");
                    c62112rgA0A.A7f("referred_session_id", str);
                    c62112rgA0A.A7f("bot_response_id", str2);
                    c62112rgA0A.A5q(EEY.A01(enumC681038m), "suggested_prompt_type");
                    if (i != -1) {
                        c62112rgA0A.A6X("ui_section_index", C18N.A0l(i));
                    }
                    c62112rgA0A.Beo();
                }
            }
            if (ImmutableList.m421of(FLC.A02, FLC.A04, FLC.A05, FLC.A07, FLC.A0A, FLC.A0B, FLC.A0F, FLC.A0E, FLC.A0D, FLC.A06, FLC.A0C).contains(flc)) {
                return;
            }
            FLC flc2 = FLC.A09;
            C5UK c5uk2 = (C5UK) c0m4.get();
            C41321rL c41321rL = this.A0I;
            FbUserSession fbUserSession = this.A09;
            Long lA02 = c41321rL.A02(fbUserSession);
            c5uk2.A07 = flc == flc2 ? C51b.A0P : C51b.A06;
            if (lA02 != null) {
                c5uk2.A09 = ImmutableList.m411of((Object) lA02.toString());
            }
            EFF eff = (EFF) this.A0F.get();
            Long lA022 = c41321rL.A02(fbUserSession);
            eff.A06 = true;
            if (lA022 != null) {
                eff.A03 = ImmutableList.m411of((Object) lA022.toString());
            }
            EFF.A00(eff);
        }
    }

    public void A0H(InterfaceC36423HSd interfaceC36423HSd, FLC flc, EnumC681038m enumC681038m, String str, String str2, int i) {
        if (flc != null) {
            C5UK c5uk = (C5UK) this.A0E.get();
            if (c5uk.A0K != null) {
                C62112rg c62112rgA0A = C18O.A0A(c5uk.A0Q, C18M.A00(2187));
                if (c62112rgA0A.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A, c5uk.A0K);
                    c62112rgA0A.A5q(A00(flc), "button_name");
                    AbstractC93764aE.A0u(c62112rgA0A);
                    c62112rgA0A.A5q(EEY.A02(EG7.A00(interfaceC36423HSd)), "ui_section");
                    c62112rgA0A.A5q(EEY.A01(enumC681038m), "suggested_prompt_type");
                    c62112rgA0A.A7f("referred_session_id", str);
                    c62112rgA0A.A7f("bot_response_id", str2);
                    if (i != -1) {
                        c62112rgA0A.A6X("ui_section_index", C18N.A0l(i));
                    }
                    c62112rgA0A.Beo();
                }
            }
        }
    }

    public void A0I(FLC flc) {
        A0H(null, flc, null, null, null, -1);
    }

    public void A0J(FLC flc, Long l) {
        A0G(null, flc, null, l, null, null, -1);
    }

    public void A0K(Integer num) {
        C5UK c5ukA01 = A01(this);
        if (c5ukA01.A0K != null) {
            C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2195));
            EnumC32519FNv enumC32519FNvA02 = C5UK.A02(num);
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
                c62112rgA0A.A5q(enumC32519FNvA02, "subfilter_name");
                c62112rgA0A.Beo();
            }
        }
    }

    public void A0L(Integer num) {
        C5UK c5ukA01 = A01(this);
        if (c5ukA01.A0K != null) {
            C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2196));
            EnumC32519FNv enumC32519FNvA02 = C5UK.A02(num);
            if (!c62112rgA0A.isSampled() || enumC32519FNvA02 == null) {
                return;
            }
            AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
            c62112rgA0A.A5q(enumC32519FNvA02, "subfilter_name");
            c62112rgA0A.Beo();
        }
    }

    public void A0M(Object obj, int i) {
        if ((obj instanceof C31768EsK) && A0R()) {
            C31768EsK c31768EsK = (C31768EsK) obj;
            c31768EsK.A00 = i;
            ((C48212Al) this.A0B.get()).A01(c31768EsK, ECE.A00(661));
        }
    }

    public void A0N(String str) {
        C5UK c5uk = (C5UK) this.A0E.get();
        if (c5uk.A0I != null) {
            HashMap map = new HashMap();
            if (str != null) {
                map.put(str, 1L);
            }
            C5UK.A07(EnumC1722082m.SEND, c5uk, map);
        }
        ((EFF) this.A0F.get()).A02();
        this.A08 = true;
    }

    public void A0O(String str) {
        if (this.A0G.A02 != null) {
            this.A03 = str;
            C5UK c5ukA01 = A01(this);
            if (c5ukA01.A0K != null) {
                c5ukA01.A0H = str;
                C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2192));
                if (c62112rgA0A.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
                    c62112rgA0A.A0H("search_mode");
                    AbstractC93764aE.A0u(c62112rgA0A);
                    c62112rgA0A.A7f("query_string", str);
                    c62112rgA0A.A6X(C18M.A00(109), Long.valueOf(str == null ? 0L : str.length()));
                    c62112rgA0A.Beo();
                }
            }
        }
    }

    public boolean A0P() {
        return ((C5UK) this.A0E.get()).A0I != null;
    }

    @NeverInline
    public boolean A0Q() {
        return this.A0G.A02 != null;
    }

    @NeverInline
    public boolean A0R() {
        return ((C5UK) this.A0E.get()).A0K != null;
    }
}
