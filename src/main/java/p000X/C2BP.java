package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* renamed from: X.2BP */
/* loaded from: classes2.dex */
public final class C2BP {
    public EEZ A00;
    public Long A01;
    public Long A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final FbUserSession A07;
    public final InterfaceC17960lN A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C41321rL A0B;
    public final List A0C;
    public final Context A0D;
    public final UserKey A0E;
    public volatile String A0F;

    public C2BP(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0D = contextA00;
        this.A0A = C273318u.A00(131137);
        UserKey userKey = (UserKey) AbstractC272018e.A05(66272);
        this.A0E = userKey;
        this.A08 = (InterfaceC17960lN) C272118f.A01(131160);
        this.A09 = C273318u.A00(81982);
        this.A0C = new ArrayList();
        this.A0B = (C41321rL) C272118f.A01(66086);
        AbstractC272018e.A05(67494);
        C24750yX.A0C(contextA00);
        ((C2BR) AbstractC272018e.A08(contextA00, null, 66826)).A00(contextA00, fbUserSession, userKey).A01(new C4Bx() { // from class: X.2uQ
            @Override // p000X.C4Bx
            public void CY1(User user) {
                C24750yX.A0G(user, 0);
                this.A00.A05 = C18O.A1W(user.A0s, C1CS.A02);
            }

            @Override // p000X.C4Bx
            public void onFailure(Throwable th) {
            }
        });
    }

