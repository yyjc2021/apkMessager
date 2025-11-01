package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger;
import com.facebook.messaging.analytics.reliability.AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.groups.create.model.LoggingParams;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.analytics.perf.MontageQuickPerformanceLogger;
import com.facebook.messaging.montage.logging.MontagePostReliabilityLogging;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.service.model.SendMessageParams;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.5QQ */
/* loaded from: classes4.dex */
public final class C5QQ implements C4H3, CallerContextable {
    public static final String __redex_internal_original_name = "SendMessageManager";
    public Context A00;
    public FbUserSession A01;
    public C4EB A02;
    public C4EB A03;
    public C4EB A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public C0M4 A0U;
    public C0M4 A0V;
    public C0M4 A0W;
    public C0M4 A0X;
    public C0M4 A0Y;
    public C0M4 A0Z;
    public C0M4 A0a;
    public C0M4 A0b;
    public C0M4 A0c;
    public C0M4 A0d;
    public C0M4 A0e;
    public C0M4 A0f;
    public C0M4 A0g;
    public C0M4 A0h;
    public C0M4 A0i;
    public C0M4 A0j;
    public C0M4 A0k;
    public C0M4 A0l;
    public C0M4 A0m;
    public C0M4 A0n;
    public C0M4 A0o;
    public C0M4 A0p;
    public C0M4 A0q;
    public C32970FgM A0r;
    public C2U7 A0s;
    public InterfaceC50553OYf A0t;
    public InterfaceC50553OYf A0u;
    public LinkedHashMultimap A0v;
    public LinkedHashMultimap A0w;
    public Runnable A0x;
    public String A0y;
    public Map A0z;
    public Set A10;
    public Set A11;
    public Set A12;
    public boolean A13;
    public boolean A14;
    public Object[] A15;

    public static final FOW A00(String str) {
        C24750yX.A0G(str, 0);
        return A0J(C0RG.A1O, str) ? FOW.A0L : A0J(C0RG.A00, str) ? FOW.A05 : A0J(C0RG.A01, str) ? FOW.A0W : A0J(C0RG.A0C, str) ? FOW.A07 : A0J(C0RG.A0N, str) ? FOW.A09 : A0J(C0RG.A0Y, str) ? FOW.A0B : A0J(C0RG.A0j, str) ? FOW.A0A : A0J(C0RG.A0u, str) ? FOW.A0C : A0J(C0RG.A15, str) ? FOW.A0d : A0J(C0RG.A1G, str) ? FOW.A0Q : A0J(C0RG.A02, str) ? FOW.A0b : A0J(C0RG.A03, str) ? FOW.A0a : A0J(C0RG.A04, str) ? FOW.A0e : A0J(C0RG.A05, str) ? FOW.A0Y : A0J(C0RG.A06, str) ? FOW.A03 : A0J(C0RG.A07, str) ? FOW.A0V : A0J(C0RG.A08, str) ? FOW.A02 : A0J(C0RG.A09, str) ? FOW.A08 : A0J(C0RG.A0A, str) ? FOW.A0D : A0J(C0RG.A0B, str) ? FOW.A0R : A0J(C0RG.A0D, str) ? FOW.A0Z : A0J(C0RG.A0E, str) ? FOW.A0T : A0J(C0RG.A0G, str) ? FOW.A0J : A0J(C0RG.A0H, str) ? FOW.A0X : A0J(C0RG.A0I, str) ? FOW.A0P : A0J(C0RG.A0J, str) ? FOW.A0h : FOW.A0f;
    }

