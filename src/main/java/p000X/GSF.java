package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.onetrace.OneTraceInfo;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.push.constants.PushProperty;
import com.facebook.user.model.UserKey;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GSF {
    public static final String A0F = AbstractC10760Rg.A0Z("/", FQ1.A2Q.name());
    public static final String A0G = AbstractC10760Rg.A0Z("/", FQ1.A2R.name());
    public C82873sr A00;
    public C49Y A01;
    public C0NH A02;
    public C4GA A03;
    public C77713jH A04;
    public C02P A05;
    public C34370GKg A06;
    public InterfaceC76673fl A07;
    public C105094wT A08;
    public C34242GEl A09;
    public C2A7 A0A;
    public HOL A0B;
    public C81233pu A0C;
    public InterfaceC12750aj A0D;
    public C4EB A0E;

    public static int A00(H2G h2g) {
        Iterator it = h2g.deliveryReceipts.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((H3K) it.next()).messageIds.size();
        }
        return size;
    }

    public static long A01(H2G h2g) {
        Iterator it = h2g.deliveryReceipts.iterator();
        long j = 0;
        while (it.hasNext()) {
            long jLongValue = ((H3K) it.next()).watermarkTimestamp.longValue();
            if (jLongValue > j) {
                j = jLongValue;
            }
        }
        return j;
    }

    private synchronized void A02(FbUserSession fbUserSession) {
        C4EB c4ebA0N = this.A0E;
        if (c4ebA0N == null) {
            c4ebA0N = AbstractC93734aB.A0N(new C1Dq((C4DX) this.A01), new EG5(fbUserSession, this, 1), AnonymousClass000.A00(63));
            this.A0E = c4ebA0N;
        }
        if (!c4ebA0N.BaV()) {
            this.A0E.Cm1();
        }
    }

    private void A03(FbUserSession fbUserSession, H2G h2g) {
        for (H3K h3k : h2g.deliveryReceipts) {
            C17340kF c17340kF = (C17340kF) C1C7.A03(this.A07, fbUserSession, 67707);
            ThreadKey threadKeyA00 = C34242GEl.A00(h3k);
            long jLongValue = h3k.watermarkTimestamp.longValue();
            synchronized (c17340kF) {
                Long l = (Long) c17340kF.A03(threadKeyA00);
                if (l == null || jLongValue > l.longValue()) {
                    c17340kF.A05(threadKeyA00, Long.valueOf(jLongValue));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x0343  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(FbUserSession fbUserSession, Message message, ThreadSummary threadSummary, OneTraceInfo oneTraceInfo, PushProperty pushProperty) {
        ParticipantInfo participantInfo;
        int i;
        ImmutableList immutableListM411of;
        String str;
        String str2;
        StringBuilder sbA1E;
        GKF gkfA05;
        int length;
        int length2;
        int length3;
        Number number;
        if (threadSummary != null) {
            C02P c02p = this.A05;
            C02P c02p2 = C02P.A0Q;
            if (c02p != c02p2 || (participantInfo = message.A0L) == null) {
                return;
            }
            UserKey userKey = participantInfo.A0G;
            if (userKey.type != EnumC27841Bf.FACEBOOK || C2A7.A0B(fbUserSession, message) || C18P.A1Y(this.A0D)) {
                return;
            }
            EnumC110885Ia enumC110885Ia = pushProperty.A04;
            String strA0u = enumC110885Ia == null ? "PUSH_NOTIFICATION" : AbstractC93744aC.A0u("PUSH_NOTIFICATION:", enumC110885Ia);
            String str3 = message.A1q;
            Optional optionalFromNullable = Absent.INSTANCE;
            if (!TextUtils.isEmpty(str3)) {
                optionalFromNullable = Optional.fromNullable(this.A08.A01(3, str3));
            }
            if (this.A05 != c02p2 || C18P.A1Y(this.A0D)) {
                i = 552;
            } else {
                UserKey userKey2 = (UserKey) AbstractC272018e.A05(66272);
                if (userKey2 == null) {
                    this.A02.DBI("NullLoggedInUserKey", "Got null logged-in user key in maybeSendDeliveredReceiptForMessage");
                    i = 553;
                } else {
                    ThreadKey threadKey = message.A0V;
                    long j = message.A05;
                    InterfaceC76673fl interfaceC76673fl = this.A07;
                    C17340kF c17340kF = (C17340kF) C1C7.A03(interfaceC76673fl, fbUserSession, 67707);
                    if (threadKey == null || (number = (Number) c17340kF.A03(threadKey)) == null || number.longValue() < j) {
                        if ("FETCH_THREAD".equals(strA0u)) {
                            immutableListM411of = ImmutableList.m410of();
                        } else {
                            String strSubstring = message.A1f;
                            Preconditions.checkNotNull(strSubstring);
                            if (strSubstring.startsWith("m_")) {
                                strSubstring = strSubstring.substring(2);
                            }
                            immutableListM411of = ImmutableList.m411of((Object) strSubstring);
                        }
                        if (optionalFromNullable.isPresent()) {
                            this.A08.A06((String) optionalFromNullable.get(), null, 3, 551);
                        }
                        Long lA0c = C18O.A0c(userKey.f3830id);
                        Long lValueOf = Long.valueOf(j);
                        Preconditions.checkNotNull(threadKey);
                        Long lA12 = AbstractC165607oQ.A12(threadKey);
                        Long lA0c2 = C18O.A0c(userKey2.f3830id);
                        Boolean boolValueOf = Boolean.valueOf(ThreadKey.A0m(threadKey));
                        ImmutableList immutableListM410of = ImmutableList.m410of();
                        String str4 = null;
                        if (oneTraceInfo != null) {
                            str = oneTraceInfo.A02;
                            str2 = oneTraceInfo.A00;
                            str4 = oneTraceInfo.A01;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        H3K h3k = new H3K();
                        h3k.messageSenderFbid = lA0c;
                        h3k.watermarkTimestamp = lValueOf;
                        h3k.threadFbid = lA12;
                        h3k.messageIds = immutableListM411of;
                        h3k.messageRecipientFbid = lA0c2;
                        h3k.isGroupThread = boolValueOf;
                        h3k.adPageMessageTypes = immutableListM410of;
                        h3k.traceId = str;
                        h3k.edgeId = str2;
                        h3k.requestId = str4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        String str5 = "";
                        String str6 = "";
                        String str7 = "";
                        if (oneTraceInfo != null) {
                            String str8 = oneTraceInfo.A01;
                            if (str8 != null && (length3 = str8.length()) != 0 && !C24750yX.A0W("#", 1, str8) && length3 == 22) {
                                str6 = str8;
                            }
                            String str9 = oneTraceInfo.A02;
                            if (str9 != null && (length2 = str9.length()) != 0 && length2 == 11) {
                                str5 = str9;
                            }
                            String str10 = oneTraceInfo.A00;
                            if (str10 != null && (length = str10.length()) != 0 && length == 11) {
                                str7 = str10;
                            }
                        }
                        String string = A0F;
                        C24750yX.A0G(string, 0);
                        ImmutableList immutableListM411of2 = ImmutableList.m411of((Object) h3k);
                        Long lValueOf2 = Long.valueOf(AbstractC09130Jc.A00());
                        H2G h2g = new H2G();
                        h2g.deliveryReceipts = immutableListM411of2;
                        h2g.batchId = lValueOf2;
                        h2g.source = strA0u;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C34380GKu c34380GKu = (C34380GKu) C1C7.A03(interfaceC76673fl, fbUserSession, 100863);
                        FUV fuvA01 = c34380GKu.A01(h2g);
                        if (fuvA01 != null) {
                            H2G h2g2 = fuvA01.A00;
                            ImmutableList.Builder builder = ImmutableList.builder();
                            Iterator it = h2g2.deliveryReceipts.iterator();
                            while (it.hasNext()) {
                                List list = ((H3K) it.next()).messageIds;
                                if (list != null) {
                                    builder.addAll(list);
                                }
                            }
                            ImmutableList immutableListBuild = builder.build();
                            FbTraceNode fbTraceNodeA01 = this.A06.A01();
                            InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNodeA01);
                            FbTraceNode fbTraceNode = FbTraceNode.A03;
                            if (fbTraceNodeA01 != fbTraceNode) {
                                interfaceC36433HSoA00.put(AbstractC165597oP.A00(23), AnonymousClass001.A0Z(immutableListBuild, "", AnonymousClass001.A0k()));
                                StringBuilder sbA0n = AnonymousClass001.A0n("");
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                Iterator it2 = h2g2.deliveryReceipts.iterator();
                                while (it2.hasNext()) {
                                    builder2.add((Object) ((H3K) it2.next()).messageSenderFbid);
                                }
                                interfaceC36433HSoA00.put("other_fbid", AnonymousClass001.A0b(builder2.build(), sbA0n));
                                StringBuilder sbA0n2 = AnonymousClass001.A0n("");
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                Iterator it3 = h2g2.deliveryReceipts.iterator();
                                while (it3.hasNext()) {
                                    builder3.add((Object) ((H3K) it3.next()).threadFbid);
                                }
                                interfaceC36433HSoA00.put("thread_fbid", AnonymousClass001.A0b(builder3.build(), sbA0n2));
                                interfaceC36433HSoA00.put("user_id", ((UserKey) AbstractC272018e.A05(66272)).f3830id);
                            }
                            interfaceC36433HSoA00.put("op", "send_delivery_receipt_batch");
                            String strA00 = fbTraceNodeA01 != fbTraceNode ? fbTraceNodeA01.A00() : "";
                            H0B h0b = new H0B();
                            h0b.traceInfo = strA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C58962lG c58962lGA0e = ECI.A0e();
                            try {
                                byte[] bArrA00 = c58962lGA0e.A00(h0b);
                                byte[] bArrA002 = c58962lGA0e.A00(h2g2);
                                int length4 = bArrA00.length;
                                int length5 = bArrA002.length;
                                byte[] bArrCopyOf = Arrays.copyOf(bArrA00, length4 + length5);
                                System.arraycopy(bArrA002, 0, bArrCopyOf, length4, length5);
                                C82873sr c82873sr = this.A00;
                                long jA01 = A01(h2g2);
                                int iA00 = A00(h2g2);
                                long jLongValue = h2g2.batchId.longValue();
                                ImmutableList immutableList = fuvA01.A01;
                                c82873sr.A09(strA0u, immutableListBuild, immutableList, iA00, immutableList.size(), jA01, jLongValue);
                                C81243pv c81243pvCfH = this.A0B.CfH();
                                C105094wT c105094wT = this.A08;
                                Gz2 gz2 = new Gz2();
                                gz2.A02 = new C58952lF();
                                gz2.A03 = optionalFromNullable;
                                gz2.A00 = c105094wT;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                try {
                                    try {
                                        FAq fAqA02 = this.A0C.A02(gz2, A0G);
                                        if (str6.length() == 0) {
                                            int length6 = str5.length();
                                            if (length6 == 0 || str7.length() != 0) {
                                                if (length6 != 0 && str7.length() != 0) {
                                                    sbA1E = AnonymousClass001.A0n(string);
                                                    sbA1E.append('|');
                                                    sbA1E.append(str5);
                                                    sbA1E.append(str7);
                                                    string = sbA1E.toString();
                                                }
                                                gkfA05 = c81243pvCfH.A05(fAqA02, string, bArrCopyOf);
                                                c81243pvCfH.A07();
                                                if (gkfA05.A04) {
                                                    A03(fbUserSession, h2g2);
                                                    c82873sr.A0A(strA0u, immutableListBuild, immutableList, A00(h2g2), immutableList.size(), A01(h2g2), h2g2.batchId.longValue());
                                                    return;
                                                }
                                            } else {
                                                sbA1E = ECK.A1E(string, str5, '|');
                                                string = sbA1E.toString();
                                                gkfA05 = c81243pvCfH.A05(fAqA02, string, bArrCopyOf);
                                                c81243pvCfH.A07();
                                                if (gkfA05.A04) {
                                                }
                                            }
                                        } else {
                                            int length7 = str5.length();
                                            if (length7 == 0 || str7.length() == 0) {
                                                if (length7 == 0 && str7.length() == 0) {
                                                    sbA1E = ECK.A1E(string, str6, '#');
                                                    string = sbA1E.toString();
                                                }
                                                gkfA05 = c81243pvCfH.A05(fAqA02, string, bArrCopyOf);
                                                c81243pvCfH.A07();
                                                if (gkfA05.A04) {
                                                }
                                            } else {
                                                sbA1E = ECK.A1E(string, str6, '#');
                                                sbA1E.append(str5);
                                                sbA1E.append(str7);
                                                string = sbA1E.toString();
                                                gkfA05 = c81243pvCfH.A05(fAqA02, string, bArrCopyOf);
                                                c81243pvCfH.A07();
                                                if (gkfA05.A04) {
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        C18960nH.A0H("DefaultSendDeliveryReceiptManager", "Failed to send deliver receipts", e);
                                        c81243pvCfH.A07();
                                    }
                                    A02(fbUserSession);
                                    c34380GKu.A02(fuvA01);
                                    c82873sr.A0B(strA0u, immutableListBuild, immutableList, A00(h2g2), A01(h2g2), h2g2.batchId.longValue());
                                    return;
                                } catch (Throwable th) {
                                    c81243pvCfH.A07();
                                    throw th;
                                }
                            } catch (C79233mE e2) {
                                if (e2.getMessage() != null) {
                                    e2.getMessage();
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    i = 554;
                }
            }
            if (optionalFromNullable.isPresent()) {
                C105094wT c105094wT2 = this.A08;
                c105094wT2.A06((String) optionalFromNullable.get(), null, 3, i);
                c105094wT2.A04(3, (String) optionalFromNullable.get());
                TraceLogger.processPendingTraces();
            }
        }
    }

    public void A05(FbUserSession fbUserSession, H2G h2g, Optional optional, String str) {
        C34380GKu c34380GKu = (C34380GKu) C1C7.A03(this.A07, fbUserSession, 100863);
        FUV fuvA01 = c34380GKu.A01(h2g);
        if (fuvA01 != null) {
            H2G h2g2 = fuvA01.A00;
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = h2g2.deliveryReceipts.iterator();
            while (it.hasNext()) {
                List list = ((H3K) it.next()).messageIds;
                if (list != null) {
                    builder.addAll(list);
                }
            }
            ImmutableList immutableListBuild = builder.build();
            FbTraceNode fbTraceNodeA01 = this.A06.A01();
            InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNodeA01);
            FbTraceNode fbTraceNode = FbTraceNode.A03;
            if (fbTraceNodeA01 != fbTraceNode) {
                interfaceC36433HSoA00.put(AbstractC165597oP.A00(23), AnonymousClass001.A0Z(immutableListBuild, "", AnonymousClass001.A0k()));
                StringBuilder sbA0n = AnonymousClass001.A0n("");
                ImmutableList.Builder builder2 = ImmutableList.builder();
                Iterator it2 = h2g2.deliveryReceipts.iterator();
                while (it2.hasNext()) {
                    builder2.add((Object) ((H3K) it2.next()).messageSenderFbid);
                }
                interfaceC36433HSoA00.put("other_fbid", AnonymousClass001.A0b(builder2.build(), sbA0n));
                StringBuilder sbA0n2 = AnonymousClass001.A0n("");
                ImmutableList.Builder builder3 = ImmutableList.builder();
                Iterator it3 = h2g2.deliveryReceipts.iterator();
                while (it3.hasNext()) {
                    builder3.add((Object) ((H3K) it3.next()).threadFbid);
                }
                interfaceC36433HSoA00.put("thread_fbid", AnonymousClass001.A0b(builder3.build(), sbA0n2));
                ImmutableList immutableList = C2A7.A06;
                interfaceC36433HSoA00.put("user_id", ((UserKey) ECF.A1B()).f3830id);
            }
            interfaceC36433HSoA00.put("op", "send_delivery_receipt_batch");
            String strA00 = fbTraceNodeA01 != fbTraceNode ? fbTraceNodeA01.A00() : "";
            H0B h0b = new H0B();
            h0b.traceInfo = strA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C58962lG c58962lGA0e = ECI.A0e();
            try {
                byte[] bArrA00 = c58962lGA0e.A00(h0b);
                byte[] bArrA002 = c58962lGA0e.A00(h2g2);
                int length = bArrA00.length;
                int length2 = bArrA002.length;
                byte[] bArrCopyOf = Arrays.copyOf(bArrA00, length + length2);
                System.arraycopy(bArrA002, 0, bArrCopyOf, length, length2);
                C82873sr c82873sr = this.A00;
                long jA01 = A01(h2g2);
                int iA00 = A00(h2g2);
                long jLongValue = h2g2.batchId.longValue();
                ImmutableList immutableList2 = fuvA01.A01;
                c82873sr.A09(str, immutableListBuild, immutableList2, iA00, immutableList2.size(), jA01, jLongValue);
                C81243pv c81243pvCfH = this.A0B.CfH();
                C105094wT c105094wT = this.A08;
                Gz2 gz2 = new Gz2();
                gz2.A02 = new C58952lF();
                gz2.A03 = optional;
                gz2.A00 = c105094wT;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    try {
                        GKF gkfA05 = c81243pvCfH.A05(this.A0C.A02(gz2, A0G), A0F, bArrCopyOf);
                        c81243pvCfH.A07();
                        if (gkfA05.A04) {
                            A03(fbUserSession, h2g2);
                            c82873sr.A0A(str, immutableListBuild, immutableList2, A00(h2g2), immutableList2.size(), A01(h2g2), h2g2.batchId.longValue());
                            return;
                        }
                    } catch (Throwable th) {
                        c81243pvCfH.A07();
                        throw th;
                    }
                } catch (Exception e) {
                    C18960nH.A0H("DefaultSendDeliveryReceiptManager", "Failed to send deliver receipts", e);
                    c81243pvCfH.A07();
                }
                A02(fbUserSession);
                c34380GKu.A02(fuvA01);
                c82873sr.A0B(str, immutableListBuild, immutableList2, A00(h2g2), A01(h2g2), h2g2.batchId.longValue());
            } catch (C79233mE e2) {
                if (e2.getMessage() != null) {
                    e2.getMessage();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0028 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(FbUserSession fbUserSession, ImmutableList immutableList, String str) throws NumberFormatException {
        String str2;
        long j;
        ParticipantInfo participantInfo;
        if (this.A05 != C02P.A0Q || C18P.A1Y(this.A0D)) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList2 = C2A7.A06;
        UserKey userKey = (UserKey) ECF.A1B();
        if (userKey == null || (str2 = userKey.f3830id) == null) {
            this.A02.DBI("NullLoggedInUserKey", "Got null logged-in user key in maybeSendDeliveredReceiptsForThread");
            return;
        }
        long j2 = Long.parseLong(str2);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            if (C2P5.A0H(threadSummaryA0M)) {
                ThreadKey threadKey = threadSummaryA0M.A0i;
                boolean zA0m = ThreadKey.A0m(threadKey);
                if (zA0m || ThreadKey.A0o(threadKey) || ThreadKey.A0b(threadKey)) {
                    participantInfo = threadSummaryA0M.A0e;
                    if (participantInfo != null) {
                        C17340kF c17340kF = (C17340kF) C1C7.A03(this.A07, fbUserSession, 67707);
                        if (j2 == j) {
                            long j3 = threadSummaryA0M.A0N;
                            Number number = (Number) c17340kF.A03(threadKey);
                            if (number == null || number.longValue() < j3) {
                                Long lValueOf = Long.valueOf(j);
                                Long lValueOf2 = Long.valueOf(j3);
                                Long lA12 = AbstractC165607oQ.A12(threadKey);
                                ImmutableList immutableListM410of = ImmutableList.m410of();
                                Long lValueOf3 = Long.valueOf(j2);
                                Boolean boolValueOf = Boolean.valueOf(zA0m);
                                ImmutableList immutableListM410of2 = ImmutableList.m410of();
                                H3K h3k = new H3K();
                                h3k.messageSenderFbid = lValueOf;
                                h3k.watermarkTimestamp = lValueOf2;
                                h3k.threadFbid = lA12;
                                h3k.messageIds = immutableListM410of;
                                h3k.messageRecipientFbid = lValueOf3;
                                h3k.isGroupThread = boolValueOf;
                                h3k.adPageMessageTypes = immutableListM410of2;
                                h3k.traceId = null;
                                h3k.edgeId = null;
                                h3k.requestId = null;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) h3k);
                            }
                        }
                    }
                } else if (ThreadKey.A0q(threadKey)) {
                    participantInfo = threadSummaryA0M.A0e;
                    j = participantInfo == null ? threadKey.A02 : Long.parseLong(participantInfo.A0G.f3830id);
                    C17340kF c17340kF2 = (C17340kF) C1C7.A03(this.A07, fbUserSession, 67707);
                    if (j2 == j) {
                    }
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return;
        }
        Long lValueOf4 = Long.valueOf(AbstractC09130Jc.A00());
        H2G h2g = new H2G();
        h2g.deliveryReceipts = immutableListBuild;
        h2g.batchId = lValueOf4;
        h2g.source = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05(fbUserSession, h2g, Absent.INSTANCE, str);
    }
}
