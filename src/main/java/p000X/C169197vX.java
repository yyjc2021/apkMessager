package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.PointEditor;
import com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessagesRenderStart;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.7vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169197vX implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final InterfaceC875945w A02;

    @NeverInline
    public C169197vX(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC875945w interfaceC875945w) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(interfaceC875945w, 3);
        this.A01 = threadKey;
        this.A00 = fbUserSession;
        this.A02 = interfaceC875945w;
    }

    @NeverInline
    public static final Integer A00(InterfaceC164647mX interfaceC164647mX) {
        C186228pe c186228pe;
        if (interfaceC164647mX == null || (c186228pe = (C186228pe) interfaceC164647mX.B09(C1295168c.A00)) == null) {
            return null;
        }
        return Integer.valueOf(c186228pe.A00);
    }

    @NeverInline
    public static final String A01(InterfaceC164647mX interfaceC164647mX) {
        return C81U.A00(interfaceC164647mX instanceof C5W2 ? C0RG.A00 : interfaceC164647mX instanceof C5WZ ? C0RG.A01 : interfaceC164647mX instanceof C113945We ? C0RG.A0C : interfaceC164647mX instanceof C6BT ? C0RG.A0N : interfaceC164647mX instanceof C113955Wf ? C0RG.A0Y : C0RG.A0j);
    }

    @NeverInline
    public static void A02(C9Xo c9Xo, Number number, String str, int i) {
        PointEditor pointEditor = C9Xo.A00(c9Xo).withMarker(814299525, i).pointEditor(str);
        C24750yX.A0C(pointEditor);
        if (number != null) {
            pointEditor.addPointData(TraceFieldType.ContentType, String.valueOf(number.intValue()));
            pointEditor.markerEditingCompleted();
        }
    }

    private final void A03(InterfaceC164647mX interfaceC164647mX) {
        Integer num;
        BotResponseMetadata botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00);
        if (botResponseMetadata == null || (num = botResponseMetadata.A06) == null) {
            return;
        }
        int iIntValue = num.intValue();
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "messaging_ai_agent_interactions");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A69("action_type", 1);
            c62112rgA00.A69("view_name", 8);
            c62112rgA00.A7f("selected_item", "proactive_messaging");
            c62112rgA00.A7f("agent_id", ((AbstractC187088rA) interfaceC164647mX).A05.A06);
            c62112rgA00.A5q(EnumC77263iL.A01, "thread_type");
            c62112rgA00.A7f("thread_id", String.valueOf(this.A01.A0w()));
            c62112rgA00.A7f("genai_proactive_message_content_type", String.valueOf(iIntValue));
            c62112rgA00.Beo();
        }
    }

    private final void A04(InterfaceC164647mX interfaceC164647mX) {
        Integer num;
        BotResponseMetadata botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00);
        if (botResponseMetadata == null || (num = botResponseMetadata.A07) == null) {
            return;
        }
        int iIntValue = num.intValue();
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "messaging_ai_agent_interactions");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A69("action_type", 1);
            c62112rgA00.A69("view_name", 52);
            c62112rgA00.A7f("agent_id", ((AbstractC187088rA) interfaceC164647mX).A05.A06);
            c62112rgA00.A5q(EnumC77263iL.A01, "thread_type");
            c62112rgA00.A7f("thread_id", String.valueOf(this.A01.A0w()));
            c62112rgA00.A5q(PiV.valueOf(String.valueOf(iIntValue)), "proactive_nudge_message_type");
            c62112rgA00.Beo();
        }
    }

    private final void A05(InterfaceC164647mX interfaceC164647mX) {
        if (C6EI.A0G(interfaceC164647mX) || !C6EI.A09(interfaceC164647mX)) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        if (C18N.A1X(C1CO.A08(), 36321052384838858L)) {
            C2JA c2ja = (C2JA) C272118f.A01(68515);
            ThreadKey threadKey = this.A01;
            boolean zAreEqual = C24750yX.areEqual(C18O.A0g(threadKey), ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L));
            String strA03 = C24750yX.A03(c2ja.A01);
            JHM.A00(fbUserSession, new MetaAILoggingParams(threadKey.A13() ? zAreEqual ? EnumC40066Izg.META_AI_THREAD_VIEW : EnumC40066Izg.MISC : EnumC40066Izg.FF_THREAD_VIEW, AbstractC77253iK.A00(threadKey), strA03, null, null, null, null, null, null, null, null)).A03(C6EI.A05(interfaceC164647mX));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        BotResponseMetadata botResponseMetadataA0e;
        String strA07;
        List list;
        C186318pn c186318pn;
        InterfaceC21909AcT interfaceC21909AcT;
        BotResponseMetadata botResponseMetadataA0e2;
        BotResponseMetadata botResponseMetadataA0e3;
        BotResponseMetadata botResponseMetadataA0e4;
        BotResponseMetadata botResponseMetadata;
        String strA072;
        BotResponseMetadata botResponseMetadata2;
        boolean z;
        Integer num;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case 28300024:
                if (str.equals("com.facebook.xapp.messaging.xma.event.OnXmaRendered")) {
                    OnXmaRendered onXmaRendered = (OnXmaRendered) interfaceC872644c;
                    C24750yX.A0G(onXmaRendered, 0);
                    C113955Wf c113955Wf = onXmaRendered.A00;
                    BotResponseMetadata botResponseMetadata3 = (BotResponseMetadata) c113955Wf.B09(C1299469t.A00);
                    int iIntValue = (botResponseMetadata3 == null || (num = botResponseMetadata3.A05) == null) ? 0 : num.intValue();
                    if (C6EI.A0F(c113955Wf)) {
                        String strA05 = C6EI.A05(c113955Wf);
                        if (strA05 == null || strA05.length() == 0) {
                            C141616ju c141616ju = (C141616ju) C272118f.A01(69237);
                            ThreadKey threadKey = this.A01;
                            String strA052 = C6EI.A05(c113955Wf);
                            Integer numA00 = A00(c113955Wf);
                            if (threadKey.equals(c141616ju.A00)) {
                                Iterator it = c141616ju.A0C.iterator();
                                C24750yX.A0C(it);
                                while (it.hasNext()) {
                                    Number number = (Number) it.next();
                                    C9Xo c9XoA01 = C141616ju.A01(c141616ju);
                                    C24750yX.A0F(number);
                                    c9XoA01.A0A(numA00, 1, strA052, number.intValue());
                                }
                                return;
                            }
                            return;
                        }
                        if (iIntValue < 20 || iIntValue >= 80) {
                            return;
                        }
                        C141616ju c141616ju2 = (C141616ju) C272118f.A01(69237);
                        ThreadKey threadKey2 = this.A01;
                        C6EI.A05(c113955Wf);
                        Integer numA002 = A00(c113955Wf);
                        if (threadKey2.equals(c141616ju2.A00)) {
                            Iterator itA0z = C18N.A0z(c141616ju2.A0C);
                            while (itA0z.hasNext()) {
                                Number number2 = (Number) itA0z.next();
                                ConcurrentHashMap concurrentHashMap = c141616ju2.A08;
                                int iA03 = C18P.A03((Number) concurrentHashMap.get(number2)) + 1;
                                AnonymousClass001.A1E(number2, concurrentHashMap, iA03);
                                if (iA03 < 11) {
                                    C9Xo c9XoA012 = C141616ju.A01(c141616ju2);
                                    C24750yX.A0F(number2);
                                    int iIntValue2 = number2.intValue();
                                    Object obj = concurrentHashMap.get(number2);
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("optimistic_xma_");
                                    sbA0k.append(obj);
                                    A02(c9XoA012, numA002, AnonymousClass001.A0e("_rendered", sbA0k), iIntValue2);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                break;
            case 540395578:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                    OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onNewMessagesRendered, 0);
                    C2J8 c2j8 = (C2J8) AbstractC272018e.A05(69308);
                    C81Z c81z = (C81Z) AbstractC272018e.A05(67743);
                    for (InterfaceC164647mX interfaceC164647mX : onNewMessagesRendered.A00) {
                        EnumC198319Ym enumC198319YmA02 = C6EI.A02(interfaceC164647mX);
                        if (C6EI.A09(interfaceC164647mX) && (interfaceC164647mX instanceof C5WZ)) {
                            boolean zA00 = AbstractC204259mk.A00(interfaceC164647mX);
                            ThreadKey threadKey3 = this.A01;
                            ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                            Iterator<E> it2 = immutableList.iterator();
                            while (it2.hasNext()) {
                                Photo photo = (Photo) it2.next();
                                if (!zA00) {
                                    boolean z2 = photo.A0K;
                                    z = false;
                                    if (z2) {
                                        z = true;
                                    }
                                }
                                arrayListA1R.add(Boolean.valueOf(z));
                            }
                            C62112rg c62112rgA0A = C18O.A0A(C2J8.A00(c2j8), C18M.A00(923));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(threadKey3.A15()));
                                AbstractC93734aB.A1K(C2J9.A00(threadKey3), c62112rgA0A);
                                AbstractC165637oT.A19(c62112rgA0A, threadKey3);
                                c62112rgA0A.A0H("action_type");
                                C62112rg.A07(c62112rgA0A, "view_name", 8);
                                C9Aj c9Aj = new C9Aj();
                                c9Aj.A01(arrayListA1R.size() > 1 ? C9ZK.STACK : C9ZK.SINGLE_IMAGE, "type");
                                c9Aj.A08("is_animated", arrayListA1R);
                                c62112rgA0A.A7h(c9Aj, "ai_image");
                                c62112rgA0A.Beo();
                            }
                        } else if (enumC198319YmA02 != null) {
                            c81z.A00(C6EI.A00(interfaceC164647mX), enumC198319YmA02, this.A01, C6EI.A05(interfaceC164647mX));
                        }
                        A03(interfaceC164647mX);
                        A04(interfaceC164647mX);
                        A05(interfaceC164647mX);
                    }
                    return;
                }
                break;
            case 1152499673:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessagesRenderStart")) {
                    OnMessagesRenderStart onMessagesRenderStart = (OnMessagesRenderStart) interfaceC872644c;
                    C24750yX.A0G(onMessagesRenderStart, 0);
                    for (InterfaceC164647mX interfaceC164647mX2 : onMessagesRenderStart.A00) {
                        if (ThreadKey.A0Y(this.A01)) {
                            if (interfaceC164647mX2 != null && (botResponseMetadata2 = (BotResponseMetadata) interfaceC164647mX2.B09(C1299469t.A00)) != null) {
                                strA072 = botResponseMetadata2.A0A;
                                if (strA072 == null) {
                                }
                            }
                            strA072 = C6EI.A07(interfaceC164647mX2);
                        } else {
                            if (interfaceC164647mX2 != null && (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX2.B09(C1299469t.A00)) != null) {
                                strA072 = botResponseMetadata.A0C;
                                if (strA072 == null) {
                                }
                            }
                            strA072 = C6EI.A07(interfaceC164647mX2);
                        }
                        if (strA072 == null) {
                            return;
                        }
                        String strA053 = C6EI.A05(interfaceC164647mX2);
                        if (strA053 != null && strA053.length() != 0 && C24750yX.areEqual(A01(interfaceC164647mX2), C81U.A00(C0RG.A0Y))) {
                            C141616ju c141616ju3 = (C141616ju) C272118f.A01(69237);
                            String strA054 = C6EI.A05(interfaceC164647mX2);
                            Integer numA003 = A00(interfaceC164647mX2);
                            String str2 = ((AbstractC187088rA) interfaceC164647mX2).A08;
                            C18O.A1M(strA072, 1, str2);
                            int iA00 = C141616ju.A00(c141616ju3, strA072, null, null);
                            ConcurrentHashMap concurrentHashMap2 = c141616ju3.A05;
                            Integer numValueOf = Integer.valueOf(iA00);
                            Object concurrentHashMap3 = concurrentHashMap2.get(numValueOf);
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            concurrentHashMap2.put(numValueOf, concurrentHashMap3);
                            AbstractMap abstractMap = (AbstractMap) concurrentHashMap2.get(numValueOf);
                            if (abstractMap != null && !abstractMap.containsKey(str2)) {
                                AnonymousClass001.A1E(str2, abstractMap, abstractMap.size() + 1);
                                C9Xo c9XoA013 = C141616ju.A01(c141616ju3);
                                int iA032 = C18P.A03((Number) abstractMap.get(str2));
                                if (strA054 != null && iA032 > 0) {
                                    A02(c9XoA013, numA003, AbstractC10760Rg.A0i("response_xma_", "_render_start", iA032), iA00);
                                }
                            }
                        }
                    }
                    return;
                }
                break;
            case 1429490450:
                if (str.equals("com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered")) {
                    OnTypingIndicatorRendered onTypingIndicatorRendered = (OnTypingIndicatorRendered) interfaceC872644c;
                    C24750yX.A0G(onTypingIndicatorRendered, 0);
                    C141616ju c141616ju4 = (C141616ju) C272118f.A01(69237);
                    ThreadKey threadKey4 = this.A01;
                    Integer num2 = onTypingIndicatorRendered.A01;
                    if (threadKey4.equals(c141616ju4.A00)) {
                        Iterator it3 = c141616ju4.A0C.iterator();
                        C24750yX.A0C(it3);
                        while (it3.hasNext()) {
                            Number number3 = (Number) it3.next();
                            C9Xo c9XoA014 = C141616ju.A01(c141616ju4);
                            C24750yX.A0F(number3);
                            int iIntValue3 = number3.intValue();
                            C1BN.A0A();
                            C273418w.A0C(c9XoA014.A05).markerPoint(814299525, iIntValue3, "typing_indicator_appeared", AbstractC93754aD.A0s(num2));
                        }
                        return;
                    }
                    return;
                }
                break;
            case 1873366592:
                if (str.equals("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated")) {
                    OnBotMessagesUpdated onBotMessagesUpdated = (OnBotMessagesUpdated) interfaceC872644c;
                    C24750yX.A0G(onBotMessagesUpdated, 0);
                    for (InterfaceC164647mX interfaceC164647mX3 : onBotMessagesUpdated.A00) {
                        ThreadKey threadKey5 = this.A01;
                        if (ThreadKey.A0Y(threadKey5)) {
                            if (interfaceC164647mX3 != null && (botResponseMetadataA0e4 = AbstractC165617oR.A0e(interfaceC164647mX3)) != null) {
                                strA07 = botResponseMetadataA0e4.A0A;
                                if (strA07 == null) {
                                }
                            }
                            strA07 = C6EI.A07(interfaceC164647mX3);
                        } else {
                            if (interfaceC164647mX3 != null && (botResponseMetadataA0e = AbstractC165617oR.A0e(interfaceC164647mX3)) != null) {
                                strA07 = botResponseMetadataA0e.A0C;
                                if (strA07 == null) {
                                }
                            }
                            strA07 = C6EI.A07(interfaceC164647mX3);
                        }
                        if (strA07 == null) {
                            return;
                        }
                        C141616ju c141616ju5 = (C141616ju) C272118f.A01(69237);
                        FbUserSession fbUserSession = this.A00;
                        String strA055 = C6EI.A05(interfaceC164647mX3);
                        ImmutableList immutableList2 = (interfaceC164647mX3 == null || (botResponseMetadataA0e3 = AbstractC165617oR.A0e(interfaceC164647mX3)) == null) ? null : botResponseMetadataA0e3.A04;
                        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX3;
                        String str3 = abstractC187088rA.A0A;
                        String string = "";
                        if (interfaceC164647mX3 instanceof C5W2) {
                            string = ((C5W2) interfaceC164647mX3).A03;
                        } else if (interfaceC164647mX3 instanceof C113955Wf) {
                            C113955Wf c113955Wf2 = (C113955Wf) interfaceC164647mX3;
                            if (C83s.A02(c113955Wf2)) {
                                C24750yX.A0G(c113955Wf2, 0);
                                C186288pk c186288pk = (C186288pk) c113955Wf2.B09(C69U.A00);
                                if (c186288pk != null && (list = (List) c186288pk.A00) != null && (c186318pn = (C186318pn) list.get(0)) != null && (interfaceC21909AcT = (InterfaceC21909AcT) c186318pn.A01) != null && (interfaceC21909AcT instanceof C142726lw)) {
                                    string = interfaceC21909AcT.toString();
                                }
                            }
                        }
                        String strA01 = A01(interfaceC164647mX3);
                        Integer numA004 = A00(interfaceC164647mX3);
                        boolean zA0G = C6EI.A0G(interfaceC164647mX3);
                        boolean z3 = false;
                        if (interfaceC164647mX3 != null && (botResponseMetadataA0e2 = AbstractC165617oR.A0e(interfaceC164647mX3)) != null && botResponseMetadataA0e2.A0K) {
                            z3 = true;
                        }
                        c141616ju5.A05(fbUserSession, threadKey5, this.A02, immutableList2, numA004, strA07, strA055, str3, string, strA01, abstractC187088rA.A08, zA0G, z3);
                    }
                    return;
                }
                break;
            case 2077481310:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                    OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onInitialMessagesRendered, 0);
                    Object objA01 = null;
                    C271918d c271918d = new C271918d(67743);
                    for (InterfaceC164647mX interfaceC164647mX4 : onInitialMessagesRendered.A00) {
                        EnumC198319Ym enumC198319YmA022 = C6EI.A02(interfaceC164647mX4);
                        if ((interfaceC164647mX4 instanceof C130856Dp) || (interfaceC164647mX4 instanceof C6EM)) {
                            if (objA01 == null) {
                                objA01 = C272118f.A01(69237);
                            }
                            C141616ju c141616ju6 = (C141616ju) objA01;
                            ThreadKey threadKey6 = this.A01;
                            long j = ((AbstractC187088rA) interfaceC164647mX4).A02;
                            if (threadKey6.equals(c141616ju6.A00)) {
                                Iterator itA0z2 = C18N.A0z(c141616ju6.A0C);
                                while (itA0z2.hasNext()) {
                                    Number number4 = (Number) itA0z2.next();
                                    C9Xo c9XoA015 = C141616ju.A01(c141616ju6);
                                    C24750yX.A0F(number4);
                                    int iIntValue4 = number4.intValue();
                                    InterfaceC17960lN interfaceC17960lN = c9XoA015.A02;
                                    if (interfaceC17960lN.now() - j < 10000) {
                                        C1BN.A0A();
                                        C273418w.A0C(c9XoA015.A05).markerPoint(814299525, iIntValue4, "authoritative_admin_message_received", C273418w.A0C(c9XoA015.A05).currentMonotonicTimestamp() - (interfaceC17960lN.now() - j), TimeUnit.MILLISECONDS);
                                        C273418w.A0C(c9XoA015.A05).markerPoint(814299525, iIntValue4, "authoritative_admin_message_rendered", (String) null);
                                    }
                                }
                            }
                        } else if (enumC198319YmA022 != null) {
                            ((C81Z) c271918d.get()).A00(C6EI.A00(interfaceC164647mX4), enumC198319YmA022, this.A01, C6EI.A05(interfaceC164647mX4));
                        }
                        A03(interfaceC164647mX4);
                        A04(interfaceC164647mX4);
                        A05(interfaceC164647mX4);
                    }
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