    public static C152397Aw A01(C0M4 c0m4, Message message) {
        return ((HRG) c0m4.get()).BMB(message);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0089, code lost:
    
        if (r3.contains(r0) != false) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Message A02(C2UC c2uc) {
        if (!c2uc.A03()) {
            long jA0E = C18P.A0E(this.A0W);
            long j = c2uc.A07;
            if (j == -1) {
                if (((C4F2) this.A08.get()).isConnected()) {
                    c2uc.A07 = 0L;
                    C18N.A0I(this.A0B).DBI(__redex_internal_original_name, "Message got queued for reconnection retry even when mqtt is connected.");
                }
            } else if (j != -2 && jA0E + 1000 >= j) {
                synchronized (this.A15) {
                    Iterator it = c2uc.A02().iterator();
                    if (it.hasNext()) {
                        Message messageA0h = AbstractC93734aB.A0h(it);
                        C0M4 c0m4 = this.A0J;
                        switch (A01(c0m4, messageA0h).A00.ordinal()) {
                            case 1:
                                break;
                            case 2:
                            default:
                                return messageA0h;
                            case 3:
                                String str = A01(c0m4, messageA0h).A01.A04;
                                if (C18N.A1X(C1CO.A08(), 36318191915382320L)) {
                                    if (str != null) {
                                        String str2 = messageA0h.A1q;
                                        if (str2 != null) {
                                            break;
                                        }
                                    }
                                }
                                return messageA0h;
                        }
                    }
                    return null;
                }
            }
        }
        return null;
    }

    public static C32970FgM A03(C5QQ c5qq) {
        C32970FgM c32970FgM = c5qq.A0r;
        if (c32970FgM != null) {
            return c32970FgM;
        }
        C32970FgM c32970FgMA0z = ((HTL) c5qq.A0C.get()).A0z((ScheduledExecutorService) c5qq.A0o.get());
        c5qq.A0r = c32970FgMA0z;
        return c32970FgMA0z;
    }

    public static C2UC A04(Message message, C5QQ c5qq) {
        C2U7 c2u7 = c5qq.A0s;
        return (C2UC) c2u7.A00.get(c5qq.A0K(message));
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private SendMessageParams A05(Message message) {
        Long lValueOf;
        String str;
        boolean z;
        int i;
        SendMessageParams sendMessageParams;
        boolean z2;
        MediaUploadResult mediaUploadResult;
        String str2;
        C152397Aw c152397AwA01;
        C70573Ma c70573Ma = (C70573Ma) this.A0f.get();
        String str3 = message.A1q;
        Preconditions.checkNotNull(str3);
        c70573Ma.A05(str3, 202);
        C0M4 c0m4 = this.A0F;
        FbTraceNode fbTraceNodeA01 = ((C34370GKg) c0m4.get()).A01();
        InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNodeA01);
        interfaceC36433HSoA00.put("op", AbstractC76793hO.A00(14));
        interfaceC36433HSoA00.put("offline_threading_id", str3);
        ThreadKey threadKey = message.A0V;
        Preconditions.checkNotNull(threadKey);
        int iOrdinal = threadKey.A06.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 8 || iOrdinal == 1 || iOrdinal == 23) {
                lValueOf = Long.valueOf(threadKey.A04);
                str = "thread_fbid";
            }
            c0m4.get();
            FbTraceNode fbTraceNode = FbTraceNode.A03;
            boolean zA0G = A0G(message);
            if (C18N.A1X(C1CO.A08(), 36313085199325747L) || zA0G) {
                z = false;
            } else {
                synchronized (this.A15) {
                    c152397AwA01 = A01(this.A0J, message);
                }
                if (c152397AwA01.A00 == EnumC30327EIj.FAILED) {
                    z = true;
                    if (!C117485fd.A00(c152397AwA01)) {
                    }
                }
            }
            synchronized (this.A15) {
                if (!zA0G) {
                    synchronized (this.A15) {
                        try {
                            C2UC c2ucA04 = A04(message, this);
                            Preconditions.checkNotNull(c2ucA04);
                            c2ucA04.A08 = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                Message messageCsP = ((HRG) this.A0J.get()).CsP(message);
                C2UC c2ucA042 = A04(message, this);
                int i2 = 0;
                String str4 = null;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                TriState triStateValueOf = TriState.valueOf(zA0G);
                Preconditions.checkNotNull(c2ucA042);
                synchronized (c2ucA042) {
                    try {
                        i = c2ucA042.A00;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                long jA01 = c2ucA042.A01();
                long j = c2ucA042.A01;
                ImmutableList immutableList = messageCsP.A18;
                if (immutableList.size() == 1) {
                    MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
                    C5VO c5vo = mediaResourceA0r.A0R;
                    if (c5vo == C5VO.A0G || c5vo == C5VO.A04 || c5vo == C5VO.A0I || c5vo == C5VO.A03) {
                        z2 = true;
                        mediaUploadResult = mediaResourceA0r.A0U;
                        if (mediaUploadResult != null && (str2 = mediaResourceA0r.A10) != null && str2.equals(mediaUploadResult.A0A) && z2 && ((C02S) this.A0E.get()).A02 == C02P.A0Q) {
                            z4 = mediaUploadResult.A0F;
                            z5 = mediaUploadResult.A0G;
                            i2 = mediaUploadResult.A03;
                            str4 = mediaUploadResult.A06;
                            z3 = mediaUploadResult.A0E;
                        }
                    } else {
                        z2 = false;
                        if (c5vo == C5VO.A0H) {
                        }
                        mediaUploadResult = mediaResourceA0r.A0U;
                        if (mediaUploadResult != null) {
                            z4 = mediaUploadResult.A0F;
                            z5 = mediaUploadResult.A0G;
                            i2 = mediaUploadResult.A03;
                            str4 = mediaUploadResult.A06;
                            z3 = mediaUploadResult.A0E;
                        }
                    }
                }
                String str5 = (String) ((C51U) this.A0n.get()).A03.remove(threadKey);
                Preconditions.checkArgument(triStateValueOf.isSet());
                boolean zAsBoolean = triStateValueOf.asBoolean();
                sendMessageParams = new SendMessageParams();
                sendMessageParams.A05 = messageCsP;
                sendMessageParams.A08 = zAsBoolean;
                sendMessageParams.A04 = fbTraceNodeA01;
                sendMessageParams.A01 = i;
                sendMessageParams.A03 = jA01;
                sendMessageParams.A02 = j;
                sendMessageParams.A0B = z4;
                sendMessageParams.A0C = z5;
                sendMessageParams.A00 = i2;
                sendMessageParams.A06 = str4;
                sendMessageParams.A09 = z3;
                sendMessageParams.A07 = str5;
                sendMessageParams.A0A = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            return sendMessageParams;
        }
        lValueOf = Long.valueOf(threadKey.A02);
        str = "recipient_id";
        interfaceC36433HSoA00.put(str, lValueOf);
        c0m4.get();
        FbTraceNode fbTraceNode2 = FbTraceNode.A03;
        boolean zA0G2 = A0G(message);
        if (C18N.A1X(C1CO.A08(), 36313085199325747L)) {
            z = false;
        }
        synchronized (this.A15) {
        }
    }

    public static Collection A06(C2U7 c2u7) {
        return Collections.unmodifiableCollection(c2u7.A00.values());
    }

    public static void A07(C62112rg c62112rg, GSn gSn, MontagePostReliabilityLogging montagePostReliabilityLogging) {
        c62112rg.A7f("creation_session_id", montagePostReliabilityLogging.A08);
        c62112rg.A7f(AbstractC50862Ofx.A00(112), ((FbNetworkManager) gSn.A02.A00.get()).A0F());
        c62112rg.A7f(C18M.A00(83), ((FbDataConnectionManager) gSn.A01.A00.get()).A06().name());
    }

    private void A08(Message message) {
        C2UC c2ucA00;
        long j;
        C0M4 c0m4 = this.A0U;
        MessagingPerformanceLogger messagingPerformanceLoggerA0f = AbstractC93734aB.A0f(c0m4);
        String str = message.A1q;
        Preconditions.checkNotNull(str);
        messagingPerformanceLoggerA0f.A0o(str, "retry_after_failure");
        AbstractC93734aB.A0f(c0m4).A0s(str, (short) 52);
        synchronized (this.A15) {
            c2ucA00 = this.A0s.A00(A0K(message));
            synchronized (c2ucA00) {
                c2ucA00.A06.add(0, message);
            }
        }
        synchronized (c2ucA00) {
            c2ucA00.A00++;
        }
        synchronized (c2ucA00) {
            int i = c2ucA00.A00;
            j = (1 << ((int) (i > 0 ? i : 0L))) * 1000;
        }
        FbUserSession fbUserSession = this.A01;
        long jA0B = C18N.A0B(C1CO.A08(), 36592185059377745L) * 1000;
        if (j > jA0B) {
            j = jA0B;
        }
        c2ucA00.A07 = C18P.A0E(this.A0W) + j;
        ((ScheduledExecutorService) this.A0o.get()).schedule(new HB1(this), j, TimeUnit.MILLISECONDS);
        C1OF c1of = (C1OF) this.A0Q.get();
        ThreadKey threadKey = message.A0V;
        Preconditions.checkNotNull(threadKey);
        c1of.A09(fbUserSession, threadKey, __redex_internal_original_name);
    }

    private void A09(Message message) {
        C2UC c2uc;
        PendingSendQueueKey pendingSendQueueKeyA0K = A0K(message);
        synchronized (this.A15) {
            c2uc = (C2UC) this.A0s.A00.get(pendingSendQueueKeyA0K);
        }
        if (c2uc != null) {
            String str = message.A1q;
            c2uc.A04(str);
            synchronized (c2uc) {
                Preconditions.checkArgument(Objects.equal(message.A0V, c2uc.A04.A01));
                if (!Objects.equal(str, c2uc.A05)) {
                    c2uc.A05 = str;
                    c2uc.A02 = c2uc.A03.now();
                    c2uc.A00 = 0;
                }
            }
        }
    }

    public static void A0A(Message message, C5QQ c5qq) throws Throwable {
        String str;
        synchronized (c5qq.A15) {
            c5qq.A12.remove(c5qq.A0K(message));
            c5qq.A14 = false;
            c5qq.A10.remove(message);
            c5qq.A0y = null;
            Set set = c5qq.A11;
            str = message.A1q;
            set.remove(str);
            c5qq.A13 = false;
            PendingSendQueueKey pendingSendQueueKeyA0K = c5qq.A0K(message);
            C2U7 c2u7 = c5qq.A0s;
            C2UC c2uc = (C2UC) c2u7.A00.get(pendingSendQueueKeyA0K);
            if (c2uc != null) {
                C2UC.A00(c2uc);
                if (c2uc.A03()) {
                    c2u7.A00.remove(pendingSendQueueKeyA0K);
                }
            }
            A0F(c5qq, false);
        }
        C70573Ma c70573Ma = (C70573Ma) c5qq.A0f.get();
        Preconditions.checkNotNull(str);
        c70573Ma.A05(str, 203);
        A03(c5qq).A00();
        GSn gSn = (GSn) c5qq.A0Z.get();
        if (GSn.A06(message, gSn)) {
            MontagePostReliabilityLogging montagePostReliabilityLogging = (MontagePostReliabilityLogging) gSn.A04.get(GSn.A02(message));
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1179));
            if (c62112rgA0A.isSampled() && montagePostReliabilityLogging != null) {
                A07(c62112rgA0A, gSn, montagePostReliabilityLogging);
                c62112rgA0A.A7f("publish_method", "MULTIMEDIA");
                c62112rgA0A.A7f("composer_type", "status");
                c62112rgA0A.A7f("params", montagePostReliabilityLogging.toString());
                c62112rgA0A.Beo();
            }
        }
        GIA gia = (GIA) c5qq.A0Y.get();
        GIA.A00(gia).markerEnd(481238019, C18P.A06(str), (short) 2);
        C51U c51u = (C51U) c5qq.A0n.get();
        ThreadKey threadKey = message.A0V;
        Preconditions.checkNotNull(threadKey);
        C24750yX.A0G(threadKey, 1);
        c51u.A03.remove(threadKey);
        A0E(c5qq);
    }

    public static void A0B(Message message, C5QQ c5qq) {
        C2UC c2ucA00;
        String str;
        C0M4 c0m4 = c5qq.A0R;
        C82823sl c82823slA0l = AbstractC93734aB.A0l(c0m4);
        FbUserSession fbUserSession = c5qq.A01;
        String str2 = message.A1q;
        Preconditions.checkNotNull(str2);
        ThreadKey threadKey = message.A0V;
        c82823slA0l.A0J(threadKey, "start_async_send_bg_st", str2);
        C02M.A05("SendMessageManager.startAsyncSend", -2122362924);
        C0M4 c0m42 = c5qq.A0U;
        AbstractC93734aB.A0f(c0m42).A0s(str2, (short) 37);
        try {
            GKY gky = (GKY) C1C7.A04(fbUserSession, 100659);
            c5qq.A0l.get();
            C272118f.A01(67424);
            synchronized (gky) {
                try {
                    gky.A0F.remove(str2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            Object[] objArr = c5qq.A15;
            synchronized (objArr) {
                try {
                    Set setAWR = c5qq.A0w.AWR(threadKey);
                    LinkedHashMultimap linkedHashMultimap = c5qq.A0v;
                    Preconditions.checkNotNull(threadKey);
                    linkedHashMultimap.Cjv(threadKey, message);
                    C02M.A05("SendMessageManager.removeEquivalentMessage", 354557608);
                    try {
                        Iterator it = setAWR.iterator();
                        while (it.hasNext()) {
                            String str3 = AbstractC93734aB.A0h(it).A1q;
                            if (!AbstractC29281Ij.A0A(str3) && !AbstractC29281Ij.A0A(str2) && Objects.equal(str3, str2)) {
                                it.remove();
                            }
                        }
                        C02M.A00(-1485652805);
                    } catch (Throwable th2) {
                        C02M.A00(-4827097);
                        throw th2;
                    }
                } finally {
                }
            }
            c5qq.A0K.get();
            String str4 = message.A1f;
            c5qq.A0T.get();
            ImmutableList immutableList = message.A18;
            C24750yX.A0C(immutableList);
            long j = 1;
            if (!immutableList.isEmpty() && (str = AbstractC93734aB.A0r(immutableList, 0).A0y) != null) {
                if (C24750yX.A0W(EnumC118355hZ.A02.value, 1, str)) {
                    j = 6;
                } else if (C24750yX.A0W("image", 1, str)) {
                    j = 8;
                } else if (C24750yX.A0W("video", 1, str)) {
                    j = 10;
                } else if (C24750yX.A0W("audio", 1, str)) {
                    j = 11;
                }
            }
            C24750yX.A0G(fbUserSession, 0);
            C157287Zj.A00(threadKey, Long.valueOf(j), str2, str4, true);
            ((GS1) c5qq.A0M.get()).A04(threadKey, C0RG.A01, str2, null);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable(C18M.A00(1949), message);
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C5QQ.class), (BlueServiceOperationFactory) c5qq.A07.get(), C18M.A00(203), -1746669512), true);
            AbstractC93734aB.A0l(c0m4).A0J(threadKey, "start_async_send_bg_bs_eq", str2);
            C1E6.A0D(new C30633EYs(message, c5qq), c1ezA00);
            c5qq.A0u.Cju(str2, Long.valueOf(C18P.A0E(c5qq.A0W)));
            synchronized (objArr) {
                try {
                    c2ucA00 = c5qq.A0s.A00(c5qq.A0K(message));
                } finally {
                }
            }
            synchronized (c2ucA00) {
                try {
                    c2ucA00.A06.add(message);
                } finally {
                }
            }
            AbstractC93734aB.A0f(c0m42).A0s(str2, (short) 41);
            ((C70573Ma) c5qq.A0f.get()).A05(str2, 201);
            A0E(c5qq);
            SentShareAttachment sentShareAttachment = message.A0S;
            if (sentShareAttachment != null && sentShareAttachment.A01 == FLS.A04) {
                AbstractC93734aB.A0f(c0m42).A0o(str2, "payment_transfer");
            }
            AbstractC93734aB.A0f(c0m42).A0s(str2, (short) 38);
            C02M.A00(769875778);
        } catch (Throwable th3) {
            try {
                AbstractC93734aB.A0l(c0m4).A0K(threadKey, "err_start_async_send_bg", str2, "", th3);
                throw th3;
            } catch (Throwable th4) {
                AbstractC93734aB.A0f(c0m42).A0s(str2, (short) 38);
                C02M.A00(1874104071);
                throw th4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x00d9 A[Catch: all -> 0x0437, TryCatch #9 {, blocks: (B:236:0x001e, B:238:0x0036, B:241:0x0040, B:243:0x0057, B:249:0x0061, B:251:0x0067, B:253:0x0082, B:254:0x0086, B:256:0x009f, B:343:0x02b7, B:344:0x02dc, B:345:0x02e2, B:402:0x0419, B:403:0x0435, B:362:0x0350, B:260:0x00c7, B:262:0x00d9, B:263:0x00de, B:265:0x00eb, B:267:0x00f5, B:268:0x00f7, B:281:0x010b, B:282:0x010f, B:284:0x0117, B:286:0x011e, B:288:0x0132, B:289:0x0135, B:290:0x0138, B:292:0x0140, B:293:0x0145, B:294:0x016a, B:300:0x017d, B:302:0x0181, B:303:0x0182, B:313:0x01ab, B:315:0x01c4, B:316:0x01c8, B:318:0x01eb, B:323:0x0217, B:327:0x0244, B:328:0x0253, B:332:0x0275, B:333:0x027a, B:335:0x0293, B:337:0x0299, B:338:0x029e, B:356:0x0305, B:358:0x030b, B:359:0x0323, B:361:0x0346, B:363:0x0351, B:364:0x0353, B:373:0x0367, B:374:0x037f, B:375:0x039f, B:392:0x03c9, B:394:0x03cc, B:396:0x03d2, B:398:0x03e6, B:399:0x03ee, B:401:0x040d, B:339:0x02ac), top: B:431:0x001e, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x00eb A[Catch: all -> 0x0437, TryCatch #9 {, blocks: (B:236:0x001e, B:238:0x0036, B:241:0x0040, B:243:0x0057, B:249:0x0061, B:251:0x0067, B:253:0x0082, B:254:0x0086, B:256:0x009f, B:343:0x02b7, B:344:0x02dc, B:345:0x02e2, B:402:0x0419, B:403:0x0435, B:362:0x0350, B:260:0x00c7, B:262:0x00d9, B:263:0x00de, B:265:0x00eb, B:267:0x00f5, B:268:0x00f7, B:281:0x010b, B:282:0x010f, B:284:0x0117, B:286:0x011e, B:288:0x0132, B:289:0x0135, B:290:0x0138, B:292:0x0140, B:293:0x0145, B:294:0x016a, B:300:0x017d, B:302:0x0181, B:303:0x0182, B:313:0x01ab, B:315:0x01c4, B:316:0x01c8, B:318:0x01eb, B:323:0x0217, B:327:0x0244, B:328:0x0253, B:332:0x0275, B:333:0x027a, B:335:0x0293, B:337:0x0299, B:338:0x029e, B:356:0x0305, B:358:0x030b, B:359:0x0323, B:361:0x0346, B:363:0x0351, B:364:0x0353, B:373:0x0367, B:374:0x037f, B:375:0x039f, B:392:0x03c9, B:394:0x03cc, B:396:0x03d2, B:398:0x03e6, B:399:0x03ee, B:401:0x040d, B:339:0x02ac), top: B:431:0x001e, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0117 A[Catch: all -> 0x0437, TryCatch #9 {, blocks: (B:236:0x001e, B:238:0x0036, B:241:0x0040, B:243:0x0057, B:249:0x0061, B:251:0x0067, B:253:0x0082, B:254:0x0086, B:256:0x009f, B:343:0x02b7, B:344:0x02dc, B:345:0x02e2, B:402:0x0419, B:403:0x0435, B:362:0x0350, B:260:0x00c7, B:262:0x00d9, B:263:0x00de, B:265:0x00eb, B:267:0x00f5, B:268:0x00f7, B:281:0x010b, B:282:0x010f, B:284:0x0117, B:286:0x011e, B:288:0x0132, B:289:0x0135, B:290:0x0138, B:292:0x0140, B:293:0x0145, B:294:0x016a, B:300:0x017d, B:302:0x0181, B:303:0x0182, B:313:0x01ab, B:315:0x01c4, B:316:0x01c8, B:318:0x01eb, B:323:0x0217, B:327:0x0244, B:328:0x0253, B:332:0x0275, B:333:0x027a, B:335:0x0293, B:337:0x0299, B:338:0x029e, B:356:0x0305, B:358:0x030b, B:359:0x0323, B:361:0x0346, B:363:0x0351, B:364:0x0353, B:373:0x0367, B:374:0x037f, B:375:0x039f, B:392:0x03c9, B:394:0x03cc, B:396:0x03d2, B:398:0x03e6, B:399:0x03ee, B:401:0x040d, B:339:0x02ac), top: B:431:0x001e, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x01ab A[Catch: all -> 0x0437, TRY_ENTER, TryCatch #9 {, blocks: (B:236:0x001e, B:238:0x0036, B:241:0x0040, B:243:0x0057, B:249:0x0061, B:251:0x0067, B:253:0x0082, B:254:0x0086, B:256:0x009f, B:343:0x02b7, B:344:0x02dc, B:345:0x02e2, B:402:0x0419, B:403:0x0435, B:362:0x0350, B:260:0x00c7, B:262:0x00d9, B:263:0x00de, B:265:0x00eb, B:267:0x00f5, B:268:0x00f7, B:281:0x010b, B:282:0x010f, B:284:0x0117, B:286:0x011e, B:288:0x0132, B:289:0x0135, B:290:0x0138, B:292:0x0140, B:293:0x0145, B:294:0x016a, B:300:0x017d, B:302:0x0181, B:303:0x0182, B:313:0x01ab, B:315:0x01c4, B:316:0x01c8, B:318:0x01eb, B:323:0x0217, B:327:0x0244, B:328:0x0253, B:332:0x0275, B:333:0x027a, B:335:0x0293, B:337:0x0299, B:338:0x029e, B:356:0x0305, B:358:0x030b, B:359:0x0323, B:361:0x0346, B:363:0x0351, B:364:0x0353, B:373:0x0367, B:374:0x037f, B:375:0x039f, B:392:0x03c9, B:394:0x03cc, B:396:0x03d2, B:398:0x03e6, B:399:0x03ee, B:401:0x040d, B:339:0x02ac), top: B:431:0x001e, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x043d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0C(Message message, C5QQ c5qq, Throwable th) throws Throwable {
        C2UC c2ucA04;
        String str;
        boolean z;
        Integer num;
        Integer num2;
        Message message2;
        boolean z2;
        String str2;
        long j;
        FbUserSession fbUserSession;
        SendError sendErrorA08;
        C2UC c2ucA00;
        String str3;
        synchronized (c5qq.A15) {
            c2ucA04 = A04(message, c5qq);
        }
        if (c2ucA04 != null) {
            synchronized (c2ucA04) {
                str = c2ucA04.A05;
            }
            if (str != null) {
                String str4 = message.A1q;
                if (str.equals(str4)) {
                    synchronized (c5qq.A15) {
                        c5qq.A12.remove(c5qq.A0K(message));
                        c5qq.A14 = false;
                        c5qq.A10.remove(message);
                        c5qq.A0y = null;
                        if (!c5qq.A13) {
                            z = false;
                            if (c5qq.A11.contains(str4)) {
                            }
                            c5qq.A13 = false;
                            c5qq.A11.remove(str4);
                            C30333EIp c30333EIp = A01(c5qq.A0J, message).A01;
                            num = c30333EIp.A03;
                            num2 = C0RG.A0Y;
                            if ((num == num2 || (str3 = c30333EIp.A04) == null || str4 == null || !str4.contains(str3)) && !z) {
                                boolean zIsConnected = ((C4F2) c5qq.A08.get()).isConnected();
                                boolean z3 = th instanceof FQP;
                                message2 = z3 ? ((FQP) th).failedMessage : null;
                                FbUserSession fbUserSession2 = c5qq.A01;
                                GKY gky = (GKY) C1C7.A04(fbUserSession2, 100659);
                                if (message2 == null || message2.A08().A02.shouldNotBeRetried) {
                                    C82823sl c82823slA0l = AbstractC93734aB.A0l(c5qq.A0R);
                                    if (z2) {
                                        Preconditions.checkNotNull(str4);
                                        ThreadKey threadKey = message.A0V;
                                        if (zIsConnected) {
                                            c82823slA0l.A0J(threadKey, "send_msg_future_fail_retry_now", str4);
                                            if (((C868442g) c5qq.A0a.get()).A02(fbUserSession2, threadKey)) {
                                                gky.A02(message);
                                            }
                                            c5qq.A08(message);
                                        } else {
                                            c82823slA0l.A0J(threadKey, "send_msg_future_fail_retry_later", str4);
                                            gky.A02(message);
                                            C0M4 c0m4 = c5qq.A0U;
                                            MessagingPerformanceLogger messagingPerformanceLoggerA0f = AbstractC93734aB.A0f(c0m4);
                                            Preconditions.checkNotNull(str4);
                                            messagingPerformanceLoggerA0f.A0o(str4, "retry_after_reconnect");
                                            AbstractC93734aB.A0f(c0m4).A0s(str4, (short) 53);
                                            synchronized (c5qq.A15) {
                                                try {
                                                    c2ucA00 = c5qq.A0s.A00(c5qq.A0K(message));
                                                    synchronized (c2ucA00) {
                                                        c2ucA00.A06.add(0, message);
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            synchronized (c2ucA00) {
                                                try {
                                                    C2UC.A00(c2ucA00);
                                                } catch (Throwable th3) {
                                                    throw th3;
                                                }
                                            }
                                            c2ucA00.A07 = -1L;
                                            C1OF c1of = (C1OF) c5qq.A0Q.get();
                                            FbUserSession fbUserSession3 = c5qq.A01;
                                            Preconditions.checkNotNull(threadKey);
                                            c1of.A09(fbUserSession3, threadKey, __redex_internal_original_name);
                                            A03(c5qq).A01(c5qq.A0x);
                                        }
                                        C4EB c4eb = c5qq.A04;
                                        if (!c4eb.BaV()) {
                                            c4eb.Cm1();
                                        }
                                    } else {
                                        Preconditions.checkNotNull(str4);
                                        ThreadKey threadKey2 = message.A0V;
                                        c82823slA0l.A0J(threadKey2, "send_msg_future_fail_no_retry", str4);
                                        GIA gia = (GIA) c5qq.A0Y.get();
                                        String message3 = th.getMessage();
                                        int iHashCode = str4 != null ? str4.hashCode() : 0;
                                        GIA.A00(gia).markerPoint(481238019, iHashCode, "error", message3);
                                        GIA.A00(gia).markerEnd(481238019, iHashCode, (short) 3);
                                        GSn gSn = (GSn) c5qq.A0Z.get();
                                        if (GSn.A06(message, gSn)) {
                                            HashMap map = gSn.A04;
                                            MontagePostReliabilityLogging montagePostReliabilityLogging = (MontagePostReliabilityLogging) map.get(GSn.A02(message));
                                            map.remove(GSn.A02(message));
                                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1178));
                                            if (c62112rgA0A.isSampled() && montagePostReliabilityLogging != null) {
                                                A07(c62112rgA0A, gSn, montagePostReliabilityLogging);
                                                c62112rgA0A.A7f("publish_method", "MULTIMEDIA");
                                                c62112rgA0A.A7f("composer_type", "status");
                                                c62112rgA0A.A7f("params", montagePostReliabilityLogging.toString());
                                                c62112rgA0A.A7f("error_details", th.getMessage());
                                                c62112rgA0A.A7f(TraceFieldType.ErrorCode, z3 ? ((FQP) th).failedMessage.A08().A02.toString() : null);
                                                c62112rgA0A.A7f("exception_message", th.getMessage());
                                                c62112rgA0A.A7f("exception_stack", Log.getStackTraceString(th));
                                                c62112rgA0A.Beo();
                                            }
                                        }
                                        Message message4 = z3 ? ((FQP) th).failedMessage : null;
                                        InterfaceC50553OYf interfaceC50553OYf = c5qq.A0t;
                                        Preconditions.checkNotNull(str4);
                                        interfaceC50553OYf.Cju(str4, th);
                                        Preconditions.checkNotNull(threadKey2);
                                        C2R7 c2r7 = new C2R7("send_failure");
                                        if (ThreadKey.A0m(threadKey2) || threadKey2.A1P()) {
                                            str2 = "thread_fbid";
                                            j = threadKey2.A04;
                                        } else {
                                            str2 = "other_user_id";
                                            j = threadKey2.A02;
                                        }
                                        c2r7.A0D(str2, j);
                                        c2r7.A0E("error_message", th.getMessage());
                                        if (message4 != null && (sendErrorA08 = message4.A08()) != null) {
                                            c2r7.A0E("error_detail", sendErrorA08.A03);
                                            c2r7.A0C(TraceFieldType.ErrorCode, sendErrorA08.A00);
                                            c2r7.A0E("original_exception", sendErrorA08.A07);
                                        }
                                        C193299Af.A00((C35291fi) c5qq.A0p.get()).A03(c2r7);
                                        Iterator it = ((C33795Fvq) c5qq.A0N.get()).A00.iterator();
                                        if (it.hasNext()) {
                                            it.next();
                                            throw AnonymousClass001.A0R("onFailure");
                                        }
                                        synchronized (c5qq.A15) {
                                            try {
                                                C32970FgM c32970FgMA03 = A03(c5qq);
                                                fbUserSession = c5qq.A01;
                                                synchronized (c32970FgMA03) {
                                                    if (c32970FgMA03.A01 == null) {
                                                        c32970FgMA03.A00 = 0L;
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        if (message4 != null) {
                                            C1OF c1of2 = (C1OF) c5qq.A0Q.get();
                                            Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_MESSAGE_TYPE_UPDATED");
                                            intentA08.putExtra("outgoing_message", message4);
                                            C1OF.A02(intentA08, c1of2);
                                        }
                                        ((C1OF) c5qq.A0Q.get()).A09(fbUserSession, threadKey2, __redex_internal_original_name);
                                        ((C70573Ma) c5qq.A0f.get()).A05(str4, 204);
                                        GKY gky2 = (GKY) C1C7.A04(fbUserSession, 100659);
                                        synchronized (gky2) {
                                            try {
                                                if (!gky2.A0C.A02(gky2.A01, threadKey2)) {
                                                    if (z3 && (th.getCause() instanceof FileNotFoundException)) {
                                                        GKY.A00(message, gky2, null, num2);
                                                    } else {
                                                        GKY.A00(message, gky2, null, C0RG.A00);
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                throw th5;
                                            }
                                        }
                                        if (str4 != null && ThreadKey.A0p(threadKey2)) {
                                            c5qq.A0q.get();
                                            if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341422657379212L)) {
                                                try {
                                                    C2TU c2tu = (C2TU) C273418w.A0D(((C463822g) c5qq.A0b.get()).A02);
                                                    long j2 = Long.parseLong(str4);
                                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c2tu, 0);
                                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new EGZ(1, j2, mailboxFutureImplA04, c2tu), false);
                                                } catch (NumberFormatException e) {
                                                    C18960nH.A0H(C18M.A00(801), "Failed to remove pending montage", e);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    synchronized (c5qq.A15) {
                                        try {
                                            z2 = A04(message2, c5qq) == null ? false : !r0.A08;
                                        } catch (Throwable th6) {
                                            throw th6;
                                        }
                                    }
                                    C82823sl c82823slA0l2 = AbstractC93734aB.A0l(c5qq.A0R);
                                    if (z2) {
                                    }
                                }
                            } else {
                                C82823sl c82823slA0l3 = AbstractC93734aB.A0l(c5qq.A0R);
                                Preconditions.checkNotNull(str4);
                                c82823slA0l3.A0J(message.A0V, "send_msg_future_fail_cancel", str4);
                                GIA.A00((GIA) c5qq.A0Y.get()).markerEnd(481238019, str4 != null ? str4.hashCode() : 0, (short) 4);
                                GSn gSn2 = (GSn) c5qq.A0Z.get();
                                if (GSn.A06(message, gSn2)) {
                                    HashMap map2 = gSn2.A04;
                                    MontagePostReliabilityLogging montagePostReliabilityLogging2 = (MontagePostReliabilityLogging) map2.get(GSn.A02(message));
                                    map2.remove(GSn.A02(message));
                                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "composer_post_cancel");
                                    if (c62112rgA0A2.isSampled() && montagePostReliabilityLogging2 != null) {
                                        A07(c62112rgA0A2, gSn2, montagePostReliabilityLogging2);
                                        c62112rgA0A2.A7f("composer_type", "status");
                                        c62112rgA0A2.A7f("params", montagePostReliabilityLogging2.toString());
                                        c62112rgA0A2.A6X(TraceFieldType.RetryCount, -1L);
                                        c62112rgA0A2.Beo();
                                    }
                                }
                                PendingSendQueueKey pendingSendQueueKeyA0K = c5qq.A0K(message);
                                synchronized (c5qq.A15) {
                                    try {
                                        C2UC c2uc = (C2UC) c5qq.A0s.A00.get(pendingSendQueueKeyA0K);
                                        if (c2uc != null) {
                                            C2UC.A00(c2uc);
                                            if (c2uc.A03()) {
                                                c5qq.A0s.A00.remove(pendingSendQueueKeyA0K);
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        throw th7;
                                    }
                                }
                                MessagingPerformanceLogger messagingPerformanceLoggerA0f2 = AbstractC93734aB.A0f(c5qq.A0U);
                                Preconditions.checkNotNull(str4);
                                messagingPerformanceLoggerA0f2.A0o(str4, "canceled");
                                ((C70573Ma) c5qq.A0f.get()).A05(str4, 204);
                            }
                        }
                        z = true;
                        c5qq.A13 = false;
                        c5qq.A11.remove(str4);
                        C30333EIp c30333EIp2 = A01(c5qq.A0J, message).A01;
                        num = c30333EIp2.A03;
                        num2 = C0RG.A0Y;
                        if (num == num2) {
                            boolean zIsConnected2 = ((C4F2) c5qq.A08.get()).isConnected();
                            boolean z32 = th instanceof FQP;
                            if (z32) {
                            }
                            FbUserSession fbUserSession22 = c5qq.A01;
                            GKY gky3 = (GKY) C1C7.A04(fbUserSession22, 100659);
                            if (message2 == null) {
                                C82823sl c82823slA0l22 = AbstractC93734aB.A0l(c5qq.A0R);
                                if (z2) {
                                }
                            }
                        } else {
                            boolean zIsConnected22 = ((C4F2) c5qq.A08.get()).isConnected();
                            boolean z322 = th instanceof FQP;
                            if (z322) {
                            }
                            FbUserSession fbUserSession222 = c5qq.A01;
                            GKY gky32 = (GKY) C1C7.A04(fbUserSession222, 100659);
                            if (message2 == null) {
                            }
                        }
                    }
                } else {
                    C82823sl c82823slA0l4 = AbstractC93734aB.A0l(c5qq.A0R);
                    String str5 = message.A1q;
                    Preconditions.checkNotNull(str5);
                    c82823slA0l4.A0J(message.A0V, "send_msg_future_fail_already_sent", str5);
                }
            }
        }
        A0E(c5qq);
    }

    public static void A0D(ThreadKey threadKey, C5QQ c5qq) {
        String str;
        long j;
        C2R7 c2r7 = new C2R7("queue_failure");
        if (ThreadKey.A0m(threadKey) || threadKey.A1P()) {
            str = "thread_fbid";
            j = threadKey.A04;
        } else {
            str = "other_user_id";
            j = threadKey.A02;
        }
        c2r7.A0D(str, j);
        C193299Af.A00((C35291fi) c5qq.A0p.get()).A03(c2r7);
    }

    public static void A0E(C5QQ c5qq) throws Throwable {
        int i;
        int i2;
        Message message;
        C0M4 c0m4 = c5qq.A0E;
        if (!((C02S) c0m4.get()).A02.equals(C02P.A0Q) && !((C02S) c0m4.get()).A02.equals(C02P.A0j)) {
            C02M.A05("SendMessageManager.maybeSendAnotherMessageSync", 1010714319);
            try {
                synchronized (c5qq.A15) {
                    try {
                        if (c5qq.A14) {
                            i2 = 199051309;
                        } else {
                            Message message2 = null;
                            while (true) {
                                synchronized (c5qq.A15) {
                                    try {
                                        C2U7 c2u7 = c5qq.A0s;
                                        message = null;
                                        if (A06(c2u7) != null) {
                                            for (C2UC c2uc : A06(c2u7)) {
                                                Message messageA02 = c5qq.A02(c2uc);
                                                if (messageA02 != null) {
                                                    boolean zEquals = c2uc.A04.equals(c5qq.A0K(messageA02));
                                                    String str = messageA02.A1q;
                                                    Preconditions.checkNotNull(str);
                                                    Preconditions.checkArgument(zEquals, "Message queueKey doesn't match, candidate: %s", str);
                                                }
                                                if (message == null || (messageA02 != null && messageA02.A04 < message.A04)) {
                                                    message = messageA02;
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (message == null) {
                                    i2 = 5927942;
                                    break;
                                }
                                if (message == message2) {
                                    throw AnonymousClass001.A0P("Message repeated");
                                }
                                if (c5qq.A0H(message)) {
                                    c5qq.A14 = true;
                                    SendMessageParams sendMessageParamsA05 = c5qq.A05(message);
                                    synchronized (c5qq.A15) {
                                        try {
                                            c5qq.A0y = message.A1q;
                                        } finally {
                                        }
                                    }
                                    C30631EYq c30631EYq = new C30631EYq(message, c5qq, sendMessageParamsA05);
                                    Bundle bundleA0G = C18N.A0G();
                                    bundleA0G.putParcelable("sendMessageParams", sendMessageParamsA05);
                                    C1E6.A0D(c30631EYq, C1ER.A00(C1EO.A00(bundleA0G, c5qq.A01, CallerContext.A06(C5QQ.class), (BlueServiceOperationFactory) c5qq.A07.get(), "send", -721355849), true));
                                    i2 = -1096283116;
                                    break;
                                }
                                message2 = message;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C02M.A00(i2);
            } catch (Throwable th3) {
                th = th3;
                i = 25384056;
                C02M.A00(i);
                throw th;
            }
        }
        Preconditions.checkState(!((C02S) c5qq.A0E.get()).A02.equals(C02P.A0X));
        C02M.A05("SendMessageManager.maybeSendAnotherMessageAsync", -1866201590);
        try {
            synchronized (c5qq.A15) {
                try {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    synchronized (c5qq.A15) {
                        C2U7 c2u72 = c5qq.A0s;
                        if (A06(c2u72) != null) {
                            for (C2UC c2uc2 : A06(c2u72)) {
                                if (!c5qq.A12.contains(c2uc2.A04)) {
                                    Message messageA022 = c5qq.A02(c2uc2);
                                    Set set = c5qq.A12;
                                    if (256 - set.size() > 0 && messageA022 != null && c5qq.A0H(messageA022)) {
                                        set.add(c5qq.A0K(messageA022));
                                        arrayListA0t.add(messageA022);
                                    }
                                }
                            }
                        }
                    }
                    if (arrayListA0t.isEmpty()) {
                        AbstractC93734aB.A0l(c5qq.A0R).A0J(null, "dequeue_no_msg", "");
                        i2 = 1640850614;
                    } else {
                        c5qq.A10.addAll(arrayListA0t);
                        int size = arrayListA0t.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Message message3 = (Message) arrayListA0t.get(i3);
                            C0M4 c0m42 = c5qq.A0R;
                            C82823sl c82823slA0l = AbstractC93734aB.A0l(c0m42);
                            FbUserSession fbUserSession = c5qq.A01;
                            String str2 = message3.A1q;
                            Preconditions.checkNotNull(str2);
                            ThreadKey threadKey = message3.A0V;
                            c82823slA0l.A0J(threadKey, "dequeue_send_msg", str2);
                            SendMessageParams sendMessageParamsA052 = c5qq.A05(message3);
                            Message message4 = sendMessageParamsA052.A05;
                            if (!message4.A18.isEmpty()) {
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putParcelable("sendMessageParams", sendMessageParamsA052);
                                C1ER.A00(C1EO.A00(bundleA0G2, fbUserSession, CallerContext.A06(C5QQ.class), (BlueServiceOperationFactory) c5qq.A07.get(), C18M.A00(452), -825386759), true);
                            }
                            try {
                                if (((C868442g) c5qq.A0a.get()).A02(fbUserSession, message4.A0V)) {
                                    G0T g0t = (G0T) c5qq.A0m.get();
                                    int i4 = sendMessageParamsA052.A01;
                                    C24750yX.A0G(fbUserSession, 0);
                                    String str3 = message4.A1q;
                                    int iHashCode = str3 != null ? str3.hashCode() : 0;
                                    C0M4 c0m43 = g0t.A00.A00;
                                    ((MontageQuickPerformanceLogger) c0m43.get()).A02(fbUserSession, 481235331, iHashCode);
                                    ImmutableList immutableList = message4.A18;
                                    C24750yX.A0C(immutableList);
                                    MediaResource mediaResource = (MediaResource) AbstractC12100Xa.A0V(immutableList);
                                    if (mediaResource != null) {
                                        ((MontageQuickPerformanceLogger) c0m43.get()).A03(mediaResource, 481235331, iHashCode);
                                    }
                                    MontageQuickPerformanceLogger.A00((MontageQuickPerformanceLogger) c0m43.get()).markerAnnotate(481235331, iHashCode, "montage_retry", i4);
                                    MontageQuickPerformanceLogger.A00((MontageQuickPerformanceLogger) c0m43.get()).markerAnnotate(481235331, iHashCode, "entry_point", (String) message4.A1B.get("entry_point"));
                                }
                                C1E6.A0E(new H8K(0, message3, sendMessageParamsA052, c5qq), ((AnonymousClass469) c5qq.A0g.get()).submit(new HGH(4, c5qq, message3, sendMessageParamsA052)), C18N.A14(c5qq.A0T(message3) ? c5qq.A06 : c5qq.A0o));
                            } catch (RejectedExecutionException e) {
                                AbstractC93734aB.A0l(c0m42).A0K(threadKey, "err_send_msg_submit_reject", str2, AbstractC10760Rg.A0V("send_queue_size: ", c5qq.A12.size()), e);
                                throw e;
                            }
                        }
                        i2 = -462773221;
                    }
                } finally {
                }
            }
            C02M.A00(i2);
        } catch (Throwable th4) {
            th = th4;
            i = -2020397798;
            C02M.A00(i);
            throw th;
        }
    }

    public static void A0F(C5QQ c5qq, boolean z) {
        synchronized (c5qq.A15) {
            C2U7 c2u7 = c5qq.A0s;
            if (A06(c2u7) != null) {
                for (C2UC c2uc : A06(c2u7)) {
                    if (z || c2uc.A07 == -1) {
                        c2uc.A07 = 0L;
                        if (z) {
                            synchronized (c2uc) {
                                c2uc.A00 = 0;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
    }

    private boolean A0G(Message message) {
        C152397Aw c152397AwA01;
        EnumC30327EIj enumC30327EIj;
        EnumC30327EIj enumC30327EIj2;
        C2UC c2ucA04;
        C4DA c4daA00 = C82883ss.A00((C82883ss) ((C2U5) this.A0j.get()).A01.get(), message);
        Object[] objArr = this.A15;
        synchronized (objArr) {
            c152397AwA01 = A01(this.A0J, message);
        }
        if ((c4daA00 == C4DA.VIDEO_CLIP && c152397AwA01.A00 == EnumC30327EIj.FAILED && !((C117485fd) this.A0I.get()).A01(c152397AwA01)) || ((enumC30327EIj = c152397AwA01.A00) == (enumC30327EIj2 = EnumC30327EIj.FAILED) && C18N.A1X(C1CO.A08(), 36313085199325747L) && C117485fd.A00(c152397AwA01))) {
            return false;
        }
        if (((c4daA00 != C4DA.PHOTOS && c4daA00 != C4DA.AUDIO_CLIP) || enumC30327EIj != enumC30327EIj2 || ((C117485fd) this.A0I.get()).A01(c152397AwA01)) && c4daA00 != C4DA.PAYMENT) {
            synchronized (objArr) {
                c2ucA04 = A04(message, this);
            }
            if (c2ucA04 != null) {
                if (C18P.A0E(this.A0W) - c2ucA04.A01() <= C18N.A0B(C1CO.A08(), 36592185059443282L) * 60000) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean A0H(Message message) {
        C0M4 c0m4 = this.A0J;
        EnumC30327EIj enumC30327EIj = A01(c0m4, message).A00;
        switch (enumC30327EIj.ordinal()) {
            case 1:
                throw C18P.A0d(enumC30327EIj, C18M.A00(311), AnonymousClass001.A0k());
            case 2:
            case 4:
            default:
                A09(message);
                return true;
            case 3:
                A09(message);
                if (A0G(message) && ((C4F2) this.A08.get()).isConnected()) {
                    ((HRG) c0m4.get()).ARr(message);
                    AggregatedReliabilityLogger aggregatedReliabilityLogger = (AggregatedReliabilityLogger) this.A05.get();
                    FbUserSession fbUserSession = this.A01;
                    synchronized (aggregatedReliabilityLogger) {
                        C104134tx c104134tx = aggregatedReliabilityLogger.A04;
                        synchronized (c104134tx) {
                            if (C104134tx.A03(c104134tx) && C104134tx.A05(message)) {
                                C0CO.A02(c104134tx.A00);
                                LinkedHashMap linkedHashMap = c104134tx.A00;
                                String str = message.A1q;
                                AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00 = (AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo) linkedHashMap.get(str);
                                if (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00 == null) {
                                    aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00 = C104134tx.A00(fbUserSession, c104134tx, message);
                                    if (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00 != null) {
                                        c104134tx.A00.put(str, aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00);
                                    }
                                }
                                aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00.preparationAttempts++;
                                C104134tx.A02(c104134tx);
                            }
                        }
                    }
                    A08(message);
                    return false;
                }
                return true;
            case 5:
                ((HRG) c0m4.get()).ARr(message);
                return false;
        }
    }

    public static boolean A0I(C5QQ c5qq, String str) {
        synchronized (c5qq.A15) {
            Iterator it = c5qq.A10.iterator();
            while (it.hasNext()) {
                String str2 = AbstractC93734aB.A0h(it).A1q;
                if (str2 != null && str2.equals(str)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean A0J(Integer num, String str) {
        return str.equals(AbstractC33014Fhr.A00(num));
    }

    public PendingSendQueueKey A0K(Message message) {
        int i;
        C2U5 c2u5 = (C2U5) this.A0j.get();
        C02M.A05("SendStateHelper.queueKeyForMessage", -1991898437);
        try {
            PendingSendQueueKey pendingSendQueueKey = message.A0Q;
            if (pendingSendQueueKey != null) {
                i = 926763059;
            } else {
                int iOrdinal = C82883ss.A00((C82883ss) c2u5.A01.get(), message).ordinal();
                pendingSendQueueKey = new PendingSendQueueKey(iOrdinal != 8 ? (iOrdinal == 6 || iOrdinal == 7) ? C2U8.LIGHT_MEDIA : C2U8.NORMAL : C2U8.VIDEO, message.A0V);
                i = -393678082;
            }
            C02M.A00(i);
            return pendingSendQueueKey;
        } catch (Throwable th) {
            C02M.A00(-1593097238);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x00b8, code lost:
    
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C155797Qr A0L(ThreadKey threadKey, String str) {
        C155797Qr c155797Qr;
        String str2;
        long jA01;
        int i;
        synchronized (this.A15) {
            Iterator it = this.A10.iterator();
            while (true) {
                c155797Qr = null;
                if (it.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    if (str.equals(messageA0h.A1q) && this.A12.contains(A0K(messageA0h))) {
                        C2UC c2ucA04 = A04(messageA0h, this);
                        if (c2ucA04 != null) {
                            synchronized (c2ucA04) {
                                try {
                                    i = c2ucA04.A00;
                                } finally {
                                }
                            }
                            C152397Aw c152397AwA01 = A01(this.A0J, messageA0h);
                            long jA012 = c2ucA04.A01();
                            c155797Qr = new C155797Qr();
                            c155797Qr.A00 = i;
                            c155797Qr.A01 = c152397AwA01;
                            c155797Qr.A02 = Long.valueOf(jA012);
                        }
                    }
                } else {
                    int i2 = 0;
                    for (C2U8 c2u8 : C2U8.values()) {
                        Object obj = this.A0s.A00.get(new PendingSendQueueKey(c2u8, threadKey));
                        C2UC c2uc = (C2UC) obj;
                        if (c2uc != null) {
                            Iterator it2 = c2uc.A02().iterator();
                            while (it2.hasNext()) {
                                Message messageA0h2 = AbstractC93734aB.A0h(it2);
                                if (str.equals(messageA0h2.A1q)) {
                                    synchronized (obj) {
                                        try {
                                            str2 = c2uc.A05;
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    if (str.equals(str2)) {
                                        synchronized (obj) {
                                            try {
                                                i2 = c2uc.A00;
                                            } finally {
                                            }
                                        }
                                        jA01 = c2uc.A01();
                                    } else {
                                        jA01 = -1;
                                    }
                                    C152397Aw c152397AwA012 = A01(this.A0J, messageA0h2);
                                    c155797Qr = new C155797Qr();
                                    c155797Qr.A00 = i2;
                                    c155797Qr.A01 = c152397AwA012;
                                    c155797Qr.A02 = Long.valueOf(jA01);
                                }
                            }
                        }
                    }
                }
            }
        }
        return c155797Qr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC62992t9 A0M(Message message, String str) {
        C2AC c2acA00;
        C82823sl c82823slA0l = AbstractC93734aB.A0l(this.A0R);
        String str2 = message.A1q;
        Preconditions.checkNotNull(str2);
        ThreadKey threadKey = message.A0V;
        c82823slA0l.A0J(threadKey, "start_async_send", str2);
        Preconditions.checkNotNull(threadKey);
        Preconditions.checkArgument(C18O.A1W(message.A04(), C2A9.A0M));
        C5QF c5qf = new C5QF(message);
        c5qf.A06(Publicity.A02);
        c5qf.A2C = true;
        Message messageA0g = AbstractC93734aB.A0g(c5qf);
        ThreadKey threadKey2 = messageA0g.A0V;
        boolean zA0t = ThreadKey.A0t(threadKey2);
        if (!zA0t) {
            C0M4 c0m4 = this.A0f;
            SettableFuture settableFutureA03 = ((C70573Ma) c0m4.get()).A03(messageA0g);
            C70573Ma c70573Ma = (C70573Ma) c0m4.get();
            String str3 = messageA0g.A1q;
            Preconditions.checkNotNull(str3);
            c70573Ma.A04(str3, 100);
            if (A0T(messageA0g)) {
                A0B(messageA0g, this);
                return settableFutureA03;
            }
            ((ExecutorService) this.A0o.get()).submit(new RunnableC36056HCy(message, this));
            return settableFutureA03;
        }
        Map map = this.A0z;
        synchronized (map) {
            if (map.containsKey(threadKey2)) {
                c2acA00 = C2AA.A00(new C35925H7p(messageA0g, this, str), (ListenableFuture) map.get(threadKey2), C18N.A14(this.A0e));
            } else {
                C34633Gcj c34633Gcj = (C34633Gcj) this.A0i.get();
                c34633Gcj.A01.A01();
                Preconditions.checkNotNull(threadKey2);
                Preconditions.checkArgument(zA0t);
                SettableFuture settableFutureA0f = C18N.A0f();
                Map map2 = c34633Gcj.A0A;
                String str4 = messageA0g.A1q;
                map2.put(str4, settableFutureA0f);
                try {
                    long jA02 = c34633Gcj.A09.A02();
                    Preconditions.checkNotNull(threadKey2);
                    Preconditions.checkArgument(zA0t);
                    GKE gke = c34633Gcj.A08;
                    ImmutableList immutableList = GKE.A01(threadKey2, gke).A01;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    int size = immutableList.size();
                    for (int i = 0; i < size; i++) {
                        ParticipantInfo participantInfo = (ParticipantInfo) immutableList.get(i);
                        if (Platform.stringIsNullOrEmpty(participantInfo.A0G.f3830id)) {
                            C18N.A0I(c34633Gcj.A03).DBI("optimistic-groups-null-user-id", AbstractC93744aC.A0u("Null user id passed: ", participantInfo.A0G));
                        } else {
                            C1CP c1cp = new C1CP();
                            c1cp.A04(participantInfo.A0G.f3830id);
                            builderA0x.add((Object) new User(c1cp));
                        }
                    }
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ImmutableList immutableListBuild = builderA0x.build();
                    C2N6.A07(immutableListBuild, "participants");
                    HashSet hashSetA0e = AbstractC93764aE.A0e("participants", hashSetA0x, hashSetA0x);
                    String str5 = GKE.A01(threadKey2, gke).A02;
                    TriState triStateValueOf = TriState.valueOf(false);
                    C2N6.A07(triStateValueOf, "isPendingMontageThread");
                    String strName = messageA0g.A04().name();
                    LoggingParams loggingParams = new LoggingParams();
                    C2N6.A07(triStateValueOf, "isPendingMontageThread");
                    loggingParams.A00 = triStateValueOf;
                    loggingParams.A01 = strName;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    CreateCustomizableGroupParams createCustomizableGroupParams = new CreateCustomizableGroupParams(null, null, null, null, null, null, loggingParams, null, null, immutableListBuild, str5, str, null, null, A00(GKE.A01(threadKey2, gke).A02).mValue, null, null, null, hashSetA0e, jA02, false, false, C18O.A1W(threadKey2.A06, C2M9.A0O), true);
                    FOW fowA00 = A00(GKE.A01(threadKey2, c34633Gcj.A08).A02);
                    c34633Gcj.A06.A06(fowA00, FO5.OMNIPICKER_SHEET, FNk.COMPLETE_GROUP_CREATION, null, createCustomizableGroupParams.A05(), createCustomizableGroupParams.A0E);
                    ((CreateGroupAggregatedLatencyLogger) c34633Gcj.A02.get()).A03(c34633Gcj.A00, createCustomizableGroupParams.A00);
                    C2AH c2ahA01 = c34633Gcj.A07.A01(createCustomizableGroupParams, true);
                    C1E6.A0C(c34633Gcj.A04, new H8O(3, c34633Gcj, messageA0g, fowA00, createCustomizableGroupParams), c2ahA01);
                } catch (C79293mL e) {
                    C18N.A0I(c34633Gcj.A03).softReport(ECE.A00(379), AnonymousClass001.A0Z(threadKey2, ECE.A00(369), AnonymousClass001.A0k()), e);
                    c34633Gcj.A01.A01();
                    SettableFuture settableFuture = (SettableFuture) c34633Gcj.A0A.remove(str4);
                    if (settableFuture != null) {
                        settableFuture.setException(e);
                    }
                }
                c2acA00 = C2AA.A00(new H83(this, str, 2), settableFutureA0f, C18N.A14(this.A0e));
            }
            map.put(threadKey2, c2acA00);
        }
        return c2acA00;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public ListenableFuture A0N(C5QV c5qv, final InterfaceC114275Yq interfaceC114275Yq, Message message, final FT8 ft8, NavigationTrigger navigationTrigger, String str, String str2, final boolean z) throws NumberFormatException {
        ListenableFuture c1fj;
        int size;
        boolean z2;
        InterfaceC878647k h83;
        AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T;
        C5VY c5vy;
        String str3;
        C4IA.A02(message);
        ThreadKey threadKey = message.A0V;
        String str4 = message.A1r;
        ImmutableList immutableList = message.A18;
        int i = C0DB.A00(immutableList) ? 4 : 1;
        String str5 = navigationTrigger.A05;
        int i2 = 0;
        switch (str5.hashCode()) {
            case 618524045:
                if (str5.equals("messenger_montage_inbox_composer")) {
                    i2 = 160;
                    break;
                }
                break;
            case 787015593:
                if (str5.equals("thread_view_messages_fragment_unknown")) {
                    i2 = 161;
                    break;
                }
                break;
            case 1930793395:
                if (str5.equals("thread_list")) {
                    i2 = 162;
                    break;
                }
                break;
        }
        Long lValueOf = Long.valueOf(Integer.valueOf(i2).intValue());
        C51R c51r = navigationTrigger.A01;
        ArrayList arrayList = new ArrayList(Arrays.asList(lValueOf, Long.valueOf(c51r.f380id), Long.valueOf(C5QO.A00(threadKey).intValue())));
        if (!TextUtils.isEmpty(str4)) {
            ((C105094wT) this.A0c.get()).A06(str4, arrayList, i, 2203);
        }
        if (threadKey != null && (ThreadKey.A0q(threadKey) || threadKey.A1L())) {
            long jA0w = threadKey.A0w();
            C56K c56kB6u = threadKey.A1L() ? C56K.A08 : ((DefaultPresenceManager) ((C46M) this.A0d.get())).B6u(AbstractC93744aC.A0P(jA0w), -1);
            C81393qD c81393qD = (C81393qD) this.A0G.get();
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 1);
            if (C18N.A1X(C104234uA.A00(C81393qD.A01(c81393qD)), 72341444131625884L)) {
                String str6 = navigationTrigger.A08;
                String str7 = "inbox";
                if (str6 != null && str6.equals("horizontal_tile_item")) {
                    str3 = "an";
                } else if (str5.equals("montage_and_active_now:an_tray_story_reply")) {
                    str3 = "story";
                } else {
                    str3 = XplatRemoteAsset.UNKNOWN;
                    str7 = XplatRemoteAsset.UNKNOWN;
                }
                C81393qD.A02(fbUserSession, c81393qD, str7, str3, ConstantsKt.CAMERA_ID_FRONT, 5, -1, C81393qD.A00(c81393qD, c56kB6u), jA0w);
            }
        }
        this.A0X.get();
        if (C0DB.A00(immutableList)) {
            int size2 = immutableList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (AbstractC93734aB.A0r(immutableList, i3).A0R == C5VO.A0G) {
                    c1fj = (C18N.A1X(C1CO.A08(), 36321301471708635L) ? (AnonymousClass469) this.A06.get() : new C85283yB()).submit(new HGH(5, this, message, immutableList));
                }
            }
            c1fj = new C1FJ(message);
        } else {
            c1fj = new C1FJ(message);
        }
        if (ThreadKey.A0Y(threadKey)) {
            final C51R c51r2 = C51R.A13;
            if (!str5.equals(c51r2.toString().toLowerCase())) {
                c51r2 = str5.equals("hot_like_reply_intent") ? C51R.A7A : c51r;
            }
            return C2AA.A00(new InterfaceC878647k() { // from class: X.EGb
                @Override // p000X.InterfaceC878647k
                public final ListenableFuture A8o(Object obj) {
                    C5QQ c5qq = this;
                    boolean z3 = z;
                    C51R c51r3 = c51r2;
                    FT8 ft82 = ft8;
                    InterfaceC114275Yq interfaceC114275Yq2 = interfaceC114275Yq;
                    Message message2 = (Message) obj;
                    C463822g c463822g = (C463822g) c5qq.A0b.get();
                    if (message2 != null) {
                        return c463822g.A02(interfaceC114275Yq2, message2, ft82, c51r3, false, z3);
                    }
                    Preconditions.checkNotNull(message2);
                    throw C0RU.createAndThrow();
                }
            }, c1fj, C26G.A01);
        }
        C02M.A05("SendMessageManager.start", -2121855838);
        if (((C54182bI) this.A0A.get()).A00(threadKey)) {
            if (str.equals("NewBroadcastFlow") && c5qv == C5QV.A1H) {
                this.A0k.get();
                if (C18N.A1X(C1CO.A0A(this.A01), 36317556261270189L) && ThreadKey.A0a(threadKey)) {
                    this.A0D.get();
                }
            }
            return ((C463822g) this.A0b.get()).A02(interfaceC114275Yq, message, ft8, AbstractC113885Vw.A01(navigationTrigger, str, c5qv.toString()), false, z);
        }
        C02M.A00(-419972156);
        this.A0L.get();
        String str8 = message.A1q;
        Preconditions.checkNotNull(str8);
        Long.parseLong(str8);
        C190778yY c190778yY = new C190778yY(navigationTrigger, this, 8);
        Executor executor = C26G.A01;
        C2AH c2ahA02 = C2AA.A02(c190778yY, c1fj, executor);
        if (ThreadKey.A0s(threadKey)) {
            h83 = new C35924H7o(this, 1);
        } else {
            if (ThreadKey.A0p(threadKey) && str.equals("startup_retry")) {
                C1E6.A0E(new EG8(this, 4), c1fj, executor);
            }
            C0M4 c0m4 = this.A0U;
            AbstractC93734aB.A0f(c0m4).A0o(str8, navigationTrigger.A0C());
            AbstractC93734aB.A0f(c0m4).A0o(str8, str);
            C35211fZ c35211fZ = (C35211fZ) this.A0S.get();
            C2R7 c2r7 = new C2R7(ECE.A00(204));
            c2r7.A0E("pigeon_reserved_keyword_module", str);
            c2r7.A0E("navigation_trigger", navigationTrigger.A0C());
            ImmutableMap immutableMap = navigationTrigger.A03;
            C24750yX.A0C(immutableMap);
            if (!immutableMap.isEmpty()) {
                C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMap.entrySet());
                while (c4ggA0e.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
                    C24750yX.A0F(entryA13);
                    c2r7.A0E(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
            }
            if (c5qv != null) {
                c2r7.A0E("message_send_trigger", c5qv.toString());
            }
            ContentAppAttribution contentAppAttribution = message.A0A;
            if (contentAppAttribution != null) {
                c2r7.A0E("platform_app_id", contentAppAttribution.A04);
            }
            if (C2A7.A0H(message)) {
                c2r7.A0G("has_text", true);
            }
            if (!immutableList.isEmpty() && AbstractC93734aB.A0r(immutableList, 0).A03()) {
                c2r7.A0G("has_gif", true);
            }
            if (threadKey != null && ThreadKey.A0u(threadKey)) {
                c2r7.A0A(Long.valueOf(threadKey.A04), "sms_tid");
            }
            C3Im c3ImA01 = C35231fb.A01(message);
            int i4 = c3ImA01.A03;
            int i5 = c3ImA01.A06;
            int i6 = c3ImA01.A00;
            int i7 = c3ImA01.A05;
            int i8 = c3ImA01.A01;
            int i9 = c3ImA01.A04;
            int i10 = c3ImA01.A02;
            ImmutableListMultimap.A02(c3ImA01.A08);
            ImmutableList.copyOf((Collection) c3ImA01.A09);
            if (i8 > 0) {
                c2r7.A0G("has_like", true);
            }
            if (i7 > 0) {
                c2r7.A0G("has_sticker", true);
            }
            if (i4 > 0) {
                c2r7.A0C("num_photos", i4);
            }
            if (i5 > 0) {
                c2r7.A0C("num_videos", i5);
            }
            if (i6 > 0) {
                c2r7.A0C("num_audio_clips", i6);
            }
            if (i9 > 0) {
                c2r7.A0C("num_share_attachments", i9);
            }
            if (i10 > 0) {
                c2r7.A0G("has_payment", true);
            }
            C182368i6.A00((C35291fi) C273418w.A0D(c35211fZ.A05)).A03(c2r7);
            synchronized (this.A15) {
                C2UC c2ucA04 = A04(message, this);
                if (c2ucA04 == null) {
                    size = 0;
                } else {
                    synchronized (c2ucA04) {
                        size = c2ucA04.A06.size();
                    }
                }
            }
            C82823sl c82823slA0l = AbstractC93734aB.A0l(this.A0R);
            String string = ((C4F2) this.A08.get()).Ag3().toString();
            C24750yX.A0G(str, 1);
            C24750yX.A0G(string, 3);
            C82863sq c82863sq = c82823slA0l.A02;
            String strA00 = C18M.A00(173);
            String strA02 = C82823sl.A02(c82823slA0l);
            String strA0C = navigationTrigger.A0C();
            C27U c27u = c82823slA0l.A0J;
            synchronized (c27u) {
                z2 = c27u.A04;
            }
            HashMap mapA00 = C82863sq.A00("offline_threading_id", str8, strA00, strA02, "trigger", strA0C, "mqtt_state", string, "connect_sent", String.valueOf(z2), "thread_q_Size", String.valueOf(size));
            C82823sl.A06(threadKey, mapA00);
            c82863sq.A01(mapA00);
            c82823slA0l.A01.A07("msg_send_click", null, null, null, str, mapA00);
            C0M4 c0m42 = this.A05;
            AggregatedReliabilityLogger aggregatedReliabilityLogger = (AggregatedReliabilityLogger) c0m42.get();
            FbUserSession fbUserSession2 = this.A01;
            synchronized (aggregatedReliabilityLogger) {
                C104134tx c104134tx = aggregatedReliabilityLogger.A04;
                synchronized (c104134tx) {
                    if (C104134tx.A03(c104134tx) && C104134tx.A05(message)) {
                        if (AbstractC93754aD.A0T(c104134tx, str8) != null) {
                            C104134tx.A02(c104134tx);
                        } else {
                            AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00 = C104134tx.A00(fbUserSession2, c104134tx, message);
                            if (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00 != null) {
                                if (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00.sendSource == null && c5qv != null) {
                                    switch (c5qv.ordinal()) {
                                        case 9:
                                            c5vy = C5VY.A0I;
                                            break;
                                        case 13:
                                            c5vy = C5VY.A05;
                                            break;
                                        case 14:
                                            c5vy = C5VY.A07;
                                            break;
                                        case 15:
                                            c5vy = C5VY.A0E;
                                            break;
                                        case 16:
                                            c5vy = C5VY.A0F;
                                            break;
                                        case 17:
                                            c5vy = C5VY.A08;
                                            break;
                                        case 18:
                                            c5vy = C5VY.A0G;
                                            break;
                                        case 19:
                                            c5vy = C5VY.A0H;
                                            break;
                                        case 20:
                                            c5vy = C5VY.A0D;
                                            break;
                                        case 52:
                                            c5vy = C5VY.A0l;
                                            break;
                                        case 75:
                                            c5vy = C5VY.A0R;
                                            break;
                                        case 76:
                                            c5vy = C5VY.A0m;
                                            break;
                                        default:
                                            c5vy = C5VY.A0q;
                                            break;
                                    }
                                    if (c5vy != C5VY.A0q) {
                                        String str9 = c5vy.analyticsName;
                                        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00.sendSource = str9;
                                        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00.entryPoint = str9;
                                        aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00.mediaSource = C5VZ.A07.analyticsName;
                                    }
                                }
                                C104134tx.A01(aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00, c104134tx, message);
                                c104134tx.A00.put(str8, aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA00);
                                C104134tx.A02(c104134tx);
                            }
                        }
                    }
                }
                C104144ty c104144ty = aggregatedReliabilityLogger.A05;
                String strA01 = c104144ty.A02.A01(fbUserSession2, message);
                C104194u3 c104194u3 = new C104194u3();
                c104194u3.A00 = strA01;
                ELR elr = c104144ty.A00;
                C0CO.A02(str8);
                elr.A05(c104194u3, str8);
                if (AggregatedReliabilityLogger.A02(aggregatedReliabilityLogger) && AggregatedReliabilityLogger.A04(threadKey)) {
                    LinkedHashMap linkedHashMap = aggregatedReliabilityLogger.A00;
                    Preconditions.checkNotNull(linkedHashMap);
                    if (!linkedHashMap.containsKey(str8)) {
                        Preconditions.checkNotNull(threadKey);
                        aggregatedReliabilityLogger.A00.put(str8, new AggregatedReliabilityLogger.ReliabilityInfo(aggregatedReliabilityLogger.A02.now(), aggregatedReliabilityLogger.A06.A01(fbUserSession2, message), threadKey.A1L() ? "g" : "c", C18O.A0g(threadKey)));
                    }
                }
            }
            String str10 = (String) message.A1B.get("parent_msg_id");
            if (!AbstractC29281Ij.A0A(str10)) {
                AggregatedReliabilityLogger aggregatedReliabilityLogger2 = (AggregatedReliabilityLogger) c0m42.get();
                synchronized (aggregatedReliabilityLogger2) {
                    C104134tx c104134tx2 = aggregatedReliabilityLogger2.A04;
                    synchronized (c104134tx2) {
                        if (!AbstractC29281Ij.A0A(str8) && C104134tx.A03(c104134tx2) && (aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T = AbstractC93754aD.A0T(c104134tx2, str8)) != null) {
                            aggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfoA0T.parentMessageId = str10;
                            C104134tx.A02(c104134tx2);
                        }
                    }
                }
            }
            h83 = new H83(this, str2, 1);
            executor = C1E5.A01;
        }
        return C2AA.A00(h83, c2ahA02, executor);
    }

    public ListenableFuture A0O(C5QV c5qv, Message message, NavigationTrigger navigationTrigger, String str) {
        return A0N(c5qv, null, message, null, navigationTrigger, str, null, false);
    }

    public ListenableFuture A0P(C5QV c5qv, Message message, NavigationTrigger navigationTrigger, String str, boolean z) {
        return A0N(c5qv, null, message, null, navigationTrigger, str, null, z);
    }

    public List A0Q(ThreadKey threadKey) {
        List listA05;
        synchronized (this.A15) {
            synchronized (this.A15) {
                LinkedHashMultimap linkedHashMultimap = this.A0w;
                if (((AbstractMapBasedMultimap) linkedHashMultimap).A01.containsKey(threadKey)) {
                    Iterator it = linkedHashMultimap.AWR(threadKey).iterator();
                    long jA0E = C18P.A0E(this.A0W);
                    while (it.hasNext()) {
                        String str = AbstractC93734aB.A0h(it).A1q;
                        if (str == null) {
                            it.remove();
                        }
                        InterfaceC50553OYf interfaceC50553OYf = this.A0u;
                        Preconditions.checkNotNull(str);
                        Long l = (Long) interfaceC50553OYf.AsH(str);
                        if (l == null || jA0E - l.longValue() > LocationComponentOptions.STALE_STATE_DELAY_MS) {
                            it.remove();
                        }
                    }
                }
            }
            listA05 = AbstractC29301Ir.A05(AbstractC29301Ir.A02(AbstractC88604Ay.A02(this.A0w.AWR(threadKey), this.A0v.AWR(threadKey))));
        }
        return listA05;
    }

    public void A0R(Message message, String str) {
        MessagingPerformanceLogger messagingPerformanceLoggerA0f = AbstractC93734aB.A0f(this.A0U);
        String str2 = message.A1q;
        Preconditions.checkNotNull(str2);
        messagingPerformanceLoggerA0f.A0o(str2, "retry_send");
        long jA0D = C18P.A0D(this.A09);
        C5QF c5qf = new C5QF(message);
        c5qf.A05(C2A9.A0M);
        c5qf.A07(SendError.A08);
        c5qf.A0Q = A0K(message);
        c5qf.A05 = jA0D;
        c5qf.A04 = jA0D;
        Message messageA0g = AbstractC93734aB.A0g(c5qf);
        C1OF c1of = (C1OF) this.A0Q.get();
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_MESSAGE_TYPE_UPDATED");
        intentA08.putExtra("outgoing_message", messageA0g);
        C1OF.A02(intentA08, c1of);
        ThreadKey threadKey = messageA0g.A0V;
        if (ThreadKey.A0Y(threadKey) || ((C54182bI) this.A0A.get()).A00(threadKey)) {
            ((C463822g) this.A0b.get()).A02(null, messageA0g, null, C51R.A9M, true, false);
        } else {
            A0M(messageA0g, str);
        }
    }

    public void A0S(ThreadKey threadKey) {
        synchronized (this.A15) {
            LinkedHashMultimap linkedHashMultimap = this.A0w;
            if (((AbstractMapBasedMultimap) linkedHashMultimap).A01.containsKey(threadKey)) {
                linkedHashMultimap.CoB(threadKey);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0T(Message message) {
        boolean z;
        if (!((C868442g) this.A0a.get()).A02(this.A01, message.A0V)) {
            this.A0P.get();
            z = C2A7.A0F(message);
        }
        return !z;
    }

    @Override // p000X.C4H3
    public void AG0() {
        C4EB c4eb = this.A04;
        if (c4eb.BaV()) {
            c4eb.DGl();
        }
        C2U7 c2u7 = this.A0s;
        if (A06(c2u7) != null) {
            for (C2UC c2uc : A06(c2u7)) {
                if (c2uc != null) {
                    c2uc.A07 = -2L;
                }
            }
        }
        this.A02.DGl();
        this.A03.DGl();
        C18N.A14(this.A0o).execute(new HB2(this));
    }
}
