package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.threadview.events.OnMessageListChanged;
import com.facebook.stash.core.Stash;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnOldMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6k7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141746k7 implements InterfaceC30531Og {
    public ThreadKey A00;
    public Capabilities A01;
    public List A02;
    public final int A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final Set A0A;
    public final Set A0B;
    public final C273418w A0C;

    public C141746k7(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 81994);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 82407);
        this.A0C = C273518x.A00(67919);
        this.A06 = C273518x.A00(68529);
        this.A0A = new LinkedHashSet();
        this.A0B = new LinkedHashSet();
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 82408);
        A00();
        this.A03 = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622953469510874L);
    }

    private final C6CC A00() {
        return (C6CC) this.A0C.A00.get();
    }

    private final void A01() {
        ThreadKey threadKey = this.A00;
        if (threadKey != null) {
            C113205Sr c113205Sr = (C113205Sr) this.A09.A00.get();
            C6FA c6fa = c113205Sr.A00;
            if (c6fa != null) {
                c6fa.DGk();
            }
            c113205Sr.A00 = null;
            C0M4 c0m4 = this.A08.A00;
            MailboxFeature mailboxFeature = (MailboxFeature) c0m4.get();
            String strValueOf = String.valueOf(threadKey.A0x());
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (!interfaceExecutorC879147rARm.CtE(new S0Y(mailboxFeature, mailboxFutureImpl, strValueOf, 3))) {
                mailboxFutureImpl.cancel(false);
            }
            A00();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324548468561590L)) {
                C1721281r c1721281r = C1721281r.A00;
                C4GJ mailboxProvider = ((MailboxFeature) c0m4.get()).getMailboxProvider();
                if (mailboxProvider != null) {
                    mailboxProvider.A09(new C187358rd((Function1) c1721281r, 6));
                }
            }
            this.A0B.clear();
        }
    }

    public static final void A02(C141746k7 c141746k7, List list, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA04;
        C59030Th2 c59030Th2;
        OutputStream outputStreamWrite;
        byte[] byteArray;
        ThreadKey threadKey = c141746k7.A00;
        if (threadKey == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!c141746k7.A0B.contains(obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || threadKey.A16()) {
            return;
        }
        boolean zA15 = threadKey.A15();
        if (zA15 || threadKey.A1R()) {
            c141746k7.A00();
            int iA08 = C18N.A08(C1CO.A08(), 36605241762258483L);
            if (iA08 > 0) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj2 : arrayList) {
                    String str = (String) obj2;
                    C22607AoR c22607AoR = (C22607AoR) C273418w.A0D(c141746k7.A07);
                    C24750yX.A0G(str, 0);
                    if (!((Stash) c22607AoR.A01.getValue()).hasKey(str)) {
                        arrayListA0t.add(obj2);
                    }
                }
                if (!arrayListA0t.isEmpty()) {
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        C22607AoR c22607AoR2 = (C22607AoR) C273418w.A0D(c141746k7.A07);
                        C17700kr c17700kr = C17700kr.A00;
                        C18O.A1K(strA0h, 0, c17700kr);
                        outputStreamWrite = ((Stash) c22607AoR2.A01.getValue()).write(strA0h);
                        try {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                objectOutputStream.writeObject(c17700kr);
                                objectOutputStream.flush();
                                byteArray = byteArrayOutputStream.toByteArray();
                            } catch (IOException e) {
                                C18960nH.A0H("AiLookupEntitiesRepository", "Failed to serialize entities", e);
                            }
                            if (byteArray != null) {
                                outputStreamWrite.write(byteArray);
                            } else if (outputStreamWrite != null) {
                            }
                            outputStreamWrite.close();
                        } finally {
                        }
                    }
                }
            } else {
                iA08 = 0;
            }
            c141746k7.A00();
            String strA0Q = AbstractC10760Rg.A0Q(C18N.A1X(C1CO.A08(), 36323766786413194L) ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT, ',', iA08);
            if (zA15) {
                MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c141746k7.A08);
                long jA0x = threadKey.A0x();
                interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                c59030Th2 = new C59030Th2(mailboxFeature, arrayList, mailboxFutureImplA04, strA0Q, 0, jA0x);
            } else if (threadKey.A1R()) {
                MailboxFeature mailboxFeature2 = (MailboxFeature) C273418w.A0D(c141746k7.A08);
                long jA0x2 = threadKey.A0x();
                interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature2, 0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                c59030Th2 = new C59030Th2(mailboxFeature2, arrayList, mailboxFutureImplA04, strA0Q, 1, jA0x2);
            }
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, c59030Th2, false);
        } else {
            Capabilities capabilities = c141746k7.A01;
            if (C18O.A1Y(capabilities != null ? Boolean.valueOf(C5TP.A01(capabilities)) : null, true)) {
                return;
            }
            Capabilities capabilities2 = c141746k7.A01;
            if (capabilities2 == null || Boolean.valueOf(C5TP.A01(capabilities2)) == null) {
                c141746k7.A0A.addAll(arrayList);
                return;
            }
        }
        c141746k7.A0B.addAll(arrayList);
        if (j <= 0) {
            return;
        }
        c141746k7.A00();
        if (!C18N.A1X(C1CO.A08(), 36323766786347657L)) {
            return;
        }
        outputStreamWrite = ((Stash) ((C22607AoR) C273418w.A0D(c141746k7.A07)).A01.getValue()).write(AbstractC93744aC.A0n(threadKey));
        try {
            byte[] bArr = new byte[8];
            int i = 0;
            do {
                bArr[i] = (byte) ((j >> (i * 8)) & 255);
                i++;
            } while (i < 8);
            outputStreamWrite.write(bArr);
            outputStreamWrite.close();
        } finally {
        }
    }

    private final boolean A03(Capabilities capabilities) {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        ThreadKey threadKey = this.A00;
        if (threadKey != null) {
            C6CC c6ccA00 = A00();
            if (!C6CC.A00(c6ccA00) && capabilities.A00(258) && !C6CC.A00(c6ccA00)) {
                if (threadKey.A15()) {
                    interfaceC90164IoA08 = C1CO.A08();
                    j = 36323766783660660L;
                } else if (threadKey.A1R()) {
                    interfaceC90164IoA08 = C1CO.A08();
                    j = 36323766783595123L;
                }
                if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j) && !((Boolean) ((C113205Sr) this.A09.A00.get()).A05.getValue()).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02e6, code lost:
    
        if (r13.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadForegrounded") != false) goto L148;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df A[PHI: r0
      0x00df: PHI (r0v52 java.lang.Long) = (r0v51 java.lang.Long), (r0v55 java.lang.Long) binds: [B:27:0x00b8, B:38:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b4  */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) throws IOException {
        List listA0p;
        Map mapA0x;
        Capabilities capabilities;
        String str2;
        Object objPrevious;
        ThreadKey threadKey;
        Capabilities capabilities2;
        ?? A0t;
        String str3;
        C2ZY c2zy;
        Object objPrevious2;
        Long lA00;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -1991585123:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                    OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                    C24750yX.A0G(onThreadOpened, 0);
                    ThreadKey threadKey2 = onThreadOpened.A01;
                    this.A00 = threadKey2;
                    C5Rw.A01(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), (C5Rw) C273318u.A05(this.A04, 99300), threadKey2, false, false).A03(new C8s4(this, 3));
                    ThreadKey threadKey3 = this.A00;
                    if (threadKey3 != null) {
                        ((C113205Sr) this.A09.A00.get()).A00();
                        C113225St c113225St = (C113225St) this.A06.A00.get();
                        c113225St.A01.remove(threadKey3);
                        c113225St.A00.remove(threadKey3);
                        A00();
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324548468561590L)) {
                            C186608qJ c186608qJ = new C186608qJ(threadKey3, 40);
                            C4GJ mailboxProvider = ((MailboxFeature) this.A08.A00.get()).getMailboxProvider();
                            if (mailboxProvider != null) {
                                mailboxProvider.A09(new C187358rd((Function1) c186608qJ, 6));
                            }
                        }
                        this.A0B.clear();
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -1604835060:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent")) {
                    OnSendingMessageSent onSendingMessageSent = (OnSendingMessageSent) interfaceC872644c;
                    C24750yX.A0G(onSendingMessageSent, 0);
                    InterfaceC164647mX interfaceC164647mX = onSendingMessageSent.A01;
                    listA0p = C24750yX.A07(interfaceC164647mX);
                    mapA0x = C18O.A0x(((AbstractC187088rA) interfaceC164647mX).A08, onSendingMessageSent.A00);
                    threadKey = this.A00;
                    if (threadKey == null && (capabilities2 = (Capabilities) AbstractC12100Xa.A0O(mapA0x.values())) != null && A03(capabilities2)) {
                        A00();
                        long jLongValue = 0;
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323766786347657L)) {
                            ThreadKey threadKey4 = this.A00;
                            if (threadKey4 == null || (lA00 = ((C22607AoR) this.A07.A00.get()).A00(threadKey4)) == null) {
                                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0p);
                                while (true) {
                                    objPrevious2 = null;
                                    if (listIteratorA0z.hasPrevious()) {
                                        objPrevious2 = listIteratorA0z.previous();
                                        InlineEntityMetadata inlineEntityMetadata = (InlineEntityMetadata) ((InterfaceC164647mX) objPrevious2).B09(C130016Aa.A00);
                                        if (inlineEntityMetadata == null || inlineEntityMetadata.A00 == null) {
                                        }
                                    }
                                }
                                InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) objPrevious2;
                                if (interfaceC164647mX2 != null) {
                                    jLongValue = ((AbstractC187088rA) interfaceC164647mX2).A02;
                                }
                            } else {
                                jLongValue = lA00.longValue();
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listA0p) {
                            InterfaceC164647mX interfaceC164647mX3 = (InterfaceC164647mX) obj;
                            CharSequence charSequenceA00 = AbstractC170677xz.A00(interfaceC164647mX3);
                            if (charSequenceA00 != null && charSequenceA00.length() > this.A03) {
                                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX3;
                                if (abstractC187088rA.A02 > jLongValue && ((c2zy = abstractC187088rA.A04) == C2ZY.A08 || c2zy == C2ZY.A06)) {
                                    InlineEntityMetadata inlineEntityMetadata2 = (InlineEntityMetadata) interfaceC164647mX3.B09(C130016Aa.A00);
                                    if (inlineEntityMetadata2 == null || inlineEntityMetadata2.A00 == null) {
                                        arrayList.add(obj);
                                    }
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        if (threadKey.A16()) {
                            A0t = C17700kr.A00;
                        } else if (threadKey.A15()) {
                            A0t = AnonymousClass177.A1R(arrayList);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                A0t.add(((AbstractC187088rA) ((InterfaceC164647mX) it.next())).A08);
                            }
                        } else if (threadKey.A1R()) {
                            A0t = AnonymousClass001.A0t();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                C186368ps c186368ps = (C186368ps) ((InterfaceC164647mX) it2.next()).B09(C6RQ.A00);
                                if (c186368ps != null && (str3 = c186368ps.A00) != null) {
                                    A0t.add(str3);
                                }
                            }
                        }
                        if (A0t.isEmpty()) {
                            return;
                        }
                        A02(this, A0t, ((AbstractC187088rA) ((InterfaceC164647mX) arrayList.get(AnonymousClass001.A05(arrayList)))).A02);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -315399807:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadBackgrounded")) {
                    A01();
                    return;
                }
                throw C18P.A0c(str);
            case 120505430:
                break;
            case 499264054:
                if (str.equals("com.facebook.orca.threadview.events.OnMessageListChanged")) {
                    OnMessageListChanged onMessageListChanged = (OnMessageListChanged) interfaceC872644c;
                    C24750yX.A0G(onMessageListChanged, 0);
                    ThreadKey threadKey5 = this.A00;
                    if (threadKey5 == null || (capabilities = this.A01) == null || !A03(capabilities)) {
                        return;
                    }
                    List list = onMessageListChanged.A00;
                    A00();
                    long jLongValue2 = 0;
                    if (C18N.A1X(C1CO.A08(), 36323766786347657L)) {
                        Long lA002 = ((C22607AoR) C273418w.A0D(this.A07)).A00(threadKey5);
                        if (lA002 == null) {
                            ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(list);
                            while (true) {
                                if (listIteratorA0z2.hasPrevious()) {
                                    objPrevious = listIteratorA0z2.previous();
                                    InlineEntityMetadata inlineEntityMetadata3 = ((Message) objPrevious).A0t;
                                    if (inlineEntityMetadata3 == null || inlineEntityMetadata3.A00 == null) {
                                    }
                                } else {
                                    objPrevious = null;
                                }
                            }
                            Message message = (Message) objPrevious;
                            if (message != null && (lA002 = Long.valueOf(message.A05)) != null) {
                                jLongValue2 = lA002.longValue();
                            }
                        }
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : list) {
                        Message message2 = (Message) obj2;
                        String strA13 = AbstractC93734aB.A13(message2);
                        if (!AbstractC29281Ij.A0A(strA13)) {
                            if (((strA13 == null || AbstractC29281Ij.A0A(strA13)) ? 0 : strA13.length()) > this.A03 && message2.A0t == null && message2.A05 > jLongValue2) {
                                arrayListA0t.add(obj2);
                            }
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it3 = arrayListA0t.iterator();
                    while (it3.hasNext()) {
                        Message messageA0h = AbstractC93734aB.A0h(it3);
                        if (threadKey5.A15()) {
                            str2 = messageA0h.A1f;
                        } else if (threadKey5.A1R()) {
                            str2 = messageA0h.A1q;
                        }
                        if (str2 != null) {
                            arrayListA0t2.add(str2);
                        }
                    }
                    A02(this, arrayListA0t2, AbstractC93734aB.A0i(list, AnonymousClass001.A05(list)).A05);
                    return;
                }
                throw C18P.A0c(str);
            case 540395578:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                    OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onNewMessagesRendered, 0);
                    listA0p = onNewMessagesRendered.A00;
                    mapA0x = onNewMessagesRendered.A01;
                    threadKey = this.A00;
                    if (threadKey == null) {
                        return;
                    } else {
                        return;
                    }
                }
                throw C18P.A0c(str);
            case 1363271361:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnOldMessagesRendered")) {
                    OnOldMessagesRendered onOldMessagesRendered = (OnOldMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onOldMessagesRendered, 0);
                    A00();
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323766784316025L)) {
                        return;
                    }
                    listA0p = onOldMessagesRendered.A00;
                    mapA0x = onOldMessagesRendered.A01;
                    threadKey = this.A00;
                    if (threadKey == null) {
                    }
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    A01();
                    this.A00 = null;
                    return;
                }
                throw C18P.A0c(str);
            case 2077481310:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                    OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onInitialMessagesRendered, 0);
                    A00();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323766785823362L)) {
                        return;
                    }
                    A00();
                    int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36605241761799730L);
                    listA0p = iAxI > 0 ? AbstractC12100Xa.A0p(onInitialMessagesRendered.A00, iAxI) : onInitialMessagesRendered.A00;
                    mapA0x = onInitialMessagesRendered.A01;
                    threadKey = this.A00;
                    if (threadKey == null) {
                    }
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
