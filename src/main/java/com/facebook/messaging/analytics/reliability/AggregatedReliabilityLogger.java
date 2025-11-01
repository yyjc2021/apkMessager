package com.facebook.messaging.analytics.reliability;

import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC104154tz;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0CO;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C104134tx;
import p000X.C104144ty;
import p000X.C104194u3;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C1Vd;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C28471Ev;
import p000X.C2M9;
import p000X.C2R7;
import p000X.C35291fi;
import p000X.C48c;
import p000X.C7CL;
import p000X.C7W3;
import p000X.C82883ss;
import p000X.ELR;
import p000X.Fhs;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC90164Io;
import p000X.MDo;

/* loaded from: classes4.dex */
public class AggregatedReliabilityLogger {
    public static final C28051Cd A08 = (C28051Cd) C1DM.A2X.A06("reliability_serialized");
    public LinkedHashMap A00;
    public final C35291fi A01;
    public final InterfaceC17960lN A02;
    public final C0M4 A03;
    public final C104134tx A04;
    public final C104144ty A05;
    public final C82883ss A06;
    public final FbSharedPreferences A07;

    /* loaded from: classes7.dex */
    public class ReliabilityInfo implements Serializable {
        public static final long serialVersionUID = -7196522877148772764L;
        public final String messageType;
        public final long sendAttemptTimestamp;
        public final String threadKeyFbId;
        public final String threadType;
        public int mqttAttempts = 0;
        public int graphAttempts = 0;
        public long timeSinceFirstSendAttempt = -1;
        public Outcome outcome = Outcome.UNKNOWN;

        public enum Outcome {
            UNKNOWN("u"),
            SUCCESS_MQTT("m"),
            SUCCESS_GRAPH("g"),
            FAILURE_RETRYABLE("f"),
            FAILURE_PERMANENT(MDo.__redex_internal_original_name);

            public final String rawValue;

            Outcome(String str) {
                this.rawValue = str;
            }
        }

        public ReliabilityInfo(long j, String str, String str2, String str3) {
            this.sendAttemptTimestamp = j;
            this.messageType = str;
            this.threadType = str2;
            this.threadKeyFbId = str3;
        }
    }

