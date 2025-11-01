package p000X;

import android.app.Activity;
import android.content.Context;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.adminmessages.plugins.transform.collapse.CollapseTransform;
import com.facebook.messaging.analytics.perf.events.events.MessageRowGenerationEnd;
import com.facebook.messaging.analytics.perf.events.events.MessageRowGenerationStart;
import com.facebook.messaging.deliveryreceipt.RowReceiptParticipant;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageReactions;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6HM */
/* loaded from: classes4.dex */
public final class C6HM {
    public static final Function A08 = C6HN.A00;
    public final C273418w A00 = C273518x.A00(32879);
    public final C273418w A01 = C273518x.A00(67208);
    public final C273418w A05 = C273518x.A00(98435);
    public final C273418w A03 = C273518x.A00(32873);
    public final C273418w A06 = C273318u.A00(65926);
    public final C6HO A07 = (C6HO) AbstractC272018e.A05(66804);
    public final C273418w A04 = C273518x.A00(66918);
    public final C273418w A02 = C273518x.A00(67424);

    public static String A00(Message message) {
        C58462jc c58462jcA00 = C8ZG.A00(message);
        if (c58462jcA00 == null) {
            return null;
        }
        String strA0v = c58462jcA00.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerXMAGroupingType", -2114235146);
        if (strA0v == null) {
            strA0v = StrictModeDI.empty;
        }
        return AbstractC10760Rg.A0Z(strA0v, c58462jcA00.A0t(1383272919));
    }

