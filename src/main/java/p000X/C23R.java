package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent;
import com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchEnd;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.ThreadViewOpener;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsEnd;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.PointEditor;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.23R */
/* loaded from: classes2.dex */
public final class C23R implements InterfaceC30531Og {
    public final C273418w A00 = C273518x.A00(67807);

    private final C141126iu A00() {
        return (C141126iu) this.A00.A00.get();
    }

    private final void A01(SearchResultClick searchResultClick) {
        C24750yX.A0G(searchResultClick, 0);
        FbUserSession fbUserSessionA05 = C1BN.A05(C18N.A0D());
        C141126iu c141126iuA00 = A00();
        int i = ((SearchPreLoggingEvent) searchResultClick).A00;
        String strA00 = C3DZ.A00(searchResultClick.A03);
        String str = searchResultClick.A04;
        C24750yX.A0G(fbUserSessionA05, 2);
        Long lA01 = C141126iu.A01(c141126iuA00, i);
        if (lA01 != null) {
            C141126iu.A00(c141126iuA00).flowDrop(lA01.longValue());
            C141126iu.A02(c141126iuA00);
        }
        C3Cf c3Cf = c141126iuA00.A01;
        if (c3Cf != null) {
            c3Cf.A00();
        }
        c141126iuA00.A02 = str;
        c141126iuA00.A03 = null;
        int iHashCode = 0;
        c141126iuA00.A00 = 0;
        C18O.A1I(C141126iu.A00(c141126iuA00), strA00, C141126iu.A00(c141126iuA00).generateFlowId(282136431, i), true);
        if (str == null) {
            c141126iuA00.A03(iHashCode, "empty_message_id");
        } else if (AbstractC18130li.A0Q(str)) {
            iHashCode = str.hashCode();
            c141126iuA00.A03(iHashCode, "empty_message_id");
        }
        C22457Alx c22457Alx = new C22457Alx(i, 6, c141126iuA00);
        C22457Alx c22457Alx2 = new C22457Alx(i, 7, c141126iuA00);
        C3Cf c3Cf2 = new C3Cf();
        c3Cf2.A01 = c22457Alx;
        c3Cf2.A00 = c22457Alx2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C273418w.A0G(c141126iuA00.A05);
        long jA0B = C18N.A0B(C1CO.A03(), 72623090907677958L);
        c3Cf2.A02 = AbstractC42681u7.A02(null, null, new C43330KdX(c3Cf2, null, 8, jA0B), AbstractC43031uk.A06(C0RG.A00), 3);
        c141126iuA00.A01 = c3Cf2;
        A00().A04(i, "search_result_cell_tapped");
        A00().A05(i, "search_surface", strA00);
        A00().A05(i, "search_result_type", "message");
        A00().A06(i, "is_open_thread", C24750yX.areEqual(searchResultClick.A02, true));
        A00().A06(i, AbstractC93724aA.A00(154), C24750yX.areEqual(searchResultClick.A01, true));
        C141126iu c141126iuA002 = A00();
        ThreadKey threadKey = searchResultClick.A00;
        c141126iuA002.A06(i, "is_advanced_crypto_thread", threadKey.A15());
        A00().A05(i, "thread_type", threadKey.A06.name());
        A00().A06(i, ECE.A00(29), searchResultClick.A05);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:439:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C141126iu c141126iuA00;
        int iHashCode;
        String str2;
        C141126iu c141126iuA002;
        int i;
        String str3;
        String str4;
        String strValueOf;
        C03R c03rA17;
        String str5;
        Integer numValueOf;
        String str6;
        ?? A0t;
        Long lA01;
        List list;
        String str7;
        Object next;
        String str8;
        List list2;
        String str9;
        String str10;
        Long lA012;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -1891107115:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.common.NavigateToThreadView")) {
                    SearchPreLoggingEvent searchPreLoggingEvent = (SearchPreLoggingEvent) interfaceC872644c;
                    C24750yX.A0G(searchPreLoggingEvent, 0);
                    c141126iuA00 = A00();
                    iHashCode = searchPreLoggingEvent.A00;
                    str2 = "navigate_to_thread_view";
                    c141126iuA00.A04(iHashCode, str2);
                    return;
                }
                throw C18P.A0c(str);
            case -1583772765:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsEnd")) {
                    VerifyOpenMessageExistsEnd verifyOpenMessageExistsEnd = (VerifyOpenMessageExistsEnd) interfaceC872644c;
                    C24750yX.A0G(verifyOpenMessageExistsEnd, 0);
                    c141126iuA002 = A00();
                    i = ((SearchPreLoggingEvent) verifyOpenMessageExistsEnd).A00;
                    str3 = "verify_open_message_exists_end";
                    c03rA17 = C18N.A17("is_success", String.valueOf(verifyOpenMessageExistsEnd.A00));
                    Map mapA01 = C03S.A01(c03rA17);
                    lA012 = C141126iu.A01(c141126iuA002, i);
                    if (lA012 != null) {
                        PointEditor pointEditorMarkPointWithEditor = C141126iu.A00(c141126iuA002).markPointWithEditor(lA012.longValue(), str3);
                        Iterator itA12 = AnonymousClass001.A12(mapA01);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            pointEditorMarkPointWithEditor.addPointData(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                        }
                        pointEditorMarkPointWithEditor.markerEditingCompleted();
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -1574095574:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsStart")) {
                    SearchPreLoggingEvent searchPreLoggingEvent2 = (SearchPreLoggingEvent) interfaceC872644c;
                    C24750yX.A0G(searchPreLoggingEvent2, 0);
                    c141126iuA00 = A00();
                    iHashCode = searchPreLoggingEvent2.A00;
                    str2 = "verify_open_message_exists_start";
                    c141126iuA00.A04(iHashCode, str2);
                    return;
                }
                throw C18P.A0c(str);
            case -1383008716:
                str6 = "com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateEnd";
                if (str.equals(str6)) {
                    PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
                    C24750yX.A0G(pRELoggingEvent, 0);
                    C140056gy c140056gy = pRELoggingEvent.A01;
                    if (c140056gy == null || (str10 = c140056gy.A08) == null) {
                        iHashCode = pRELoggingEvent.A02;
                    } else {
                        C141126iu c141126iuA003 = A00();
                        String str11 = c141126iuA003.A02;
                        if (str10.equals(c141126iuA003.A03) && str11 != null) {
                            str10 = str11;
                        }
                        iHashCode = str10.hashCode();
                    }
                    c141126iuA00 = A00();
                    str2 = "thread_view_fragment_created";
                    c141126iuA00.A04(iHashCode, str2);
                    return;
                }
                throw C18P.A0c(str);
            case -1342179076:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible")) {
                    FragmentInvisible fragmentInvisible = (FragmentInvisible) interfaceC872644c;
                    C24750yX.A0G(fragmentInvisible, 0);
                    String str12 = fragmentInvisible.A00;
                    if ((C24750yX.areEqual(str12, "msys_thread_view") || C24750yX.areEqual(str12, "thread_view")) && (str9 = A00().A02) != null) {
                        int iHashCode2 = str9.hashCode();
                        A00().A04(iHashCode2, "thread_view_invisible");
                        C272118f.A01(66086);
                        C24750yX.A0G(C1BN.A00(), 0);
                        if (C18N.A1X(C1CO.A03(), 72342685377504284L)) {
                            A00().A03(iHashCode2, "thread_view_exit");
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -1147226050:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorEnd")) {
                    String str13 = A00().A02;
                    if (str13 != null) {
                        iHashCode = str13.hashCode();
                        if (Integer.valueOf(iHashCode) != null) {
                            c141126iuA00 = A00();
                            str2 = "loading_indicator_end";
                            c141126iuA00.A04(iHashCode, str2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -1021190078:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchStart")) {
                    SearchPreLoggingEvent searchPreLoggingEvent3 = (SearchPreLoggingEvent) interfaceC872644c;
                    C24750yX.A0G(searchPreLoggingEvent3, 0);
                    c141126iuA00 = A00();
                    iHashCode = searchPreLoggingEvent3.A00;
                    str2 = "message_pk_fetch_start";
                    c141126iuA00.A04(iHashCode, str2);
                    return;
                }
                throw C18P.A0c(str);
            case -842643712:
                if (str.equals("com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered")) {
                    PRELoggingEvent pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
                    C24750yX.A0G(pRELoggingEvent2, 0);
                    C141126iu c141126iuA004 = A00();
                    String str14 = c141126iuA004.A02;
                    if (C141126iu.A01(c141126iuA004, str14 != null ? str14.hashCode() : 0) != null) {
                        C140056gy c140056gy2 = pRELoggingEvent2.A01;
                        String str15 = null;
                        if (c140056gy2 == null || (list2 = c140056gy2.A0H) == null) {
                            A0t = C17700kr.A00;
                        } else {
                            A0t = AnonymousClass001.A0t();
                            for (Object obj : list2) {
                                if (!C24750yX.areEqual(obj, "header")) {
                                    A0t.add(obj);
                                }
                            }
                        }
                        if (!A0t.isEmpty()) {
                            C141126iu c141126iuA005 = A00();
                            if (!c141126iuA005.A04 && (str8 = c141126iuA005.A02) != null) {
                                c141126iuA005.A04 = true;
                                c141126iuA005.A04(str8.hashCode(), "thread_view_message_search_initial_content_rendered");
                            }
                            Iterator it = A0t.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    String str16 = (String) next;
                                    C141126iu c141126iuA006 = A00();
                                    if (str16 == null || (!str16.equals(c141126iuA006.A02) && !str16.equals(c141126iuA006.A03))) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            String str17 = (String) next;
                            if (str17 != null) {
                                C141126iu c141126iuA007 = A00();
                                String str18 = c141126iuA007.A02;
                                if (str17.equals(c141126iuA007.A03) && str18 != null) {
                                    str17 = str18;
                                }
                                int iHashCode3 = str17.hashCode();
                                A00().A04(iHashCode3, "thread_view_message_search_query_rendered");
                                A00().A06(iHashCode3, "is_message_hidden", false);
                                C141126iu c141126iuA008 = A00();
                                Long lA013 = C141126iu.A01(c141126iuA008, iHashCode3);
                                if (lA013 != null) {
                                    C141126iu.A00(c141126iuA008).flowEndSuccess(lA013.longValue());
                                    C141126iu.A02(c141126iuA008);
                                    return;
                                }
                                return;
                            }
                        }
                        C140056gy c140056gy3 = pRELoggingEvent2.A01;
                        if (c140056gy3 != null && (list = c140056gy3.A0D) != null) {
                            for (?? r5 : list) {
                                String str19 = (String) r5;
                                C141126iu c141126iuA009 = A00();
                                if (str19 != null && (str19.equals(c141126iuA009.A02) || str19.equals(c141126iuA009.A03))) {
                                    str15 = r5;
                                    str7 = str15;
                                    if (str7 != null) {
                                        C141126iu c141126iuA0010 = A00();
                                        String str20 = c141126iuA0010.A02;
                                        if (str7.equals(c141126iuA0010.A03) && str20 != null) {
                                            str7 = str20;
                                        }
                                        A00().A06(str7.hashCode(), "is_message_hidden", true);
                                        return;
                                    }
                                }
                            }
                            str7 = str15;
                            if (str7 != null) {
                            }
                        }
                        C141126iu c141126iuA0011 = A00();
                        int size = A0t.size();
                        if (size > c141126iuA0011.A00) {
                            c141126iuA0011.A00 = size;
                            String str21 = c141126iuA0011.A02;
                            if (str21 == null || (lA01 = C141126iu.A01(c141126iuA0011, str21.hashCode())) == null) {
                                return;
                            }
                            C141126iu.A00(c141126iuA0011).flowAnnotate(lA01.longValue(), "max_num_messages_visible", size);
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -321211090:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvJumpToMessageCancel")) {
                    String str22 = A00().A02;
                    if (str22 != null) {
                        c141126iuA00 = A00();
                        iHashCode = str22.hashCode();
                        str2 = "thread_view_jump_to_message_cancel";
                        c141126iuA00.A04(iHashCode, str2);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 421545796:
                str6 = "com.facebook.messaging.analytics.perf.events.events.ThreadViewOnSetupEnd";
                if (str.equals(str6)) {
                }
                throw C18P.A0c(str);
            case 704196993:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible")) {
                    FragmentVisible fragmentVisible = (FragmentVisible) interfaceC872644c;
                    C24750yX.A0G(fragmentVisible, 0);
                    String str23 = fragmentVisible.A00;
                    if ((!C24750yX.areEqual(str23, "msys_thread_view") && !C24750yX.areEqual(str23, "thread_view")) || (str5 = A00().A02) == null || (numValueOf = Integer.valueOf(str5.hashCode())) == null) {
                        return;
                    }
                    iHashCode = numValueOf.intValue();
                    c141126iuA00 = A00();
                    str2 = "thread_view_visible";
                    c141126iuA00.A04(iHashCode, str2);
                    return;
                }
                throw C18P.A0c(str);
            case 889460654:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.ThreadViewOpener")) {
                    ThreadViewOpener threadViewOpener = (ThreadViewOpener) interfaceC872644c;
                    C24750yX.A0G(threadViewOpener, 0);
                    c141126iuA002 = A00();
                    i = ((SearchPreLoggingEvent) threadViewOpener).A00;
                    str3 = "thread_view_opener";
                    str4 = "path_tag";
                    strValueOf = threadViewOpener.A00;
                    c03rA17 = C18N.A17(str4, strValueOf);
                    Map mapA012 = C03S.A01(c03rA17);
                    lA012 = C141126iu.A01(c141126iuA002, i);
                    if (lA012 != null) {
                    }
                }
                throw C18P.A0c(str);
            case 1335469829:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorStart")) {
                    String str24 = A00().A02;
                    if (str24 != null) {
                        iHashCode = str24.hashCode();
                        if (Integer.valueOf(iHashCode) != null) {
                            c141126iuA00 = A00();
                            str2 = "loading_indicator_start";
                            c141126iuA00.A04(iHashCode, str2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 1647523017:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick")) {
                    A01((SearchResultClick) interfaceC872644c);
                    return;
                }
                throw C18P.A0c(str);
            case 1701715131:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchEnd")) {
                    MessagePkFetchEnd messagePkFetchEnd = (MessagePkFetchEnd) interfaceC872644c;
                    C24750yX.A0G(messagePkFetchEnd, 0);
                    Long l = messagePkFetchEnd.A00;
                    boolean z = false;
                    if (l != null) {
                        z = true;
                        C141126iu c141126iuA0012 = A00();
                        String strValueOf2 = String.valueOf(l);
                        String str25 = messagePkFetchEnd.A01;
                        C24750yX.A0G(strValueOf2, 0);
                        if (str25.equals(c141126iuA0012.A02)) {
                            c141126iuA0012.A03 = strValueOf2;
                        }
                    }
                    c141126iuA002 = A00();
                    i = ((SearchPreLoggingEvent) messagePkFetchEnd).A00;
                    str3 = "message_pk_fetch_end";
                    str4 = "is_success";
                    strValueOf = String.valueOf(z);
                    c03rA17 = C18N.A17(str4, strValueOf);
                    Map mapA0122 = C03S.A01(c03rA17);
                    lA012 = C141126iu.A01(c141126iuA002, i);
                    if (lA012 != null) {
                    }
                }
                throw C18P.A0c(str);
            case 1826562656:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchStart")) {
                    SearchPreLoggingEvent searchPreLoggingEvent4 = (SearchPreLoggingEvent) interfaceC872644c;
                    C24750yX.A0G(searchPreLoggingEvent4, 0);
                    c141126iuA00 = A00();
                    iHashCode = searchPreLoggingEvent4.A00;
                    str2 = "open_message_server_fetch_start";
                    c141126iuA00.A04(iHashCode, str2);
                    return;
                }
                throw C18P.A0c(str);
            case 1932611161:
                if (str.equals("com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchEnd")) {
                    SearchPreLoggingEvent searchPreLoggingEvent5 = (SearchPreLoggingEvent) interfaceC872644c;
                    C24750yX.A0G(searchPreLoggingEvent5, 0);
                    c141126iuA00 = A00();
                    iHashCode = searchPreLoggingEvent5.A00;
                    str2 = "open_message_server_fetch_end";
                    c141126iuA00.A04(iHashCode, str2);
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
