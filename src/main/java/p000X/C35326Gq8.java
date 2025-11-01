package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.repository.local.threadpk.SearchThreadPkRepository;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Gq8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35326Gq8 implements InterfaceC36393HQs, InterfaceC36275HMb {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public G9E A05;
    public DataSourceIdentifier A06;
    public C30239EEm A07;
    public C32949Ffp A08;
    public G5z A09;
    public SearchThreadPkRepository A0A;
    public String A0B;
    public String A0C;
    public WeakReference A0D;
    public volatile boolean A0E;

    public static final C2B8 A00(int i) {
        if (i == 1) {
            return C2B8.A0S;
        }
        if (i != 11) {
            if (i == 34) {
                return C2B8.A0c;
            }
            if (i != 5) {
                if (i == 6) {
                    return C2B8.A03;
                }
                if (i == 38) {
                    return C2B8.A0f;
                }
                if (i == 39) {
                    return C2B8.A0a;
                }
                switch (i) {
                    case 29:
                        return C2B8.A0e;
                    case 30:
                        return C2B8.A0d;
                    case 31:
                        return C2B8.A0b;
                    case 32:
                        return C2B8.A0Y;
                    default:
                        return C2B8.A0g;
                }
            }
        }
        return C2B8.A0O;
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "CONTACT";
            case 1:
                return "NONCONTACT";
            case 2:
                return "GROUP";
            case 3:
                return "PAGE";
            case 4:
                return "INTEGRATED_MESSAGE_SEARCH_THREAD";
            case 5:
                return "TAM_CONTACT";
            case 6:
                return "TAM_THREAD";
            case 7:
                return "COMMUNITY_MESSAGING_THREAD";
            case 8:
                return "PUBLIC_CHANNEL";
            case 9:
                return "AI_BOT";
            case 10:
                return "COMMUNITY";
            case 11:
                return "MEDIA";
            case 12:
                return "ATTACHMENT";
            case 13:
                return "LINK";
            case 14:
                return "LOCATION";
            default:
                return "META_AI_TYPEAHEAD";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    public static final void A02(C31768EsK c31768EsK, G65 g65, C35326Gq8 c35326Gq8, String str) {
        SearchThreadPkRepository searchThreadPkRepository;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        C30239EEm c30239EEm;
        Integer num;
        InterfaceC36393HQs interfaceC36393HQs = (InterfaceC36393HQs) c35326Gq8.A0D.get();
        if (interfaceC36393HQs != null) {
            int i = g65.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            G5z g5z = c35326Gq8.A09;
            C31760EsA c31760EsA = (g5z.A0C && g5z.A09.A00() == 0) ? g5z.A0A : g5z.A09;
            if (g5z.A0E || g5z.A0D) {
                EEv eEv = c31760EsA.A00;
                if (eEv != null) {
                    arrayListA0t.add(eEv);
                }
                List list = c31760EsA.A02;
                if (list != null) {
                    arrayListA0t.addAll(list);
                }
                List list2 = c31760EsA.A01;
                if (list2 != null) {
                    arrayListA0t.addAll(list2);
                }
                if ((c35326Gq8.A08.A0A || !c35326Gq8.A0E) && (c31760EsA.A03 != null || c31760EsA.A04 != null || c35326Gq8.A09.A0D)) {
                    LinkedList linkedListA11 = C18N.A11();
                    C32949Ffp c32949Ffp = c35326Gq8.A08;
                    linkedListA11.addAll((c32949Ffp.A09 && c32949Ffp.A07.isEmpty()) ? c32949Ffp.A08 : c32949Ffp.A07);
                    ?? r4 = c31760EsA.A03;
                    LinkedList linkedListA0e = linkedListA11;
                    if (r4 != null) {
                        linkedListA0e = linkedListA11;
                        if (!r4.isEmpty()) {
                            linkedListA0e = linkedListA11;
                            if (r4.size() >= 2) {
                                if (linkedListA11.isEmpty()) {
                                    linkedListA0e = r4;
                                } else {
                                    List listA07 = C24750yX.A07(AbstractC12100Xa.A0U(linkedListA11));
                                    List listA0s = AbstractC12100Xa.A0s(AbstractC12100Xa.A0e(AbstractC12100Xa.A0o(r4, 1), AbstractC12100Xa.A0o(linkedListA11, 1)), new C36130HFu(c35326Gq8, 4));
                                    if (i == AbstractC33070FjS.A00(C0RG.A04)) {
                                        listA0s = AbstractC12100Xa.A0p(listA0s, 3);
                                    }
                                    linkedListA0e = AbstractC12100Xa.A0e(listA0s, listA07);
                                }
                            }
                        }
                    }
                    arrayListA0t.addAll(linkedListA0e);
                    List list3 = c31760EsA.A04;
                    if (list3 != null) {
                        arrayListA0t.addAll(list3);
                    }
                }
                C273418w.A0G(c35326Gq8.A03);
                if (C18N.A1X(C1CO.A05(c35326Gq8.A00), 72342084082868446L) && (searchThreadPkRepository = c35326Gq8.A0A) != null && list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C30246EEu c30246EEu = (C30246EEu) ((EEv) it.next()).A03(EEv.A06);
                        if (c30246EEu != null && (threadSummary = c30246EEu.A04) != null && (threadKey = threadSummary.A0i) != null && threadKey.A07) {
                            long j = threadKey.A04;
                            Map map = searchThreadPkRepository.A02;
                            Long lValueOf = Long.valueOf(j);
                            if (!map.containsKey(lValueOf)) {
                                Map map2 = searchThreadPkRepository.A03;
                                if (!map2.containsKey(lValueOf)) {
                                    map2.put(lValueOf, true);
                                    AbstractC42681u7.A02(null, null, new C43330KdX(searchThreadPkRepository, null, 13, j), AbstractC43061un.A02(AbstractC43031uk.A02(C0RG.A00)), 3);
                                }
                            }
                        }
                    }
                }
            }
            ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
            C30233EEf c30233EEf = (C30233EEf) C273418w.A0D(c35326Gq8.A02);
            String strA0r = AbstractC93744aC.A0r(str);
            G5z g5z2 = c35326Gq8.A09;
            c30233EEf.A05(AbstractC22359AkK.A05(((g5z2.A0C && g5z2.A09.A00() == 0) ? g5z2.A0A : g5z2.A09).A02), strA0r, g5z2.A0E, g5z2.A0D, immutableListA0d.size(), true);
            if (c31768EsK != null) {
                c31768EsK.A00 = immutableListA0d.size();
            }
            if (g5z2.A0E) {
                G9E g9e = c35326Gq8.A05;
                g9e.A00(c31768EsK, "issue server query end primary");
                g9e.A00(c31768EsK, "issue server query end meta ai type ahead");
            }
            if (g5z2.A0D) {
                c35326Gq8.A05.A00(c31768EsK, "issue server query end secondary");
            }
            if (g5z2.A0D && (c35326Gq8.A08.A0A || !c35326Gq8.A0E)) {
                c30239EEm = c35326Gq8.A07;
                num = (c35326Gq8.A09.A0C || c35326Gq8.A08.A09) ? C0RG.A0N : C0RG.A01;
            } else {
                if (immutableListA0d.isEmpty()) {
                    return;
                }
                c30239EEm = c35326Gq8.A07;
                num = C0RG.A00;
            }
            c30239EEm.BzG(new EMV(immutableListA0d, num), interfaceC36393HQs, g65, str);
        }
    }

    public static final void A03(C31768EsK c31768EsK, G65 g65, C35326Gq8 c35326Gq8, String str, Throwable th) {
        ((C30233EEf) C273418w.A0D(c35326Gq8.A02)).A08(AbstractC93744aC.A0r(str), C0RG.A01);
        c35326Gq8.A05.A00(c31768EsK, "issue server query failed");
        A02(c31768EsK, g65, c35326Gq8, str);
        if (((C126125wc) C273418w.A0D(c35326Gq8.A01)).A00.A0R()) {
            c35326Gq8.A05.A00(c31768EsK, "issue server query failed");
        }
        C18960nH.A0H(c35326Gq8.A0C, "GraphQL fetch failed with error: ", th);
    }

    @Override // p000X.InterfaceC36393HQs
    /* renamed from: A04, reason: merged with bridge method [inline-methods] */
    public EMV D02(G65 g65, String str) {
        List listA07;
        Set setA06;
        Integer num;
        String str2;
        String str3;
        if (str == null || AbstractC18130li.A0Q(str) || g65 == null) {
            return ECI.A0U();
        }
        C33887Fxc c33887Fxc = (C33887Fxc) C273418w.A0D(this.A04);
        C24750yX.A0G(this.A00, 0);
        int i = g65.A00;
        if (i == AbstractC33070FjS.A00(C0RG.A04)) {
            setA06 = AbstractC23750vr.A06(A01(C0RG.A00), A01(C0RG.A01), A01(C0RG.A0C), A01(C0RG.A0N), A01(C0RG.A0Y));
            C0M4 c0m4 = c33887Fxc.A00.A00;
            if (!((C41321rL) c0m4.get()).A07()) {
                setA06.add(A01(C0RG.A02));
            }
            if (((C41321rL) c0m4.get()).A06()) {
                setA06.add(A01(C0RG.A1O));
                setA06.add(A01(C0RG.A07));
            }
            if (C18N.A1X(C1CO.A04(c0m4), 72342084082475225L)) {
                setA06.add(A01(C0RG.A1G));
                num = C0RG.A15;
                setA06.add(A01(num));
            }
            listA07 = AbstractC12100Xa.A0m(setA06);
        } else if (i == AbstractC33070FjS.A00(C0RG.A09)) {
            listA07 = AbstractC16250gj.A1H(A01(C0RG.A00), A01(C0RG.A01), A01(C0RG.A0C));
        } else if (i == AbstractC33070FjS.A00(C0RG.A08)) {
            listA07 = C24750yX.A07(A01(C0RG.A0Y));
        } else if (i == AbstractC33070FjS.A00(C0RG.A06)) {
            setA06 = AbstractC23750vr.A06(A01(C0RG.A1G), A01(C0RG.A15));
            if (!ECH.A0R(c33887Fxc.A00).A07()) {
                num = C0RG.A02;
                setA06.add(A01(num));
            }
            listA07 = AbstractC12100Xa.A0m(setA06);
        } else {
            listA07 = i == AbstractC33070FjS.A00(C0RG.A0D) ? C24750yX.A07(A01(C0RG.A0C)) : C17700kr.A00;
        }
        C273418w.A0G(this.A04);
        this.A0E = listA07.contains(A01(C0RG.A0Y));
        String strA0r = AbstractC93744aC.A0r(str);
        String str4 = g65.A04;
        C24750yX.A0C(str4);
        String str5 = A00(g65.A00)._loggingName;
        if (str5 == null) {
            str5 = C2B8.A0g._loggingName;
        }
        String str6 = this.A0B;
        C31768EsK c31768EsK = str6 != null ? new C31768EsK(this.A06, str6, str4, str5, AnonymousClass001.A0t(), AbstractC22358AkJ.A06(strA0r), 0, false) : null;
        this.A05.A00(c31768EsK, "issue query server start");
        G5z g5z = this.A09;
        String str7 = g65.A05;
        if (str7 != null && (str2 = g65.A06) != null) {
            String strA0r2 = AbstractC93744aC.A0r(str7);
            synchronized (g5z) {
                InterfaceC880948m interfaceC880948m = g5z.A08;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                Future future = g5z.A06;
                if (future != null) {
                    future.cancel(false);
                }
                g5z.A0B = g65;
                if (g5z.A09.A00() != 0) {
                    g5z.A0A = g5z.A09;
                }
                g5z.A09 = C31760EsA.A05.A01(g5z.A00, C17700kr.A00);
                g5z.A0D = false;
                g5z.A0E = false;
                g5z.A0C = false;
            }
            C2B8 c2b8A00 = A00(g65.A00);
            GI4 gi4 = (GI4) C273418w.A0D(g5z.A01);
            String str8 = c2b8A00._loggingName;
            C24750yX.A0G(strA0r2, 1);
            C24750yX.A0G(str8, 2);
            int i2 = gi4.A00;
            int iHashCode = strA0r2.hashCode();
            if (i2 != iHashCode) {
                C273418w.A0C(gi4.A01).markerAnnotate(282134152, gi4.A00, "cancel_reason", "new_query");
                GI4.A00(gi4);
            }
            gi4.A00 = iHashCode;
            C0M4 c0m42 = gi4.A01.A00;
            C18N.A0W(c0m42).markerStart(282134152, gi4.A00, true);
            C18N.A0W(c0m42).markerAnnotate(282134152, gi4.A00, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 1);
            C18N.A0W(c0m42).markerAnnotate(282134152, gi4.A00, "surface", str8);
            String strValueOf = String.valueOf(str7.hashCode());
            List list = g65.A08;
            switch (c2b8A00.ordinal()) {
                case 0:
                case 1:
                    str3 = "UNIVERSAL_ALL";
                    break;
                case 11:
                    str3 = "BROADCAST";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    str3 = "UNIVERSAL_QUERY_STATE_CHANNELS";
                    break;
                case 34:
                    str3 = "UNIVERSAL_QUERY_STATE_PEOPLE";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    str3 = "UNIVERSAL_QUERY_STATE_MESSAGES";
                    break;
                default:
                    str3 = "OMNIPICKER";
                    break;
            }
            C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, null, new C29050DmC(c31768EsK, g65, new C46110LqZ(str7, strValueOf, str2, str3, listA07, list), g5z, strA0r2, null, 11), AbstractC43061un.A02(g5z.A07), 3);
            final C36193HIv c36193HIv = new C36193HIv(g65, c31768EsK, c42701u9A02, g5z, strA0r2, 2);
            g5z.A08 = c42701u9A02;
            g5z.A06 = AbstractC93754aD.A0z(g5z.A02).schedule(new Runnable() { // from class: X.HAw
                public static final String __redex_internal_original_name = "ServerGraphQLSearchDataSource$sam$java_lang_Runnable$0";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    c36193HIv.invoke();
                }
            }, 15L, TimeUnit.SECONDS);
        }
        if (this.A0E) {
            C32949Ffp c32949Ffp = this.A08;
            String str9 = g65.A05;
            if (str9 != null) {
                c32949Ffp.A00(g65);
                C41331rM c41331rM = c32949Ffp.A03;
                if (c41331rM == null) {
                    C24750yX.A0O("msysSearchMessageFetcher");
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession = c32949Ffp.A01;
                C31768EsK c31768EsK2 = c31768EsK;
                HK9 hk9 = new HK9(c31768EsK2, c32949Ffp, g65, str9, 10);
                C24750yX.A0G(fbUserSession, 3);
                MailboxFutureImpl mailboxFutureImplA01 = ((C79463md) C1C7.A05(fbUserSession, 98328)).A01(EDK.A01(hk9, c41331rM, 47), str9, 5, Long.MAX_VALUE);
                c32949Ffp.A05 = mailboxFutureImplA01;
                final C36193HIv c36193HIv2 = new C36193HIv(g65, c31768EsK2, mailboxFutureImplA01, c32949Ffp, str9, 1);
                c32949Ffp.A06 = AbstractC93754aD.A0z(c32949Ffp.A02).schedule(new Runnable() { // from class: X.HAv
                    public static final String __redex_internal_original_name = "MsysMessageSearchDataSource$sam$java_lang_Runnable$0";

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        c36193HIv2.invoke();
                    }
                }, 10L, TimeUnit.SECONDS);
            }
        } else {
            this.A08.A00(g65);
        }
        return EMV.A05;
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A07.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return this.A06;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A07.A01(hnx);
    }

    @Override // p000X.InterfaceC36275HMb
    public void D4X(String str) {
        this.A0B = str;
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return this.A0C;
    }
}
