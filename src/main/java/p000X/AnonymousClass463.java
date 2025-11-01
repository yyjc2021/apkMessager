package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.view.ContextThemeWrapper;
import com.facebook.acra.util.JavaProcFileReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.activities.ZeroRatingActivity;
import com.facebook.rtc.activities.integrityprecall.MinorSafetyNoticeActivity;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.facebook.webrtc.models.FbWebrtcDataMessageHeader;
import com.facebook.webrtc.models.FbWebrtcGenericDataMessage;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.463 */
/* loaded from: classes3.dex */
public final class AnonymousClass463 {
    public final Context A00;
    public final FbUserSession A01;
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
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final MessagingConnectionTimelineLogger A0N;
    public final C0K4 A0O;
    public final C273418w A0P;
    public final InterfaceC22341Ak2 A0Q;

    public AnonymousClass463(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A0Q = ((C125145uo) new C271818c(66729).get()).A00();
        this.A06 = C273518x.A00(16414);
        this.A0I = C273518x.A00(131193);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A0H = C273518x.A00(3);
        this.A0J = C273518x.A00(66115);
        this.A0A = C273518x.A00(65608);
        this.A07 = C273518x.A00(65663);
        this.A04 = C273318u.A00(67930);
        this.A08 = C273518x.A00(16691);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0G = C273318u.A01(contextA002, 67087);
        this.A0L = C273318u.A00(65627);
        this.A09 = C273318u.A00(98423);
        this.A0B = C273518x.A00(65718);
        this.A0K = C273518x.A00(16398);
        this.A0E = C273318u.A00(147520);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A0D = C273318u.A01(contextA003, 65804);
        this.A0F = C273318u.A00(66519);
        this.A0C = C273318u.A00(67280);
        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA004);
        this.A03 = C273318u.A01(contextA004, 131242);
        this.A0O = AnonymousClass016.A00(C0RG.A0C, new C4MB(this, 20));
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66841);
        this.A0M = C273318u.A00(68463);
        this.A0N = (MessagingConnectionTimelineLogger) C272118f.A01(67798);
        this.A05 = C273518x.A00(16809);
        this.A0P = AbstractC29061Hl.A02(fbUserSession, 67478);
    }

    public static final long A00(FbUserSession fbUserSession, RtcCallStartParams rtcCallStartParams) {
        ThreadKey threadKey = rtcCallStartParams.A01;
        if (threadKey != null && threadKey.A1F()) {
            return 1L;
        }
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        new HashSet(rtcCallStartParams.A04).remove(str);
        return r0.size();
    }

    public static final C191158zE A01(AnonymousClass463 anonymousClass463) {
        return (C191158zE) anonymousClass463.A0P.A00.get();
    }

    public static final AbstractC62992t9 A02(Context context, FbUserSession fbUserSession, AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams) {
        C8oM.A01((C8oM) anonymousClass463.A0F.A00.get()).BKZ(rtcCallStartParams.A09).Bin("RtcLauncher_startMultiwayCallInternal", null);
        C8BA c8ba = (C8BA) AbstractC29061Hl.A06(fbUserSession, 66127);
        ImmutableList immutableList = rtcCallStartParams.A04;
        C24750yX.A0C(immutableList);
        ThreadKey threadKey = rtcCallStartParams.A01;
        if (!c8ba.A01(threadKey, immutableList)) {
            return A03(context, fbUserSession, anonymousClass463, rtcCallStartParams);
        }
        C78343kV.A03.A05("RtcLauncherImpl", "getFutureForMultiwayCallInternalForJoinerTransparency", new Object[0]);
        SettableFuture settableFuture = new SettableFuture();
        C48147Mug c48147Mug = new C48147Mug(context, fbUserSession, anonymousClass463, rtcCallStartParams, settableFuture);
        C8BA c8ba2 = (C8BA) AbstractC29061Hl.A06(fbUserSession, 66127);
        String str = rtcCallStartParams.A0H;
        C24750yX.A0C(str);
        C24750yX.A0G(context, 0);
        if (!c8ba2.A01(threadKey, immutableList)) {
            settableFuture.setFuture(A03(context, fbUserSession, anonymousClass463, rtcCallStartParams));
            return settableFuture;
        }
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        if (threadKey.A1C()) {
            FbUserSession fbUserSession2 = c8ba2.A02;
            LEO leo = new LEO("com.bloks.www.rp_wellbeing.precall_interstitial.router", C05A.A0D(C18N.A17("thread_id", String.valueOf(threadKey.A04)), C18N.A17("thread_type", String.valueOf(ThreadKey.A00(threadKey.A06))), C18N.A17("entry_point", AbstractC210089zE.A00(str)), C18N.A17("location", AbstractC210089zE.A01(str)), C18N.A17("is_playground", "false"), C18N.A17("has_seen_pw", String.valueOf(C8BA.A00(fbUserSession2, threadKey, c8ba2)))));
            LEM.A00(context, fbUserSession2, new C45154LTu(threadKey, c48147Mug, c8ba2), (LEM) C272118f.A01(131715), leo, C05A.A0E());
            return settableFuture;
        }
        c8ba2.A01 = String.valueOf(threadKey.A02);
        c8ba2.A00 = c48147Mug;
        C070909i c070909iA06 = ((C06I) C273418w.A0D(c8ba2.A07)).A06();
        new MinorSafetyNoticeActivity();
        Intent intentPutExtra = C18N.A0E(context, MinorSafetyNoticeActivity.class).putExtra("thread_key", threadKey).putExtra("trigger", str).putExtra("has_seen_pw", C8BA.A00(c8ba2.A02, threadKey, c8ba2));
        C24750yX.A0C(intentPutExtra);
        c070909iA06.A0B(context, intentPutExtra);
        return settableFuture;
    }

    public static final C2AC A03(Context context, FbUserSession fbUserSession, AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams) {
        C78343kV.A03.A05("RtcLauncherImpl", "getFutureForMultiwayCallInternal", new Object[0]);
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC29061Hl.A06(fbUserSession, 68177)).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        if (callModel == null || callModel.inCallState != 2) {
            A08(fbUserSession, anonymousClass463, rtcCallStartParams);
        }
        ImmutableList immutableList = rtcCallStartParams.A04;
        C24750yX.A0C(immutableList);
        String str = rtcCallStartParams.A0E;
        C24750yX.A0C(str);
        boolean zA0D = anonymousClass463.A0D(A07(immutableList));
        boolean zA0C = anonymousClass463.A0C(immutableList);
        A01(anonymousClass463).A06(str, 14, zA0D);
        A01(anonymousClass463).A06(str, 13, zA0C);
        return C2AA.A00(new C91154Ni(new C191198zI(context, fbUserSession, anonymousClass463, rtcCallStartParams), 3), A05(fbUserSession, rtcCallStartParams.A01, (C8BX) AbstractC29061Hl.A06(fbUserSession, 65989), rtcCallStartParams), (Executor) anonymousClass463.A0K.A00.get());
    }

    public static final ListenableFuture A04(Context context, final FbUserSession fbUserSession, AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams) {
        C8oM.A01((C8oM) anonymousClass463.A0F.A00.get()).BKZ(rtcCallStartParams.A09).Bin("RtcLauncher_startDirectCallForResult", null);
        C191158zE c191158zEA01 = A01(anonymousClass463);
        String str = rtcCallStartParams.A0E;
        C24750yX.A0C(str);
        c191158zEA01.A04(str, 6);
        A01(anonymousClass463).A06(str, 18, rtcCallStartParams.A0M);
        final C8B8 c8b8 = (C8B8) anonymousClass463.A04.A00.get();
        final long j = rtcCallStartParams.A00;
        final String str2 = ThreadKey.A0Y(rtcCallStartParams.A01) ? "ARMADILLO_RTC" : "RTC";
        ((Executor) c8b8.A03.A00.get()).execute(new Runnable() { // from class: X.8B9
            public static final String __redex_internal_original_name = "ContactMutationHandler$handleAddContactInternal$1";

            @Override // java.lang.Runnable
            public final void run() throws ExecutionException, InterruptedException {
                C8B8 c8b82 = c8b8;
                FbUserSession fbUserSession2 = fbUserSession;
                long j2 = j;
                C56432fa c56432faA02 = ((C473726k) c8b82.A04.A00.get()).A02(fbUserSession2, ((C472926b) c8b82.A00.A00.get()).A01("ContactMutationHandler: query_contact_by_id", String.valueOf(j2)));
                try {
                    boolean zA0A = c56432faA02.hasNext() ? ((User) c56432faA02.next()).A0A() : false;
                    C0M4 c0m4 = c8b82.A02.A00;
                    C0M4 c0m42 = ((C8BK) c0m4.get()).A00.A00;
                    if (((QuickPerformanceLogger) c0m42.get()).isMarkerOn(431690632)) {
                        C18N.A0W(c0m42).markerAnnotate(431690632, "is_existing_contact", zA0A);
                        if (zA0A) {
                            C18N.A0W(c0m42).markerEnd(431690632, (short) 2);
                            return;
                        }
                    } else if (zA0A) {
                        return;
                    }
                    try {
                        MailboxFeature mailboxFeature = (MailboxFeature) ((C475527g) AbstractC29061Hl.A06(fbUserSession2, 65846)).A04.get();
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(2);
                        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        if (!interfaceExecutorC879147rARm.CtE(new LA5(0, j2, mailboxFeature, mailboxFutureImpl))) {
                            mailboxFutureImpl.A08();
                        }
                        mailboxFutureImpl.get();
                        C0M4 c0m43 = ((C8BK) c0m4.get()).A00.A00;
                        if (((QuickPerformanceLogger) c0m43.get()).isMarkerOn(431690632)) {
                            C18N.A0W(c0m43).markerEnd(431690632, (short) 2);
                        }
                        c8b82.A01.A00.get();
                        if (str2.equals("RTC")) {
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1369));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f("session_id", C18O.A0e());
                                c62112rgA0A.A0H(Property.SYMBOL_Z_ORDER_SOURCE);
                                c62112rgA0A.Beo();
                            }
                        }
                    } catch (InterruptedException | CancellationException | ExecutionException e) {
                        throw new RuntimeException("Error during orca contact add: ", e);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(c56432faA02, th);
                        throw th2;
                    }
                }
            }
        });
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) String.valueOf(j));
        C191148zD c191148zD = new C191148zD(rtcCallStartParams);
        c191148zD.A00(immutableListM411of);
        c191148zD.A06 = immutableListM411of;
        if (immutableListM411of != null) {
            return anonymousClass463.A0E(context, fbUserSession, new RtcCallStartParams(c191148zD));
        }
        C2N6.A07(immutableListM411of, "participantsToRing");
        throw C0RU.createAndThrow();
    }

    public static final ListenableFuture A05(FbUserSession fbUserSession, ThreadKey threadKey, C8BX c8bx, RtcCallStartParams rtcCallStartParams) {
        C2AC c2acA00;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c8bx, 2);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        String str2 = rtcCallStartParams.A0D;
        if (threadKey == null) {
            long j = rtcCallStartParams.A00;
            if (j > 0) {
                threadKey = ThreadKey.A0N(j, Long.parseLong(str));
            } else {
                if (str2 == null) {
                    ListenableFuture listenableFuture = C1FJ.A01;
                    C24750yX.A0F(listenableFuture);
                    return listenableFuture;
                }
                threadKey = ThreadKey.A0A(Long.parseLong(str2));
            }
        }
        if (!ThreadKey.A0Y(threadKey)) {
            c8bx.A01.A00.get();
            if (!C31481Sx.A00()) {
                if (ThreadKey.A0q(threadKey)) {
                    c2acA00 = ((C184918mp) c8bx.A00.A00.get()).A01(threadKey.A02);
                    i = 48;
                } else if (ThreadKey.A0m(threadKey)) {
                    c2acA00 = ((C184918mp) c8bx.A00.A00.get()).A00(threadKey.A04);
                    i = 49;
                }
                return C2AA.A00(new C91154Ni(new C186618qK(threadKey, i), 2), c2acA00, C1E5.A01);
            }
        }
        return new C1FJ(threadKey);
    }

    private final ListenableFuture A06(final String str, final Function0 function0) {
        FbUserSession fbUserSession = this.A01;
        EnumC22700Aq0 enumC22700Aq0A00 = ((C22693Apt) AbstractC29061Hl.A06(fbUserSession, 82420)).A00();
        if (enumC22700Aq0A00 == EnumC22700Aq0.A03) {
            return (ListenableFuture) function0.invoke();
        }
        C78343kV.A03.A08("RtcLauncherImpl", AbstractC10760Rg.A0Z("RUP block applicable for this app version: ", enumC22700Aq0A00.name()), new Object[0]);
        D8S d8s = (D8S) C272118f.A01(81928);
        D8S.A00(this.A00, enumC22700Aq0A00, new InterfaceC30133E9t(this) { // from class: X.4Wy
            public final /* synthetic */ AnonymousClass463 A00;

            {
                this.A00 = this;
            }

            @Override // p000X.InterfaceC30133E9t
            public void ByH() {
                function0.invoke();
            }

            @Override // p000X.InterfaceC30133E9t
            public void onDismiss() {
                AbstractC79973nY.A01(this.A00.A01, str, false).A00.invoke(new C4M8(new C8BQ("RUP block dismissed")));
            }
        }, d8s, false);
        AbstractC79973nY.A01(fbUserSession, str, false).A00.invoke(new C4M8(C1918091x.A00));
        return new C1FJ(new CallStartOutcome(C8BI.A03, null));
    }

    public static final ArrayList A07(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(UserKey.A01((String) it.next()));
        }
        return arrayList;
    }

    public static final void A08(FbUserSession fbUserSession, final AnonymousClass463 anonymousClass463, final RtcCallStartParams rtcCallStartParams) {
        final long jA00 = A00(fbUserSession, rtcCallStartParams);
        ((C1CI) C272118f.A01(16424)).A06(new Runnable() { // from class: X.8zK
            public static final String __redex_internal_original_name = "MessengerRtcLauncher$startConnectFunnel$1";

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass463 anonymousClass4632 = this.A01;
                C191158zE c191158zEA01 = AnonymousClass463.A01(anonymousClass4632);
                RtcCallStartParams rtcCallStartParams2 = rtcCallStartParams;
                String str = rtcCallStartParams2.A0E;
                C24750yX.A0C(str);
                String strA01 = rtcCallStartParams2.A01();
                C24750yX.A0C(strA01);
                c191158zEA01.A07(str, strA01, 2, false);
                AnonymousClass463.A01(anonymousClass4632).A05(str, 19, str);
                C191158zE c191158zEA012 = AnonymousClass463.A01(anonymousClass4632);
                String str2 = rtcCallStartParams2.A0H;
                C24750yX.A0C(str2);
                c191158zEA012.A05(str, 0, str2);
                AnonymousClass463.A01(anonymousClass4632).A06(str, 16, true);
                C191158zE c191158zEA013 = AnonymousClass463.A01(anonymousClass4632);
                long j = jA00;
                if (C18P.A1Z(c191158zEA013.A09)) {
                    ConnectFunnel.CProxy.annotateMultipleTyped(str, null, null, C18O.A0x(21, Long.valueOf(j)));
                }
                ThreadKey threadKey = rtcCallStartParams2.A01;
                if (threadKey == null || !threadKey.A1P()) {
                    return;
                }
                AnonymousClass463.A01(anonymousClass4632).A05(str, 47, "true");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:295:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(FbUserSession fbUserSession, AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams) {
        AbstractC191318zU abstractC191318zU;
        boolean z;
        boolean z2;
        boolean z3;
        C8ML c8mlA00;
        String str;
        C191148zD c191148zD;
        ImmutableList immutableListBuild;
        byte[] bArr;
        Function1 function1;
        String str2;
        RtcCallStartParams rtcCallStartParams2 = rtcCallStartParams;
        InterfaceC22336Ajx interfaceC22336AjxBKZ = C8oM.A01((C8oM) anonymousClass463.A0F.A00.get()).BKZ(rtcCallStartParams2.A09);
        interfaceC22336AjxBKZ.Bir("RtcLauncher_startMultiwayOutgoingCall");
        interfaceC22336AjxBKZ.Bir("RtcLauncher_startMultiwayOutgoingCall_initEngine");
        ((C8Qg) anonymousClass463.A0E.A00.get()).A00(fbUserSession, new C8BL(anonymousClass463, rtcCallStartParams2));
        interfaceC22336AjxBKZ.Bip("RtcLauncher_startMultiwayOutgoingCall_initEngine", null);
        C191158zE c191158zEA01 = A01(anonymousClass463);
        String str3 = rtcCallStartParams2.A0E;
        C24750yX.A0C(str3);
        c191158zEA01.A04(str3, 9);
        interfaceC22336AjxBKZ.Bir("RtcLauncher_startMultiwayOutgoingCall_getConferenceHandle");
        InterfaceC22341Ak2 interfaceC22341Ak2 = anonymousClass463.A0Q;
        String str4 = rtcCallStartParams2.A0H;
        C24750yX.A0C(str4);
        C8LD c8ldAfh = interfaceC22341Ak2.Afh(str3, str4, rtcCallStartParams2.A0M);
        interfaceC22336AjxBKZ.Bip("RtcLauncher_startMultiwayOutgoingCall_getConferenceHandle", null);
        if (c8ldAfh == null) {
            C78343kV.A03.A06("RtcLauncherImpl", "Ignoring start call attempt due to null conference handle", new Object[0]);
            A01(anonymousClass463).A08(str3, "EngineError", "null ConferenceCallHandle received from engine");
            interfaceC22336AjxBKZ.ATA("null ConferenceCallHandle received from engine");
            function1 = AbstractC79973nY.A01(fbUserSession, str3, false).A00;
            str2 = "null_conference_call";
        } else {
            if (!c8ldAfh.A01 || c8ldAfh.A00() != null) {
                interfaceC22336AjxBKZ.Bir("RtcLauncher_startMultiwayOutgoingCall_startConferenceCall");
                C8BY c8by = (C8BY) AbstractC29061Hl.A06(fbUserSession, 66419);
                ImmutableMap.Builder builder = new ImmutableMap.Builder();
                builder.put("call_trigger", str4);
                builder.put("num_participants", String.valueOf(rtcCallStartParams2.A04.size()));
                ImmutableMap immutableMap = rtcCallStartParams2.A07;
                if (immutableMap != null) {
                    builder.putAll(immutableMap);
                }
                ImmutableMap immutableMapBuild = builder.build();
                try {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    builder2.addAll(rtcCallStartParams2.A05);
                    FbWebrtcDataMessageHeader fbWebrtcDataMessageHeader = new FbWebrtcDataMessageHeader(C18170lm.A00, null);
                    C38441lR c38441lR = (C38441lR) anonymousClass463.A09.A00.get();
                    C24750yX.A0G(c38441lR, 0);
                    C8R0 c8r0 = new C8R0(c38441lR.A08());
                    c38441lR.A0B(c8r0).A0X(immutableMapBuild);
                    byte[] bArrA05 = c8r0.A05();
                    c8r0.A01();
                    C39311nH c39311nH = c8r0.A03;
                    if (c39311nH != null && (bArr = c8r0.A01) != null) {
                        c39311nH.A00(2, bArr);
                        c8r0.A01 = null;
                    }
                    builder2.add((Object) new FbWebrtcDataMessage(fbWebrtcDataMessageHeader, new FbWebrtcGenericDataMessage("client_context", bArrA05)));
                    c191148zD = new C191148zD(rtcCallStartParams2);
                    immutableListBuild = builder2.build();
                    c191148zD.A05 = immutableListBuild;
                } catch (IOException e) {
                    C78343kV.A03.A02("RtcLauncherImpl", "Failed to JSON serialize client context", e, new Object[0]);
                }
                if (immutableListBuild == null) {
                    C2N6.A07(immutableListBuild, "dataMessages");
                    throw C0RU.createAndThrow();
                }
                rtcCallStartParams2 = new RtcCallStartParams(c191148zD);
                InterfaceC22224Ai1 interfaceC22224Ai1A01 = C8oM.A01(C8BY.A02(c8by));
                C40531pn c40531pn = c8by.A1W;
                interfaceC22224Ai1A01.BKZ(c40531pn.A0A).Bir("WebrtcUiHandler_startConferenceCall");
                C78353kW c78353kW = C78343kV.A03;
                boolean z4 = false;
                c78353kW.A05("MessengerWebrtcUiHandler", "startConferenceCall", new Object[0]);
                String str5 = rtcCallStartParams2.A0E;
                C8BY.A0Q(c8by, new C8JT(c8by, str5));
                C8BZ c8bz = c8by.A1U;
                FbUserSession fbUserSession2 = c8by.A0O;
                Context context = c8by.A0M;
                C90884Ma c90884Ma = new C90884Ma(c8by, 14);
                C24750yX.A0G(fbUserSession2, 0);
                C40611px c40611px = (C40611px) C1C7.A02(null, fbUserSession2, 66479);
                C29931Lm c29931Lm = new C29931Lm(fbUserSession2, 65713);
                VideoChatLink videoChatLink = c40611px.A01;
                if ((videoChatLink == null || !videoChatLink.A0h) && !((C40531pn) ((C49W) c29931Lm.get())).A0R) {
                    c78353kW.A05("CallAudioControllerProvider", "Using RegularCallAudioController for caller", new Object[0]);
                    AbstractC191318zU abstractC191318zU2 = c8bz.A01;
                    abstractC191318zU = abstractC191318zU2;
                    if (abstractC191318zU2 == null) {
                        AbstractC272018e.A05(68442);
                        C8CI c8ci = new C8CI(context, c90884Ma);
                        c8bz.A01 = c8ci;
                        abstractC191318zU = c8ci;
                    }
                } else {
                    c78353kW.A05("CallAudioControllerProvider", "Using JoinMutedCallAudioController for caller", new Object[0]);
                    AbstractC191318zU abstractC191318zU3 = c8bz.A00;
                    abstractC191318zU = abstractC191318zU3;
                    if (abstractC191318zU3 == null) {
                        AbstractC272018e.A05(68441);
                        C9UU c9uu = new C9UU(context, c90884Ma);
                        c8bz.A00 = c9uu;
                        abstractC191318zU = c9uu;
                    }
                }
                c8by.A07 = abstractC191318zU;
                boolean z5 = rtcCallStartParams2.A0K;
                if (!z5 || !c40531pn.A0T) {
                    C8BY.A0O(c8by, rtcCallStartParams2, str5);
                }
                ThreadKey threadKey = rtcCallStartParams2.A01;
                C0M4 c0m4 = c8by.A0d;
                VideoChatLink videoChatLink2 = ((C40611px) c0m4.get()).A01;
                boolean zA0Y = videoChatLink2 != null ? videoChatLink2.A0W : ThreadKey.A0Y(threadKey);
                if (threadKey != null && threadKey.A1P()) {
                    threadKey = null;
                }
                long j = rtcCallStartParams2.A00;
                String str6 = rtcCallStartParams2.A0D;
                ImmutableList immutableList = rtcCallStartParams2.A04;
                C8BY.A0B(threadKey, c8by, immutableList, str6, j, zA0Y);
                boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(66156)).booleanValue();
                c40531pn.A0W = zBooleanValue;
                boolean z6 = rtcCallStartParams2.A0M;
                if (z6) {
                    z = zBooleanValue;
                }
                c40531pn.A0E(z);
                c40531pn.A0S = true;
                c40531pn.A06(c8ldAfh);
                c40531pn.A08 = rtcCallStartParams2;
                c40531pn.A0Q = z5;
                String str7 = rtcCallStartParams2.A0H;
                c40531pn.A0L = C24750yX.areEqual(str7, "bishop_call_home");
                c40531pn.A0N = zA0Y;
                c40531pn.A0A = rtcCallStartParams2.A09;
                if (rtcCallStartParams2.A0L) {
                    z2 = j <= 0;
                }
                c40531pn.A0D(z2);
                C40611px c40611px2 = (C40611px) c0m4.get();
                boolean z7 = rtcCallStartParams2.A0R;
                c40611px2.A03 = z7;
                if (z7) {
                    ((InterfaceC22288Aj8) c40611px2.A0D.get()).BhU("call_started_from_video_chat_link");
                }
                C8BY.A0I(c8by);
                AbstractC191318zU abstractC191318zU4 = c8by.A07;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(abstractC191318zU4.A00, 65552);
                FbUserSession fbUserSession3 = C19p.A07;
                AbstractC191318zU.A00(C1BN.A06(interfaceC90234Iy), abstractC191318zU4);
                AbstractC191318zU abstractC191318zU5 = c8by.A07;
                abstractC191318zU5.A02((abstractC191318zU5 instanceof C8CI ? C0RG.A01 : C0RG.A00) == C0RG.A00);
                C1BN.A06((InterfaceC90234Iy) abstractC191318zU5.A04.A00.get());
                AbstractC191318zU.A01(abstractC191318zU5);
                InterfaceC88954Cv interfaceC88954Cv = c8by.A1X;
                C24750yX.A0C(immutableList);
                ImmutableList immutableList2 = rtcCallStartParams2.A06;
                C24750yX.A0C(immutableList2);
                interfaceC88954Cv.BU4(immutableList, immutableList2);
                if (c40531pn.A0V) {
                    ((C8GQ) c8by.A0R.get()).A03(null, null, AbstractC10760Rg.A0Z("MessengerWebrtcUiHandler", "_init_call_start"), C24750yX.areEqual(str7, "HERA_WRIST"), false);
                }
                C8LM c8lm = c40531pn.A07;
                if (c8lm == null) {
                    throw AnonymousClass001.A0O();
                }
                if (z6) {
                    z3 = c40531pn.A0W;
                }
                C8LM.A00(c8lm, new C191328zV(c8lm, z3));
                if (!rtcCallStartParams2.A0J) {
                    if (rtcCallStartParams2.A0N && c8by.A1V.A01()) {
                        C186958qt.A00((C186958qt) c8by.A0Q.get()).markerPoint(16252929, "CREATED_INTENT");
                        c8mlA00 = ((C8MG) C273418w.A0D(c8by.A0r)).A00(context, C8MK.A03, str5);
                        c8mlA00.A08 = true;
                        str = "initialOutgoingPiP";
                    } else {
                        C186958qt.A00((C186958qt) c8by.A0Q.get()).markerPoint(16252929, "CREATED_INTENT");
                        c8mlA00 = ((C8MG) c8by.A0r.A00.get()).A00(context, C8MK.A03, str5);
                        str = "initialOutgoing";
                    }
                    C8BY.A0E(c8mlA00, c8by, str);
                }
                C8BY.A0T(c8by, c40531pn.A0V);
                c8by.A0n.A00.get();
                boolean z8 = rtcCallStartParams2.A0P && rtcCallStartParams2.A0G == null && (!c40531pn.A0S || c40531pn.A03 <= 0);
                boolean zA03 = ((C8JU) c8by.A0Z.get()).A03();
                if (!zA03) {
                    if (z8) {
                        c40531pn.A0B(true);
                    } else {
                        c8by.A0s(C8R2.A0N(C8QN.A01(((C40561pr) c8by.A0X.get()).A01())).length <= 15);
                    }
                }
                C0M4 c0m42 = c8by.A0V;
                C191158zE c191158zE = (C191158zE) c0m42.get();
                C24750yX.A0C(str5);
                if (z8 && !zA03) {
                    z4 = true;
                }
                c191158zE.A06(str5, 10, z4);
                ((C191158zE) c0m42.get()).A03();
                C8oM.A01(C8BY.A02(c8by)).BKZ(c40531pn.A0A).Bip("WebrtcUiHandler_startConferenceCall", null);
                interfaceC22336AjxBKZ.Bip("RtcLauncher_startMultiwayOutgoingCall_startConferenceCall", null);
                interfaceC22336AjxBKZ.Bip("RtcLauncher_startMultiwayOutgoingCall", null);
                return;
            }
            C78343kV.A03.A06("RtcLauncherImpl", "Ignoring start call attempt due to a conflict active call", new Object[0]);
            A01(anonymousClass463).A08(str3, "EngineError", "a conflict active call");
            interfaceC22336AjxBKZ.ATA("a conflict active call");
            function1 = AbstractC79973nY.A01(fbUserSession, str3, false).A00;
            str2 = "conflict_active_call";
        }
        function1.invoke(new C4M8(new C8BR(10, str2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0A(FbUserSession fbUserSession, AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams, String str, long j) {
        boolean zA0D;
        boolean zA15;
        ThreadKey threadKey = rtcCallStartParams.A01;
        if (threadKey != null) {
            VideoChatLink videoChatLink = ((C40611px) AbstractC29061Hl.A06(fbUserSession, 66479)).A01;
            zA15 = videoChatLink != null ? videoChatLink.A0W : threadKey.A15();
            if (threadKey.A1F()) {
                long j2 = rtcCallStartParams.A00;
                if (j2 > 0) {
                    UserKey userKeyA01 = UserKey.A01(String.valueOf(j2));
                    zA0D = true;
                    if (!((C46M) anonymousClass463.A0A.A00.get()).BcN(userKeyA01)) {
                        zA0D = false;
                    }
                }
            } else {
                ImmutableList immutableList = rtcCallStartParams.A04;
                C24750yX.A0C(immutableList);
                zA0D = anonymousClass463.A0D(A07(immutableList));
            }
        } else {
            zA0D = false;
            zA15 = false;
        }
        EnumC78313kS enumC78313kS = EnumC78313kS.A1Q;
        String str2 = rtcCallStartParams.A0E;
        String str3 = rtcCallStartParams.A0G;
        HashMap mapA03 = C05A.A03(new C03R("is_video", String.valueOf(rtcCallStartParams.A0M)), new C03R("call_trigger", rtcCallStartParams.A0H), new C03R("is_green_dot_visible", String.valueOf(zA0D)), new C03R("is_e2ee_mandated", String.valueOf(zA15)), new C03R("peer_count", String.valueOf(j)));
        if (str != null) {
            mapA03.put("aborted_reason", str);
        }
        AbstractC78323kT.A00(enumC78313kS, null, str2, str3, mapA03);
    }

    public static final boolean A0B(AnonymousClass463 anonymousClass463) {
        if (C5VI.A01(anonymousClass463.A00)) {
            return false;
        }
        C0M4 c0m4 = anonymousClass463.A0I.A00;
        if (c0m4.get() == null) {
            return false;
        }
        C56952gp c56952gp = (C56952gp) c0m4.get();
        return c56952gp == null || c56952gp.A04() != 0;
    }

    private final boolean A0C(List list) {
        boolean z;
        C125295v3 c125295v3 = (C125295v3) this.A0J.A00.get();
        synchronized (c125295v3) {
            z = false;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (c125295v3.A05((String) it.next())) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    private final boolean A0D(List list) {
        C46M c46m = (C46M) this.A0A.A00.get();
        C24750yX.A0K(list, "null cannot be cast to non-null type kotlin.collections.Collection<com.facebook.user.model.UserKey>");
        DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) c46m;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (defaultPresenceManager.BcN((UserKey) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final ListenableFuture A0E(Context context, FbUserSession fbUserSession, RtcCallStartParams rtcCallStartParams) {
        final InterfaceC22336Ajx interfaceC22336AjxBKZ;
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        if (rtcCallStartParams.A0K || rtcCallStartParams.A00() == C0RG.A00) {
            interfaceC22336AjxBKZ = null;
            Long l = rtcCallStartParams.A09;
            if (l != null) {
                interfaceC22336AjxBKZ = C8oM.A01((C8oM) this.A0F.A00.get()).BKZ(l);
                interfaceC22336AjxBKZ.Bin("RtcLauncher_startMultiwayCall", null);
            }
        } else {
            this.A0C.A00.get();
            InterfaceC22224Ai1 interfaceC22224Ai1A01 = C8oM.A01((C8oM) this.A0F.A00.get());
            C24750yX.A0G(interfaceC22224Ai1A01, 0);
            interfaceC22336AjxBKZ = interfaceC22224Ai1A01.DCY(true, true, rtcCallStartParams.A0M);
            C191148zD c191148zD = new C191148zD(rtcCallStartParams);
            c191148zD.A09 = Long.valueOf(interfaceC22336AjxBKZ.BKY());
            rtcCallStartParams = new RtcCallStartParams(c191148zD);
        }
        final String str = rtcCallStartParams.A0E;
        C24750yX.A0C(str);
        final C186958qt c186958qt = (C186958qt) C1C7.A02(null, fbUserSession, 66841);
        c186958qt.A0B(rtcCallStartParams.A01, rtcCallStartParams.A0M);
        InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) C1C7.A02(null, fbUserSession, 65971);
        String str2 = rtcCallStartParams.A0H;
        C24750yX.A0C(str2);
        Integer numA00 = rtcCallStartParams.A00();
        C24750yX.A0C(numA00);
        ImmutableList immutableList = rtcCallStartParams.A04;
        C24750yX.A0C(immutableList);
        C191188zH c191188zH = (C191188zH) interfaceC22288Aj8;
        ImmutableMap immutableMapA00 = C191188zH.A00(numA00, str2, A0D(A07(immutableList)), A0C(immutableList));
        C191188zH.A01(c191188zH);
        C191188zH.A03(c191188zH, "ENGINE", "START_OUTGOING_MWS_CALL", immutableMapA00);
        C191188zH.A03(c191188zH, "MWS", "START_OUTGOING_MWS_CALL", immutableMapA00);
        A08(fbUserSession, this, rtcCallStartParams);
        AbstractC62992t9 abstractC62992t9A02 = A02(context, fbUserSession, this, rtcCallStartParams);
        C1E6.A0E(new C4LW() { // from class: X.8zM
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                C78343kV.A03.A02("RtcLauncherImpl", "startMultiwayCall fail to get outcome of startMultiwayCallInternal", th, new Object[0]);
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                CallStartOutcome callStartOutcome = (CallStartOutcome) obj;
                C24750yX.A0G(callStartOutcome, 0);
                if (callStartOutcome.A00 != C8BI.A03) {
                    String str3 = callStartOutcome.A01;
                    if (str3 == null) {
                        str3 = "MultiwayCallFailed";
                    }
                    InterfaceC22336Ajx interfaceC22336Ajx = interfaceC22336AjxBKZ;
                    if (interfaceC22336Ajx != null) {
                        interfaceC22336Ajx.ATA(str3);
                    }
                    c186958qt.A0C("start_multiway_call", str3);
                    AnonymousClass463.A01(this).A08(str, str3, null);
                }
            }
        }, abstractC62992t9A02, (Executor) this.A0K.A00.get());
        return abstractC62992t9A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A0F(Context context, final FbUserSession fbUserSession, AbstractC91244Nt abstractC91244Nt) {
        final String strA04;
        C80113nm c80113nmA01;
        Integer numValueOf;
        String str;
        C185368ng c185368ng;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        InterfaceC186928qq interfaceC186928qq;
        CallApi callApiAZD;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 == null || C24750yX.areEqual(((C80023nd) c80113nmA00.getState()).A00(AbstractC26570Cft.class), C22701Aq1.A00)) {
            if (((Boolean) this.A0O.getValue()).booleanValue()) {
                strA04 = abstractC91244Nt.A04();
                c80113nmA01 = (C80113nm) AbstractC79973nY.A00.updateAndGet(new UnaryOperator() { // from class: X.4Nu
                    @Override // java.util.function.Function
                    public /* bridge */ /* synthetic */ Object apply(Object obj) {
                        HTN htn = (HTN) obj;
                        if ((htn != null ? ((C80023nd) htn.getState()).A00(C98P.class) : null) != null || htn == null) {
                            return AbstractC79973nY.A01(fbUserSession, strA04, true);
                        }
                        return htn;
                    }
                });
                if (!C24750yX.areEqual(c80113nmA01 != null ? c80113nmA01.A04 : null, strA04) || c80113nmA01 == null) {
                    C80113nm c80113nmA002 = AbstractC79973nY.A00();
                    if (c80113nmA002 != null) {
                        Object objA00 = ((C80023nd) c80113nmA002.getState()).A00(AbstractC191478zr.class);
                        ThreadKey threadKey = (!(objA00 instanceof C185368ng) || (c185368ng = (C185368ng) objA00) == null) ? null : c185368ng.A00.A0i;
                        State state = (State) ((C80023nd) c80113nmA002.getState()).A00(State.class);
                        if (state != null) {
                            int i = state.callState;
                            numValueOf = Integer.valueOf(i);
                            if (numValueOf == null || i == 0) {
                            }
                            if (!abstractC91244Nt.A00().equals(threadKey)) {
                                ((C8BY) C1C7.A05(fbUserSession, 66419)).A0o(c80113nmA002.A04, abstractC91244Nt.A01(), false);
                            } else {
                                ((C125325v6) C273418w.A0D(this.A0L)).A01(context, context.getString(2132035514), null, true);
                            }
                        } else {
                            numValueOf = null;
                        }
                        long jNow = AwakeTimeSinceBootClock.INSTANCE.now() - c80113nmA002.A01;
                        AbstractC191508zu abstractC191508zu = (AbstractC191508zu) ((C80023nd) c80113nmA002.getState()).A00(AbstractC191508zu.class);
                        if (jNow > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                            EnumC78313kS enumC78313kS = EnumC78313kS.A1o;
                            String str2 = c80113nmA002.A04;
                            C03R c03rA17 = C18N.A17(TraceFieldType.Duration, String.valueOf(jNow));
                            C03R c03rA172 = C18N.A17("activeCallState", String.valueOf(numValueOf));
                            if (abstractC191508zu == null || (str = abstractC191508zu.A00) == null) {
                                str = StrictModeDI.empty;
                            }
                            AbstractC78323kT.A00(enumC78313kS, null, str2, null, C05A.A0D(c03rA17, c03rA172, C18N.A17("preCallState", str)));
                        }
                        if (!abstractC91244Nt.A00().equals(threadKey)) {
                        }
                    }
                    return new C1FJ(new CallStartOutcome(C8BI.A02, null));
                }
            }
            Function1 function1 = c80113nmA01.A00;
            ThreadKey threadKeyA00 = abstractC91244Nt.A00();
            function1.invoke(new C4M8(new C191258zO(threadKeyA00)));
            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (mobileConfigUnsafeContext.Ac4(36323895632286550L)) {
                C1C7.A02(null, fbUserSession, 164043);
                C8GE c8ge = new C8GE(context, strA04, mobileConfigUnsafeContext.Ac4(36323887043531599L));
                C78343kV.A03.A05(AbstractC165597oP.A00(382), "onOutingRtcLaunch", new Object[0]);
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(c8ge, C01942._name_removed__res_0x7f1f04f8);
                AbstractC41558Jja.A00(contextThemeWrapper, C01932._name_removed__res_0x7f1e00f4, 2);
                AbstractC41558Jja.A00(contextThemeWrapper, C01932._name_removed__res_0x7f1e05f2, 2);
                AbstractC41558Jja.A00(contextThemeWrapper, C01932._name_removed__res_0x7f1e07f7, 1);
                AbstractC41558Jja.A00(contextThemeWrapper, C01932._name_removed__res_0x7f1e05f0, 2);
                AbstractC41558Jja.A00(contextThemeWrapper, C01932._name_removed__res_0x7f1e0723, 6);
                AbstractC41558Jja.A00(contextThemeWrapper, C01932._name_removed__res_0x7f1e00f5, 1);
                AbstractC41558Jja.A00(contextThemeWrapper, C01932._name_removed__res_0x7f1e07e9, 1);
            }
            C191148zD c191148zD = new C191148zD();
            c191148zD.A0E = strA04;
            c191148zD.A01 = threadKeyA00;
            c191148zD.A0M = abstractC91244Nt.A07();
            c191148zD.A0H = abstractC91244Nt.A01();
            c191148zD.A0F = abstractC91244Nt.A05();
            c191148zD.A02(abstractC91244Nt.A02());
            c191148zD.A0O = abstractC91244Nt.A06();
            c191148zD.A0C = abstractC91244Nt.A03();
            return A06(strA04, new C1920193e(context, fbUserSession, c80113nmA01, this, c191148zD, abstractC91244Nt));
        }
        String str3 = c80113nmA00.A04;
        if (str3 != null && (interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str3)) != null && (callApiAZD = interfaceC186928qq.AZD()) != null) {
            callApiAZD.end(1, "end_call_with_ai_bot_to_start_msgr_call", true);
        }
        strA04 = abstractC91244Nt.A04();
        c80113nmA01 = AbstractC79973nY.A01(fbUserSession, strA04, false);
        Function1 function12 = c80113nmA01.A00;
        ThreadKey threadKeyA002 = abstractC91244Nt.A00();
        function12.invoke(new C4M8(new C191258zO(threadKeyA002)));
        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36323895632286550L)) {
        }
        C191148zD c191148zD2 = new C191148zD();
        c191148zD2.A0E = strA04;
        c191148zD2.A01 = threadKeyA002;
        c191148zD2.A0M = abstractC91244Nt.A07();
        c191148zD2.A0H = abstractC91244Nt.A01();
        c191148zD2.A0F = abstractC91244Nt.A05();
        c191148zD2.A02(abstractC91244Nt.A02());
        c191148zD2.A0O = abstractC91244Nt.A06();
        c191148zD2.A0C = abstractC91244Nt.A03();
        return A06(strA04, new C1920193e(context, fbUserSession, c80113nmA01, this, c191148zD2, abstractC91244Nt));
    }

    public void A0G() {
        ((C125325v6) this.A0L.A00.get()).A00();
    }

    public void A0H(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, String str, String str2, String str3, String str4, boolean z) {
        String strA0g = str;
        if (!ThreadKey.A0h(threadKey)) {
            C78343kV.A03.A06("RtcLauncherImpl", "Ignoring startGroupCallFlow because threadKey is not a group thread key: %s", threadKey.A0z());
            return;
        }
        if (str == null) {
            strA0g = C18O.A0g(threadKey);
        }
        Integer num = C0RG.A0C;
        if (immutableList == null) {
            C78343kV.A03.A06("RtcLauncherImpl", "Cannot join multiway call due to null participants list", new Object[0]);
            return;
        }
        InterfaceC22336Ajx interfaceC22336AjxDCI = C8oM.A01((C8oM) C273418w.A0D(this.A0F)).DCI(true, z);
        C186958qt c186958qt = (C186958qt) C1C7.A05(fbUserSession, 66841);
        c186958qt.A0B(threadKey, z);
        C191148zD c191148zD = new C191148zD();
        String strA0e = C18O.A0e();
        c191148zD.A0E = strA0e;
        if (strA0e == null) {
            C2N6.A07(strA0e, "loggingTraceId");
            throw C0RU.createAndThrow();
        }
        c191148zD.A0H = str3;
        c191148zD.A0M = z;
        c191148zD.A0D = strA0g;
        c191148zD.A00(ImmutableList.copyOf((Collection) immutableList));
        c191148zD.A01(num);
        c191148zD.A0G = str2;
        c191148zD.A0F = str4;
        c191148zD.A02(C92K.A00(str3));
        c191148zD.A09 = Long.valueOf(interfaceC22336AjxDCI.BKY());
        c191148zD.A01 = threadKey;
        RtcCallStartParams rtcCallStartParams = new RtcCallStartParams(c191148zD);
        InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) C1C7.A05(fbUserSession, 65971);
        HashMap mapA00 = AbstractC185028n2.A00("trigger", str3, "videoCall", String.valueOf(z));
        C191188zH c191188zH = (C191188zH) interfaceC22288Aj8;
        C191188zH.A01(c191188zH);
        C191188zH.A03(c191188zH, "ENGINE", "JOIN_CALL", mapA00);
        C191188zH.A03(c191188zH, "MWS", "JOIN_CALL", mapA00);
        String str5 = rtcCallStartParams.A0E;
        C24750yX.A0C(str5);
        A06(str5, new C22552AnX(12, fbUserSession, rtcCallStartParams, interfaceC22336AjxDCI, this, c186958qt, context));
    }

    public void A0I(final FbUserSession fbUserSession, final RtcCallStartParams rtcCallStartParams) {
        int i;
        C24750yX.A0G(rtcCallStartParams, 0);
        String str = rtcCallStartParams.A0E;
        C24750yX.A0C(str);
        AbstractC79973nY.A01(fbUserSession, str, false);
        C8oM.A01((C8oM) this.A0F.A00.get()).BKZ(rtcCallStartParams.A09).Bin("RtcLauncher_startMultiwayAfterZeroRatingCheck", null);
        C174218Bn c174218Bn = (C174218Bn) C1C7.A02(null, fbUserSession, 66400);
        if (!c174218Bn.A08) {
            A09(fbUserSession, this, rtcCallStartParams);
            return;
        }
        InterfaceC22123Ag7 interfaceC22123Ag7 = new InterfaceC22123Ag7() { // from class: X.8BN
            @Override // p000X.InterfaceC22123Ag7
            public void Bsd() {
                AnonymousClass463 anonymousClass463 = this;
                RtcCallStartParams rtcCallStartParams2 = rtcCallStartParams;
                FbUserSession fbUserSession2 = fbUserSession;
                Context context = anonymousClass463.A00;
                ((C125325v6) C273418w.A0D(anonymousClass463.A0L)).A01(context, C18N.A0t(context, 2132035517), C18N.A0t(context, 2132035514), rtcCallStartParams2.A0Q);
                C209379xT c209379xT = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
                String str2 = rtcCallStartParams2.A0E;
                String str3 = rtcCallStartParams2.A0H;
                C24750yX.A0C(str3);
                c209379xT.A00(fbUserSession2, str2, null, "P2P", str3, "CallInProgress", rtcCallStartParams2.A0M);
                C24750yX.A0C(str2);
                AbstractC79973nY.A01(fbUserSession2, str2, false).A00.invoke(new C4M8(new C8BR(10, "call_in_progress")));
                C186958qt.A05((C186958qt) AbstractC29061Hl.A06(fbUserSession2, 66841), 16252929, (short) 4);
                C8oM.A00(anonymousClass463.A0F).BKZ(rtcCallStartParams2.A09).ATA("call_in_progress");
            }

            @Override // p000X.InterfaceC22123Ag7
            public void ByH() {
                AnonymousClass463.A09(fbUserSession, this, rtcCallStartParams);
            }
        };
        boolean z = rtcCallStartParams.A0M;
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A06("ConnectionServiceCoordinatorImpl", "startOutgoingCall", null);
        FbUserSession fbUserSession2 = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) c174218Bn.A0B.A00.get());
        C174218Bn.A01(c174218Bn);
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        c174218Bn.A05 = interfaceC22123Ag7;
        AbstractC78323kT.A00(EnumC78313kS.A0I, null, str, null, C03S.A01(new C03R("is_incoming", String.valueOf(false))));
        String str2 = (String) c174218Bn.A0F.invoke(str, string);
        c174218Bn.A0D.put(str2, str);
        c78333kU.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0x("startOutgoingCall: added call ID mapping ", str2, JavaProcFileReader.LS_SYMLINK_ARROW, str), null);
        C8CK c8ck = c174218Bn.A03;
        if (c8ck == null) {
            C24750yX.A0O("selfManagedConnectionManager");
            throw C0RU.createAndThrow();
        }
        PhoneAccountHandle phoneAccountHandle = c174218Bn.A02;
        if (phoneAccountHandle == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(str2, 0);
        TelecomManager telecomManager = c8ck.A00;
        if (telecomManager.isOutgoingCallPermitted(phoneAccountHandle)) {
            Uri uriFromParts = Uri.fromParts("fb-messenger", string, null);
            Bundle bundle = new Bundle();
            if (z) {
                bundle.putInt("android.telecom.extra.START_CALL_WITH_VIDEO_STATE", 3);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("call_id", str2);
            bundle2.putString("CALL_APP", "rp_parties");
            bundle2.putInt("UI_CAPABILITY_BITMASK", 7);
            bundle.putParcelable("android.telecom.extra.OUTGOING_CALL_EXTRAS", bundle2);
            bundle.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", phoneAccountHandle);
            telecomManager.placeCall(uriFromParts, bundle);
            c78333kU.A04("RtcSelfManagedConnectionManager", "Placed call through Telecom Manager", null);
            i = 0;
        } else {
            c78333kU.A06("RtcSelfManagedConnectionManager", AbstractC10760Rg.A0Z("Outgoing call not permitted for this Phone Account Handle: ", phoneAccountHandle.getId()), null);
            i = 1;
        }
        C174218Bn.A00(interfaceC22123Ag7, c174218Bn, str2, str, i, false);
    }

    public void A0J(final FbUserSession fbUserSession, final RtcCallStartParams rtcCallStartParams) {
        C78343kV.A03.A05("RtcLauncherImpl", "startMultiwayCallAfterPermissionCheck -> shouldEnableAsyncForTLCThreadKeyResolution start", new Object[0]);
        String str = rtcCallStartParams.A0E;
        C24750yX.A0C(str);
        AbstractC79973nY.A01(fbUserSession, str, false);
        C1E6.A0E(new C4LW() { // from class: X.4Nj
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                String str2 = rtcCallStartParams.A0E;
                C24750yX.A0C(str2);
                AbstractC79973nY.A01(fbUserSession, str2, false).A00.invoke(new C4M8(new C8BR(10, "tlc_thread_key_update_failed")));
                C78343kV.A03.A02("RtcLauncherImpl", "Unable to update thread key in startMultiwayCallAfterPermissionCheck as needed", th, new Object[0]);
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                C191148zD c191148zD = new C191148zD(rtcCallStartParams);
                c191148zD.A01 = (ThreadKey) obj;
                RtcCallStartParams rtcCallStartParams2 = new RtcCallStartParams(c191148zD);
                AnonymousClass463 anonymousClass463 = this;
                FbUserSession fbUserSession2 = fbUserSession;
                InterfaceC22336Ajx interfaceC22336AjxBKZ = C8oM.A01((C8oM) C273418w.A0D(anonymousClass463.A0F)).BKZ(rtcCallStartParams2.A09);
                interfaceC22336AjxBKZ.Bin("RtcLauncher_startMultiwayCallAfterPermissionCheck", null);
                if (rtcCallStartParams2.A00 == 0 || !((C40691qE) C273418w.A0D(anonymousClass463.A08)).A06("free_messenger_rtc_interstitial")) {
                    anonymousClass463.A0I(fbUserSession2, rtcCallStartParams2);
                    return;
                }
                interfaceC22336AjxBKZ.ATA("multiway_zero_rating_interstitial");
                C186958qt.A05((C186958qt) AbstractC29061Hl.A06(fbUserSession2, 66841), 16252929, (short) 4);
                C191158zE c191158zEA01 = AnonymousClass463.A01(anonymousClass463);
                String str2 = rtcCallStartParams2.A0E;
                C24750yX.A0C(str2);
                c191158zEA01.A04(str2, 3);
                try {
                    AbstractC79973nY.A01(fbUserSession2, str2, false).A00.invoke(new C4M8(C1918091x.A00));
                    Context context = anonymousClass463.A00;
                    Intent intentPutExtra = C18N.A0E(context, ZeroRatingActivity.class).putExtra("EXTRA_CALL_PARAMS", rtcCallStartParams2);
                    C24750yX.A0C(intentPutExtra);
                    intentPutExtra.setFlags(268468224);
                    ((C06I) C273418w.A0D(anonymousClass463.A0H)).A06().A0B(context, intentPutExtra);
                } catch (ActivityNotFoundException e) {
                    C78343kV.A03.A09("RtcLauncherImpl", "ZeroRatingActivity was not found", e);
                    AbstractC78323kT.A00(EnumC78313kS.A1v, null, str2, null, null);
                    anonymousClass463.A0I(fbUserSession2, rtcCallStartParams2);
                }
            }
        }, A05(fbUserSession, rtcCallStartParams.A01, (C8BX) C1C7.A02(null, fbUserSession, 65989), rtcCallStartParams), (Executor) this.A0K.A00.get());
    }

    public void A0K(FbUserSession fbUserSession, boolean z, String str) {
        C18P.A1I(str, fbUserSession);
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) C1C7.A05(fbUserSession, 68177)).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        ((C8BY) C1C7.A05(fbUserSession, 66419)).A0o(((State) abstractC186988qxA01.A06(interfaceC881448s)).localCallId, str, z);
    }

    public boolean A0L(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A0M(fbUserSession) || A0B(this);
    }

    @NeverInline
    public boolean A0M(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A00 != 0;
    }
}
