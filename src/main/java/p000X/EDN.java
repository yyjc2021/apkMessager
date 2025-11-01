package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.aibots.mca.MailboxAIBotsJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.marketplacemakeoffer.mca.MailboxMarketplaceMakeOfferJNI;
import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessagesJNI;
import com.facebook.msplit.mca.MailboxMsplitJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.quickreply.mca.MailboxQuickReplyJNI;
import com.facebook.simplejni.NativeHolder;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tamattachmentupload.mca.MailboxTamAttachmentUploadJNI;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class EDN implements MailboxCallback {

    /* renamed from: $t */
    public final int f1624$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EDN(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, List list, int i) {
        this.f1624$t = i;
        this.A00 = c52742Wq;
        if (6 - i != 0) {
            this.A02 = mailboxFutureImpl;
            this.A01 = list;
        } else {
            this.A01 = mailboxFutureImpl;
            this.A02 = list;
        }
    }

    public static boolean A00(InterfaceExecutorC879147r interfaceExecutorC879147r, Object obj, Object obj2, Object obj3, int i) {
        return interfaceExecutorC879147r.CtE(new EDN(i, obj, obj2, obj3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws JSONException, NumberFormatException {
        String str;
        NativeHolder nativeHolder;
        int i;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i2;
        boolean z;
        ECV ecvA02;
        String str2;
        String str3;
        NativeHolder nativeHolder2;
        int i3;
        ImmutableMap immutableMapCopyOf;
        ImmutableList.Builder builder;
        ThreadKey threadKey;
        C2MQ c2mq;
        InterfaceC36349HPa interfaceC36349HPa;
        long jLongValue;
        C37781kC c37781kC;
        String str4;
        PrivacyContext privacyContextA00;
        boolean z2;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        C1070751e c1070751eA07;
        int iA00;
        int i4;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        MailboxNullable mailboxNullableA0R;
        ECV ecvA022;
        String str5;
        String str6;
        Mailbox mailbox3;
        MailboxFutureImpl mailboxFutureImpl3;
        Object c34095G4r;
        C30184ECb c30184ECbA00;
        String str7;
        String str8;
        InterfaceC36350HPb interfaceC36350HPb;
        switch (this.f1624$t) {
            case 0:
                nativeHolder = ((AbstractC89134Dp) this.A02).A00;
                i = 19;
                MailboxAIBotsJNI.dispatchVOO(i, obj, nativeHolder);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 1:
                nativeHolder = ((AbstractC89134Dp) this.A02).A00;
                i = 23;
                MailboxAIBotsJNI.dispatchVOO(i, obj, nativeHolder);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 2:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0x = ECF.A0x(null);
                PrivacyContext privacyContext = (PrivacyContext) this.A02;
                ECV ecvA023 = ECV.A02(this, 10);
                L7B l7b = C52Y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxBroadcastFlow", "BcfUnrenderedThreads", ecvA023);
                return;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                z = false;
                ecvA02 = ECV.A02(this, 15);
                str2 = "MCAMailboxCallHistory";
                str3 = "DeleteCallLogForThreads";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i2, 1, str2, str3, ecvA02);
                return;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                z = false;
                ecvA02 = ECV.A02(this, 16);
                str2 = "MCAMailboxCallHistory";
                str3 = "DeleteCallLogForArmadilloThreads";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i2, 1, str2, str3, ecvA02);
                return;
            case 5:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A01;
                PrivacyContext privacyContext2 = (PrivacyContext) this.A02;
                ECV ecvA024 = ECV.A02(this, 22);
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl5, false, 0, 1, null, privacyContext2, "MCAMailboxCommunity", "ClearDirectInviteGroupThreadResults", ecvA024);
                return;
            case 6:
                MailboxFutureImpl mailboxFutureImpl6 = (MailboxFutureImpl) this.A01;
                ECV ecvA025 = ECV.A02(this, 26);
                L7B l7b3 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl6, false, 0, 1, "MCAMailboxCommunity", "FetchUnjoinedThreadsActivityStatus", ecvA025);
                return;
            case 7:
                MailboxFutureImpl mailboxFutureImpl7 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                ECV ecvA026 = ECV.A02(this, 54);
                L7B l7b4 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl7, mailboxNullableA0R2, 0, 0, "MCAMailboxCommunity", "GetChannelsByIds", ecvA026);
                return;
            case 8:
                nativeHolder2 = ((AbstractC89134Dp) this.A02).A00;
                i3 = 9;
                MailboxCommunityJNI.dispatchVOO(i3, obj, nativeHolder2);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 9:
                nativeHolder2 = ((AbstractC89134Dp) this.A02).A00;
                i3 = 11;
                MailboxCommunityJNI.dispatchVOO(i3, obj, nativeHolder2);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 10:
                nativeHolder2 = ((AbstractC89134Dp) this.A02).A00;
                i3 = 27;
                MailboxCommunityJNI.dispatchVOO(i3, obj, nativeHolder2);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 11:
                MailboxFutureImpl mailboxFutureImpl8 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0x2 = ECF.A0x(null);
                PrivacyContext privacyContext3 = (PrivacyContext) this.A02;
                ECV ecvA027 = ECV.A02(this, 68);
                L7B l7b5 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl8, mailboxNullableA0x2, 0, 0, null, privacyContext3, "MCAMailboxCommunity", "GetAllChatTemplates", ecvA027);
                return;
            case 12:
                nativeHolder2 = ((AbstractC89134Dp) this.A02).A00;
                i3 = 29;
                MailboxCommunityJNI.dispatchVOO(i3, obj, nativeHolder2);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 13:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                z = false;
                ecvA02 = ECV.A02(this, 75);
                str2 = "MCAMailboxCommunityMessagingPresence";
                str3 = "FetchAggregatedUserPresenceCountsForCommunities";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i2, 1, str2, str3, ecvA02);
                return;
            case 14:
                MailboxMarketplaceMakeOfferJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 15:
                NativeHolder nativeHolder3 = (NativeHolder) MailboxMemoriesJNI.dispatchOOO(4, obj, ECr.A00(this, 9));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A01;
                abstractC89134Dp.A01(nativeHolder3);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                return;
            case 16:
                MailboxMemoriesJNI.dispatchVOO(5, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 17:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                Context contextA00 = FbInjector.A00();
                if (mailboxNullable == null || mailboxNullable.value == null) {
                    return;
                }
                ThreadKey threadKey2 = (ThreadKey) this.A01;
                UserKey userKeyA00 = UserKey.A00(AbstractC165617oR.A0j(threadKey2));
                C113665Uw c113665Uw = (C113665Uw) this.A02;
                C2BR c2brA0L = AbstractC165617oR.A0L(c113665Uw.A04);
                C24750yX.A0F(contextA00);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                c2brA0L.A00(contextA00, fbUserSession, userKeyA00).A02(new C35084GkI(0, c113665Uw, fbUserSession, threadKey2));
                return;
            case 18:
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C2JU c2ju = (C2JU) ((MailboxNullable) obj).value;
                if (c2ju != null) {
                    int iA04 = C18N.A04(c2ju);
                    for (int i5 = 0; i5 < iA04; i5++) {
                        builderA0x.add((Object) ((C478028m) C273418w.A0D(((C35048Gjf) this.A02).A00)).Apy((FbUserSession) this.A00, c2ju, i5));
                    }
                }
                ImmutableList immutableListBuild = builderA0x.build();
                ECF.A1Z(this.A01, immutableListBuild);
                ((C48332Ba) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 65744)).A03(immutableListBuild);
                return;
            case 19:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2.value != null) {
                    ((MailboxCallback) this.A01).onCompletion(mailboxNullable2);
                    ECS ecs = (ECS) mailboxNullable2.value;
                    if (ecs == null || ecs.mResultSet.getInteger(0, 0) != 0) {
                        GQ8 gq8 = (GQ8) this.A02;
                        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                        InterfaceC76223ei interfaceC76223ei = gq8.A00;
                        if (interfaceC76223ei != null) {
                            ((C23K) AbstractC29061Hl.A06(anonymousClass473, 66145)).A01(interfaceC76223ei);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 == null || mailboxNullable3.value == null) {
                    ((AbstractC62992t9) this.A00).setException(new Error("Failed to generate encryption key"));
                    return;
                }
                C56585SIz c56585SIz = (C56585SIz) C273418w.A0D(((C34964GiH) this.A02).A03);
                Location location = (Location) this.A01;
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%f,%f", Double.valueOf(location.A00), Double.valueOf(location.A01));
                String str9 = (String) mailboxNullable3.value;
                if (str9 == null) {
                    throw AnonymousClass001.A0O();
                }
                EDK.A03(c56585SIz.A01(strLocaleSafe, str9), mailboxNullable3, this.A00, 26);
                return;
            case 21:
            case 22:
                C22G c22gA0G = AbstractC22357AkI.A0G(((C33799Fvu) this.A02).A00);
                MutableLiveData mutableLiveData = (MutableLiveData) this.A01;
                ECS ecs2 = (ECS) ((MailboxNullable) obj).value;
                if (ecs2 == null) {
                    immutableMapCopyOf = RegularImmutableMap.A03;
                } else {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    int iA042 = C18N.A04(ecs2);
                    for (int i6 = 0; i6 < iA042; i6++) {
                        String strA0q = AbstractC22357AkI.A0q(ecs2, i6);
                        if (strA0q == null) {
                            C18960nH.A0F("MsysMagicWordsRepository", AbstractC76793hO.A00(311));
                        } else {
                            String string = ecs2.mResultSet.getString(i6, 1);
                            C24750yX.A0C(string);
                            Locale locale = Locale.ROOT;
                            C24750yX.A0D(locale);
                            String strA1B = AbstractC93734aB.A1B(locale, string);
                            if (linkedHashMapA10.containsKey(strA1B)) {
                                continue;
                            } else {
                                long jA02 = ECS.A02(ecs2, i6);
                                String strA16 = AbstractC93734aB.A16(ecs2, i6, 1);
                                if (strA16 == null) {
                                    C2N6.A07(strA16, "keyword");
                                    throw C0RU.createAndThrow();
                                }
                                linkedHashMapA10.put(strA1B, new MagicWord(jA02, strA0q, ecs2.mResultSet.getInteger(i6, 3), strA16));
                            }
                        }
                    }
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMapA10);
                }
                C24750yX.A0C(immutableMapCopyOf);
                c22gA0G.A00(mutableLiveData, immutableMapCopyOf);
                return;
            case 23:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable4, 0);
                C56562g1 c56562g1 = (C56562g1) mailboxNullable4.value;
                if (c56562g1 == null) {
                    ((Executor) this.A01).execute(new HC8((InterfaceC88814Cc) this.A00, ImmutableList.m410of()));
                    return;
                } else {
                    C1RC c1rcA02 = C56392fW.A02((C56392fW) this.A02, c56562g1);
                    c1rcA02.addListener(new RunnableC30343EJa((InterfaceC88814Cc) this.A00, c56562g1, c1rcA02), (Executor) this.A01);
                    return;
                }
            case 24:
                FWD fwd = (FWD) obj;
                String str10 = ((Message) this.A01).A1g;
                if (str10 != null) {
                    int iHashCode = C18O.A0c(str10).hashCode();
                    InterfaceC36410HRk interfaceC36410HRk = (InterfaceC36410HRk) this.A02;
                    AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_END", iHashCode);
                    interfaceC36410HRk.Bed(iHashCode, AwakeTimeSinceBootClock.INSTANCE.nowNanos());
                }
                if (fwd == null || fwd.A00 == null) {
                    return;
                }
                ((HNB) this.A00).Bpp();
                return;
            case 25:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable5, 0);
                List list = (List) mailboxNullable5.value;
                if (list == null || list.isEmpty()) {
                    C32144Ezk c32144Ezk = (C32144Ezk) C273418w.A0D(((C5QX) this.A02).A02);
                    c32144Ezk.A04(AbstractC93744aC.A0O(c32144Ezk.A00), "Failed to ensure act contacts before removing participants");
                    throw AnonymousClass001.A0T("Failed to ensure act contacts before adding participants");
                }
                C5QX c5qx = (C5QX) this.A02;
                C273418w.A0G(c5qx.A0G);
                if (C30341Nf.A07()) {
                    ((C877146l) C273418w.A0D(c5qx.A09)).A0W(((C112785Qg) C273418w.A0D(c5qx.A0A)).A01((ThreadKey) this.A01), (List) this.A00).A00(GyO.A00);
                } else {
                    C30276EGe c30276EGeA02 = C5QX.A02(c5qx);
                    ThreadKey threadKey3 = (ThreadKey) this.A01;
                    C18N.A1T(!list.isEmpty());
                    MailboxFeature mailboxFeature = (MailboxFeature) c30276EGeA02.A05.get();
                    long j = threadKey3.A01;
                    HashSet hashSetA0y = C18N.A0y(list);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                    int iA02 = AbstractC62092re.A02(c1070751eA072, "runTamClientRequestParticipantsAdd");
                    C18N.A1U(C18P.A1V(c1070751eA072, interfaceExecutorC879147rA0P, new Th4(iA02, 10, j, mailboxFeature, hashSetA0y, c1070751eA072), false), iA02);
                    c1070751eA072.addResultCallback(new C35640Gwp(c30276EGeA02, threadKey3, C18M.A00(727), 6));
                }
                C32144Ezk c32144Ezk2 = (C32144Ezk) C273418w.A0D(c5qx.A02);
                c32144Ezk2.A01(AbstractC93744aC.A0O(c32144Ezk2.A00));
                return;
            case 26:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || C18N.A04(ecsA0e) == 0) {
                    return;
                }
                ((C84753wp) AbstractC165617oR.A0o(this.A01)).A00(((C137236bs) this.A00).A00, AbstractC93734aB.A0F(AbstractC22357AkI.A0o(ecsA0e, 0)), new GamesStartConfig(null, (ThreadKey) this.A02, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC47194Me2.A00(C0RG.A0A), null, null, null, null, null, null, true, false));
                return;
            case 27:
                Boolean bool = (Boolean) ((MailboxNullable) obj).value;
                if (bool == null || bool.booleanValue()) {
                    return;
                }
                DeleteThreadDialogFragment deleteThreadDialogFragment = (DeleteThreadDialogFragment) this.A02;
                C273418w.A07(deleteThreadDialogFragment.A0H).A04(new RunnableC28817DhG((View) this.A01, (View) this.A00, deleteThreadDialogFragment));
                return;
            case 28:
                F2m f2m = (F2m) this.A00;
                ThreadKey threadKey4 = (ThreadKey) this.A02;
                F2m.A0C(threadKey4, f2m, (ImmutableList) this.A01, AbstractC22356AkH.A0k(threadKey4), (Long) ((MailboxNullable) obj).value);
                return;
            case 29:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C78343kV.A03.A08("ProfileCardLauncher", "Failed to fetch social context", C18N.A1Z());
                ((C23K) this.A00).A01((GwZ) this.A01);
                ECH.A1W(this.A02);
                return;
            case 30:
                MailboxNullable mailboxNullable6 = (MailboxNullable) obj;
                ImmutableList.Builder builderA0j = ECG.A0j(mailboxNullable6, 0);
                ECS ecs3 = (ECS) mailboxNullable6.value;
                if (ecs3 != null) {
                    Map map = (Map) this.A01;
                    C35466Gsn c35466Gsn = (C35466Gsn) this.A02;
                    int iA043 = C18N.A04(ecs3);
                    for (int i7 = 0; i7 < iA043; i7++) {
                        try {
                            builder = ImmutableList.builder();
                            String string2 = ecs3.mResultSet.getString(i7, 14);
                            String strA0z = AbstractC22357AkI.A0z(ecs3, i7);
                            if (string2 != null && string2.length() != 0 && strA0z != null && strA0z.length() != 0) {
                                List listA0M = AbstractC18130li.A0M(string2, new char[]{','}, 0);
                                List listA0M2 = AbstractC18130li.A0M(strA0z, new char[]{','}, 0);
                                int size = listA0M.size();
                                for (int i8 = 0; i8 < size; i8++) {
                                    C79113lz c79113lzA0l = ECF.A0l();
                                    c79113lzA0l.A0A = UserKey.A00(C18O.A0c(C18N.A0w(listA0M, i8)));
                                    c79113lzA0l.A0C = C2LF.A00(ECG.A0n(C18N.A0w(listA0M2, i8)));
                                    builder.add((Object) ECJ.A0J(c79113lzA0l));
                                }
                            }
                            threadKey = (ThreadKey) map.get(ECG.A0o(ecs3.mResultSet, i7, 0));
                            c2mq = new C2MQ();
                        } catch (Exception unused) {
                        }
                        if (threadKey == null) {
                            throw AnonymousClass001.A0O();
                            break;
                        } else {
                            c2mq.A0i = threadKey;
                            c2mq.A0g = ThreadKey.A05(AbstractC22353AkE.A07(ecs3, i7, 1));
                            c2mq.A0c = EnumC28011By.A0E;
                            c2mq.A1s = AbstractC22357AkI.A0u(ecs3, i7);
                            c2mq.A29 = true;
                            c2mq.A21 = AbstractC22357AkI.A0p(ecs3, i7);
                            c2mq.A0N = ECS.A02(ecs3, i7);
                            c2mq.A0D(builder.build());
                            String strA0q2 = AbstractC22357AkI.A0q(ecs3, i7);
                            if (strA0q2 != null && strA0q2.length() != 0) {
                                Uri uriA04 = null;
                                try {
                                    uriA04 = C0C4.A04(strA0q2);
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                }
                                c2mq.A0S = uriA04;
                            }
                            C273418w.A0G(c35466Gsn.A02);
                            ImmutableList.Builder builder2 = ImmutableList.builder();
                            String strA0w = AbstractC22357AkI.A0w(ecs3, i7);
                            if (strA0q2 != null && strA0q2.length() != 0) {
                                try {
                                    Uri uriA042 = C0C4.A04(strA0q2);
                                    if (uriA042 != null) {
                                        builder2.add((Object) uriA042);
                                    }
                                } catch (SecurityException | UnsupportedOperationException unused3) {
                                }
                            }
                            if (strA0w != null && strA0w.length() != 0) {
                                try {
                                    Uri uriA043 = C0C4.A04(strA0w);
                                    if (uriA043 != null) {
                                        builder2.add((Object) uriA043);
                                    }
                                } catch (SecurityException | UnsupportedOperationException unused4) {
                                }
                            }
                            c2mq.A18 = builder2.build();
                            if (strA0w != null && strA0w.length() != 0) {
                                Uri uriA044 = null;
                                try {
                                    uriA044 = C0C4.A04(strA0w);
                                } catch (SecurityException | UnsupportedOperationException unused5) {
                                }
                                c2mq.A0S = uriA044;
                            }
                            builderA0j.add((Object) ECF.A0q(c2mq));
                        }
                    }
                }
                ((AbstractC62992t9) this.A00).set(builderA0j.build());
                return;
            case 31:
                MailboxNullable mailboxNullable7 = (MailboxNullable) obj;
                if (mailboxNullable7 == null) {
                    str = "loadRecentCalls returned invalid result";
                } else {
                    Object obj2 = mailboxNullable7.value;
                    if (obj2 != null) {
                        ((ECS) obj2).mResultSet.getCount();
                        try {
                            FY7 fy7 = (FY7) this.A00;
                            F8S f8s = (F8S) mailboxNullable7.value;
                            FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                            C34667GdL c34667GdLA0T = ECH.A0T(fbUserSession2);
                            C271918d c271918dA00 = C271918d.A00(69554);
                            JSONArray jSONArray = new JSONArray();
                            for (int i9 = 0; i9 < C18N.A04(f8s); i9++) {
                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                boolean zA1P = AnonymousClass001.A1P(f8s.mResultSet.getInteger(i9, 4), 2);
                                boolean zA1P2 = AnonymousClass001.A1P(f8s.mResultSet.getInteger(i9, 5), 1);
                                jSONObjectA15.put("call_is_e2ee", zA1P2);
                                if (zA1P2) {
                                    Long lA0o = ECG.A0o(f8s.mResultSet, i9, 1);
                                    Long lA0o2 = ECG.A0o(f8s.mResultSet, i9, 3);
                                    if (!zA1P) {
                                        lA0o = lA0o2;
                                    }
                                    ThreadKey threadKeyA01 = c34667GdLA0T.A01(fy7.A00, ECG.A13(lA0o), zA1P, true);
                                    Preconditions.checkNotNull(threadKeyA01);
                                    ListenableFuture listenableFutureA00 = C34667GdL.A00(threadKeyA01);
                                    jSONObjectA15.put("thread_fbid", !zA1P ? ((ImmutableList) ((C209239xC) c271918dA00.get()).A00(fbUserSession2, (ThreadSummary) listenableFutureA00.get()).get(0)).get(0) : AbstractC93744aC.A0n(((ThreadSummary) listenableFutureA00.get()).A0i));
                                } else {
                                    jSONObjectA15.put("thread_fbid", f8s.mResultSet.getLong(i9, 3));
                                }
                                jSONObjectA15.put("display_name", f8s.mResultSet.getString(i9, 13));
                                jSONObjectA15.put("call_start_time_in_ms", f8s.mResultSet.getLong(i9, 10));
                                jSONObjectA15.put("call_state", f8s.mResultSet.getInteger(i9, 7));
                                jSONObjectA15.put("call_direction", f8s.mResultSet.getInteger(i9, 8));
                                jSONObjectA15.put("call_media_type", f8s.mResultSet.getInteger(i9, 6));
                                jSONObjectA15.put("call_duration_in_seconds", f8s.mResultSet.getNullableLong(i9, 11));
                                jSONObjectA15.put("call_is_group", zA1P);
                                jSONArray.put(jSONObjectA15);
                            }
                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                            jSONObjectA152.put("call_history", jSONArray);
                            ((SettableFuture) this.A01).set(jSONObjectA152);
                            return;
                        } catch (Exception e) {
                            C18960nH.A0H("CallHistoryFetcher", "Failed to convert results to JSON", e);
                            ((AbstractC62992t9) this.A01).setException(e);
                            return;
                        }
                    }
                    str = "loadRecentCalls returned unexpected null result";
                }
                C18960nH.A0E("CallHistoryFetcher", str);
                ECF.A1Z(this.A01, null);
                return;
            case 32:
                G4K g4k = (G4K) obj;
                C1DG c1dg = Capabilities.A01;
                long[] jArr = new long[5];
                jArr[0] = AbstractC93754aD.A0A(g4k.A00);
                jArr[1] = AbstractC93754aD.A0A(g4k.A01);
                jArr[2] = AbstractC93754aD.A0A(g4k.A02);
                jArr[3] = AbstractC93754aD.A0A(g4k.A03);
                Number number = g4k.A04;
                jArr[4] = number != null ? number.longValue() : 0L;
                Capabilities capabilitiesA03 = c1dg.A03(jArr);
                if (C24750yX.areEqual(((ThreadSummary) this.A02).A13, capabilitiesA03)) {
                    return;
                }
                ((AbstractMap) this.A01).put(this.A00, capabilitiesA03);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
                boolean zA1U = AnonymousClass001.A1U(obj);
                interfaceC36349HPa = (InterfaceC36349HPa) this.A00;
                if (!zA1U) {
                    interfaceC36349HPa.onFailure(AnonymousClass001.A0T("FacebookBlockHandlerMsysImpl internal error"));
                    return;
                }
                interfaceC36349HPa.onSuccess();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
                Boolean bool2 = (Boolean) obj;
                C24750yX.A0F(bool2);
                boolean zBooleanValue = bool2.booleanValue();
                interfaceC36349HPa = (InterfaceC36349HPa) this.A00;
                if (!zBooleanValue) {
                    interfaceC36349HPa.onFailure(AnonymousClass001.A0T("FacebookBlockHandlerMsysImpl internal error"));
                    return;
                }
                interfaceC36349HPa.onSuccess();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Number number2 = (Number) ((MailboxNullable) obj).value;
                if (number2 != null) {
                    jLongValue = number2.longValue();
                    if (jLongValue > 0) {
                        C32231F6k c32231F6k = (C32231F6k) this.A02;
                        C31762EsC c31762EsC = (C31762EsC) this.A01;
                        Object obj3 = this.A00;
                        boolean z3 = c31762EsC.A08;
                        c37781kC = (C37781kC) C273418w.A0D(c32231F6k.A06);
                        if (!z3) {
                            c37781kC.A0K(new EDN(36, c31762EsC, obj3, c32231F6k), AbstractC22357AkI.A0f(c32231F6k.A07).A00("529121621636450"), c31762EsC.A05, jLongValue);
                            return;
                        }
                        str4 = c31762EsC.A05;
                        privacyContextA00 = AbstractC22357AkI.A0f(c32231F6k.A07).A00("529121621636450");
                        EDN edn = new EDN(35, c31762EsC, obj3, c32231F6k);
                        z2 = false;
                        interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
                        c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                        iA00 = AbstractC62092re.A00(edn, c1070751eA07, "runTamClientContactFullBlock");
                        i4 = 3;
                        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59055ThU(c37781kC, privacyContextA00, c1070751eA07, str4, iA00, i4, jLongValue), z2), iA00);
                        return;
                    }
                }
                C32231F6k.A00((C31762EsC) this.A01, (InterfaceC36349HPa) this.A00, (C32231F6k) this.A02);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                interfaceC36350HPb = (InterfaceC36350HPb) this.A01;
                if (!zA1U2) {
                    interfaceC36350HPb.onFailure(new C36177HHq(AbstractC10760Rg.A0Z("MessengerBlockHandlerMsysImpl", " internal error")));
                    return;
                }
                interfaceC36350HPb.onSuccess();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Boolean bool3 = (Boolean) obj;
                C24750yX.A0F(bool3);
                boolean zBooleanValue2 = bool3.booleanValue();
                interfaceC36350HPb = (InterfaceC36350HPb) this.A01;
                if (!zBooleanValue2) {
                    interfaceC36350HPb.onFailure(new C36177HHq(AbstractC10760Rg.A0Z("MessengerBlockHandlerMsysImpl", " internal error")));
                    return;
                }
                interfaceC36350HPb.onSuccess();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                MailboxNullable mailboxNullable8 = (MailboxNullable) obj;
                z2 = false;
                C24750yX.A0G(mailboxNullable8, 0);
                Number number3 = (Number) mailboxNullable8.value;
                if (number3 != null) {
                    jLongValue = number3.longValue();
                    if (jLongValue > 0) {
                        C32233F6m c32233F6m = (C32233F6m) this.A02;
                        C31762EsC c31762EsC2 = (C31762EsC) this.A00;
                        Object obj4 = this.A01;
                        boolean z4 = c31762EsC2.A08;
                        c37781kC = (C37781kC) C273418w.A0D(c32233F6m.A06);
                        if (!z4) {
                            c37781kC.A0K(new EDN(41, obj4, c31762EsC2, c32233F6m), AbstractC22357AkI.A0f(c32233F6m.A07).A00("529121621636450"), c31762EsC2.A05, jLongValue);
                            return;
                        }
                        str4 = c31762EsC2.A05;
                        privacyContextA00 = AbstractC22357AkI.A0f(c32233F6m.A07).A00("529121621636450");
                        EDN edn2 = new EDN(40, obj4, c31762EsC2, c32233F6m);
                        interfaceExecutorC879147rARm = C18N.A0P(c37781kC, 0);
                        c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                        iA00 = AbstractC62092re.A00(edn2, c1070751eA07, "runTamClientContactBlock");
                        i4 = 2;
                        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59055ThU(c37781kC, privacyContextA00, c1070751eA07, str4, iA00, i4, jLongValue), z2), iA00);
                        return;
                    }
                }
                C32233F6m.A00((C31762EsC) this.A00, (InterfaceC36350HPb) this.A01, (C32233F6m) this.A02);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                z = false;
                ecvA02 = ECV.A02(this, 123);
                str2 = "MCAMailboxMessengerSafeBrowsing";
                str3 = "ReplaceTrustedExecutionEnvironmentStore";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i2, 1, str2, str3, ecvA02);
                return;
            case 44:
                MailboxMSGOrcaPinnedMessagesJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 45:
                MailboxMsplitJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 46:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                ecvA022 = ECV.A02(this, 129);
                str5 = "MCAMailboxOrcaContactList";
                str6 = "OrcaContactIds";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, str5, str6, ecvA022);
                return;
            case 47:
                MailboxQuickReplyJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                MailboxFutureImpl mailboxFutureImpl9 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R3 = AbstractC165617oR.A0R();
                ECV ecvA028 = ECV.A02(this, 159);
                L7B l7b6 = C5Y9.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl9, mailboxNullableA0R3, 0, 1, "MCAMailboxReplyReminder", "RemovePresentedReplyRemindersByMessagePks", ecvA028);
                return;
            case 49:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                ecvA022 = ECV.A02(this, 166);
                str5 = "MCAMailboxRooms";
                str6 = "RoomList";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, str5, str6, ecvA022);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                ecvA022 = ECV.A02(this, 167);
                str5 = "MCAMailboxRooms";
                str6 = "RoomParticipantList";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, str5, str6, ecvA022);
                return;
            case 51:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, null, (PrivacyContext) this.A02, "MCAMailboxSharing", "IssueSharingContentDiscoveryQuery", C30184ECb.A00(this, 22));
                return;
            case 52:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, null, (PrivacyContext) this.A02, "MCAMailboxSharing", "IssueSharingFriendsUpdateQuery", C30184ECb.A00(this, 24));
                return;
            case 53:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A02, "MCAMailboxSharing", "ContentDiscoveryLifeEventsCount", C30184ECb.A00(this, 26));
                return;
            case 54:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A02, "MCAMailboxSharing", "FbFriendUpdatesCount", C30184ECb.A00(this, 29));
                return;
            case 55:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                c34095G4r = new C34095G4r();
                c30184ECbA00 = C30184ECb.A00(this, 33);
                str7 = "MCAMailboxShim";
                str8 = "SHIMGetTamThreadCapabilitiesForThreadList";
                L7B l7b7 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, c34095G4r, 0, 1, str7, str8, c30184ECbA00);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                c34095G4r = new C34036G1e();
                c30184ECbA00 = C30184ECb.A00(this, 34);
                str7 = "MCAMailboxShim";
                str8 = "SHIMClientThreadEnsureOptimistic";
                L7B l7b72 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, c34095G4r, 0, 1, str7, str8, c30184ECbA00);
                return;
            case 57:
                MailboxTamAttachmentUploadJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
        }
    }

    public EDN(F8F f8f, C119675ka c119675ka, MailboxFutureImpl mailboxFutureImpl, int i) {
        this.f1624$t = i;
        this.A00 = c119675ka;
        if (15 - i != 0) {
            this.A02 = f8f;
            this.A01 = mailboxFutureImpl;
        } else {
            this.A01 = f8f;
            this.A02 = mailboxFutureImpl;
        }
    }

    public EDN(int i, Object obj, Object obj2, Object obj3) {
        this.f1624$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @NeverInline
    public EDN(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, int i) {
        this.f1624$t = i;
        this.A00 = c52742Wq;
        this.A01 = mailboxFutureImpl;
        this.A02 = privacyContext;
    }

    public EDN(MailboxFutureImpl mailboxFutureImpl, C112715Pz c112715Pz, List list, int i) {
        this.f1624$t = i;
        this.A00 = c112715Pz;
        this.A01 = mailboxFutureImpl;
        this.A02 = list;
    }

    @NeverInline
    public EDN(MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, F7n f7n, int i) {
        this.f1624$t = i;
        this.A00 = f7n;
        this.A01 = mailboxFutureImpl;
        this.A02 = privacyContext;
    }
}