    public static final void A00(EnumC1722082m enumC1722082m, C2BP c2bp, Map map) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "omnipicker_search_downstream_action");
        if (c62112rgA00.isSampled()) {
            C17700kr c17700kr = C17700kr.A00;
            long jNow = c2bp.A08.now();
            Long l = c2bp.A02;
            long jLongValue = jNow - (l != null ? l.longValue() : 0L);
            String str = c2bp.A0F;
            if (str != null) {
                Long l2 = c2bp.A01;
                c62112rgA00.A6X("consistent_thread_fbid", Long.valueOf(l2 != null ? l2.longValue() : 0L));
                c62112rgA00.A5q(enumC1722082m, "downstream_action");
                Long l3 = c2bp.A01;
                c62112rgA00.A6X("result_fbid", Long.valueOf(l3 != null ? l3.longValue() : 0L));
                EEZ eez = c2bp.A00;
                if (eez == null) {
                    eez = EEZ.A0H;
                }
                c62112rgA00.A5q(eez, "result_type");
                c62112rgA00.A6Z("send_content_types", map);
                c62112rgA00.A7u("send_message_ids", c17700kr);
                c62112rgA00.A6X("sender_id", 0L);
                c62112rgA00.A7f("session_id", str);
                c62112rgA00.A6X("time_spent_ms", Long.valueOf(c2bp.A02 != null ? jLongValue : 0L));
                c62112rgA00.Beo();
            }
        }
    }

    public final void A01(C51b c51b, C4SQ c4sq, ImmutableList immutableList, Long l, Long l2, String str, boolean z, boolean z2) {
        C4SM c4sm;
        String str2 = this.A04;
        if (str2 != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "omnipicker_search_end");
            if (c62112rgA0A.isSampled()) {
                if ((!z2 && !this.A05) || c4sq == C4SQ.A02) {
                    AbstractC33018Fhw abstractC33018Fhw = AbstractC33018Fhw.$redex_init_class;
                    switch (c4sq.ordinal()) {
                        case 1:
                            c4sm = C4SM.SEND;
                            break;
                        case 2:
                            c4sm = C4SM.DWELL;
                            break;
                        case 3:
                            c4sm = C4SM.CALL;
                            break;
                        case 4:
                            c4sm = C4SM.CREATE_GROUP;
                            break;
                        case 5:
                            c4sm = C4SM.ADD_GROUP_MEMBER;
                            break;
                        case 6:
                        default:
                            c4sm = C4SM.ABANDON;
                            break;
                        case 7:
                            c4sm = C4SM.CREATE_GROUP_FROM_ADDING_GROUP_MEMBER;
                            break;
                    }
                } else {
                    c4sm = C4SM.SUCCESS;
                }
                HashSet hashSetA0x = AnonymousClass001.A0x();
                if (immutableList != null) {
                    hashSetA0x.addAll(immutableList);
                }
                String str3 = this.A0E.f3830id;
                C24750yX.A0C(str3);
                hashSetA0x.add(str3);
                c62112rgA0A.A7f("session_id", str2);
                c62112rgA0A.A5q(c4sm, AbstractC93724aA.A00(146));
                c62112rgA0A.A5N("is_group_named", Boolean.valueOf(z));
                c62112rgA0A.A7u(AbstractC93724aA.A00(98), EEY.A04(ImmutableList.copyOf((Collection) hashSetA0x)));
                c62112rgA0A.A5q(c51b == null ? null : EEY.A00(c51b, "omnipicker_search_end:undefinded"), "result_type");
                c62112rgA0A.A5q(C24750yX.areEqual(AbstractC1721982k.A00(C0RG.A0C), str) ? EnumC65112xA.ARMADILLO : C24750yX.areEqual(AbstractC1721982k.A00(C0RG.A01), str) ? EnumC65112xA.TINCAN : C24750yX.areEqual(AbstractC1721982k.A00(C0RG.A00), str) ? EnumC65112xA.OPEN_THREAD : null, TraceFieldType.TransportType);
                c62112rgA0A.A0E("is_interop_thread");
                if (l != null) {
                    c62112rgA0A.A6X("cm_group_id", l);
                }
                if (l2 != null) {
                    c62112rgA0A.A6X("cm_thread_id", l2);
                }
                c62112rgA0A.Beo();
            }
            this.A04 = null;
        }
    }

    public final void A02(ImmutableList immutableList, String str) {
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C30244EEs c30244EEs = (C30244EEs) c4ggA0e.next();
            C24750yX.A0F(c30244EEs);
            C24750yX.A0G(c30244EEs, 1);
            String str2 = c30244EEs.A0I;
            C51b c51b = c30244EEs.A07;
            int i = c30244EEs.A03;
            DataSourceIdentifier dataSourceIdentifier = c30244EEs.A06;
            InterfaceC36423HSd interfaceC36423HSd = c30244EEs.A08;
            int i2 = c30244EEs.A02;
            RankingLoggingItem rankingLoggingItem = c30244EEs.A05;
            Long l = c30244EEs.A0E;
            C24750yX.A0G(c51b, 1);
            String str3 = this.A04;
            if (str3 != null) {
                Long lA05 = EEY.A05(str2);
                FbUserSession fbUserSession = this.A07;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "omnipicker_search_impression");
                if (c62112rgA0A.isSampled()) {
                    EEZ eezA00 = EEY.A00(c51b, "omnipicker_impression:undefinded");
                    if (l != null) {
                        eezA00 = EEY.A00(C51b.A05, "omnipicker_impression:cm_chat");
                    }
                    C30J c30j = new C30J();
                    c30j.A01(eezA00, "result_type");
                    c30j.A06("result_index", C18N.A0l(i));
                    c30j.A06("result_fbid", lA05);
                    c30j.A07("query_string", str);
                    EnumC32522FNy enumC32522FNyA01 = GER.A01(dataSourceIdentifier);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (enumC32522FNyA01 != null) {
                        arrayListA0t.add(enumC32522FNyA01);
                    }
                    C62112rg.A02(c30j, c62112rgA0A, c51b, interfaceC36423HSd);
                    c62112rgA0A.A7f("session_id", str3);
                    c62112rgA0A.A7u(AbstractC93724aA.A00(142), arrayListA0t);
                    c62112rgA0A.A5N(AbstractC93724aA.A00(364), Boolean.valueOf(this.A0C.contains(lA05)));
                    c62112rgA0A.A6X("ui_section_index", C18N.A0l(i2));
                    c62112rgA0A.A7u(AbstractC93724aA.A00(98), null);
                    c62112rgA0A.A0E("is_interop_thread");
                    if (str != null && str.length() > 0) {
                        c62112rgA0A.A7f("query_session_id", this.A03);
                    }
                    C18Q.A0N(c62112rgA0A, rankingLoggingItem);
                    if (l != null) {
                        c62112rgA0A.A0D(AbstractC93724aA.A00(371));
                        c62112rgA0A.A6X("cm_group_id", l);
                    }
                    C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                    if (c34781ei.A17(fbUserSession)) {
                        c62112rgA0A.A7f("ai_home_version", c34781ei.A18(fbUserSession) ? "ai_studio_v1.5" : "ai_home");
                    }
                    if (lA05 != null) {
                        C81393qD c81393qD = (C81393qD) C273418w.A0D(this.A09);
                        long jLongValue = lA05.longValue();
                        String str4 = rankingLoggingItem != null ? rankingLoggingItem.A03 : null;
                        if (C18N.A1X(C104234uA.A00(C81393qD.A01(c81393qD)), 72341444131625884L)) {
                            C81393qD.A02(fbUserSession, c81393qD, "omnipicker", AbstractC93724aA.A00(180), str4, 3, 1, 3, jLongValue);
                        }
                    }
                    c62112rgA0A.Beo();
                }
            }
        }
    }
}
