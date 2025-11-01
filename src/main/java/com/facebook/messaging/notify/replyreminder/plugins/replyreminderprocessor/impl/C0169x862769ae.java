package com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.push.constants.PushProperty;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC18130li;
import p000X.AbstractC20990qt;
import p000X.AbstractC21220rI;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC23840wB;
import p000X.AbstractC33225Fm1;
import p000X.AbstractC53813Qbn;
import p000X.AbstractC62092re;
import p000X.AbstractC62132rj;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass469;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0PP;
import p000X.C1073052h;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C31736Erb;
import p000X.C35633Gwi;
import p000X.C35646Gwv;
import p000X.C35647Gww;
import p000X.C35690Gyo;
import p000X.C35954H8s;
import p000X.C36129HFt;
import p000X.C48652NEq;
import p000X.C5I4;
import p000X.C5I5;
import p000X.C5JT;
import p000X.C5Y9;
import p000X.ECI;
import p000X.ECr;
import p000X.EDO;
import p000X.EnumC32484FMc;
import p000X.GFQ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC90164Io;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl.MessengerE2EEMessageReminderProcessorImplementation$processNotification$1", m489f = "MessengerE2EEMessageReminderProcessorImplementation.kt", i = {0, 1}, m490l = {99, 101}, m491m = "invokeSuspend", n = {"senderList", "senderList"}, s = {"L$0", "L$0"})
/* renamed from: com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl.MessengerE2EEMessageReminderProcessorImplementation$processNotification$1 */
/* loaded from: classes7.dex */
public final class C0169x862769ae extends C0NU implements Function2 {
    public final /* synthetic */ Executor $callbackExecutor;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C5JT $messengerMessageReminderLogger;
    public final /* synthetic */ PushProperty $pushProperty;
    public final /* synthetic */ C5Y9 $replyReminderMailbox;
    public final /* synthetic */ long $requestTimeMs;
    public final /* synthetic */ String $senderId;
    public final /* synthetic */ String $senderIdToScoreJson;
    public Object L$0;
    public int label;
    public final /* synthetic */ MessengerE2EEMessageReminderProcessorImplementation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0169x862769ae(Context context, C5JT c5jt, MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation, PushProperty pushProperty, C5Y9 c5y9, String str, String str2, Executor executor, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.this$0 = messengerE2EEMessageReminderProcessorImplementation;
        this.$senderIdToScoreJson = str;
        this.$messengerMessageReminderLogger = c5jt;
        this.$pushProperty = pushProperty;
        this.$replyReminderMailbox = c5y9;
        this.$senderId = str2;
        this.$requestTimeMs = j;
        this.$context = context;
        this.$callbackExecutor = executor;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation = this.this$0;
        String str = this.$senderIdToScoreJson;
        return new C0169x862769ae(this.$context, this.$messengerMessageReminderLogger, messengerE2EEMessageReminderProcessorImplementation, this.$pushProperty, this.$replyReminderMailbox, str, this.$senderId, this.$callbackExecutor, interfaceC09350Kg, this.$requestTimeMs);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0169x862769ae) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0072 A[Catch: Exception -> 0x0075, TRY_LEAVE, TryCatch #0 {Exception -> 0x0075, blocks: (B:10:0x001c, B:12:0x0022, B:13:0x005e, B:15:0x0064, B:16:0x0072), top: B:58:0x001c }] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.0kr] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA1R;
        C0PP c0ppA15;
        MailboxFutureImpl mailboxFutureImplA04;
        Executor executorA17;
        MailboxCallback c35633Gwi;
        List list;
        Long l;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objA00);
            String str = this.$senderIdToScoreJson;
            if (str != null) {
                try {
                    if (AbstractC18130li.A0Q(str)) {
                        objA1R = C17700kr.A00;
                    } else {
                        C5I5 c5i5 = C5I4.A03;
                        List listA0s = AbstractC12100Xa.A0s(AbstractC20990qt.A0J((Map) c5i5.A00(str, AbstractC53813Qbn.A02(AbstractC23840wB.A02(AbstractC21220rI.A00(AbstractC23840wB.A00(String.class)), AbstractC21220rI.A00(AbstractC23840wB.A00(Double.TYPE))), c5i5.A02))), new C36129HFt(4));
                        objA1R = AnonymousClass177.A1R(listA0s);
                        Iterator it = listA0s.iterator();
                        while (it.hasNext()) {
                            objA1R.add((String) ((C03R) it.next()).first);
                        }
                    }
                } catch (Exception e) {
                    C18960nH.A0H("MessengerE2EEMessageReminderProcessorImplementation", "Failed to parse senderId to score map", e);
                    objA1R = 0;
                }
                if (objA1R == 0 || objA1R.isEmpty()) {
                    MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation = this.this$0;
                    C5JT c5jt = this.$messengerMessageReminderLogger;
                    PushProperty pushProperty = this.$pushProperty;
                    String str2 = this.$senderIdToScoreJson;
                    String str3 = objA1R == 0 ? "unable to parse json string" : "candidate list was empty";
                    C273418w.A0G(messengerE2EEMessageReminderProcessorImplementation.A01);
                    c5jt.A06(null, XplatRemoteAsset.UNKNOWN, pushProperty.A0H, String.valueOf((Object) null), pushProperty.A0C, GFQ.A00(null, null, null, str2, str3));
                    C5Y9 c5y9 = this.$replyReminderMailbox;
                    String str4 = this.$senderId;
                    long j = this.$requestTimeMs;
                    this.L$0 = objA1R;
                    this.label = 1;
                    c0ppA15 = AbstractC22357AkI.A15(this);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c5y9.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35647Gww(c5y9, mailboxFutureImplA04, str4, 1, j), false);
                    executorA17 = ECI.A17();
                    c35633Gwi = new C35633Gwi(str4, c0ppA15, 0);
                } else {
                    C5Y9 c5y92 = this.$replyReminderMailbox;
                    long j2 = this.$requestTimeMs;
                    this.L$0 = objA1R;
                    this.label = 2;
                    c0ppA15 = AbstractC22357AkI.A15(this);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c5y92.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm2, new C35646Gwv(26, j2, mailboxFutureImplA04, c5y92, objA1R), false);
                    executorA17 = ECI.A17();
                    c35633Gwi = ECr.A00(c0ppA15, 79);
                }
                mailboxFutureImplA04.addResultCallback(executorA17, c35633Gwi);
                objA00 = c0ppA15.A00();
                list = objA1R;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw AnonymousClass001.A0N();
            }
            List list2 = (List) this.L$0;
            C0AX.A01(objA00);
            list = list2;
        }
        C31736Erb c31736Erb = (C31736Erb) objA00;
        C273418w.A0G(this.this$0.A01);
        String str5 = this.$senderIdToScoreJson;
        Integer num = list != null ? new Integer(list.size()) : null;
        Integer num2 = c31736Erb.A03;
        String strA00 = GFQ.A00(num, num2, c31736Erb.A02, str5, c31736Erb.A05);
        C5JT c5jt2 = this.$messengerMessageReminderLogger;
        ThreadKey threadKey = c31736Erb.A00;
        String str6 = c31736Erb.A06;
        EnumC32484FMc enumC32484FMc = c31736Erb.A01;
        c5jt2.A05(threadKey, str6, enumC32484FMc.stringValue, this.$pushProperty.A0C, strA00);
        if (!c31736Erb.A09) {
            C5JT c5jt3 = this.$messengerMessageReminderLogger;
            String str7 = this.$pushProperty.A0C;
            String strA002 = AbstractC33225Fm1.A00(num2);
            if (strA002 != null) {
                c5jt3.A06(threadKey, strA002, str6, String.valueOf(enumC32484FMc), str7, strA00);
            }
        } else if (threadKey != null && (l = c31736Erb.A04) != null) {
            long jLongValue = l.longValue();
            if (str6 != null) {
                MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation2 = this.this$0;
                FbUserSession fbUserSession = messengerE2EEMessageReminderProcessorImplementation2.A00;
                Context context = this.$context;
                C5Y9 c5y93 = this.$replyReminderMailbox;
                Executor executor = this.$callbackExecutor;
                List list3 = c31736Erb.A07;
                List list4 = c31736Erb.A08;
                long j3 = Long.parseLong(str6);
                PushProperty pushProperty2 = this.$pushProperty;
                C1073052h c1073052h = (C1073052h) C273418w.A0D(messengerE2EEMessageReminderProcessorImplementation2.A02);
                InterfaceC90164Io interfaceC90164IoA00 = C1073052h.A00(c1073052h);
                C1DO c1doA01 = C1DO.A01(new C1DO());
                ((AbstractC62132rj) c1doA01).A00 = true;
                boolean zA1V = C18N.A1V(c1doA01.A02(), interfaceC90164IoA00, 36323367350980786L);
                boolean zA1X = C18N.A1X(C1073052h.A00(c1073052h), 36323367351046323L);
                if (!zA1V || zA1X) {
                    if (!C18N.A1X(C1073052h.A00((C1073052h) C273418w.A0D(messengerE2EEMessageReminderProcessorImplementation2.A02)), 36323367352291516L)) {
                        MessengerE2EEMessageReminderProcessorImplementation.A00(context, threadKey, enumC32484FMc, messengerE2EEMessageReminderProcessorImplementation2, pushProperty2, c5y93, strA00, list3, executor, jLongValue, j3);
                    } else if (!list4.isEmpty()) {
                        C24750yX.A0G(fbUserSession, 1);
                        C35690Gyo c35690Gyo = new C35690Gyo();
                        c35690Gyo.A00 = fbUserSession;
                        c35690Gyo.A01 = C1CO.A03();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C48652NEq c48652NEq = new C48652NEq(c35690Gyo);
                        AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16433);
                        C1E6.A0E(new C35954H8s(context, threadKey, enumC32484FMc, messengerE2EEMessageReminderProcessorImplementation2, pushProperty2, c5y93, strA00, list3, executor, j3, jLongValue), EDO.A00(anonymousClass469, c48652NEq, list4, 7), anonymousClass469);
                    }
                }
            }
        }
        return C0Es.A00;
    }
}