    public AggregatedReliabilityLogger() {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C82883ss c82883ss = (C82883ss) C272118f.A01(32873);
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C271818c c271818c = new C271818c(65727);
        C104134tx c104134tx = (C104134tx) C272118f.A01(49410);
        C104144ty c104144ty = (C104144ty) AbstractC272018e.A05(49411);
        this.A00 = null;
        this.A02 = interfaceC17960lN;
        this.A06 = c82883ss;
        this.A01 = c35291fi;
        this.A07 = fbSharedPreferences;
        this.A03 = c271818c;
        this.A04 = c104134tx;
        this.A05 = c104144ty;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger) */
    public static synchronized void A00(AggregatedReliabilityLogger aggregatedReliabilityLogger) {
        synchronized (aggregatedReliabilityLogger) {
            try {
                A03(aggregatedReliabilityLogger);
                A01(aggregatedReliabilityLogger);
            } catch (Exception unused) {
                C18N.A0I(aggregatedReliabilityLogger.A03).DBI("reliability_logger_on_reliability_cata_changed_fail", "Failed to update aggregated reliability data");
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger) */
    public static synchronized void A01(AggregatedReliabilityLogger aggregatedReliabilityLogger) {
        synchronized (aggregatedReliabilityLogger) {
            if (aggregatedReliabilityLogger.A00 != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(aggregatedReliabilityLogger.A00);
                    objectOutputStream.flush();
                    String str = new String(Base64.encode(byteArrayOutputStream.toByteArray(), 0));
                    objectOutputStream.close();
                    C48c c48cEdit = aggregatedReliabilityLogger.A07.edit();
                    c48cEdit.CkF(A08, str);
                    c48cEdit.commit();
                } catch (IOException e) {
                    C18N.A0I(aggregatedReliabilityLogger.A03).softReport("reliabilities_serialization_failed", e);
                    C48c c48cEdit2 = aggregatedReliabilityLogger.A07.edit();
                    c48cEdit2.Co4(A08);
                    c48cEdit2.commit();
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger) */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean A02(AggregatedReliabilityLogger aggregatedReliabilityLogger) {
        LinkedHashMap linkedHashMapA10;
        boolean z;
        synchronized (aggregatedReliabilityLogger) {
            if (aggregatedReliabilityLogger.A00 == null) {
                FbSharedPreferences fbSharedPreferences = aggregatedReliabilityLogger.A07;
                C28051Cd c28051Cd = A08;
                String strBGI = fbSharedPreferences.BGI(c28051Cd, null);
                if (strBGI == null) {
                    linkedHashMapA10 = new LinkedHashMap();
                } else {
                    try {
                        linkedHashMapA10 = (LinkedHashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(strBGI, 0))).readObject();
                    } catch (Exception e) {
                        C18N.A0I(aggregatedReliabilityLogger.A03).softReport("bad_reliabilities_deserialization", e);
                        AbstractC93754aD.A1G(fbSharedPreferences, c28051Cd);
                        linkedHashMapA10 = C18N.A10();
                    }
                }
                aggregatedReliabilityLogger.A00 = linkedHashMapA10;
                z = linkedHashMapA10 != null;
            }
        }
        return z;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r16v0 com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger) */
    public static synchronized boolean A03(AggregatedReliabilityLogger aggregatedReliabilityLogger) {
        String string;
        synchronized (aggregatedReliabilityLogger) {
            if (A02(aggregatedReliabilityLogger)) {
                LinkedHashMap linkedHashMap = aggregatedReliabilityLogger.A00;
                if (linkedHashMap == null) {
                    Preconditions.checkNotNull(linkedHashMap);
                    throw C0RU.createAndThrow();
                }
                if (!linkedHashMap.isEmpty()) {
                    try {
                        LinkedHashMap linkedHashMap2 = aggregatedReliabilityLogger.A00;
                        Preconditions.checkNotNull(linkedHashMap2);
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMap2);
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        ReliabilityInfo reliabilityInfo = (ReliabilityInfo) entryA13.getValue();
                        long size = aggregatedReliabilityLogger.A00.size();
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        C28471Ev c28471Ev = C7W3.A00;
                        if (size >= C1Vd.A00(c28471Ev, interfaceC90164IoA08, 500) || reliabilityInfo.sendAttemptTimestamp <= aggregatedReliabilityLogger.A02.now() - (((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591897296371969L, 21600L) * 1000)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            while (true) {
                                if (aggregatedReliabilityLogger.A00.size() <= C1Vd.A00(c28471Ev, C1CO.A08(), 500) && ReliabilityInfo.Outcome.UNKNOWN.equals(reliabilityInfo.outcome) && reliabilityInfo.sendAttemptTimestamp >= aggregatedReliabilityLogger.A02.now() - (((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591897296306432L, 10800L) * 1000)) {
                                    break;
                                }
                                String strA0j = AnonymousClass001.A0j(entryA13);
                                if (sbA0k.length() > 0) {
                                    sbA0k.append(',');
                                }
                                sbA0k.append(strA0j);
                                sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                                sbA0k.append(reliabilityInfo.messageType);
                                sbA0k.append(":");
                                sbA0k.append(reliabilityInfo.mqttAttempts);
                                sbA0k.append(":");
                                sbA0k.append(reliabilityInfo.graphAttempts);
                                sbA0k.append(":");
                                ReliabilityInfo.Outcome outcome = reliabilityInfo.outcome;
                                sbA0k.append((outcome == ReliabilityInfo.Outcome.FAILURE_PERMANENT || outcome == ReliabilityInfo.Outcome.FAILURE_RETRYABLE || outcome == ReliabilityInfo.Outcome.UNKNOWN) ? reliabilityInfo.sendAttemptTimestamp : reliabilityInfo.timeSinceFirstSendAttempt);
                                sbA0k.append(":");
                                sbA0k.append(outcome == null ? ReliabilityInfo.Outcome.UNKNOWN : outcome.rawValue);
                                sbA0k.append(":");
                                sbA0k.append(reliabilityInfo.threadType);
                                sbA0k.append(":");
                                sbA0k.append("r_");
                                String str = reliabilityInfo.threadKeyFbId;
                                if (str == null) {
                                    str = ConstantsKt.CAMERA_ID_FRONT;
                                }
                                sbA0k.append(str);
                                itA10.remove();
                                if (!itA10.hasNext()) {
                                    break;
                                }
                                entryA13 = AnonymousClass001.A13(itA10);
                                reliabilityInfo = (ReliabilityInfo) entryA13.getValue();
                            }
                            string = sbA0k.toString();
                        } else {
                            string = null;
                        }
                        if (!AbstractC29281Ij.A09(string)) {
                            C2R7 c2r7 = new C2R7("msg_reliability");
                            c2r7.A0E("reliabilities_map", string);
                            C35291fi c35291fi = aggregatedReliabilityLogger.A01;
                            if (C7CL.A00 == null) {
                                synchronized (C7CL.class) {
                                    if (C7CL.A00 == null) {
                                        C7CL.A00 = new C7CL(c35291fi);
                                    }
                                }
                            }
                            C7CL.A00.A03(c2r7);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return false;
        }
    }

    public static boolean A04(ThreadKey threadKey) {
        if (threadKey != null) {
            return ThreadKey.A0q(threadKey) || threadKey.A1L() || threadKey.A1P();
        }
        return false;
    }

    public synchronized void A05(FbUserSession fbUserSession, Message message, Integer num) {
        C104134tx c104134tx = this.A04;
        synchronized (c104134tx) {
            if (C104134tx.A03(c104134tx) && C104134tx.A05(message)) {
                Set set = c104134tx.A05;
                String str = message.A1q;
                if (!set.contains(str)) {
                    AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T = AbstractC93754aD.A0T(c104134tx, str);
                    if (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T == null) {
                        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T = C104134tx.A00(fbUserSession, c104134tx, message);
                        if (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T != null) {
                            c104134tx.A00.put(str, aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T);
                        }
                    }
                    if (C104134tx.A04(message)) {
                        ImmutableList immutableList = message.A18;
                        if (AbstractC93734aB.A0r(immutableList, 0).A0U != null) {
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.mediaDurationMs = AbstractC93734aB.A0r(immutableList, 0).A08;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.downsizedHeight = AbstractC93734aB.A0r(immutableList, 0).A0U.A01;
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.downsizedWidth = AbstractC93734aB.A0r(immutableList, 0).A0U.A02;
                        }
                    }
                    if (num == C0RG.A00) {
                        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.mqttAttempts++;
                    } else {
                        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.graphAttempts++;
                    }
                    C104134tx.A02(c104134tx);
                }
            }
        }
        if (A02(this)) {
            ThreadKey threadKey = message.A0V;
            if (A04(threadKey)) {
                LinkedHashMap linkedHashMap = this.A00;
                Preconditions.checkNotNull(linkedHashMap);
                String str2 = message.A1q;
                ReliabilityInfo reliabilityInfo = (ReliabilityInfo) linkedHashMap.get(str2);
                if (reliabilityInfo == null) {
                    Preconditions.checkNotNull(threadKey);
                    reliabilityInfo = new ReliabilityInfo(this.A02.now(), this.A06.A01(fbUserSession, message), threadKey.A1L() ? "g" : "c", C18O.A0g(threadKey));
                    this.A00.put(str2, reliabilityInfo);
                }
                if (num == C0RG.A00) {
                    reliabilityInfo.mqttAttempts++;
                } else {
                    reliabilityInfo.graphAttempts++;
                }
                A00(this);
            }
        }
    }

    public synchronized void A06(Message message, Integer num, long j) {
        A07(message, num, null, null, null, 0, j);
    }

    public synchronized void A07(Message message, Integer num, String str, String str2, String str3, int i, long j) {
        C104144ty c104144ty = this.A05;
        C104144ty.A04 = str3;
        ELR elr = c104144ty.A00;
        String str4 = message.A1q;
        C0CO.A02(str4);
        C104194u3 c104194u3 = (C104194u3) elr.A03(str4, str, i, j, C18O.A1W(num, C0RG.A00));
        if (c104194u3 != null && !elr.A06()) {
            int iA00 = C1Vd.A00(AbstractC104154tz.A01, c104144ty.A03, 10);
            int i2 = c104194u3.A02;
            Integer num2 = new Integer[]{Integer.valueOf(iA00)}[0];
            if (i2 < (num.compareTo(num2) > 0 ? num2 : 10).intValue()) {
                c104194u3.A02++;
                ThreadKey threadKey = message.A0V;
                C0CO.A02(threadKey);
                String string = Long.toString(threadKey.A0w());
                C0CO.A02(str4);
                C2M9 c2m9 = threadKey.A06;
                C0CO.A02(c2m9);
                String lowerCase = c2m9.toString().toLowerCase(Locale.US);
                String string2 = message.A1B.toString();
                C2R7 c2r7 = new C2R7(AbstractC36434HSp.A00(345));
                c2r7.A0E("thread_key", string);
                c2r7.A0E("thread_type", lowerCase);
                c2r7.A0E(TraceFieldType.MsgType, c104194u3.A00);
                c2r7.A0E("offline_threading_key", str4);
                c2r7.A0D("latency", AbstractC93734aB.A07(c104144ty.A01.now() - c104194u3.A07));
                c2r7.A0C("has_failed", 0);
                c2r7.A0E("error_type", "");
                c2r7.A0E("error_detail", str2);
                c2r7.A0C(TraceFieldType.ErrorCode, i);
                c2r7.A0E("error_msg", str);
                c2r7.A0E("exception", str3);
                c2r7.A0D("attempt_id", c104194u3.A06);
                c2r7.A0E("client_tags", string2);
                elr.A04(c2r7, c104194u3);
            }
        }
    }

    public synchronized void A08(ThreadKey threadKey, Integer num, String str) {
        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T;
        C104134tx c104134tx = this.A04;
        synchronized (c104134tx) {
            if (C104134tx.A03(c104134tx) && (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T = AbstractC93754aD.A0T(c104134tx, str)) != null) {
                if (num == C0RG.A00) {
                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.outcome = Fhs.A00(C0RG.A01);
                } else if (num == C0RG.A01) {
                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.outcome = Fhs.A00(C0RG.A0C);
                }
                c104134tx.A00.remove(str);
                C104134tx.A02(c104134tx);
            }
        }
        this.A05.A00.A02(str);
        if (A02(this) && (threadKey == null || A04(threadKey))) {
            LinkedHashMap linkedHashMap = this.A00;
            Preconditions.checkNotNull(linkedHashMap);
            ReliabilityInfo reliabilityInfo = (ReliabilityInfo) linkedHashMap.get(str);
            if (reliabilityInfo != null) {
                if (reliabilityInfo.graphAttempts + reliabilityInfo.mqttAttempts == 1) {
                    this.A00.remove(str);
                } else {
                    reliabilityInfo.timeSinceFirstSendAttempt = this.A02.now() - reliabilityInfo.sendAttemptTimestamp;
                    if (num == C0RG.A00) {
                        reliabilityInfo.outcome = ReliabilityInfo.Outcome.SUCCESS_MQTT;
                    } else {
                        reliabilityInfo.outcome = ReliabilityInfo.Outcome.SUCCESS_GRAPH;
                    }
                }
                A00(this);
            }
        }
    }
}
