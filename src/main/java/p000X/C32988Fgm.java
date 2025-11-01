package p000X;

import android.content.Intent;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger;
import com.facebook.messaging.analytics.reliability.AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo;
import com.facebook.messaging.bugreporter.send.SendFailuresDataRecorder$SendFailureData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fgm */
/* loaded from: classes7.dex */
public final class C32988Fgm {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public AggregatedReliabilityLogger A03;
    public C1OF A04;
    public C101144ns A05;
    public C2A7 A06;
    public C868442g A07;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v117 */
    /* JADX WARN: Type inference failed for: r0v118 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.4JC] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.GE5] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(FQP fqp, boolean z) throws Throwable {
        List list;
        ?? size;
        ?? r0;
        AggregatedReliabilityLogger aggregatedReliabilityLogger;
        String str;
        ObjectOutputStream objectOutputStream;
        Message message = fqp.failedMessage;
        FbUserSession fbUserSession = this.A00;
        C34096G4s c34096G4s = (C34096G4s) C1C7.A04(fbUserSession, 100393);
        C24750yX.A0G(message, 0);
        List list2 = c34096G4s.A05;
        C24750yX.A0F(list2);
        SendFailuresDataRecorder$SendFailureData sendFailuresDataRecorder$SendFailureData = new SendFailuresDataRecorder$SendFailureData();
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        sendFailuresDataRecorder$SendFailureData.threadKey = AbstractC93734aB.A14(threadKey);
        String str2 = message.A1q;
        String str3 = str2;
        if (str2 == null) {
            str3 = "";
        }
        sendFailuresDataRecorder$SendFailureData.offlineThreadingId = str3;
        sendFailuresDataRecorder$SendFailureData.sendChannel = message.A03().toString();
        SendError sendErrorA08 = message.A08();
        C24750yX.A0C(sendErrorA08);
        C5QL c5ql = sendErrorA08.A02;
        sendFailuresDataRecorder$SendFailureData.errorType = c5ql.serializedString;
        sendFailuresDataRecorder$SendFailureData.errorNumber = sendErrorA08.A00;
        sendFailuresDataRecorder$SendFailureData.errorDetail = sendErrorA08.A03;
        sendFailuresDataRecorder$SendFailureData.errorMessage = sendErrorA08.A06;
        sendFailuresDataRecorder$SendFailureData.originalException = sendErrorA08.A07;
        sendFailuresDataRecorder$SendFailureData.errorTimestamp = sendErrorA08.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list2.add(sendFailuresDataRecorder$SendFailureData);
        long jA00 = C273418w.A00(c34096G4s.A01) - 86400000;
        while (true) {
            list = c34096G4s.A05;
            C24750yX.A0F(list);
            if (list.isEmpty() || ((SendFailuresDataRecorder$SendFailureData) list.get(0)).errorTimestamp >= jA00) {
                break;
            } else {
                list.remove(0);
            }
        }
        while (true) {
            size = list.size();
            r0 = 50;
            if (size <= 50) {
                break;
            } else {
                list.remove(0);
            }
        }
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream.writeObject(c34096G4s.A05);
                        objectOutputStream.flush();
                        byte[] bArrEncode = Base64.encode(byteArrayOutputStream.toByteArray(), 0);
                        C24750yX.A0C(bArrEncode);
                        String str4 = new String(bArrEncode, AnonymousClass062.A05);
                        GE5 ge5 = c34096G4s.A04;
                        C101534oV c101534oV = C34096G4s.A06;
                        ge5.A03(c101534oV, str4);
                        objectOutputStream.close();
                        r0 = c101534oV;
                        size = ge5;
                    } catch (IOException unused) {
                        objectOutputStream2 = objectOutputStream;
                        GE5 ge52 = c34096G4s.A04;
                        C101534oV c101534oV2 = C34096G4s.A06;
                        ge52.A02(c101534oV2);
                        if (objectOutputStream2 != null) {
                            objectOutputStream2.close();
                            r0 = c101534oV2;
                            size = ge52;
                        }
                        if (z) {
                        }
                        aggregatedReliabilityLogger = this.A03;
                        synchronized (aggregatedReliabilityLogger) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            objectOutputStream.close();
                            throw th;
                        } catch (IOException unused2) {
                            c34096G4s.A04.A02(C34096G4s.A06);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream2 == null) {
                        throw th;
                    }
                }
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
            size.A02(r0);
        }
        if (z || c5ql.shouldNotBeRetried) {
            aggregatedReliabilityLogger = this.A03;
            synchronized (aggregatedReliabilityLogger) {
                C104134tx c104134tx = aggregatedReliabilityLogger.A04;
                synchronized (c104134tx) {
                    if (C104134tx.A03(c104134tx)) {
                        C0CO.A02(c104134tx.A00);
                        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo = (AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo) c104134tx.A00.get(str2);
                        if (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo != null) {
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.outcome = c5ql.shouldNotBeRetried ? Fhs.A00(C0RG.A0Y) : Fhs.A00(C0RG.A0N);
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo.numOfFailure++;
                            C104134tx.A02(c104134tx);
                        }
                    }
                }
                ELR elr = aggregatedReliabilityLogger.A05.A00;
                C0CO.A02(str2);
                elr.A02(str2);
                if (AggregatedReliabilityLogger.A02(aggregatedReliabilityLogger)) {
                    LinkedHashMap linkedHashMap = aggregatedReliabilityLogger.A00;
                    Preconditions.checkNotNull(linkedHashMap);
                    AggregatedReliabilityLogger.ReliabilityInfo reliabilityInfo = (AggregatedReliabilityLogger.ReliabilityInfo) linkedHashMap.get(str2);
                    if (reliabilityInfo == null) {
                        C18N.A0I(aggregatedReliabilityLogger.A03).DBI("no_send_attempt_on_failure", AbstractC10760Rg.A0Z("No previous send attempt for msg with offline threading id ", str2));
                    } else {
                        reliabilityInfo.timeSinceFirstSendAttempt = aggregatedReliabilityLogger.A02.now() - reliabilityInfo.sendAttemptTimestamp;
                        reliabilityInfo.outcome = c5ql.shouldNotBeRetried ? AggregatedReliabilityLogger.ReliabilityInfo.Outcome.FAILURE_PERMANENT : AggregatedReliabilityLogger.ReliabilityInfo.Outcome.FAILURE_RETRYABLE;
                        AggregatedReliabilityLogger.A00(aggregatedReliabilityLogger);
                    }
                }
            }
            if (threadKey.A1Q()) {
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C33824FwL) this.A02.get()).A00), "ls_montage_post_failure");
                if (c62112rgA0A.isSampled()) {
                    ERH erh = new ERH();
                    ERI eri = new ERI();
                    erh.A03("sent_to_montage", true);
                    C17700kr c17700kr = C17700kr.A00;
                    erh.A08("recipient_ids", c17700kr);
                    erh.A08("background_color", c17700kr);
                    erh.A08("composition_info", c17700kr);
                    ImmutableMap immutableMap = message.A1B;
                    String strA1A = AbstractC165607oQ.A1A(immutableMap, "composition_session_id");
                    String str5 = "";
                    if (strA1A == null) {
                        strA1A = "";
                    }
                    String strA1A2 = AbstractC165607oQ.A1A(immutableMap, "entry_point");
                    if (strA1A2 == null) {
                        strA1A2 = "";
                    }
                    ParticipantInfo participantInfo = message.A0L;
                    if (participantInfo != null && (str = participantInfo.A0G.f3830id) != null) {
                        str5 = str;
                    }
                    eri.A07("bucket_id", str5);
                    int iOrdinal = fqp.failedMessage.A08().A02.ordinal();
                    if (iOrdinal != 3) {
                        int i = iOrdinal == 4 ? 7 : 999;
                        AbstractC165607oQ.A1I(eri, "error_reason", i);
                        eri.A07("composition_session_id", strA1A);
                        int iA00 = 999;
                        try {
                            iA00 = GR0.A00(C6HV.valueOf(strA1A2));
                        } catch (IllegalArgumentException unused5) {
                        }
                        AbstractC165607oQ.A1I(eri, "post_entry_point", iA00);
                        ImmutableList immutableList = message.A18;
                        int i2 = 0;
                        if (!immutableList.isEmpty()) {
                            int iOrdinal2 = AbstractC93734aB.A0r(immutableList, 0).A0R.ordinal();
                            if (iOrdinal2 == 0) {
                                i2 = 1;
                            } else if (iOrdinal2 == 1) {
                                i2 = 2;
                            } else if (iOrdinal2 == 10) {
                                i2 = 3;
                            }
                        }
                        AbstractC165607oQ.A1I(eri, TraceFieldType.ContentType, i2);
                        int i3 = 999;
                        if (!immutableList.isEmpty()) {
                            int iOrdinal3 = AbstractC93734aB.A0r(immutableList, 0).A0Z.A01.ordinal();
                            if (iOrdinal3 == 2) {
                                i3 = 2;
                            } else if (iOrdinal3 == 3) {
                                i3 = 3;
                            } else if (iOrdinal3 == 1) {
                                i3 = 1;
                            } else if (iOrdinal3 == 0) {
                                i3 = 0;
                            }
                        }
                        AbstractC165607oQ.A1I(eri, "message_source", i3);
                        c62112rgA0A.A7h(erh, "media");
                        c62112rgA0A.A7h(eri, "story");
                        c62112rgA0A.Beo();
                    }
                }
            }
            if (!this.A07.A02(fbUserSession, threadKey)) {
                if (c5ql == C5QL.VULNERABLE_MESSAGE_FAILURE || c5ql.shouldNotBeRetried) {
                    this.A04.A0G(message, "PostSendMessageManager");
                } else {
                    C1OF c1of = this.A04;
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.setAction("com.facebook.orca.ACTION_SEND_FAIL_RETRY");
                    intentA03.putExtra("thread_key", threadKey);
                    intentA03.putExtra("offline_threading_id", str2);
                    SentShareAttachment sentShareAttachment = message.A0S;
                    if (sentShareAttachment != null) {
                        boolean z2 = sentShareAttachment.A03 != null;
                        intentA03.putExtra("is_sent_payment_message", z2);
                        intentA03.putExtra("calling_class", "PostSendMessageManager");
                        C1OF.A02(intentA03, c1of);
                    }
                }
            }
            try {
                ((C32938FfV) C1C7.A04(fbUserSession, 100384)).A04.A0Q(message);
                this.A05.A03.A0a(fqp.failedMessage, false);
            } catch (Exception e) {
                C18N.A0I(this.A01).softReport("save_send_failed", StringFormatUtil.formatStrLocaleSafe("Unable to save message send failure to local db. message id: %s", message.A1f), e);
            }
            this.A04.A09(fbUserSession, threadKey, "PostSendMessageManager");
        }
    }

    public void A01(NewMessageResult newMessageResult) {
        ThreadKey threadKey;
        C101054ni c101054ni;
        ThreadSummary threadSummaryA0D;
        NewMessageResult newMessageResult2 = newMessageResult;
        ThreadKey threadKey2 = newMessageResult.A01.A0V;
        C06D.A02(threadKey2);
        try {
            C32938FfV c32938FfV = (C32938FfV) C1C7.A04(this.A00, 100384);
            Message message = newMessageResult.A01;
            MessagesCollection messagesCollection = newMessageResult.A02;
            if (message != null && messagesCollection != null && (threadKey = message.A0V) != null && (threadSummaryA0D = (c101054ni = c32938FfV.A03).A0D(threadKey)) != null) {
                if (!c32938FfV.A06.A01(messagesCollection, c101054ni.A0C(threadSummaryA0D, 5))) {
                    C5QF c5qfA0k = ECF.A0k(message);
                    c5qfA0k.A2C = true;
                    newMessageResult2 = new NewMessageResult(newMessageResult.freshness, AbstractC93734aB.A0g(c5qfA0k), messagesCollection, newMessageResult.A03, newMessageResult.clientTimeMs);
                }
            }
            C100654n3 c100654n3 = c32938FfV.A04;
            C34041G1k c34041G1k = C34041G1k.A02;
            NewMessageResult newMessageResultA0O = c100654n3.A0O(newMessageResult2, c34041G1k, -1L, true);
            if (newMessageResultA0O != null) {
                Message message2 = newMessageResultA0O.A01;
                MessagesCollection messagesCollection2 = newMessageResultA0O.A02;
                ThreadSummary threadSummary = newMessageResultA0O.A03;
                if (message2 != null) {
                    this.A05.A03.A0Z(message2, messagesCollection2, c34041G1k, -1L);
                }
                if (threadSummary != null) {
                    this.A05.A03.A0d(threadSummary);
                }
                if (message2 == null) {
                    this.A04.A09(this.A00, threadKey2, "PostSendMessageManager");
                    return;
                }
                EnumC114065Wr enumC114065Wr = EnumC114065Wr.MESSAGE_SENT;
                if (C2A7.A0c(message2)) {
                    enumC114065Wr = EnumC114065Wr.STICKER_SENT;
                }
                C1OF c1of = this.A04;
                c1of.A08(C1OF.A01(enumC114065Wr, message2.A1f), this.A00, threadKey2, "PostSendMessageManager");
                c1of.A0H(message2, "PostSendMessageManager");
            }
        } catch (Exception e) {
            C18N.A0I(this.A01).softReport("save_send_failed", "Unable to save message send", e);
            this.A04.A09(this.A00, threadKey2, "PostSendMessageManager");
        }
    }
}