    /* JADX WARN: Removed duplicated region for block: B:535:0x02ff A[Catch: Exception -> 0x058b, all -> 0x058d, TryCatch #3 {all -> 0x058d, blocks: (B:470:0x01a4, B:471:0x01b7, B:473:0x01bd, B:475:0x01c7, B:477:0x01e0, B:479:0x01e6, B:481:0x01ff, B:484:0x020c, B:485:0x0216, B:487:0x021a, B:489:0x021e, B:491:0x0224, B:494:0x0229, B:496:0x022d, B:498:0x0231, B:499:0x0237, B:506:0x0292, B:508:0x029a, B:509:0x029e, B:511:0x02a4, B:513:0x02ac, B:515:0x02b0, B:516:0x02b4, B:518:0x02ba, B:520:0x02c0, B:546:0x0329, B:549:0x0332, B:551:0x033c, B:553:0x0340, B:555:0x0348, B:557:0x034c, B:558:0x0351, B:560:0x0357, B:563:0x035e, B:566:0x0370, B:568:0x0378, B:570:0x0380, B:572:0x0384, B:574:0x0388, B:576:0x038c, B:578:0x0397, B:580:0x039d, B:582:0x03a5, B:584:0x03ab, B:586:0x03b8, B:588:0x03c2, B:591:0x03c9, B:594:0x03ce, B:597:0x03da, B:600:0x03e0, B:602:0x03e4, B:697:0x0583, B:698:0x058a, B:604:0x03ec, B:607:0x03f5, B:609:0x03f9, B:611:0x03ff, B:612:0x0406, B:614:0x040c, B:616:0x0416, B:618:0x041a, B:620:0x041d, B:622:0x041f, B:624:0x042c, B:626:0x0430, B:628:0x0433, B:629:0x0434, B:631:0x0451, B:634:0x0456, B:636:0x045a, B:638:0x0473, B:695:0x0575, B:639:0x0489, B:641:0x048e, B:642:0x0490, B:696:0x057a, B:643:0x0494, B:661:0x0512, B:663:0x051c, B:665:0x0522, B:667:0x0529, B:669:0x052d, B:671:0x0535, B:673:0x053b, B:675:0x0543, B:677:0x0547, B:681:0x054f, B:680:0x054c, B:682:0x0552, B:659:0x050b, B:644:0x04a5, B:646:0x04ab, B:648:0x04b9, B:650:0x04bd, B:653:0x04cf, B:656:0x04e3, B:658:0x04f5, B:666:0x0526, B:522:0x02c6, B:524:0x02d3, B:526:0x02dd, B:528:0x02e1, B:530:0x02ee, B:532:0x02f9, B:538:0x0309, B:540:0x030d, B:542:0x0318, B:543:0x031d, B:535:0x02ff, B:537:0x0303, B:652:0x04c6, B:502:0x0281, B:700:0x058c), top: B:721:0x01a4, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x035c A[LOOP:6: B:549:0x0332->B:562:0x035c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:604:0x03ec A[Catch: Exception -> 0x058b, all -> 0x058d, TryCatch #3 {all -> 0x058d, blocks: (B:470:0x01a4, B:471:0x01b7, B:473:0x01bd, B:475:0x01c7, B:477:0x01e0, B:479:0x01e6, B:481:0x01ff, B:484:0x020c, B:485:0x0216, B:487:0x021a, B:489:0x021e, B:491:0x0224, B:494:0x0229, B:496:0x022d, B:498:0x0231, B:499:0x0237, B:506:0x0292, B:508:0x029a, B:509:0x029e, B:511:0x02a4, B:513:0x02ac, B:515:0x02b0, B:516:0x02b4, B:518:0x02ba, B:520:0x02c0, B:546:0x0329, B:549:0x0332, B:551:0x033c, B:553:0x0340, B:555:0x0348, B:557:0x034c, B:558:0x0351, B:560:0x0357, B:563:0x035e, B:566:0x0370, B:568:0x0378, B:570:0x0380, B:572:0x0384, B:574:0x0388, B:576:0x038c, B:578:0x0397, B:580:0x039d, B:582:0x03a5, B:584:0x03ab, B:586:0x03b8, B:588:0x03c2, B:591:0x03c9, B:594:0x03ce, B:597:0x03da, B:600:0x03e0, B:602:0x03e4, B:697:0x0583, B:698:0x058a, B:604:0x03ec, B:607:0x03f5, B:609:0x03f9, B:611:0x03ff, B:612:0x0406, B:614:0x040c, B:616:0x0416, B:618:0x041a, B:620:0x041d, B:622:0x041f, B:624:0x042c, B:626:0x0430, B:628:0x0433, B:629:0x0434, B:631:0x0451, B:634:0x0456, B:636:0x045a, B:638:0x0473, B:695:0x0575, B:639:0x0489, B:641:0x048e, B:642:0x0490, B:696:0x057a, B:643:0x0494, B:661:0x0512, B:663:0x051c, B:665:0x0522, B:667:0x0529, B:669:0x052d, B:671:0x0535, B:673:0x053b, B:675:0x0543, B:677:0x0547, B:681:0x054f, B:680:0x054c, B:682:0x0552, B:659:0x050b, B:644:0x04a5, B:646:0x04ab, B:648:0x04b9, B:650:0x04bd, B:653:0x04cf, B:656:0x04e3, B:658:0x04f5, B:666:0x0526, B:522:0x02c6, B:524:0x02d3, B:526:0x02dd, B:528:0x02e1, B:530:0x02ee, B:532:0x02f9, B:538:0x0309, B:540:0x030d, B:542:0x0318, B:543:0x031d, B:535:0x02ff, B:537:0x0303, B:652:0x04c6, B:502:0x0281, B:700:0x058c), top: B:721:0x01a4, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:774:0x035e A[EDGE_INSN: B:774:0x035e->B:563:0x035e BREAK  A[LOOP:6: B:549:0x0332->B:562:0x035c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A01(FbUserSession fbUserSession, C0M4 c0m4, C1NX c1nx, C94784cC c94784cC, C181248fy c181248fy, C181298g4 c181298g4, QuickPerformanceLogger quickPerformanceLogger, AnonymousClass473 anonymousClass473, Integer num, Object obj, ArrayList arrayList, List list, int i, int i2, int i3, int i4) throws Exception {
        AEC aec;
        C181488gO c181488gO;
        List list2;
        boolean z;
        String str;
        C8Z7 c8z7;
        C8Z7 c8z72;
        String str2;
        C181488gO c181488gO2;
        C8Z7 c8z73;
        String str3;
        try {
            try {
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    int i6 = i5 - 1;
                    Message message = (i6 < 0 || i6 >= list.size()) ? null : (Message) list.get(i6);
                    Message message2 = (Message) list.get(i5);
                    int i7 = i5 + 1;
                    Message message3 = (i7 < 0 || i7 >= list.size()) ? null : (Message) list.get(i7);
                    C8YE c8ye = (C8YE) AbstractC29061Hl.A06(anonymousClass473, 66806);
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316014366960131L)) {
                        int iA02 = C0CV.A02(Integer.valueOf(i3), message, message2, message3);
                        LruCache lruCache = ((C6HR) AbstractC29061Hl.A06(anonymousClass473, 68821)).A00;
                        List list3 = (List) lruCache.get(Integer.valueOf(iA02));
                        if (list3 != null) {
                            arrayList.addAll(list3);
                        } else {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            c8ye.A00(message, message2, message3, c181248fy, c181298g4, arrayListA0t);
                            arrayList.addAll(arrayListA0t);
                            lruCache.put(Integer.valueOf(iA02), arrayListA0t);
                        }
                    } else {
                        c8ye.A00(message, message2, message3, c181248fy, c181298g4, arrayList);
                    }
                }
                C02M.A00(-700271348);
                ((QuickPerformanceLogger) c0m4.get()).markerPoint(30146561, "messages_complete");
                C24750yX.A0G(anonymousClass473, 3);
                if (i4 != 0) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator it = ((C181308g5) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_messagelist_headerfooter_MessageListHeaderFooterInterfaceSpec", "Headers", new Object[]{obj, c181248fy, c181298g4, anonymousClass473})).A00.BBR().iterator();
                    while (it.hasNext()) {
                        builder.addAll((ImmutableList) it.next());
                    }
                    ImmutableList immutableListBuild = builder.build();
                    C24750yX.A0C(immutableListBuild);
                    arrayList.addAll(0, immutableListBuild);
                }
                if (i != 0) {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    Iterator it2 = ((C181308g5) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_messagelist_headerfooter_MessageListHeaderFooterInterfaceSpec", "Footers", new Object[]{obj, c181248fy, c181298g4, anonymousClass473})).A00.BBR().iterator();
                    while (it2.hasNext()) {
                        builder2.addAll((ImmutableList) it2.next());
                    }
                    ImmutableList immutableListBuild2 = builder2.build();
                    C24750yX.A0C(immutableListBuild2);
                    arrayList.addAll(immutableListBuild2);
                }
                ((QuickPerformanceLogger) c0m4.get()).markerPoint(30146561, "headers_and_footers_complete");
                C181458gK c181458gK = (C181458gK) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_messagelist_freeformtransformation_FreeformListTransformationInterfaceSpec", "All", new Object[]{fbUserSession, obj, c181248fy, c181298g4});
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                C181468gL c181468gL = c181458gK.A00;
                int[] iArr = c181468gL.A02;
                if (iArr == null) {
                    int i8 = c181468gL.A00;
                    if (i8 == -1) {
                        i8 = C181468gL.A00(c181468gL) ? 1 : 0;
                        c181468gL.A00 = i8;
                    }
                    iArr = new int[i8];
                    if (C181468gL.A00(c181468gL)) {
                        iArr[0] = 1;
                    }
                    c181468gL.A02 = iArr;
                }
                for (int i9 : iArr) {
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c181468gL.A04;
                    c1ye.A05("messaging.threadview.messagelist.freeformtransformation.FreeformListTransformationInterfaceSpec", "apply");
                    if (i9 == 1) {
                        try {
                            if (C181468gL.A00(c181468gL)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.adminmessages.transform.collapse.CollapseTransform", "apply");
                                try {
                                    try {
                                        CollapseTransform collapseTransform = c181468gL.A01;
                                        C181248fy c181248fy2 = c181468gL.A05;
                                        C24750yX.A0G(c181248fy2, 1);
                                        C24750yX.A0G(immutableListCopyOf, 2);
                                        C4GG it3 = immutableListCopyOf.iterator();
                                        C24750yX.A0C(it3);
                                        while (it3.hasNext()) {
                                            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) it3.next();
                                            if (interfaceC22329Ajq instanceof C181488gO) {
                                                C181508gQ c181508gQ = (C181508gQ) collapseTransform.A01.A00.get();
                                                FbUserSession fbUserSession2 = collapseTransform.A00;
                                                C181488gO c181488gO3 = (C181488gO) interfaceC22329Ajq;
                                                C24750yX.A0G(c181488gO3, 1);
                                                Message message4 = c181488gO3.A03;
                                                String strA00 = A00(message4);
                                                if (strA00 == null || strA00.length() == 0) {
                                                    GenericAdminMessageInfo genericAdminMessageInfo = message4.A0D;
                                                    if (genericAdminMessageInfo != null && genericAdminMessageInfo.A03 != null && C2A7.A0W(message4)) {
                                                        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                                                        if (genericAdminMessageExtensibleData == null) {
                                                            genericAdminMessageExtensibleData = null;
                                                        }
                                                        InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
                                                        if (instantGameInfoProperties != null && (str3 = instantGameInfoProperties.A0A) != null) {
                                                            c181508gQ.A02.put(str3, c181488gO3);
                                                        }
                                                    }
                                                } else {
                                                    C273418w c273418wA01 = AbstractC29061Hl.A01(c181508gQ.A00.A00.A00, fbUserSession2, 114981);
                                                    if (!"GAME".equals(C8ZG.A01(message4)) || ((C40257J6u) C273418w.A0D(c273418wA01)).A00()) {
                                                        c181508gQ.A01.put(A00(message4), c181488gO3);
                                                    }
                                                }
                                            }
                                        }
                                        ArrayList arrayListA02 = AbstractC29301Ir.A02(immutableListCopyOf);
                                        C181498gP c181498gP = (C181498gP) AbstractC272018e.A05(66980);
                                        C181508gQ c181508gQ2 = (C181508gQ) collapseTransform.A01.A00.get();
                                        HashSet hashSet = new HashSet();
                                        Collection collectionValues = c181508gQ2.A02.values();
                                        C24750yX.A0C(collectionValues);
                                        hashSet.addAll(collectionValues);
                                        Collection collectionValues2 = c181508gQ2.A01.values();
                                        C24750yX.A0C(collectionValues2);
                                        hashSet.addAll(collectionValues2);
                                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                        ThreadSummary threadSummary = c181248fy2.A03;
                                        ThreadKey threadKey = threadSummary.A0i;
                                        if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(ThreadKey.A0a(threadKey) ? 36321262817068468L : C2TH.A07(threadSummary) ? 36321262817134005L : 36321262817002931L)) {
                                            Iterator it4 = hashSet.iterator();
                                            while (it4.hasNext()) {
                                                C181488gO c181488gO4 = (C181488gO) it4.next();
                                                if (c181488gO4 != null && (c8z73 = c181488gO4.A06) != null) {
                                                    c8z73.A02(true);
                                                }
                                            }
                                            if (ThreadKey.A0m(threadKey) || ThreadKey.A0o(threadKey) || ThreadKey.A0b(threadKey)) {
                                                HashSet hashSet2 = new HashSet();
                                                int size2 = arrayListA02.size() - 1;
                                                if (size2 >= 0) {
                                                    while (true) {
                                                        int i10 = size2 - 1;
                                                        Object obj2 = arrayListA02.get(size2);
                                                        if ((obj2 instanceof AEC) && (aec = (AEC) obj2) != null) {
                                                            Message message5 = aec.A00.A03;
                                                            C24750yX.A0B(message5);
                                                            if (C2A7.A0o(message5)) {
                                                                Message message6 = aec.A00.A03;
                                                                C24750yX.A0B(message6);
                                                                GenericAdminMessageInfo genericAdminMessageInfo2 = message6.A0D;
                                                                if (genericAdminMessageInfo2 != null) {
                                                                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData2 = genericAdminMessageInfo2.A03;
                                                                    if (genericAdminMessageExtensibleData2 == null) {
                                                                        genericAdminMessageExtensibleData2 = null;
                                                                    }
                                                                    GroupPollingInfoProperties groupPollingInfoProperties = (GroupPollingInfoProperties) genericAdminMessageExtensibleData2;
                                                                    if (groupPollingInfoProperties != null) {
                                                                        String str4 = groupPollingInfoProperties.A02;
                                                                        C24750yX.A0B(str4);
                                                                        if (hashSet2.add(str4)) {
                                                                            c181488gO = aec.A00;
                                                                            list2 = aec.A01;
                                                                            z = true;
                                                                        }
                                                                        arrayListA02.set(size2, new AEC(c181488gO, list2, z));
                                                                    }
                                                                } else if (aec.A02) {
                                                                    c181488gO = aec.A00;
                                                                    list2 = aec.A01;
                                                                    z = false;
                                                                    arrayListA02.set(size2, new AEC(c181488gO, list2, z));
                                                                }
                                                            }
                                                        }
                                                        if (i10 < 0) {
                                                            break;
                                                        }
                                                        size2 = i10;
                                                    }
                                                }
                                            }
                                            int size3 = arrayListA02.size() - 1;
                                            if (size3 >= 0) {
                                                boolean z2 = false;
                                                while (true) {
                                                    int i11 = size3 - 1;
                                                    Object obj3 = arrayListA02.get(size3);
                                                    if ((obj3 instanceof C181488gO) && (c181488gO2 = (C181488gO) obj3) != null && C2A7.A0T(c181488gO2.A03)) {
                                                        C8Z7 c8z74 = c181488gO2.A06;
                                                        if (!z2) {
                                                            z2 = true;
                                                            c8z74.A02(true);
                                                        } else {
                                                            if (!c8z74.A03()) {
                                                                break;
                                                            }
                                                            c8z74.A02(false);
                                                        }
                                                        if (i11 >= 0) {
                                                        }
                                                    } else {
                                                        if (i11 >= 0) {
                                                            break;
                                                        }
                                                        size3 = i11;
                                                    }
                                                }
                                            }
                                            Set set = c181248fy2.A0C;
                                            C24750yX.A0C(threadKey);
                                            LinkedList linkedList = new LinkedList();
                                            int size4 = arrayListA02.size() - 1;
                                            while (size4 >= 0) {
                                                int i12 = size4;
                                                do {
                                                    InterfaceC22329Ajq interfaceC22329Ajq2 = (InterfaceC22329Ajq) arrayListA02.get(i12);
                                                    if (interfaceC22329Ajq2 == null) {
                                                        throw new Exception(StrictModeDI.empty);
                                                    }
                                                    EnumC181448gJ enumC181448gJBBO = interfaceC22329Ajq2.BBO();
                                                    if (enumC181448gJBBO == EnumC181448gJ.A0P || enumC181448gJBBO == EnumC181448gJ.A0D || enumC181448gJBBO == EnumC181448gJ.A0O || !(interfaceC22329Ajq2 instanceof C181488gO)) {
                                                        break;
                                                    }
                                                    C181488gO c181488gO5 = (C181488gO) interfaceC22329Ajq2;
                                                    Message message7 = c181488gO5.A03;
                                                    ImmutableSet immutableSet = C2A7.A07;
                                                    GenericAdminMessageInfo genericAdminMessageInfo3 = message7.A0D;
                                                    if (genericAdminMessageInfo3 == null || !C2A7.A0W(message7) || c181488gO5.A06.A03()) {
                                                        break;
                                                    }
                                                    if (!linkedList.isEmpty()) {
                                                        InterfaceC22328Ajp interfaceC22328Ajp = (InterfaceC22328Ajp) linkedList.get(linkedList.size() - 1);
                                                        if (interfaceC22328Ajp == null) {
                                                            throw new Exception("Last Message Item is Null");
                                                        }
                                                        Message messageAz3 = interfaceC22328Ajp.Az3();
                                                        if (!C2A7.A0W(message7) && !C2A7.A0W(messageAz3)) {
                                                            break;
                                                        }
                                                        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData3 = genericAdminMessageInfo3.A03;
                                                        if (genericAdminMessageExtensibleData3 == null) {
                                                            genericAdminMessageExtensibleData3 = null;
                                                        }
                                                        InstantGameInfoProperties instantGameInfoProperties2 = (InstantGameInfoProperties) genericAdminMessageExtensibleData3;
                                                        GenericAdminMessageInfo genericAdminMessageInfo4 = messageAz3.A0D;
                                                        Preconditions.checkNotNull(genericAdminMessageInfo4);
                                                        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData4 = genericAdminMessageInfo4.A03;
                                                        if (genericAdminMessageExtensibleData4 == null) {
                                                            genericAdminMessageExtensibleData4 = null;
                                                        }
                                                        InstantGameInfoProperties instantGameInfoProperties3 = (InstantGameInfoProperties) genericAdminMessageExtensibleData4;
                                                        if (instantGameInfoProperties2 == null || instantGameInfoProperties3 == null || (str2 = instantGameInfoProperties2.A0A) == null || !str2.equals(instantGameInfoProperties3.A0A)) {
                                                            break;
                                                        }
                                                    } else {
                                                        linkedList.add(interfaceC22329Ajq2);
                                                        i12--;
                                                    }
                                                } while (i12 >= 0);
                                                if (size4 - i12 > 1 && linkedList.size() > 1) {
                                                    C0XM.A0D(linkedList);
                                                    Iterator it5 = linkedList.iterator();
                                                    while (it5.hasNext()) {
                                                        C181488gO c181488gO6 = (C181488gO) ((InterfaceC22328Ajp) it5.next());
                                                        if (c181488gO6 != null && (c8z72 = c181488gO6.A06) != null) {
                                                            synchronized (c8z72) {
                                                                try {
                                                                    c8z72.A03 = true;
                                                                } catch (Throwable th) {
                                                                    throw th;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    C181488gO c181488gO7 = (C181488gO) linkedList.get(linkedList.size() - 1);
                                                    if (c181488gO7 != null && (c8z7 = c181488gO7.A06) != null) {
                                                        synchronized (c8z7) {
                                                            try {
                                                                c8z7.A05 = true;
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                    C152537Bm c152537Bm = new C152537Bm(linkedList);
                                                    boolean zContains = set.contains(c152537Bm);
                                                    int i13 = i12 + 1;
                                                    Object obj4 = arrayListA02.get(i13);
                                                    C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.messaging.threadview.rows.RowMessageItem");
                                                    GenericAdminMessageInfo genericAdminMessageInfo5 = ((C181488gO) obj4).A03.A0D;
                                                    if (genericAdminMessageInfo5 != null) {
                                                        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData5 = genericAdminMessageInfo5.A03;
                                                        if (genericAdminMessageExtensibleData5 == null) {
                                                            genericAdminMessageExtensibleData5 = null;
                                                        }
                                                        InstantGameInfoProperties instantGameInfoProperties4 = (InstantGameInfoProperties) genericAdminMessageExtensibleData5;
                                                        if (instantGameInfoProperties4 != null) {
                                                            arrayListA02.set(i13, new AEF(instantGameInfoProperties4, threadKey, c152537Bm, zContains));
                                                            int i14 = i13 + 1;
                                                            arrayListA02.subList(i14, size4 + 1).clear();
                                                            if (zContains) {
                                                                ArrayList arrayListA0u = AnonymousClass001.A0u(linkedList.size() + 2);
                                                                A04(c152537Bm, arrayListA0u, true);
                                                                arrayListA0u.addAll(linkedList);
                                                                A04(c152537Bm, arrayListA0u, false);
                                                                arrayListA02.addAll(i14, arrayListA0u);
                                                            }
                                                        }
                                                    }
                                                    throw AnonymousClass001.A0O();
                                                }
                                                linkedList.clear();
                                                if (i12 != size4) {
                                                    size4 = i12 + 1;
                                                }
                                                size4--;
                                            }
                                            C24750yX.A0G(set, 2);
                                            LinkedList linkedList2 = new LinkedList();
                                            int size5 = arrayListA02.size() - 1;
                                            boolean z3 = true;
                                            while (size5 >= 0) {
                                                InterfaceC22329Ajq interfaceC22329Ajq3 = (InterfaceC22329Ajq) arrayListA02.get(size5);
                                                if ((interfaceC22329Ajq3 instanceof InterfaceC22328Ajp) && C181498gP.A00(c181498gP, interfaceC22329Ajq3)) {
                                                    linkedList2.add(interfaceC22329Ajq3);
                                                    int i15 = size5 - 1;
                                                    while (i15 >= 0) {
                                                        InterfaceC22329Ajq interfaceC22329Ajq4 = (InterfaceC22329Ajq) arrayListA02.get(i15);
                                                        if (interfaceC22329Ajq4 == null) {
                                                            break;
                                                        }
                                                        if (!C181498gP.A00(c181498gP, interfaceC22329Ajq4)) {
                                                            EnumC181448gJ enumC181448gJBBO2 = interfaceC22329Ajq4.BBO();
                                                            if (enumC181448gJBBO2 != EnumC181448gJ.A0P && enumC181448gJBBO2 != EnumC181448gJ.A0D && enumC181448gJBBO2 != EnumC181448gJ.A0O) {
                                                                break;
                                                            }
                                                        } else {
                                                            linkedList2.add(interfaceC22329Ajq4);
                                                        }
                                                        i15--;
                                                    }
                                                    if (size5 - i15 > 1 && linkedList2.size() > 1) {
                                                        AdminMessageCta adminMessageCta = ((InterfaceC22328Ajp) linkedList2.get(0)).Az3().A0B;
                                                        if (adminMessageCta != null && (str = adminMessageCta.A03) != null && str.equals("admin_msg_marketing_messages_ctm")) {
                                                            break;
                                                        }
                                                        C0XM.A0D(linkedList2);
                                                        C152537Bm c152537Bm2 = new C152537Bm(linkedList2);
                                                        boolean zContains2 = set.contains(c152537Bm2);
                                                        C1927196v c1927196v = new C1927196v(c152537Bm2, zContains2, z3);
                                                        if (z3) {
                                                            z3 = false;
                                                        }
                                                        int i16 = i15 + 1;
                                                        arrayListA02.set(i16, c1927196v);
                                                        int i17 = i16 + 1;
                                                        arrayListA02.subList(i17, size5 + 1).clear();
                                                        if (zContains2) {
                                                            ArrayList arrayListA0u2 = AnonymousClass001.A0u(linkedList2.size() + 2);
                                                            A04(c152537Bm2, arrayListA0u2, true);
                                                            arrayListA0u2.addAll(linkedList2);
                                                            A04(c152537Bm2, arrayListA0u2, false);
                                                            arrayListA02.addAll(i17, arrayListA0u2);
                                                        }
                                                    }
                                                    linkedList2.clear();
                                                    size5 = i15 - 1;
                                                } else {
                                                    size5--;
                                                }
                                            }
                                        }
                                        immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA02);
                                        C24750yX.A0C(immutableListCopyOf);
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                        c1ye.A00();
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th3) {
                                    C18P.A18(c1ye);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            c1ye.A00();
                            throw th4;
                        }
                    }
                    c1ye.A00();
                    throw C18O.A0V("Finder key: ", i9);
                }
                if (immutableListCopyOf == null) {
                    C24750yX.A0F(immutableListCopyOf);
                }
                ArrayList arrayList2 = new ArrayList(immutableListCopyOf);
                C25W.A01(null, new MessageRowGenerationEnd(i2));
                c94784cC.A02(fbUserSession, num, i2);
                c1nx.A00("threadview_row_generation_end");
                quickPerformanceLogger.markerEnd(30146561, (short) 2);
                C02M.A00(416249647);
                return arrayList2;
            } catch (Throwable th5) {
                C02M.A00(-721335975);
                throw th5;
            }
        } catch (Throwable th6) {
            C02M.A00(-132320588);
            throw th6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:472:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x034c A[Catch: all -> 0x06fc, TryCatch #1 {all -> 0x06fc, blocks: (B:388:0x003f, B:390:0x0080, B:391:0x0088, B:392:0x00d9, B:394:0x00df, B:396:0x00ed, B:398:0x00fb, B:402:0x0108, B:403:0x010e, B:405:0x0114, B:413:0x0130, B:422:0x0148, B:423:0x014d, B:435:0x0171, B:416:0x0137, B:408:0x0123, B:401:0x0102, B:437:0x017b, B:438:0x0188, B:440:0x018e, B:443:0x01b1, B:445:0x01c4, B:444:0x01bb, B:446:0x01c7, B:451:0x01e3, B:453:0x01e7, B:454:0x01ee, B:456:0x01f6, B:457:0x01fe, B:676:0x06fb, B:459:0x0207, B:460:0x020f, B:462:0x0215, B:464:0x0236, B:465:0x0247, B:466:0x0252, B:468:0x0258, B:470:0x026a, B:535:0x0374, B:537:0x037a, B:538:0x037c, B:539:0x0383, B:476:0x027a, B:478:0x029b, B:480:0x02a5, B:481:0x02a9, B:483:0x02ad, B:484:0x02b1, B:485:0x02b5, B:488:0x02bb, B:489:0x02bf, B:491:0x02c5, B:492:0x02ce, B:494:0x02d4, B:496:0x02e7, B:498:0x02ed, B:500:0x02fc, B:504:0x0304, B:505:0x0307, B:506:0x030e, B:508:0x0314, B:510:0x0327, B:513:0x032f, B:516:0x0337, B:518:0x033d, B:522:0x034c, B:534:0x0371, B:524:0x0351, B:527:0x0359, B:529:0x035f, B:533:0x036e, B:540:0x0386, B:542:0x038d, B:547:0x03a3, B:549:0x03b0, B:551:0x03c0, B:554:0x03c8, B:556:0x03d8, B:561:0x03f5, B:565:0x03ff, B:567:0x040f, B:569:0x041f, B:571:0x0429, B:573:0x042d, B:575:0x0431, B:577:0x043d, B:579:0x0455, B:581:0x0459, B:591:0x0477, B:593:0x0489, B:595:0x0495, B:604:0x04b0, B:606:0x04b8, B:608:0x04c2, B:610:0x04c6, B:612:0x04cc, B:617:0x04da, B:619:0x04ea, B:621:0x04ee, B:623:0x04f2, B:628:0x04fc, B:630:0x0511, B:632:0x051d, B:633:0x052c, B:635:0x0532, B:637:0x0540, B:638:0x0542, B:640:0x054e, B:642:0x0552, B:644:0x055e, B:654:0x0587, B:655:0x058b, B:657:0x0591, B:659:0x0597, B:649:0x0567, B:661:0x059b, B:651:0x0578, B:653:0x0580, B:665:0x05a6, B:668:0x05b3, B:670:0x05b8, B:675:0x06f5, B:597:0x049d, B:599:0x04a3, B:583:0x0461, B:585:0x0467, B:589:0x0473, B:545:0x039e, B:436:0x0175, B:671:0x05eb), top: B:682:0x003f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:531:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x036e A[Catch: all -> 0x06fc, TryCatch #1 {all -> 0x06fc, blocks: (B:388:0x003f, B:390:0x0080, B:391:0x0088, B:392:0x00d9, B:394:0x00df, B:396:0x00ed, B:398:0x00fb, B:402:0x0108, B:403:0x010e, B:405:0x0114, B:413:0x0130, B:422:0x0148, B:423:0x014d, B:435:0x0171, B:416:0x0137, B:408:0x0123, B:401:0x0102, B:437:0x017b, B:438:0x0188, B:440:0x018e, B:443:0x01b1, B:445:0x01c4, B:444:0x01bb, B:446:0x01c7, B:451:0x01e3, B:453:0x01e7, B:454:0x01ee, B:456:0x01f6, B:457:0x01fe, B:676:0x06fb, B:459:0x0207, B:460:0x020f, B:462:0x0215, B:464:0x0236, B:465:0x0247, B:466:0x0252, B:468:0x0258, B:470:0x026a, B:535:0x0374, B:537:0x037a, B:538:0x037c, B:539:0x0383, B:476:0x027a, B:478:0x029b, B:480:0x02a5, B:481:0x02a9, B:483:0x02ad, B:484:0x02b1, B:485:0x02b5, B:488:0x02bb, B:489:0x02bf, B:491:0x02c5, B:492:0x02ce, B:494:0x02d4, B:496:0x02e7, B:498:0x02ed, B:500:0x02fc, B:504:0x0304, B:505:0x0307, B:506:0x030e, B:508:0x0314, B:510:0x0327, B:513:0x032f, B:516:0x0337, B:518:0x033d, B:522:0x034c, B:534:0x0371, B:524:0x0351, B:527:0x0359, B:529:0x035f, B:533:0x036e, B:540:0x0386, B:542:0x038d, B:547:0x03a3, B:549:0x03b0, B:551:0x03c0, B:554:0x03c8, B:556:0x03d8, B:561:0x03f5, B:565:0x03ff, B:567:0x040f, B:569:0x041f, B:571:0x0429, B:573:0x042d, B:575:0x0431, B:577:0x043d, B:579:0x0455, B:581:0x0459, B:591:0x0477, B:593:0x0489, B:595:0x0495, B:604:0x04b0, B:606:0x04b8, B:608:0x04c2, B:610:0x04c6, B:612:0x04cc, B:617:0x04da, B:619:0x04ea, B:621:0x04ee, B:623:0x04f2, B:628:0x04fc, B:630:0x0511, B:632:0x051d, B:633:0x052c, B:635:0x0532, B:637:0x0540, B:638:0x0542, B:640:0x054e, B:642:0x0552, B:644:0x055e, B:654:0x0587, B:655:0x058b, B:657:0x0591, B:659:0x0597, B:649:0x0567, B:661:0x059b, B:651:0x0578, B:653:0x0580, B:665:0x05a6, B:668:0x05b3, B:670:0x05b8, B:675:0x06f5, B:597:0x049d, B:599:0x04a3, B:583:0x0461, B:585:0x0467, B:589:0x0473, B:545:0x039e, B:436:0x0175, B:671:0x05eb), top: B:682:0x003f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0371 A[Catch: all -> 0x06fc, EDGE_INSN: B:727:0x0371->B:534:0x0371 BREAK  A[LOOP:6: B:506:0x030e->B:730:0x030e], TryCatch #1 {all -> 0x06fc, blocks: (B:388:0x003f, B:390:0x0080, B:391:0x0088, B:392:0x00d9, B:394:0x00df, B:396:0x00ed, B:398:0x00fb, B:402:0x0108, B:403:0x010e, B:405:0x0114, B:413:0x0130, B:422:0x0148, B:423:0x014d, B:435:0x0171, B:416:0x0137, B:408:0x0123, B:401:0x0102, B:437:0x017b, B:438:0x0188, B:440:0x018e, B:443:0x01b1, B:445:0x01c4, B:444:0x01bb, B:446:0x01c7, B:451:0x01e3, B:453:0x01e7, B:454:0x01ee, B:456:0x01f6, B:457:0x01fe, B:676:0x06fb, B:459:0x0207, B:460:0x020f, B:462:0x0215, B:464:0x0236, B:465:0x0247, B:466:0x0252, B:468:0x0258, B:470:0x026a, B:535:0x0374, B:537:0x037a, B:538:0x037c, B:539:0x0383, B:476:0x027a, B:478:0x029b, B:480:0x02a5, B:481:0x02a9, B:483:0x02ad, B:484:0x02b1, B:485:0x02b5, B:488:0x02bb, B:489:0x02bf, B:491:0x02c5, B:492:0x02ce, B:494:0x02d4, B:496:0x02e7, B:498:0x02ed, B:500:0x02fc, B:504:0x0304, B:505:0x0307, B:506:0x030e, B:508:0x0314, B:510:0x0327, B:513:0x032f, B:516:0x0337, B:518:0x033d, B:522:0x034c, B:534:0x0371, B:524:0x0351, B:527:0x0359, B:529:0x035f, B:533:0x036e, B:540:0x0386, B:542:0x038d, B:547:0x03a3, B:549:0x03b0, B:551:0x03c0, B:554:0x03c8, B:556:0x03d8, B:561:0x03f5, B:565:0x03ff, B:567:0x040f, B:569:0x041f, B:571:0x0429, B:573:0x042d, B:575:0x0431, B:577:0x043d, B:579:0x0455, B:581:0x0459, B:591:0x0477, B:593:0x0489, B:595:0x0495, B:604:0x04b0, B:606:0x04b8, B:608:0x04c2, B:610:0x04c6, B:612:0x04cc, B:617:0x04da, B:619:0x04ea, B:621:0x04ee, B:623:0x04f2, B:628:0x04fc, B:630:0x0511, B:632:0x051d, B:633:0x052c, B:635:0x0532, B:637:0x0540, B:638:0x0542, B:640:0x054e, B:642:0x0552, B:644:0x055e, B:654:0x0587, B:655:0x058b, B:657:0x0591, B:659:0x0597, B:649:0x0567, B:661:0x059b, B:651:0x0578, B:653:0x0580, B:665:0x05a6, B:668:0x05b3, B:670:0x05b8, B:675:0x06f5, B:597:0x049d, B:599:0x04a3, B:583:0x0461, B:585:0x0467, B:589:0x0473, B:545:0x039e, B:436:0x0175, B:671:0x05eb), top: B:682:0x003f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:627:0x04f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList A02(FbUserSession fbUserSession, C6HM c6hm, C181248fy c181248fy) {
        Long lValueOf;
        Message message;
        Message message2;
        Message message3;
        Message message4;
        Message message5;
        Message message6;
        long j;
        Message messageA08;
        Message messageA082;
        MessageReactions messageReactionsA00;
        MessageReactionsCount messageReactionsCount;
        MessageReactions messageReactionsA002;
        Object obj;
        boolean z;
        boolean z2;
        C8YD c8yd;
        boolean z3;
        boolean z4;
        C02M.A05("RowMessageItemGenerator.generateRowMessageItemsWithReceipts", -444441049);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        C94784cC c94784cC = (C94784cC) C272118f.A01(66917);
        C1NX c1nx = (C1NX) C272118f.A01(66919);
        ThreadSummary threadSummary = c181248fy.A03;
        ThreadKey threadKey = threadSummary.A0i;
        int iHashCode = threadKey.A0z().hashCode();
        try {
            quickPerformanceLogger.markerStart(30146561);
            Integer num = C0RG.A00;
            c94784cC.A03(fbUserSession, num, iHashCode);
            c1nx.A00("threadview_row_generation_start");
            Message messageA0i = null;
            C25W.A01(null, new MessageRowGenerationStart(iHashCode));
            C6HO c6ho = c6hm.A07;
            C19p c19p = (C19p) C272118f.A01(66011);
            Context context = c181248fy.A01;
            FbUserSession fbUserSessionA03 = context instanceof Activity ? c19p.A03((Activity) context) : c19p.A02();
            C0M4 c0m4 = c6ho.A00.A00;
            ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(30146561, "structured_factory", "true");
            C181258g0 c181258g0 = (C181258g0) AbstractC29061Hl.A06(fbUserSessionA03, 66808);
            List list = c181248fy.A0A;
            List<Message> listA05 = AbstractC29301Ir.A05(list);
            C24750yX.A0C(listA05);
            Message messageA00 = C181258g0.A00(c181258g0, c181248fy);
            C181288g3 c181288g3 = (C181288g3) c181258g0.A00.A00.get();
            UserKey userKey = c181258g0.A04;
            boolean z5 = c181248fy.A0E;
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            boolean zA0q = ThreadKey.A0q(threadKey);
            for (Message message7 : listA05) {
                if (message7.A04() == C2A9.A0N && !((C2A7) c181288g3.A00.get()).A13(message7)) {
                    ParticipantInfo participantInfo = message7.A0L;
                    boolean zEquals = participantInfo == null ? false : userKey.equals(participantInfo.A0G);
                    C4GG it = threadSummary.A1B.iterator();
                    while (it.hasNext()) {
                        ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                        boolean z6 = false;
                        if (!map2.containsKey(threadParticipant) || z5) {
                            z4 = map.containsKey(threadParticipant);
                        }
                        boolean zEquals2 = participantInfo == null ? false : C2NN.A00(threadParticipant).equals(participantInfo.A0G);
                        if (!z5 && !z4 && !zEquals && zEquals2) {
                            map2.put(threadParticipant, message7);
                            z4 = true;
                        }
                        boolean zEquals3 = C2NN.A00(threadParticipant).equals(userKey);
                        boolean z7 = threadParticipant.A03 >= C2A7.A00(message7);
                        if (zEquals2) {
                            if (z5) {
                                z6 = true;
                            }
                        } else if (z7) {
                            z6 = true;
                        }
                        if (!z4 && !zEquals3 && z6) {
                            map.put(threadParticipant, message7);
                        }
                    }
                }
            }
            HashMap map3 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                ThreadParticipant threadParticipant2 = (ThreadParticipant) entry.getKey();
                Message message8 = (Message) entry.getValue();
                C8YB c8yb = new C8YB(message8.A1f, message8.A1q);
                if (!map3.containsKey(c8yb)) {
                    map3.put(c8yb, zA0q ? new C8YC(num, threadParticipant2.A02) : new C8YC(num, -1L));
                }
                RowReceiptParticipant rowReceiptParticipant = new RowReceiptParticipant(threadParticipant2.A05, threadParticipant2.A02);
                C8YC c8yc = (C8YC) map3.get(c8yb);
                boolean z8 = c8yc.A03 == num;
                if (!z8) {
                    Preconditions.checkState(z8, "MessageDeliveredReadInfo is not of type READER - Cannot add a reader");
                    throw C0RU.createAndThrow();
                }
                List arrayList = c8yc.A02;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    c8yc.A02 = arrayList;
                }
                int iBinarySearch = Collections.binarySearch(arrayList, rowReceiptParticipant, RowReceiptParticipant.A02);
                if (iBinarySearch < 0) {
                    c8yc.A02.add((-iBinarySearch) - 1, rowReceiptParticipant);
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                ThreadParticipant threadParticipant3 = (ThreadParticipant) entry2.getKey();
                Message message9 = (Message) entry2.getValue();
                C8YB c8yb2 = new C8YB(message9.A1f, message9.A1q);
                if (!map3.containsKey(c8yb2)) {
                    ParticipantInfo participantInfo2 = threadParticipant3.A05;
                    C8YC c8yc2 = new C8YC(C0RG.A01, -1L);
                    c8yc2.A01 = participantInfo2;
                    map3.put(c8yb2, c8yc2);
                }
            }
            C181268g1 c181268g1 = c181258g0.A03;
            HashMap map4 = new HashMap();
            for (Message message10 : listA05) {
                boolean zA00 = c181268g1.A01.A00(message10);
                boolean zA05 = AbstractC182408iA.A05(message10);
                if (messageA00 != null) {
                    z = messageA00.A05 > message10.A05;
                }
                if (zA00 || zA05) {
                    UserKey userKey2 = new UserKey(EnumC27841Bf.FACEBOOK, ((FbUserSessionImpl) c181268g1.A00).A02);
                    Set set = c181248fy.A0D;
                    String str = message10.A1q;
                    boolean zA15 = AbstractC12100Xa.A15(set, str);
                    User user = c181248fy.A05.A04;
                    C2A9 c2a9A04 = message10.A04();
                    if (c2a9A04 == C2A9.A0A) {
                        C5QL c5ql = message10.A08().A02;
                        c8yd = c5ql == C5QL.PERMANENT_FAILURE ? C8YD.A05 : c5ql == C5QL.TINCAN_THREAD_PARTICIPANTS_CHANGED ? C8YD.A0C : C8YD.A04;
                    } else if (c2a9A04 != C2A9.A0M || zA15) {
                        long jA00 = C2A7.A00(message10);
                        if (!z) {
                            ImmutableList immutableList = threadSummary.A1B;
                            C4GG it2 = immutableList.iterator();
                            C24750yX.A0C(it2);
                            while (true) {
                                if (!it2.hasNext()) {
                                    C4GG it3 = immutableList.iterator();
                                    C24750yX.A0C(it3);
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        ThreadParticipant threadParticipant4 = (ThreadParticipant) it3.next();
                                        C24750yX.A0F(threadParticipant4);
                                        if (!C24750yX.areEqual(C2NN.A00(threadParticipant4), userKey2) && threadParticipant4.A01 >= jA00) {
                                            if (zA0q && !threadKey.A1X() && user != null && user.A0F()) {
                                                z3 = true;
                                                if (!message10.A1B.containsKey("one_way_message")) {
                                                }
                                                if (z3) {
                                                    break;
                                                }
                                            } else {
                                                z3 = false;
                                                if (z3) {
                                                    c8yd = C8YD.A03;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    ThreadParticipant threadParticipant5 = (ThreadParticipant) it2.next();
                                    C24750yX.A0F(threadParticipant5);
                                    if (!C24750yX.areEqual(C2NN.A00(threadParticipant5), userKey2) && threadParticipant5.A03 >= jA00) {
                                        C8YC c8yc3 = (C8YC) map3.get(new C8YB(message10.A1f, str));
                                        if ((c8yc3 != null ? c8yc3.A03 : null) == num) {
                                            c8yd = C8YD.A07;
                                        }
                                    }
                                }
                            }
                        } else if (!zA0q || threadKey.A1X() || user == null || !user.A0F()) {
                            z2 = false;
                            c8yd = z2 ? C8YD.A06 : C8YD.A0A;
                        } else {
                            z2 = true;
                            if (!message10.A1B.containsKey("one_way_message")) {
                            }
                            if (z2) {
                            }
                        }
                    } else {
                        c8yd = C8YD.A09;
                    }
                } else {
                    c8yd = C2A7.A0m(message10) ? C8YD.A06 : C8YD.A07;
                }
                map4.put(message10, c8yd);
            }
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Message message11 = (Message) list.get(i);
                Object obj2 = map4.get(message11);
                C8YD c8yd2 = C8YD.A09;
                if (obj2 != c8yd2) {
                    i++;
                } else if (message11 != null) {
                    lValueOf = Long.valueOf(message11.A05);
                    int size2 = listA05.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            messageA0i = null;
                            break;
                        }
                        messageA0i = AbstractC93734aB.A0i(listA05, i2);
                        if (map4.get(messageA0i) == c8yd2) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            lValueOf = null;
            C60Y c60y = c181248fy.A05;
            User user2 = c60y.A04;
            int size3 = list.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i3 = size3 - 1;
                    message = (Message) list.get(size3);
                    if (((C181278g2) c181258g0.A01.A00.get()).A00(message)) {
                        break;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    size3 = i3;
                }
                message = null;
            } else {
                message = null;
            }
            int size4 = listA05.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size4) {
                    message2 = null;
                    break;
                }
                message2 = (Message) listA05.get(i4);
                if (message2.A04() == C2A9.A0N && ((C181278g2) c181258g0.A01.A00.get()).A00(message2) && ((obj = map4.get(message2)) == C8YD.A0A || obj == C8YD.A0B || obj == C8YD.A03)) {
                    break;
                }
                i4++;
            }
            Message messageA002 = C181258g0.A00(c181258g0, c181248fy);
            int size5 = list.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i5 = size5 - 1;
                    message3 = (Message) list.get(size5);
                    if (!((C181278g2) c181258g0.A01.A00.get()).A00(message3) && (((messageReactionsCount = message3.A0l) != null && messageReactionsCount.A00 != 0) || ((messageReactionsA002 = message3.A00()) != null && !messageReactionsA002.A00.isEmpty()))) {
                        break;
                    }
                    if (i5 < 0) {
                        break;
                    }
                    size5 = i5;
                }
                message3 = null;
            } else {
                message3 = null;
            }
            Message message12 = (Message) AbstractC12100Xa.A0X(list);
            int size6 = list.size() - 1;
            if (size6 >= 0) {
                while (true) {
                    int i6 = size6 - 1;
                    message4 = (Message) list.get(size6);
                    MessageReactionsCount messageReactionsCount2 = message4.A0l;
                    if ((messageReactionsCount2 != null && messageReactionsCount2.A00 != 0) || ((messageReactionsA00 = message4.A00()) != null && !messageReactionsA00.A00.isEmpty())) {
                        break;
                    }
                    if (i6 < 0) {
                        break;
                    }
                    size6 = i6;
                }
                message4 = null;
            } else {
                message4 = null;
            }
            int size7 = list.size() - 1;
            if (size7 >= 0) {
                while (true) {
                    int i7 = size7 - 1;
                    message5 = (Message) list.get(size7);
                    if (message5 != null && message5.A0o != null && AbstractC182408iA.A07(message5)) {
                        break;
                    }
                    if (i7 < 0) {
                        break;
                    }
                    size7 = i7;
                }
                message5 = null;
            } else {
                message5 = null;
            }
            int size8 = listA05.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size8) {
                    message6 = null;
                    break;
                }
                message6 = (Message) listA05.get(i8);
                if (message6.A04() != C2A9.A04 || message6.A09 != null) {
                    break;
                }
                i8++;
            }
            MontageBucketInfo montageBucketInfo = c181248fy.A04;
            if (user2 == null || montageBucketInfo == null) {
                j = -1;
            } else {
                C6GH c6gh = (C6GH) c181258g0.A02.A00.get();
                UserKey userKey3 = user2.A0n;
                C24750yX.A0C(userKey3);
                if (!montageBucketInfo.A05 && (messageA082 = c6gh.A08(AbstractC30354EJm.A01(montageBucketInfo.A02))) != null) {
                    ImmutableList immutableListA00 = montageBucketInfo.A00();
                    C24750yX.A0C(immutableListA00);
                    Iterator<E> it4 = C6GH.A02(messageA082, immutableListA00).iterator();
                    while (it4.hasNext()) {
                        MontageUser montageUser = (MontageUser) it4.next();
                        if (C24750yX.areEqual(montageUser.A01, userKey3)) {
                            j = montageUser.A00;
                            break;
                        }
                    }
                    j = -1;
                }
            }
            C6GH c6gh2 = (C6GH) c181258g0.A02.A00.get();
            String str2 = (montageBucketInfo == null || montageBucketInfo.A05 || (messageA08 = c6gh2.A08(AbstractC30354EJm.A01(montageBucketInfo.A02))) == null) ? null : messageA08.A1f;
            boolean z9 = false;
            if (str2 != null) {
                Iterator it5 = listA05.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Message messageA0h = AbstractC93734aB.A0h(it5);
                    if (messageA0h != null) {
                        String str3 = messageA0h.A1k;
                        if (str3 != null && str3.equals(str2)) {
                            z9 = true;
                            break;
                        }
                        if (C273418w.A00(c6gh2.A01) - messageA0h.A05 > 86400000) {
                            break;
                        }
                    }
                }
            }
            boolean z10 = true;
            if (!list.isEmpty()) {
                int size9 = list.size() - 1;
                while (true) {
                    if (size9 < 0) {
                        break;
                    }
                    if (!C2A7.A0I((Message) list.get(size9))) {
                        z10 = false;
                        break;
                    }
                    size9--;
                }
            }
            C181298g4 c181298g4 = new C181298g4(message, messageA0i, message2, messageA002, message3, message12, message4, message5, message6, user2, lValueOf, map3, map4, j, z9, z10);
            ((QuickPerformanceLogger) c0m4.get()).markerPoint(30146561, "precalculate_complete");
            C02M.A05("StructuredRowFactory.createMessageRowsWithMessageDecorations", -618867442);
            try {
                Integer numValueOf = Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(1, c60y.A02)), user2)), c60y.A05)), c181248fy.A0D));
                boolean z11 = c181248fy.A0F;
                Integer numValueOf2 = Integer.valueOf(C0CV.A00(numValueOf, Boolean.valueOf(z11)));
                boolean z12 = c181248fy.A0G;
                return A01(fbUserSession, c0m4, c1nx, c94784cC, c181248fy, c181298g4, quickPerformanceLogger, fbUserSessionA03, num, context, new ArrayList(list.size() * 2), list, z12 ? 1 : 0, iHashCode, C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(Integer.valueOf(C0CV.A00(numValueOf2, Boolean.valueOf(z12))), c181248fy.A0B)), c181248fy.A08)), c181248fy.A09)), montageBucketInfo)), Boolean.valueOf(z5))), Boolean.valueOf(c181248fy.A0J))), c181248fy.A0C)), c181248fy.A02)), Boolean.valueOf(c181248fy.A0I))), Long.valueOf(c181248fy.A00))), c181248fy.A06)), Boolean.valueOf(c181248fy.A0H))), c181248fy.A07), z11 ? 1 : 0);
            } catch (Throwable th) {
                C02M.A00(-132320588);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-721335975);
            throw th2;
        }
    }

    public static final void A03(FbUserSession fbUserSession, InterfaceC22329Ajq interfaceC22329Ajq, ImmutableList immutableList, String str, List list, List list2, List list3, int i, int i2, boolean z) {
        ArrayDeque arrayDequeClone;
        Function function = C182328i2.A01;
        String string = AbstractC29301Ir.A04(function, list).toString();
        String string2 = AbstractC29301Ir.A04(function, list2).toString();
        Function function2 = A08;
        List listA04 = AbstractC29301Ir.A04(function2, immutableList);
        Object objApply = interfaceC22329Ajq != null ? function2.apply(interfaceC22329Ajq) : null;
        List listA042 = list3 != null ? AbstractC29301Ir.A04(function2, list3) : null;
        C182328i2 c182328i2 = (C182328i2) C1C7.A05(fbUserSession, 66803);
        synchronized (c182328i2) {
            arrayDequeClone = c182328i2.A00.clone();
        }
        Object[] objArr = {str, string, string2, listA04, Integer.valueOf(i), Integer.valueOf(i2), objApply, listA042, C24750yX.A03(arrayDequeClone)};
        if (z) {
            C18960nH.A0P("RowMessageItemGenerator", "%s\nmessages: %s\nlastRenderedMessages: %s\npreviousRowItems: %s\nmessageOverlapIndices: [%s, %s]\nnewestUnchangedRowItem: %s\npendingRowItems: %s\nhistory: %s", objArr);
        } else {
            C18960nH.A0O("RowMessageItemGenerator", "%s\nmessages: %s\nlastRenderedMessages: %s\npreviousRowItems: %s\nmessageOverlapIndices: [%s, %s]\nnewestUnchangedRowItem: %s\npendingRowItems: %s\nhistory: %s", objArr);
        }
    }

    public static void A04(Object obj, AbstractCollection abstractCollection, boolean z) {
        abstractCollection.add(new C197459Rt(obj.hashCode(), z));
    }

    public final List A05(Context context, FbUserSession fbUserSession, InterfaceC182638if interfaceC182638if, ThreadSummary threadSummary, MontageBucketInfo montageBucketInfo, C60Y c60y, MessageDeepLinkInfo messageDeepLinkInfo, Capabilities capabilities, ImmutableList immutableList, Collection collection, List list, List list2, Set set, Set set2, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C182448iI c182448iI;
        C182448iI c182448iI2;
        C182448iI c182448iI3;
        C182448iI c182448iI4;
        C24750yX.A0G(immutableList, 9);
        C24750yX.A0G(capabilities, 23);
        boolean zA02 = C2PO.A02(threadSummary);
        List listA05 = AbstractC29301Ir.A05(list);
        C24750yX.A0C(listA05);
        ArrayList arrayListA02 = A02(fbUserSession, this, new C181248fy(context, interfaceC182638if, threadSummary, montageBucketInfo, c60y, messageDeepLinkInfo, capabilities, immutableList, collection, listA05, list2, set, set2, j, z, z2, z3, true, z8, zA02));
        if (!z8) {
            if (z6) {
                Object obj = arrayListA02.isEmpty() ? null : arrayListA02.get(0);
                C182448iI c182448iI5 = C182448iI.A03;
                if (obj != c182448iI5) {
                    arrayListA02.add(0, c182448iI5);
                }
            }
            if (z4) {
                Object obj2 = arrayListA02.isEmpty() ? null : arrayListA02.get(0);
                if (obj2 != C182448iI.A04 && obj2 != (c182448iI3 = C182448iI.A07) && obj2 != (c182448iI4 = C182448iI.A06) && obj2 != C182448iI.A03 && obj2 != C182448iI.A0A) {
                    if (z7) {
                        c182448iI4 = c182448iI3;
                    }
                    arrayListA02.add(0, c182448iI4);
                }
            }
            if (z5) {
                Object obj3 = arrayListA02.isEmpty() ? null : arrayListA02.get(arrayListA02.size() - 1);
                C182448iI c182448iI6 = C182448iI.A05;
                if (obj3 != c182448iI6 && obj3 != (c182448iI = C182448iI.A09) && obj3 != (c182448iI2 = C182448iI.A08) && obj3 != C182448iI.A0B) {
                    if (!z7) {
                        c182448iI = c182448iI2;
                        if (z9) {
                            c182448iI = c182448iI6;
                        }
                    }
                    arrayListA02.add(c182448iI);
                }
            }
        } else if (!z) {
            arrayListA02.add(0, C182448iI.A05);
        }
        List listA052 = AbstractC29301Ir.A05(arrayListA02);
        C24750yX.A0C(listA052);
        return listA052;
    }

    @NeverInline
    public final void A06(FbUserSession fbUserSession) {
        if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 2342159023581112838L)) {
            ((C6HR) C1C7.A02(null, fbUserSession, 68821)).A00.evictAll();
        }
    }
}
