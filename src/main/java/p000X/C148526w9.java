package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.sdk.mca.MailboxSDK$MagicWords;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDK$SendTextMessageOptionalParams;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.composer.send.metadata.AiBotMessageQPLLogMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.MetaAiE2eeEntrypointMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.6w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148526w9 implements InterfaceC164347m0 {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C113775Vj A0G;
    public final C141616ju A0H;
    public final InterfaceC22039Aeb A0I;
    public final InterfaceC36410HRk A0J;
    public final HeterogeneousMap A0K;
    public final FbUserSession A0L;
    public final ThreadKey A0M;
    public final List A0N;

    public C148526w9(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C113775Vj c113775Vj, C141616ju c141616ju, InterfaceC22039Aeb interfaceC22039Aeb, InterfaceC36410HRk interfaceC36410HRk, HeterogeneousMap heterogeneousMap, List list) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(heterogeneousMap, 2);
        C24750yX.A0G(c113775Vj, 4);
        C24750yX.A0G(fbUserSession, 8);
        C24750yX.A0G(list, 9);
        this.A00 = context;
        this.A0K = heterogeneousMap;
        this.A0M = threadKey;
        this.A0G = c113775Vj;
        this.A0J = interfaceC36410HRk;
        this.A0I = interfaceC22039Aeb;
        this.A0H = c141616ju;
        this.A0L = fbUserSession;
        this.A0N = list;
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A03 = C273318u.A00(69088);
        this.A0F = C273518x.A00(32774);
        this.A09 = C273518x.A00(68564);
        this.A04 = C273318u.A00(68563);
        this.A06 = C273518x.A00(67597);
        this.A07 = C273518x.A00(68501);
        this.A0C = C273518x.A00(83085);
        this.A08 = C273318u.A01(context, 98413);
        this.A0E = C273318u.A00(66144);
        this.A0B = C273318u.A00(82002);
        this.A01 = C273518x.A00(68515);
        this.A02 = C273518x.A00(67659);
        this.A0D = C273518x.A00(67596);
        this.A0A = C273518x.A00(82106);
    }

    public static final int A00(C6DU c6du, C5W2 c5w2) {
        int i;
        C24750yX.A0G(c6du, 1);
        if (!c5w2.A04 || (i = c5w2.A00) == 0) {
            return 0;
        }
        String str = c6du.A01(i).textSize;
        if (C24750yX.areEqual(str, EnumC1283562n.A04.textSize)) {
            return 1;
        }
        if (C24750yX.areEqual(str, EnumC1283562n.A03.textSize)) {
            return 2;
        }
        return C24750yX.areEqual(str, EnumC1283562n.A02.textSize) ? 3 : 1;
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "SdkTextMessageSendBinder";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // p000X.InterfaceC164347m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (interfaceC164647mX instanceof C5W2) {
            C5W2 c5w2 = (C5W2) interfaceC164647mX;
            if (((C81F) this.A0D.A00.get()).A02(c5w2.A03)) {
                C273418w.A0G(this.A0A);
                if (!C157617aK.A00(this.A0M)) {
                    if (this.A0M.A15()) {
                        boolean z = ((C81H) this.A07.A00.get()).A02(c5w2.A02);
                        if (AnonymousClass812.A00(this.A00, c5w2.A01) || z) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019b  */
    @Override // p000X.InterfaceC164347m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CvH(final FbUserSession fbUserSession, final ThreadKey threadKey, final C51R c51r, final InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) {
        C5W2 c5w2;
        long jA00;
        Integer numValueOf;
        FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00;
        int iA00;
        InterfaceC164647mX interfaceC164647mXA6k;
        long j;
        C5Qk c5QkA0T;
        MailboxCallback c187738sR;
        List list;
        EnumC113145Sj enumC113145Sj;
        InterfaceC36410HRk interfaceC36410HRk;
        InterfaceC36410HRk interfaceC36410HRk2;
        Long lA0g;
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        C24750yX.A0G(fbUserSession, 3);
        if (!(interfaceC164647mX instanceof C5W2) || (c5w2 = (C5W2) interfaceC164647mX) == null) {
            return;
        }
        MailboxSDK$Reply mailboxSDK$ReplyA00 = C81I.A00.A00(interfaceC164647mX);
        String str3 = c5w2.A0A;
        if (str3 == null || (lA0g = AbstractC18180ln.A0g(str3)) == null) {
            C273418w.A0G(this.A0F);
            jA00 = AbstractC09130Jc.A00();
        } else {
            jA00 = lA0g.longValue();
        }
        final String strValueOf = String.valueOf(jA00);
        boolean zA19 = threadKey.A19();
        boolean z2 = false;
        if (zA19) {
            PlatformLogger.platformEventStartS2STrace(strValueOf);
            FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA002 = C142186kx.A00(fbUserSession, Integer.valueOf(str3 != null ? str3.hashCode() : 0));
            if (fBFOAMessagingSendToSentLoggerA002 != null) {
                fBFOAMessagingSendToSentLoggerA002.onLogBS2SStart();
            }
            if (str3 != null) {
                int iHashCode = str3.hashCode();
                C24750yX.A0G(strValueOf, 0);
                if (C142186kx.A00(fbUserSession, Integer.valueOf(iHashCode)) == null) {
                    PlatformLogger.platformEventStructuredLoggerFBNS2SEventAnnotateBoolean(strValueOf, "fmil_s2s_exists", false);
                }
            }
            PlatformLogger.platformEventLogS2STraceStartPointAnnotation(strValueOf, "SdkTextMessageSendBinder");
            C21660s1 c21660s1 = C19510oB.A04;
            if (c21660s1 != null) {
                String str4 = c21660s1.A05;
                if (str4 == null) {
                    str4 = XplatRemoteAsset.UNKNOWN;
                }
                PlatformLogger.platformEventStructuredLoggerFBNS2SEventAppSessionIdAnnotation(strValueOf, str4);
            }
            boolean z3 = false;
            if (!C81K.A01) {
                synchronized (C81K.A00) {
                    if (!C81K.A01) {
                        z3 = true;
                        C81K.A01 = true;
                    }
                }
                if (z3) {
                    PlatformLogger.platformEventStructuredLoggerFBNS2SEventFistSendAnnotation(strValueOf, "FROM_COLD_START");
                }
            }
            PlatformLogger.platformEventStructuredLoggerFBNS2SEventThreadTypeAnnotation(strValueOf, threadKey.A06.toString());
            Context context = this.A00;
            ((C112715Pz) AbstractC29061Hl.A04(context, fbUserSession, 66406)).A01(new MailboxCallback() { // from class: X.81M
                @Override // com.facebook.msys.mca.MailboxCallback
                public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                    Object obj2;
                    MailboxNullable mailboxNullable = (MailboxNullable) obj;
                    if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
                        return;
                    }
                    PlatformLogger.platformEventStructuredLoggerThreadFBIdAnnotationWithAliasId(strValueOf, obj2.toString());
                }
            }, threadKey.A01);
            PlatformLogger.platformEventStructuredLoggerFBNS2SEventSendEntryPointAnnotation(strValueOf, C5QP.A00(context, C0RG.A00));
        }
        if (str3 != null) {
            numValueOf = Integer.valueOf(str3.hashCode());
            if (numValueOf != null) {
                fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, numValueOf);
                if (fBFOAMessagingSendToSentLoggerA00 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SdkTextMessageSendBinder:");
                    sb.append(numValueOf);
                    fBFOAMessagingSendToSentLoggerA00.onLogAppApiEntry(sb.toString());
                }
            }
            C0M4 c0m4 = this.A03.A00;
            iA00 = A00((C6DU) c0m4.get(), c5w2);
            String str5 = c5w2.A09;
            if (iA00 == 0) {
                if (str5 != null) {
                    this.A0G.A02(this.A00, threadKey, null, str5, true);
                }
                if (numValueOf != null && (interfaceC36410HRk2 = this.A0J) != null) {
                    AbstractC113835Vp.A00(interfaceC36410HRk2, "SEND_MESSAGE_API_START", numValueOf.intValue());
                }
                this.A04.A00.get();
                LoggingOption loggingOptionA00 = C112735Qb.A00(null, c51r != null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(zA19 ? 13 : 1), Long.valueOf(jA00), numValueOf, str5, str2, str);
                if (fBFOAMessagingSendToSentLoggerA00 != null) {
                    fBFOAMessagingSendToSentLoggerA00.onLogSDKApi("sendHotEmojiMessageWithThreadIdentifier");
                    fBFOAMessagingSendToSentLoggerA00.onLogClientTriggerMailboxSdk();
                }
                c5QkA0T = ((C877146l) this.A05.A00.get()).A0S(loggingOptionA00, mailboxSDK$ReplyA00, ((C112785Qg) this.A09.A00.get()).A01(threadKey), c5w2.A03, A00((C6DU) c0m4.get(), c5w2));
                c187738sR = new C187738sR(interfaceC164647mX, this, 22);
            } else {
                this.A04.A00.get();
                Integer numValueOf2 = c51r != null ? Integer.valueOf(c51r.f380id) : null;
                C113775Vj c113775Vj = this.A0G;
                LoggingOption loggingOptionA002 = C112735Qb.A00(null, numValueOf2, Integer.valueOf(zA19 ? 13 : 1), Long.valueOf(jA00), numValueOf, str5, str2, str);
                if (str5 != null) {
                    c113775Vj.A02(this.A00, threadKey, null, str5, true);
                }
                C186288pk c186288pk = (C186288pk) c5w2.B09(C5WI.A00);
                if (numValueOf != null && (interfaceC36410HRk = this.A0J) != null) {
                    int iIntValue = numValueOf.intValue();
                    AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iIntValue);
                    interfaceC36410HRk.A8U(iIntValue, "word_effect", String.valueOf(c186288pk != null));
                }
                C186378pt c186378pt = (C186378pt) c5w2.B09(C5W8.A00);
                String str6 = c186378pt != null ? c186378pt.A01 : null;
                MailboxSDK$SendTextMessageOptionalParams mailboxSDK$SendTextMessageOptionalParams = new MailboxSDK$SendTextMessageOptionalParams();
                CharSequence charSequence = c5w2.A02;
                mailboxSDK$SendTextMessageOptionalParams.mentions = charSequence != null ? ((C81N) this.A06.A00.get()).A00(threadKey, charSequence) : null;
                mailboxSDK$SendTextMessageOptionalParams.reply = mailboxSDK$ReplyA00;
                mailboxSDK$SendTextMessageOptionalParams.senderId = Long.valueOf(Long.parseLong(((FbUserSessionImpl) fbUserSession).A02));
                C131036Em c131036Em = (C131036Em) c5w2.B09(C5WK.A00);
                mailboxSDK$SendTextMessageOptionalParams.powerUpStyle = (c131036Em == null || (enumC113145Sj = c131036Em.A01) == null) ? null : Integer.valueOf(enumC113145Sj.serverConstant);
                if (c186288pk != null && (list = (List) c186288pk.A00) != null && !list.isEmpty()) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        C7JL c7jl = (C7JL) obj;
                        if (i != 0) {
                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0k2.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        }
                        sbA0k.append(c7jl.A01);
                        sbA0k2.append(c7jl.A00);
                        i = i2;
                    }
                    mailboxSDK$SendTextMessageOptionalParams.magicWords = new MailboxSDK$MagicWords(sbA0k.toString(), sbA0k2.toString());
                }
                final C03G c03g = new C03G();
                this.A07.A00.get();
                MailboxSDK$MentionsParams mailboxSDK$MentionsParams = mailboxSDK$SendTextMessageOptionalParams.mentions;
                String str7 = mailboxSDK$MentionsParams != null ? mailboxSDK$MentionsParams.mentionTypes : null;
                final boolean z4 = false;
                if (str7 != null) {
                    List listA0w = C18O.A0w(str7, ", ", 0);
                    Set setA0G = AbstractC061004r.A0G(new String[]{C81H.A00(threadKey, EnumC134246Ry.A03).toString(), C81H.A00(threadKey, EnumC134246Ry.A04).toString()});
                    if (!(listA0w instanceof Collection) || !listA0w.isEmpty()) {
                        Iterator it = listA0w.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (setA0G.contains(it.next())) {
                                    z4 = true;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                }
                boolean zA1G = threadKey.A1G();
                if (zA1G || threadKey.A13() || z4) {
                    c03g.element = C18O.A0e();
                }
                if (zA1G) {
                    C169307vj c169307vj = (C169307vj) C273418w.A0D(this.A02);
                    String str8 = (String) c03g.element;
                    c169307vj.A01(interfaceC164647mX, str8 != null ? AbstractC10760Rg.A0Z("biz_ai_agent_", str8) : null);
                }
                SubsequentSendMetadata subsequentSendMetadata = (SubsequentSendMetadata) c5w2.B09(C81B.A00);
                if (subsequentSendMetadata != null && subsequentSendMetadata.A00) {
                    z2 = true;
                }
                if (threadKey.A15() && z4) {
                    C5WS c5ws = C5WS.A00;
                    String string = ((C2JA) C273418w.A0D(this.A01)).A01.toString();
                    MetaAiE2eeEntrypointMetadata metaAiE2eeEntrypointMetadata = (MetaAiE2eeEntrypointMetadata) c5w2.B09(C7e1.A00);
                    interfaceC164647mXA6k = c5w2.A6k(c5ws, new C154437Jg(string, metaAiE2eeEntrypointMetadata != null ? metaAiE2eeEntrypointMetadata.A00 : null, z2));
                } else {
                    interfaceC164647mXA6k = c5w2;
                }
                mailboxSDK$SendTextMessageOptionalParams.readonlyMetadata = ((C5WG) this.A0C.A00.get()).A01(interfaceC164647mXA6k);
                mailboxSDK$SendTextMessageOptionalParams.dataclassParams = ((C5W4) this.A08.A00.get()).A00(fbUserSession, threadKey, this.A0K, interfaceC164647mX, (String) c03g.element, this.A0N);
                mailboxSDK$SendTextMessageOptionalParams.blockedByOtids = c5w2.A0B;
                C2M9 c2m9 = threadKey.A06;
                String string2 = c2m9 != null ? c2m9.toString() : null;
                mailboxSDK$SendTextMessageOptionalParams.threadType = string2;
                if (C24750yX.areEqual(string2, "ONE_TO_ONE")) {
                    j = threadKey.A02;
                } else {
                    if (C24750yX.areEqual(mailboxSDK$SendTextMessageOptionalParams.threadType, "GROUP")) {
                        j = threadKey.A04;
                    }
                    C18960nH.A0F("SdkTextMessageSendBinder", AbstractC10760Rg.A0W("Executing sendTextMessageWithThreadIdentifier for localDataId: ", jA00));
                    if (fBFOAMessagingSendToSentLoggerA00 != null) {
                        fBFOAMessagingSendToSentLoggerA00.onLogSDKApi("sendTextMessageWithThreadIdentifier");
                        fBFOAMessagingSendToSentLoggerA00.onLogClientTriggerMailboxSdk();
                    }
                    c5QkA0T = ((C877146l) this.A05.A00.get()).A0T(loggingOptionA002, mailboxSDK$SendTextMessageOptionalParams, ((C112785Qg) this.A09.A00.get()).A01(threadKey), c5w2.A03);
                    final Integer num = numValueOf;
                    final String str9 = str6;
                    final long j2 = jA00;
                    final boolean z5 = z2;
                    c187738sR = new MailboxCallback() { // from class: X.81Q
                        @Override // com.facebook.msys.mca.MailboxCallback
                        public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                            C126985yd c126985yd = (C126985yd) obj2;
                            C24750yX.A0G(c126985yd, 0);
                            String str10 = c126985yd.A00;
                            if (str10 != null) {
                                C148526w9 c148526w9 = this;
                                C0M4 c0m42 = c148526w9.A0E.A00;
                                c0m42.get();
                                c0m42.get();
                                InterfaceC164647mX interfaceC164647mX2 = interfaceC164647mX;
                                ThreadKey threadKey2 = threadKey;
                                EnumC198429Yx enumC198429YxA01 = C81T.A01(interfaceC164647mX2, threadKey2.A13());
                                c148526w9.A0B.A00.get();
                                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX2;
                                AiBotMessageQPLLogMetadata aiBotMessageQPLLogMetadata = (AiBotMessageQPLLogMetadata) abstractC187088rA.B09(C81C.A00);
                                boolean z6 = aiBotMessageQPLLogMetadata != null ? aiBotMessageQPLLogMetadata.A00 : false;
                                C141616ju c141616ju = c148526w9.A0H;
                                if (c141616ju != null) {
                                    String str11 = str9;
                                    String strA00 = C81U.A00(C0RG.A00);
                                    boolean z7 = z4;
                                    C51R c51r2 = c51r;
                                    c141616ju.A07(threadKey2, str10, str11, strA00, c51r2 != null ? c51r2.name() : null, (String) c03g.element, String.valueOf(enumC198429YxA01), z7, z5, z6);
                                }
                                String str12 = abstractC187088rA.A0A;
                                if (str12 != null) {
                                    InterfaceC22039Aeb interfaceC22039Aeb = c148526w9.A0I;
                                    List listSingletonList = Collections.singletonList(str10);
                                    C24750yX.A0C(listSingletonList);
                                    interfaceC22039Aeb.CgG(str12, listSingletonList);
                                }
                                Integer num2 = num;
                                if (num2 != null) {
                                    int iIntValue2 = num2.intValue();
                                    InterfaceC36410HRk interfaceC36410HRk3 = c148526w9.A0J;
                                    if (interfaceC36410HRk3 != null) {
                                        AbstractC113835Vp.A00(interfaceC36410HRk3, "SEND_MESSAGE_API_END", iIntValue2);
                                    }
                                    C18960nH.A0F("SdkTextMessageSendBinder", AbstractC10760Rg.A0W("Return from sendTextMessageWithThreadIdentifier for localDataId: ", j2));
                                }
                            }
                        }
                    };
                }
                mailboxSDK$SendTextMessageOptionalParams.threadFbid = String.valueOf(j);
                C18960nH.A0F("SdkTextMessageSendBinder", AbstractC10760Rg.A0W("Executing sendTextMessageWithThreadIdentifier for localDataId: ", jA00));
                if (fBFOAMessagingSendToSentLoggerA00 != null) {
                }
                c5QkA0T = ((C877146l) this.A05.A00.get()).A0T(loggingOptionA002, mailboxSDK$SendTextMessageOptionalParams, ((C112785Qg) this.A09.A00.get()).A01(threadKey), c5w2.A03);
                final Integer num2 = numValueOf;
                final String str92 = str6;
                final long j22 = jA00;
                final boolean z52 = z2;
                c187738sR = new MailboxCallback() { // from class: X.81Q
                    @Override // com.facebook.msys.mca.MailboxCallback
                    public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                        C126985yd c126985yd = (C126985yd) obj2;
                        C24750yX.A0G(c126985yd, 0);
                        String str10 = c126985yd.A00;
                        if (str10 != null) {
                            C148526w9 c148526w9 = this;
                            C0M4 c0m42 = c148526w9.A0E.A00;
                            c0m42.get();
                            c0m42.get();
                            InterfaceC164647mX interfaceC164647mX2 = interfaceC164647mX;
                            ThreadKey threadKey2 = threadKey;
                            EnumC198429Yx enumC198429YxA01 = C81T.A01(interfaceC164647mX2, threadKey2.A13());
                            c148526w9.A0B.A00.get();
                            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX2;
                            AiBotMessageQPLLogMetadata aiBotMessageQPLLogMetadata = (AiBotMessageQPLLogMetadata) abstractC187088rA.B09(C81C.A00);
                            boolean z6 = aiBotMessageQPLLogMetadata != null ? aiBotMessageQPLLogMetadata.A00 : false;
                            C141616ju c141616ju = c148526w9.A0H;
                            if (c141616ju != null) {
                                String str11 = str92;
                                String strA00 = C81U.A00(C0RG.A00);
                                boolean z7 = z4;
                                C51R c51r2 = c51r;
                                c141616ju.A07(threadKey2, str10, str11, strA00, c51r2 != null ? c51r2.name() : null, (String) c03g.element, String.valueOf(enumC198429YxA01), z7, z52, z6);
                            }
                            String str12 = abstractC187088rA.A0A;
                            if (str12 != null) {
                                InterfaceC22039Aeb interfaceC22039Aeb = c148526w9.A0I;
                                List listSingletonList = Collections.singletonList(str10);
                                C24750yX.A0C(listSingletonList);
                                interfaceC22039Aeb.CgG(str12, listSingletonList);
                            }
                            Integer num22 = num2;
                            if (num22 != null) {
                                int iIntValue2 = num22.intValue();
                                InterfaceC36410HRk interfaceC36410HRk3 = c148526w9.A0J;
                                if (interfaceC36410HRk3 != null) {
                                    AbstractC113835Vp.A00(interfaceC36410HRk3, "SEND_MESSAGE_API_END", iIntValue2);
                                }
                                C18960nH.A0F("SdkTextMessageSendBinder", AbstractC10760Rg.A0W("Return from sendTextMessageWithThreadIdentifier for localDataId: ", j22));
                            }
                        }
                    }
                };
            }
            c5QkA0T.A00(c187738sR);
        }
        numValueOf = null;
        fBFOAMessagingSendToSentLoggerA00 = null;
        C0M4 c0m42 = this.A03.A00;
        iA00 = A00((C6DU) c0m42.get(), c5w2);
        String str52 = c5w2.A09;
        if (iA00 == 0) {
        }
        c5QkA0T.A00(c187738sR);
    }
}
