package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.replyreminder.model.ReadReplyReminderNotification;
import com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.pushdatahandler.ReadReplyReminderPushDataHandlerImpl;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.messengerrankingextension.mca.MailboxMessengerRankingExtensionJNI;
import com.facebook.minospushnotification.mca.MailboxMinosPushNotificationJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mca.SlimMailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import com.facebook.push.constants.PushProperty;
import com.facebook.simplejni.NativeHolder;
import com.facebook.tamattachmentupload.mca.MailboxTamAttachmentUploadJNI;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.EFs */
/* loaded from: classes7.dex */
public final class C30265EFs implements MailboxCallback {

    /* renamed from: $t */
    public final int f1640$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C30265EFs(F7b f7b, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, Number number, int i) {
        this.f1640$t = i;
        this.A00 = f7b;
        if (1 - i != 0) {
            this.A02 = mailboxFutureImpl;
            this.A03 = privacyContext;
            this.A01 = number;
        } else {
            this.A01 = mailboxFutureImpl;
            this.A02 = privacyContext;
            this.A03 = number;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        ECV ecvA02;
        String str;
        String str2;
        int i;
        Function1 function1;
        Object objA0m;
        List listA0t;
        String str3;
        switch (this.f1640$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                ecvA02 = ECV.A02(this, 17);
                str = "MCAMailboxCallHistory";
                str2 = "RecentCalls";
                i = 0;
                break;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A02, "MCAMailboxCommunityMessagingPresence", "GetChannelActiveCount", ECV.A02(this, 72));
                return;
            case 2:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxCommunityMessagingPresence", "GetChannelListActiveCountWithFolderId", ECV.A02(this, 73));
                return;
            case 3:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxCommunityMessagingPresence", "GetFolderActiveCount", ECV.A02(this, 74));
                return;
            case 4:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n != null && C18N.A04(ecsA0n) > 0 && !ecsA0n.mResultSet.getBoolean(0, 3)) {
                    ECG.A1S((AbstractC62992t9) this.A01, false);
                    return;
                }
                ECG.A1S((AbstractC62992t9) this.A01, true);
                C1738789y c1738789y = (C1738789y) this.A03;
                ThreadKey threadKey = (ThreadKey) this.A02;
                ((C2S9) C273418w.A0D(c1738789y.A03)).A01(new C190858yi(1, this.A00, threadKey, c1738789y), Integer.valueOf(ThreadKey.A00(threadKey.A06)), threadKey.A0x());
                return;
            case 5:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    int iA04 = C18N.A04(ecsA0e);
                    for (int i2 = 0; i2 < iA04; i2++) {
                        linkedHashMapA10.put(Long.valueOf(ECS.A01(ecsA0e, i2)), ((C0C9) C273418w.A0D(((C27363CtS) this.A03).A05)).A03(ecsA0e.mResultSet.getNullableLong(i2, 13), AbstractC22357AkI.A0w(ecsA0e, i2), AbstractC22357AkI.A0x(ecsA0e, i2)));
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator itA10 = AbstractC22353AkE.A10(this.A01);
                    while (itA10.hasNext()) {
                        MemoryMessageContext memoryMessageContext = (MemoryMessageContext) itA10.next();
                        long j = memoryMessageContext.A00;
                        String str4 = (String) linkedHashMapA10.get(Long.valueOf(j));
                        String str5 = memoryMessageContext.A02;
                        String str6 = memoryMessageContext.A01;
                        List list = memoryMessageContext.A04;
                        C24750yX.A0I(str5, str6);
                        arrayListA0t.add(new MemoryMessageContext(str5, str6, str4, list, j));
                    }
                    function1 = (Function1) this.A02;
                    objA0m = AbstractC12100Xa.A0m(arrayListA0t);
                } else {
                    function1 = (Function1) this.A02;
                    objA0m = this.A01;
                }
                function1.invoke(objA0m);
                return;
            case 6:
                ECS ecsA0n2 = AbstractC22354AkF.A0n((MailboxNullable) obj);
                ImmutableList.Builder builder = ImmutableList.builder();
                if (ecsA0n2 != null) {
                    int iA042 = C18N.A04(ecsA0n2);
                    for (int i3 = 0; i3 < iA042; i3++) {
                        long jA09 = AbstractC93734aB.A09(AbstractC22357AkI.A0o(ecsA0n2, i3));
                        int integer = ecsA0n2.mResultSet.getInteger(i3, 4);
                        String strA0u = AbstractC22357AkI.A0u(ecsA0n2, i3);
                        String string = ecsA0n2.mResultSet.getString(i3, 10);
                        String strA0w = AbstractC22357AkI.A0w(ecsA0n2, i3);
                        C41331rM c41331rM = (C41331rM) this.A03;
                        FbUserSession fbUserSession = (FbUserSession) this.A01;
                        C24750yX.A0F(string);
                        if (strA0w != null && strA0w.length() != 0) {
                            string = AbstractC10760Rg.A0b(string, strA0w, ',');
                        }
                        ThreadSummary threadSummaryA00 = C41331rM.A00(null, strA0u, string, integer, jA09, AbstractC76803hP.A01(fbUserSession));
                        String strA0v = AbstractC22357AkI.A0v(ecsA0n2, i3);
                        if (strA0v == null) {
                            strA0v = "";
                        }
                        G60 g60 = new G60();
                        List listA0x = AbstractC93744aC.A0x(strA0v, " ", 0);
                        int i4 = 1;
                        if (listA0x.isEmpty()) {
                            listA0t = C17700kr.A00;
                        } else {
                            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                            while (listIteratorA0z.hasPrevious()) {
                                if (C18P.A09(listIteratorA0z) != 0) {
                                    listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                }
                            }
                            listA0t = C17700kr.A00;
                        }
                        String[] strArrA1b = C18N.A1b(listA0t, 0);
                        if (strArrA1b.length > 1) {
                            String str7 = strArrA1b[0];
                            try {
                                Integer.parseInt(str7);
                                i4 = Integer.parseInt(str7);
                            } catch (NumberFormatException unused) {
                            }
                        }
                        g60.A00 = i4;
                        C51b c51bA00 = C41331rM.A01(c41331rM).A0F(fbUserSession) ? C51b.A0K : C1070551c.A00(AbstractC22352AkD.A0b(threadSummaryA00));
                        g60.A03 = c51bA00;
                        C2N6.A07(c51bA00, "resultType");
                        g60.A02 = threadSummaryA00;
                        C2N6.A07(threadSummaryA00, "threadSummary");
                        g60.A09 = strA0v;
                        g60.A08 = strA0v;
                        g60.A04 = C41331rM.A02(c41331rM, AbstractC22357AkI.A0x(ecsA0n2, i3), ecsA0n2.mResultSet.getString(i3, 13), strA0v);
                        g60.A0B = String.valueOf(AbstractC22357AkI.A0o(ecsA0n2, i3));
                        Long nullableLong = ecsA0n2.mResultSet.getNullableLong(i3, 7);
                        g60.A01 = nullableLong == null ? 0L : AbstractC93734aB.A07(nullableLong.longValue());
                        g60.A0C = ecsA0n2.mResultSet.getString(i3, 8);
                        g60.A0D = AbstractC93734aB.A16(ecsA0n2, i3, 8);
                        builder.add((Object) new MessageSearchThreadModel(g60));
                    }
                    ((C195009Hp) this.A02).A02 = builder.build();
                }
                Object obj2 = this.A03;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                ((C4GJ) AbstractC29061Hl.A06(fbUserSession2, 16585)).A09(ECr.A00(obj2, 67));
                C41331rM.A05(fbUserSession2, 1);
                HNF hnf = (HNF) this.A00;
                C195009Hp c195009Hp = (C195009Hp) this.A02;
                Boolean bool = (Boolean) c195009Hp.A00;
                String str8 = c195009Hp.A03;
                ImmutableList immutableList = (ImmutableList) c195009Hp.A02;
                FXx fXx = new FXx();
                fXx.A01 = bool;
                fXx.A02 = str8;
                fXx.A00 = immutableList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                hnf.Bwi(fXx);
                return;
            case 7:
                C34063G2p c34063G2p = (C34063G2p) obj;
                C24750yX.A0G(c34063G2p, 0);
                String str9 = c34063G2p.A02;
                if (str9 == null || (str3 = c34063G2p.A01) == null) {
                    return;
                }
                ReadReplyReminderPushDataHandlerImpl readReplyReminderPushDataHandlerImpl = (ReadReplyReminderPushDataHandlerImpl) this.A02;
                C273418w.A0G(readReplyReminderPushDataHandlerImpl.A02);
                if (C18N.A1X(AbstractC93734aB.A0o(readReplyReminderPushDataHandlerImpl.A01, 0), 72342560823124873L)) {
                    String str10 = ((PushProperty) this.A01).A0D;
                    Executor executor = (Executor) this.A00;
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(148);
                    C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(147);
                    if (str10 == null) {
                        str10 = XplatRemoteAsset.UNKNOWN;
                    }
                    C24750yX.A0G(str10, 0);
                    c58472jeA0H2.A0A("notif_type", str10);
                    c58472jeA0H.A0B("notif_data_array", C24750yX.A07(c58472jeA0H2));
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A01(c58472jeA0H, "input_array");
                    C1E6.A0E(new H8A(7), ((C1OB) AbstractC29061Hl.A06(readReplyReminderPushDataHandlerImpl.A01, 16586)).A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31254Eja.class, "UpdateReplyReminderFrequencyCap", null, null, "fbandroid", -2092950682, 0, 2795710281L, 2795710281L, false, true))), executor);
                }
                Context context = readReplyReminderPushDataHandlerImpl.A00;
                ThreadKey threadKey2 = (ThreadKey) this.A03;
                PushProperty pushProperty = (PushProperty) this.A01;
                ReadReplyReminderNotification readReplyReminderNotification = new ReadReplyReminderNotification(EnumC83273tb.A3C, pushProperty);
                readReplyReminderNotification.A04 = str9;
                readReplyReminderNotification.A02 = str3;
                readReplyReminderNotification.A00 = threadKey2;
                readReplyReminderNotification.A01 = pushProperty;
                readReplyReminderNotification.A03 = "read";
                readReplyReminderNotification.A05 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECH.A1A(context, readReplyReminderNotification);
                return;
            case 8:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs != null) {
                    if (ecs.mResultSet.getInteger(0, 1) == 0 && AbstractC22357AkI.A01(ecs, 0) == -1) {
                        return;
                    }
                    ((AbstractC62992t9) this.A01).set(mailboxNullable.value);
                    ((C23K) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 66145)).A01((GwZ) this.A03);
                    return;
                }
                return;
            case 9:
                AtomicInteger atomicInteger = (AtomicInteger) this.A01;
                atomicInteger.incrementAndGet();
                if (!((Boolean) obj).booleanValue()) {
                    ((AtomicBoolean) this.A02).set(true);
                }
                if (atomicInteger.get() == ((AbstractCollection) this.A03).size()) {
                    ((HO7) this.A00).CQT(!((AtomicBoolean) this.A02).get());
                    return;
                }
                return;
            case 10:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA1G = ECF.A1G(C5XP.A00, 4);
                NotificationScope notificationScopeA00 = ECO.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G, 8);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxMessengerRankingExtensionJNI.dispatchVOOOOOO(4, mailbox2, "mldw_key", this.A02, null, this.A03, notificationScopeA00);
                return;
            case 11:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C46263LvF.A00, 8);
                NotificationScope notificationScopeA002 = C35687Gyl.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G2, 9);
                ECF.A1U(notificationScopeA002, this.A02, strA1G2);
                MailboxMinosPushNotificationJNI.dispatchVOOOOO(4, accountSession, this.A01, this.A03, AbstractC22351AkC.A00(729), notificationScopeA002);
                return;
            case 12:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                i = 0;
                ecvA02 = ECV.A02(this, 132);
                str = "MCAMailboxOrcaSlim";
                str2 = "OrcaThreadList";
                L7B l7b = C1TG.A00;
                break;
            case 13:
                SlimMailbox slimMailbox = (SlimMailbox) obj;
                String strA1G3 = ECF.A1G(C1TG.A00, 1);
                NotificationScope notificationScopeA01 = slimMailbox.getSessionedNotificationCenterCallbackManager().A01(new C35687Gyl(this, 10), strA1G3, 1);
                ECF.A1U(notificationScopeA01, this.A03, strA1G3);
                MailboxOrcaSlimJNI.dispatchVOOOO(0, slimMailbox, this.A02, this.A01, notificationScopeA01);
                return;
            case 14:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 49);
                L7B l7b2 = C2TU.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, "MCAMailboxStories", "StoryParticipantSettingsUpdateRequest", c30184ECbA00);
                return;
            default:
                NativeHolder nativeHolder = (NativeHolder) MailboxTamAttachmentUploadJNI.dispatchOOO(0, obj, ECr.A00(this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A03;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, ecvA02);
    }

    public C30265EFs(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1640$t = i;
        this.A03 = obj4;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }

    public C30265EFs(MailboxFutureImpl mailboxFutureImpl, C1TG c1tg, List list, List list2, int i) {
        this.f1640$t = i;
        this.A00 = c1tg;
        this.A03 = mailboxFutureImpl;
        if (12 - i != 0) {
            this.A02 = list;
            this.A01 = list2;
        } else {
            this.A01 = list;
            this.A02 = list2;
        }
    }
}
