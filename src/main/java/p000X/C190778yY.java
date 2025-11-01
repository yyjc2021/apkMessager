package p000X;

import android.net.Uri;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.8yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190778yY implements Function {

    /* renamed from: $t */
    public final int f585$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C190778yY(Object obj, Object obj2, int i) {
        this.f585$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static Object A00(Object obj) {
        C85S c85s;
        HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
        if (ht4 == null || (c85s = (C85S) ht4.A0U(C85S.class, 1629744878)) == null) {
            return C141266jF.A00;
        }
        boolean booleanValue = ht4.getBooleanValue(-76871022);
        C85T c85t = new C85T();
        c85t.A00 = c85s;
        c85t.A01 = booleanValue;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.AcD(C1DO.A0A, 36318153260676644L) && ((C194259Er) c85s.A0w().A0L(-1705553182, C194259Er.class, 369784460)) != null) {
            mobileConfigUnsafeContext.Bfl(36318153260742181L);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c85t;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0227  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Message messageA0g;
        ArrayList arrayListA0t;
        Object obj2;
        String strA00;
        String strAwk;
        ListenableFuture listenableFutureA00;
        C176028Jp c176028Jp;
        C2M9 c2m9;
        int iOrdinal;
        boolean z;
        switch (this.f585$t) {
            case 0:
                return A00(obj);
            case 1:
                Uri uri = (Uri) obj;
                Object obj3 = this.A01;
                if (uri == null) {
                    return obj3;
                }
                C2F8 c2f8A02 = C2F8.A02((C2CD) obj3);
                c2f8A02.A02 = uri;
                return c2f8A02.A04();
            case 2:
                MessageReactionsOverlayFragment messageReactionsOverlayFragment = (MessageReactionsOverlayFragment) this.A00;
                Capabilities capabilities = MessageReactionsOverlayFragment.A0e;
                C136906bI c136906bI = (C136906bI) messageReactionsOverlayFragment.A0Q.get();
                AnonymousClass066.A00(messageReactionsOverlayFragment.A01);
                return Boolean.valueOf(c136906bI.A01(messageReactionsOverlayFragment.getParentFragmentManager(), (ThreadKey) this.A01, messageReactionsOverlayFragment.A06, (User) obj));
            case 3:
                InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
                messageA0g = null;
                if (interfaceC22266Aim != null) {
                    ArrayList arrayList = (ArrayList) this.A00;
                    C24750yX.A0G(arrayList, 0);
                    ((C8LA) interfaceC22266Aim).A00.A3j(arrayList);
                    C24750yX.A0C(C1FJ.A01);
                    return null;
                }
                return messageA0g;
            case 4:
                InterfaceC22266Aim interfaceC22266Aim2 = (InterfaceC22266Aim) obj;
                C8LM c8lm = (C8LM) this.A01;
                obj2 = null;
                if (interfaceC22266Aim2 != null) {
                    FbUserSession fbUserSession = c8lm.A01;
                    C175948Je c175948Je = (C175948Je) this.A00;
                    C8LA c8la = (C8LA) interfaceC22266Aim2;
                    boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c175948Je);
                    CallModel callModelA01 = AbstractC186988qx.A01(c8la.A01);
                    if (callModelA01 != null && callModelA01.inCallState == 2) {
                        Optional optional = c175948Je.A01;
                        CallModel callModelA012 = AbstractC186988qx.A01(c8la.A01);
                        if (callModelA012 != null) {
                            z = callModelA012.inviteRequestedVideo;
                        }
                        Boolean bool = (Boolean) optional.mo10or(Boolean.valueOf(z));
                        c8la.A00.D77(c175948Je.A0B);
                        InterfaceC22301AjO interfaceC22301AjO = c8la.A00;
                        C24750yX.A0F(bool);
                        boolean zBooleanValue = bool.booleanValue();
                        Object objMo10or = c175948Je.A03.mo10or(Boolean.valueOf(zA0Q));
                        C24750yX.A0C(objMo10or);
                        interfaceC22301AjO.A3f(zBooleanValue, AnonymousClass001.A1U(objMo10or));
                        return null;
                    }
                    InterfaceC22301AjO interfaceC22301AjO2 = c8la.A00;
                    if (!(interfaceC22301AjO2 instanceof C8L9) || c8la.A02) {
                        C78343kV.A03.A05("RsysConferenceCall", "Ignoring join--already have a pending call start", new Object[0]);
                        return null;
                    }
                    C24750yX.A0K(interfaceC22301AjO2, "null cannot be cast to non-null type com.facebook.messaging.rtc.rsys.OrcaRsysPreCall");
                    C8JQ c8jq = ((C8L9) interfaceC22301AjO2).A01;
                    if (!c175948Je.A07.isPresent() && !c175948Je.A04.isPresent()) {
                        throw AnonymousClass001.A0q("Must call join with threadKey or linkUrl");
                    }
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67478);
                    ThreadKey threadKey = (ThreadKey) c175948Je.A07.orNull();
                    if (threadKey == null || (c2m9 = threadKey.A06) == null || (iOrdinal = c2m9.ordinal()) == -1) {
                        strA00 = "link";
                    } else {
                        if (iOrdinal != 0 && iOrdinal != 12) {
                            if (iOrdinal == zA0Q || iOrdinal == 13) {
                                strA00 = ECE.A00(164);
                            }
                            c8la.A02 = zA0Q;
                            ImmutableList.m410of();
                            strAwk = c8la.A00.Awk();
                            if (strAwk != null) {
                                C2N6.A07(strAwk, "localCallId");
                                throw C0RU.createAndThrow();
                            }
                            String str = c8la.A08;
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf(c175948Je.A0A);
                            String strA002 = ECE.A00(727);
                            if (immutableListCopyOf == null) {
                                C2N6.A07(immutableListCopyOf, strA002);
                                throw C0RU.createAndThrow();
                            }
                            C8JR c8jr = c8jq.A04;
                            c8jr.A01 = false;
                            boolean zA1U = AnonymousClass001.A1U(c8jr.A00);
                            ThreadKey threadKey2 = (ThreadKey) c175948Je.A07.orNull();
                            String str2 = (String) c175948Je.A06.orNull();
                            String str3 = (String) c175948Je.A04.orNull();
                            String str4 = (String) c175948Je.A05.orNull();
                            Collection collection = c175948Je.A08;
                            Map map = c175948Je.A0B;
                            Object objMo10or2 = c175948Je.A02.mo10or((Object) false);
                            C24750yX.A0C(objMo10or2);
                            final C175958Jf c175958Jf = new C175958Jf(threadKey2, immutableListCopyOf, str3, strAwk, str4, str2, str, collection, map, AnonymousClass001.A1U(objMo10or2), zA1U);
                            Executor executorA1F = AbstractC93734aB.A1F(16398);
                            final C8RR c8rr = c8la.A06;
                            if (C24750yX.areEqual(Looper.myLooper(), ((C8RS) C273418w.A0D(c8rr.A09)).A00.getLooper())) {
                                listenableFutureA00 = C8RR.A00(c8rr, c175958Jf);
                            } else {
                                final SettableFuture settableFutureA0f = C18N.A0f();
                                ((C8RS) C273418w.A0D(c8rr.A09)).A00.post(new Runnable() { // from class: X.8Jg
                                    public static final String __redex_internal_original_name = "RsysRtcEngine$startConferenceCall$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        settableFutureA0f.setFuture(C8RR.A00(c8rr, c175958Jf));
                                    }
                                });
                                listenableFutureA00 = settableFutureA0f;
                            }
                            if (C18N.A1X(C1CO.A08(), 36312917696059518L)) {
                                listenableFutureA00.addListener(new RunnableC21575ARz(c8la, listenableFutureA00), executorA1F);
                                return null;
                            }
                            try {
                                c176028Jp = (C176028Jp) listenableFutureA00.get();
                                if (c176028Jp == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                            } catch (InterruptedException | ExecutionException e) {
                                c176028Jp = new C176028Jp(e.getMessage());
                            }
                            String str5 = c176028Jp.A01;
                            if (str5 != null) {
                                C78343kV.A03.A06("RsysConferenceCall", str5, new Object[0]);
                            } else {
                                InterfaceC22301AjO interfaceC22301AjO3 = c176028Jp.A00;
                                if (interfaceC22301AjO3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                InterfaceC22301AjO interfaceC22301AjO4 = c8la.A00;
                                if (interfaceC22301AjO3 != interfaceC22301AjO4) {
                                    interfaceC22301AjO4.A93(interfaceC22301AjO3);
                                    c8la.A00 = interfaceC22301AjO3;
                                }
                            }
                            c8la.A02 = false;
                            return null;
                        }
                        strA00 = AbstractC93724aA.A00(1462);
                    }
                    ((C191158zE) c29931LmA0L.get()).A05(c8la.A00.Awk(), 26, strA00);
                    c8la.A02 = zA0Q;
                    ImmutableList.m410of();
                    strAwk = c8la.A00.Awk();
                    if (strAwk != null) {
                    }
                }
                return obj2;
            case 5:
                InterfaceC22266Aim interfaceC22266Aim3 = (InterfaceC22266Aim) obj;
                obj2 = null;
                if (interfaceC22266Aim3 != null) {
                    FbWebrtcDataMessage fbWebrtcDataMessage = (FbWebrtcDataMessage) this.A00;
                    C24750yX.A0G(fbWebrtcDataMessage, 0);
                    ((C8LA) interfaceC22266Aim3).A00.Cuu(fbWebrtcDataMessage);
                    C24750yX.A0C(C1FJ.A01);
                }
                return obj2;
            case 6:
                InterfaceC22266Aim interfaceC22266Aim4 = (InterfaceC22266Aim) obj;
                obj2 = null;
                if (interfaceC22266Aim4 != null) {
                    FbWebrtcDataMessage fbWebrtcDataMessage2 = (FbWebrtcDataMessage) this.A00;
                    C24750yX.A0G(fbWebrtcDataMessage2, 0);
                    ((C8LA) interfaceC22266Aim4).A00.Cuw(fbWebrtcDataMessage2);
                    C24750yX.A0C(C1FJ.A01);
                }
                return obj2;
            case 7:
                InterfaceC22266Aim interfaceC22266Aim5 = (InterfaceC22266Aim) obj;
                obj2 = null;
                if (interfaceC22266Aim5 != null) {
                    ArrayList arrayList2 = (ArrayList) this.A00;
                    C24750yX.A0G(arrayList2, 0);
                    ((C8LA) interfaceC22266Aim5).A00.A3i(arrayList2);
                    C24750yX.A0C(C1FJ.A01);
                }
                return obj2;
            case 8:
                C5QQ c5qq = (C5QQ) this.A00;
                NavigationTrigger navigationTrigger = (NavigationTrigger) this.A01;
                Message message = (Message) obj;
                Preconditions.checkNotNull(message);
                String strA003 = AbstractC93724aA.A00(55);
                String strA004 = AbstractC76793hO.A00(23);
                C02M.A05("SendMessageManager.prepareMessageForSend", -62924237);
                C0M4 c0m4 = c5qq.A0U;
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
                String str6 = message.A1q;
                Preconditions.checkNotNull(str6);
                messagingPerformanceLogger.A0s(str6, (short) 35);
                try {
                    C5QF c5qf = new C5QF(message);
                    HashMap map2 = new HashMap(message.A1B);
                    map2.put("trigger", navigationTrigger.A0C());
                    String str7 = navigationTrigger.A07;
                    if (str7 != null) {
                        map2.put("ld", str7);
                    }
                    ImmutableMap immutableMap = navigationTrigger.A03;
                    if (!immutableMap.isEmpty()) {
                        C2L6 c2l6A0v = AbstractC93734aB.A0v();
                        Iterator it = immutableMap.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                            c2l6A0v.A0r(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                        }
                        map2.put("lp", C24750yX.A03(c2l6A0v));
                    }
                    ImmutableList immutableList = navigationTrigger.A02;
                    if (immutableList != null && !immutableList.isEmpty()) {
                        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                        C4GG it2 = immutableList.iterator();
                        while (it2.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it2);
                            if (strA0h != null && !strA0h.isEmpty()) {
                                String[] strArrSplit = strA0h.split(":", 2);
                                String str8 = strArrSplit[0];
                                if (str8.equals(AbstractC76793hO.A00(11)) || str8.equals(AbstractC76793hO.A00(33)) || str8.equals(AbstractC76793hO.A00(10)) || str8.equals(AbstractC76793hO.A00(479)) || str8.equals(AbstractC76793hO.A00(478)) || str8.equals(strA004)) {
                                    builder.put(str8, strArrSplit[1]);
                                }
                            }
                        }
                        ImmutableMap immutableMapBuild = builder.build();
                        String strA1A = AbstractC165607oQ.A1A(immutableMapBuild, AbstractC76793hO.A00(33));
                        String strA005 = AbstractC76793hO.A00(11);
                        String strA1A2 = AbstractC165607oQ.A1A(immutableMapBuild, strA005);
                        String strA1A3 = AbstractC165607oQ.A1A(immutableMapBuild, strA004);
                        if (strA1A != null && strA1A.equals(strA003)) {
                            map2.put("initiating_app_id", strA003);
                            if (!AbstractC29281Ij.A0A(strA1A2)) {
                                map2.put(AbstractC93724aA.A00(207), strA1A2);
                            }
                            if (!AbstractC29281Ij.A0A(strA1A3)) {
                                map2.put(strA004, strA1A3);
                            }
                            if (!immutableMapBuild.isEmpty()) {
                                String strA006 = AbstractC76793hO.A00(10);
                                String strA1A4 = immutableMapBuild.get(strA006) == null ? XplatRemoteAsset.UNKNOWN : AbstractC165607oQ.A1A(immutableMapBuild, strA006);
                                Object obj4 = immutableMapBuild.get(strA005);
                                Preconditions.checkNotNull(obj4);
                                String str9 = (String) obj4;
                                String strA007 = C18M.A00(594);
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                try {
                                    C37991kY c37991kYA00 = C37991kY.A00();
                                    if (!AbstractC29281Ij.A0A(str9)) {
                                        Preconditions.checkNotNull(str9);
                                        Object objA0N = c37991kYA00.A0N(new FGT(), str9);
                                        Preconditions.checkNotNull(objA0N);
                                        ArrayList arrayListA0v = AnonymousClass001.A0v(((Map) objA0N).values());
                                        for (int i = 0; i < arrayListA0v.size(); i++) {
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            C2L6 c2l6 = (C2L6) arrayListA0v.get(i);
                                            AbstractC38141kx abstractC38141kxA0G = c2l6.A0G("class");
                                            Preconditions.checkNotNull(abstractC38141kxA0G);
                                            mapA0w.put("class", abstractC38141kxA0G.A0L());
                                            AbstractC38141kx abstractC38141kxA0G2 = c2l6.A0G("module");
                                            Preconditions.checkNotNull(abstractC38141kxA0G2);
                                            mapA0w.put("module", abstractC38141kxA0G2.A0L());
                                            AbstractC38141kx abstractC38141kxA0G3 = c2l6.A0G(strA007);
                                            Preconditions.checkNotNull(abstractC38141kxA0G3);
                                            mapA0w.put(strA007, abstractC38141kxA0G3.A0L());
                                            arrayListA0t2.add(mapA0w);
                                        }
                                    }
                                } catch (IOException unused) {
                                }
                                String strA1A5 = AbstractC165607oQ.A1A(immutableMapBuild, strA004);
                                C2N6.A07(strA1A4, "entryPointTag");
                                String str10 = message.A1f;
                                ThreadKey threadKey3 = message.A0V;
                                String strA0g = threadKey3 != null ? C18O.A0g(threadKey3) : null;
                                ParticipantInfo participantInfo = message.A0L;
                                String str11 = participantInfo != null ? participantInfo.A0G.f3830id : null;
                                C2N6.A07(strA1A4, "entryPointTag");
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c5qq.A0V.get();
                                C24750yX.A0G(c5qq.A01, 0);
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "mib_message_send");
                                if (str6 != null && str6.length() != 0) {
                                    String str12 = "-1";
                                    if (str11 == null || str11.length() == 0) {
                                        str11 = "-1";
                                    }
                                    if (strA0g == null || strA0g.length() == 0) {
                                        strA0g = "-1";
                                    }
                                    if (str10 != null && str10.length() != 0) {
                                        str12 = str10;
                                    }
                                    try {
                                        if (c62112rgA0A.isSampled()) {
                                            c62112rgA0A.A6X("offline_threading_id", C18O.A0c(str6));
                                            c62112rgA0A.A6X("sender_id", C18O.A0c(str11));
                                            c62112rgA0A.A6X("recipient_or_thread_id", C18O.A0c(strA0g));
                                            c62112rgA0A.A7f("entrypoint", strA1A4);
                                            c62112rgA0A.A7u(AbstractC93724aA.A00(207), arrayListA0t2);
                                            c62112rgA0A.A0D("is_app_switched");
                                            if (strA1A5 == null || strA1A5.length() == 0) {
                                                arrayListA0t = null;
                                            } else {
                                                String[] strArrA1M = AbstractC93764aE.A1M(strA1A5, ";", 0);
                                                arrayListA0t = AnonymousClass001.A0t();
                                                for (String str13 : strArrA1M) {
                                                    String[] strArrA1M2 = AbstractC93764aE.A1M(str13, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                                    if (strArrA1M2.length == 6) {
                                                        HashMap mapA0w2 = AnonymousClass001.A0w();
                                                        mapA0w2.put(AbstractC93724aA.A00(32), strArrA1M2[0]);
                                                        mapA0w2.put(AnonymousClass000.A00(251), strArrA1M2[1]);
                                                        mapA0w2.put(strA007, strArrA1M2[2]);
                                                        mapA0w2.put("timestamp", strArrA1M2[3]);
                                                        mapA0w2.put("fragment_id", strArrA1M2[4]);
                                                        mapA0w2.put("bookmark_id", strArrA1M2[5]);
                                                        arrayListA0t.add(mapA0w2);
                                                    }
                                                }
                                            }
                                            c62112rgA0A.A7u("attribution_id_v2_raw", arrayListA0t);
                                            c62112rgA0A.A7f(strA004, strA1A5);
                                            AbstractC76803hP.A0T(c62112rgA0A, strA003, "initiating_app_id");
                                            c62112rgA0A.A7f(AbstractC76793hO.A00(85), "");
                                            c62112rgA0A.A7f("message_id", str12);
                                            c62112rgA0A.A6X(AbstractC22351AkC.A00(77), -1L);
                                            c62112rgA0A.A6X("content_id", -1L);
                                            c62112rgA0A.Beo();
                                        }
                                    } catch (NumberFormatException unused2) {
                                    }
                                }
                            }
                        }
                    }
                    String strA0A = navigationTrigger.A0A();
                    if (strA0A != null) {
                        map2.put("entrypoint", strA0A);
                    }
                    C33707FuE c33707FuE = (C33707FuE) c5qq.A0O.get();
                    FbUserSession fbUserSession2 = c5qq.A01;
                    ThreadKey threadKey4 = message.A0V;
                    C24750yX.A0G(fbUserSession2, 0);
                    if (threadKey4 != null) {
                        long j = threadKey4.A02;
                        if (j != -1) {
                            C36551hx c36551hx = (C36551hx) C273418w.A0D(c33707FuE.A00);
                            UserKey userKeyA0P = AbstractC93744aC.A0P(j);
                            C46M c46m = c36551hx.A01;
                            Long lAvK = c46m.AvK(userKeyA0P);
                            Long lA01 = C36551hx.A01(lAvK != null ? lAvK : null);
                            C24750yX.A0C(RegularImmutableMap.A03);
                            boolean zBcN = c46m.BcN(userKeyA0P);
                            ImmutableMap.Builder builderA0O = C18O.A0O();
                            builderA0O.put(ECE.A00(29), String.valueOf(zBcN));
                            if (lA01 != null) {
                                builderA0O.put("last_active_seconds", String.valueOf(lA01));
                            }
                            ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA0O);
                            C2L6 c2l6A0v2 = AbstractC93734aB.A0v();
                            Iterator it3 = immutableMapA0R.entrySet().iterator();
                            while (it3.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(it3);
                                c2l6A0v2.A0r(AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132));
                            }
                            map2.put("active_now", C24750yX.A03(c2l6A0v2));
                        }
                    }
                    c5qf.A0J(map2);
                    c5qf.A0Q = c5qq.A0K(message);
                    messageA0g = AbstractC93734aB.A0g(c5qf);
                    ((MessagingPerformanceLogger) c0m4.get()).A0s(str6, (short) 36);
                    C02M.A00(1131234769);
                    return messageA0g;
                } catch (Throwable th) {
                    ((MessagingPerformanceLogger) c0m4.get()).A0s(str6, (short) 36);
                    C02M.A00(-986935246);
                    throw th;
                }
            default:
                C109215Aq c109215AqA05 = C109205Ap.A05((C41681s6) this.A00);
                c109215AqA05.A2P((FbUserSession) this.A01);
                c109215AqA05.A2Q((InterfaceC162277iT) obj);
                return c109215AqA05.A2N();
        }
    }
}
