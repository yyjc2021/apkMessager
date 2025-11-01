package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.sync.analytics.FullRefreshReason;
import com.facebook.sync.service.SyncOperationParamsUtil$FullRefreshParams;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.RegularImmutableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gg4 */
/* loaded from: classes7.dex */
public final class C34829Gg4 implements C4G0 {
    public FbUserSession A00;
    public C0NH A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public GE5 A0D;
    public C35718Gzm A0E;
    public GCI A0F;
    public C5RR A0G;
    public FEh A0H;
    public C96624fn A0I;
    public C96554fg A0J;
    public C96544ff A0K;
    public InterfaceC12750aj A0L;
    public InterfaceC12750aj A0M;
    public boolean A0N;

    public static void A00(C0M4 c0m4, C35846H4k c35846H4k) {
        ((GAY) c0m4.get()).A00(c35846H4k.firstDeltaSeqId.longValue(), c35846H4k.lastIssuedSeqId.longValue());
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0432 A[Catch: all -> 0x0456, TRY_LEAVE, TryCatch #0 {all -> 0x0456, blocks: (B:210:0x028a, B:212:0x029f, B:214:0x02f7, B:216:0x0301, B:218:0x030a, B:220:0x031a, B:221:0x0322, B:223:0x0328, B:225:0x0334, B:227:0x0338, B:229:0x033c, B:231:0x0340, B:233:0x0344, B:235:0x034e, B:236:0x0352, B:237:0x0359, B:238:0x035d, B:240:0x0377, B:239:0x0365, B:242:0x0379, B:244:0x03c9, B:248:0x03d6, B:249:0x03f2, B:251:0x03f9, B:252:0x0432), top: B:264:0x028a, inners: #1 }] */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) throws Exception {
        OperationResult operationResultA00;
        C35730Gzy c35730Gzy;
        UserKey userKey;
        Message message;
        ParticipantInfo participantInfo;
        C5RR c5rr;
        FullRefreshReason fullRefreshReason;
        if (C02P.A0j == this.A0B.get()) {
            this.A0C.get();
        }
        String str = c1nl.A06;
        if (!C18P.A1Y(this.A0L)) {
            C18960nH.A0N("MessagesSyncServiceHandler", "Sync protocol disabled. Ignore operation %s", str);
        } else {
            if (this.A0I.A00()) {
                if ("ensure_sync".equals(str)) {
                    C5RC c5rc = (C5RC) c1nl.A00.getSerializable("connectionFreshness");
                    if (c5rc == null) {
                        c5rc = C5RC.ENSURE;
                    }
                    C0M4 c0m4 = this.A02;
                    MessagingStateChangePerformanceLogger.A04((MessagingStateChangePerformanceLogger) C273418w.A0D(((C96694fu) c0m4.get()).A00), "ensure_sync_start");
                    OperationResult operationResultA02 = this.A0G.A02(c1nl.A02, this.A0E, c5rc, AnonymousClass001.A01(this.A0M.get()));
                    C96694fu c96694fu = (C96694fu) c0m4.get();
                    C24750yX.A0G(operationResultA02, 0);
                    C1BN.A0A();
                    if (operationResultA02.success) {
                        MessagingStateChangePerformanceLogger.A04((MessagingStateChangePerformanceLogger) C273418w.A0D(c96694fu.A00), "ensure_sync_success");
                        return operationResultA02;
                    }
                    EnumC37701k2 enumC37701k2 = operationResultA02.errorCode;
                    C24750yX.A0C(enumC37701k2);
                    String string = enumC37701k2.toString();
                    MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) C273418w.A0D(c96694fu.A00);
                    C24750yX.A0G(string, 1);
                    MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "ensure_sync_failed");
                    MessagingStateChangePerformanceLogger.A07(messagingStateChangePerformanceLogger, "ensure_sync_failed_cause", string);
                    return operationResultA02;
                }
                if (C18M.A00(188).equals(str)) {
                    Bundle bundle = c1nl.A00;
                    Parcelable parcelable = bundle.getParcelable("fullRefreshReason");
                    Preconditions.checkNotNull(parcelable);
                    String string2 = bundle.getString("syncTokenToReplace");
                    SyncOperationParamsUtil$FullRefreshParams syncOperationParamsUtil$FullRefreshParams = new SyncOperationParamsUtil$FullRefreshParams();
                    syncOperationParamsUtil$FullRefreshParams.A00 = (FullRefreshReason) parcelable;
                    syncOperationParamsUtil$FullRefreshParams.A01 = string2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (AbstractC29281Ij.A0B(syncOperationParamsUtil$FullRefreshParams.A01, this.A0D.A01(AbstractC101554oX.A08))) {
                        c5rr = this.A0G;
                        fullRefreshReason = syncOperationParamsUtil$FullRefreshParams.A00;
                        return c5rr.A03(c1nl.A02, fullRefreshReason);
                    }
                    C0M4 c0m42 = this.A0A;
                    String str2 = ((C5R8) c0m42.get()).A02;
                    if (str2 != null) {
                        ((C105114wV) this.A04.get()).A02(str2, null, 60, 85, 0);
                        ((C5R8) c0m42.get()).A02(null);
                    }
                    return OperationResult.A00;
                }
                if (!"deltas".equals(str)) {
                    if (!C18M.A00(557).equals(str)) {
                        throw AbstractC10760Rg.A04("Unknown operation type: ", str);
                    }
                    Parcelable[] parcelableArray = c1nl.A00.getParcelableArray("FetchMessageParams");
                    C0CO.A02(parcelableArray);
                    ImmutableSet immutableSetA09 = ImmutableSet.A09(parcelableArray);
                    C34680GdY c34680GdY = (C34680GdY) C1C7.A04(this.A00, 100357);
                    CallerContext callerContextA09 = CallerContext.A09(c34680GdY.getClass(), "fetchMessages");
                    C34680GdY.A02(c34680GdY, RegularImmutableSet.A05, immutableSetA09);
                    C34680GdY.A00(callerContextA09, c34680GdY, immutableSetA09, -1L);
                    return OperationResult.A00;
                }
                Bundle bundle2 = c1nl.A00;
                C35846H4k c35846H4k = (C35846H4k) bundle2.getSerializable("syncPayload");
                C0M4 c0m43 = this.A09;
                GAY gay = (GAY) c0m43.get();
                long jLongValue = c35846H4k.firstDeltaSeqId.longValue();
                long jLongValue2 = c35846H4k.lastIssuedSeqId.longValue();
                C24750yX.A0G(this.A00, 2);
                int iA03 = AbstractC93744aC.A03(Long.valueOf(jLongValue), Long.valueOf(jLongValue2));
                MessagingStateChangePerformanceLogger.A04((MessagingStateChangePerformanceLogger) C273418w.A0D(gay.A02), "delta_new_message");
                C273418w.A0C(gay.A03).markerTag(5505144, iA03, AbstractC10760Rg.A0Z("STARTED_", ((C1GO) C273418w.A0D(gay.A00)).A0I() ? "BG" : "FG"));
                FbTraceNode fbTraceNode = (FbTraceNode) bundle2.getParcelable("fbTraceNode");
                GC5 gc5 = (GC5) this.A05.get();
                long jLongValue3 = c35846H4k.firstDeltaSeqId.longValue();
                long jLongValue4 = c35846H4k.lastIssuedSeqId.longValue();
                C2R7 c2r7A0H = ECF.A0H("messages_handle_deltas");
                StringBuilder sb = new StringBuilder(20);
                if (jLongValue3 == jLongValue4) {
                    sb.append(jLongValue3);
                } else {
                    sb.append(jLongValue3);
                    sb.append("-");
                    sb.append(jLongValue4);
                }
                c2r7A0H.A0E("sequence_ids", sb.toString());
                C5R6 c5r6 = gc5.A00;
                FLP flp = FLP.MESSAGES_QUEUE_TYPE;
                c5r6.A00(c2r7A0H, flp);
                C0M4 c0m44 = this.A06;
                c0m44.get();
                for (C32394FEw c32394FEw : c35846H4k.deltas) {
                    int i = c32394FEw.setField_;
                    if (i == 18) {
                        H3E h3e = (H3E) C32394FEw.A00(c32394FEw, 18);
                        if (h3e.messageId == null && h3e.threadKey == null) {
                            c0m44.get();
                            c0m44.get();
                            ((C102004pY) this.A03.get()).A00();
                            A00(c0m43, c35846H4k);
                            ((C101084nm) this.A08.get()).A0B(null, "FullRefreshDueToDeltaForceFetch", null);
                            c5rr = this.A0G;
                            fullRefreshReason = new FullRefreshReason(FLA.DELTA_FORCED_FETCH_NO_ARGS, AbstractC10760Rg.A0W("firstDeltaSequenceId = ", c35846H4k.firstDeltaSeqId.longValue()));
                            return c5rr.A03(c1nl.A02, fullRefreshReason);
                        }
                    } else if (i == 2) {
                        C32394FEw.A00(c32394FEw, 2);
                        c0m44.get();
                    }
                }
                if (this.A0N) {
                    if (!this.A0J.A00.A03()) {
                        c0m44.get();
                        ((C102004pY) this.A03.get()).A00();
                        A00(c0m43, c35846H4k);
                        ((C101084nm) this.A08.get()).A0E("DropDeltasWhileMqttDisconnected");
                        return OperationResult.A00;
                    }
                    this.A0N = false;
                }
                try {
                    try {
                        c35730Gzy = (C35730Gzy) this.A07.get();
                        ImmutableList immutableList = C2A7.A06;
                        userKey = (UserKey) AbstractC272018e.A05(66272);
                    } catch (Exception e) {
                        C18960nH.A0I("MessagesSyncServiceHandler", "handleDeltas", e);
                        this.A06.get();
                        GC5 gc52 = (GC5) this.A05.get();
                        CallerContext callerContext = c1nl.A02;
                        gc52.A00(callerContext, e, c35846H4k.firstDeltaSeqId.longValue(), c35846H4k.lastIssuedSeqId.longValue(), false);
                        ((C101084nm) this.A08.get()).A0B(null, "DeltaApplicationFailed", AnonymousClass001.A0Z(e, "e: ", AnonymousClass001.A0k()));
                        ((C102004pY) this.A03.get()).A00();
                        A00(this.A09, c35846H4k);
                        if (e instanceof FQI) {
                            C96554fg c96554fg = this.A0J;
                            if (!c96554fg.A00.A03()) {
                                this.A0N = true;
                                ((C101084nm) this.A08.get()).A0B(null, "drop_deltas_fetch_failed_no_mqtt", AnonymousClass001.A0b(c35846H4k.firstDeltaSeqId, AnonymousClass001.A0n("payload_first_sequence_id=")));
                                operationResultA00 = OperationResult.A00;
                            } else if (((FQI) e).isNetworkError) {
                                c96554fg.A00(GDR.A00(((GE1) this.A0G).A08.A03(), ECG.A13(this.A0F.A01(c35846H4k))));
                                ((C101084nm) this.A08.get()).A0B(null, "drop_deltas_fetch_failed_has_mqtt", AnonymousClass001.A0b(c35846H4k.firstDeltaSeqId, AnonymousClass001.A0n("payload_first_sequence_id=")));
                                operationResultA00 = OperationResult.A04(C3K8.A01(e), e);
                            } else {
                                operationResultA00 = this.A0H.A00(callerContext, this.A0E, e, ECG.A13(this.A0F.A01(c35846H4k)), ((Integer) this.A0M.get()).intValue());
                            }
                        }
                    }
                    if (userKey == null) {
                        ((C101084nm) c35730Gzy.A05.get()).A0E("No user is logged in!");
                        throw new Exception("No user is logged in!");
                    }
                    C0M4 c0m45 = c35730Gzy.A07;
                    String str3 = ((C5R8) c0m45.get()).A02;
                    C35730Gzy.A00(c35730Gzy, str3, 11);
                    FWC fwcA00 = c35730Gzy.A0I.A00(fbTraceNode, c35730Gzy.A0E, (HOQ) c35730Gzy.A04.get(), c35730Gzy.A0F, c35730Gzy.A0G, c35730Gzy, flp, c35846H4k.deltas, c35846H4k.firstDeltaSeqId.longValue());
                    C35730Gzy.A00(c35730Gzy, str3, 1);
                    ((C5R8) c0m45.get()).A00();
                    if (!Objects.equal(userKey, (UserKey) AbstractC272018e.A05(66272))) {
                        throw new Exception("Logged in user has changed during delta processing!");
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (c35730Gzy.A01 != C02P.A0X && !C18P.A1Q(98344)) {
                        ImmutableSortedMap immutableSortedMapA05 = ImmutableSortedMap.A05(ImmutableSortedMap.A04, fwcA00.A01);
                        UserKey userKey2 = (UserKey) AbstractC272018e.A05(66272);
                        if (userKey2 != null) {
                            String str4 = userKey2.f3830id;
                            C4GG it = immutableSortedMapA05.A01.iterator();
                            while (it.hasNext()) {
                                NewMessageResult newMessageResultA0a = ECG.A0a((Bundle) it.next());
                                if (newMessageResultA0a != null && (message = newMessageResultA0a.A01) != null && message.A0V != null && !message.A2G && (participantInfo = message.A0L) != null && !str4.equals(participantInfo.A0G.f3830id)) {
                                    builder.add((Object) message);
                                }
                            }
                            builder.build().isEmpty();
                        }
                    }
                    operationResultA00 = OperationResult.A00;
                    c0m44.get();
                    return operationResultA00;
                } catch (Throwable th) {
                    c0m44.get();
                    throw th;
                }
            }
            this.A01.DBI("MessagesSyncServiceHandler", StringFormatUtil.formatStrLocaleSafe("%s called without a valid logged in user. CallerContext=%s", str, c1nl.A02));
        }
        return OperationResult.A02(EnumC37701k2.CANCELLED);
    }
}
