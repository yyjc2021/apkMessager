package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.rtc.activities.CallPermissionsActivity;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Objects;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8zI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191198zI extends C0RQ implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ RtcCallStartParams $starter;
    public final /* synthetic */ AnonymousClass463 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C191198zI(Context context, FbUserSession fbUserSession, AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams) {
        super(1);
        this.$starter = rtcCallStartParams;
        this.this$0 = anonymousClass463;
        this.$context = context;
        this.$fbUserSession = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x026e  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        boolean z2;
        CallStartOutcome callStartOutcome;
        boolean z3;
        String str;
        String str2;
        String strAwk;
        ThreadKey threadKey;
        String str3;
        String string;
        C2M9 c2m9;
        boolean zA01;
        C191148zD c191148zD = new C191148zD(this.$starter);
        c191148zD.A01 = (ThreadKey) obj;
        RtcCallStartParams rtcCallStartParams = new RtcCallStartParams(c191148zD);
        AnonymousClass463 anonymousClass463 = this.this$0;
        Context context = this.$context;
        C191158zE c191158zEA01 = AnonymousClass463.A01(anonymousClass463);
        FbUserSession fbUserSession = this.$fbUserSession;
        long jA00 = AnonymousClass463.A00(fbUserSession, rtcCallStartParams);
        C8BC c8bc = (C8BC) C273418w.A0D(anonymousClass463.A03);
        int i = ((int) jA00) + 1;
        ThreadKey threadKey2 = rtcCallStartParams.A01;
        boolean z4 = rtcCallStartParams.A0Q;
        boolean z5 = rtcCallStartParams.A0O;
        C24750yX.A0G(context, 0);
        C273418w.A0G(c8bc.A02);
        String string2 = null;
        if (!AbstractC28351Dx.A01) {
            AbstractC93754aD.A13(context);
            String str4 = rtcCallStartParams.A0E;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            boolean z6 = false;
            if (mobileConfigUnsafeContext.AxI(36602596060109136L) > 0) {
                z6 = true;
                if (mobileConfigUnsafeContext.Ac4(2342164130298283302L) && mobileConfigUnsafeContext.Ac4(36321121084785959L)) {
                    ((C1XT) C273418w.A0D(c8bc.A06)).A08();
                }
            }
            NetworkInfo networkInfoA01 = ((DeviceConditionHelper) C273418w.A0D(c8bc.A00)).A01();
            if (networkInfoA01 != null) {
                boolean z7 = networkInfoA01.isConnectedOrConnecting() ? false : true;
                C0M4 c0m4 = c8bc.A05.A00;
                boolean zA04 = ((C27U) C273418w.A0D(((C8BD) c0m4.get()).A00)).A04();
                boolean zA02 = C1SM.A00().A02();
                if (!zA04) {
                    C8BD c8bd = (C8BD) c0m4.get();
                    C273418w.A0G(c8bd.A05);
                    new C9CK(c8bd, 1).A01(new Void[0]);
                }
                String strA00 = null;
                if (!zA04) {
                    if (z7) {
                        strA00 = AnonymousClass000.A00(183);
                    } else if (!z6) {
                        strA00 = "NoMqttConnection";
                    } else if (!zA02 && !mobileConfigUnsafeContext.Ac4(36321121085637936L)) {
                        strA00 = "NoChatDConnection";
                    }
                }
                if (mobileConfigUnsafeContext.Ac4(36321121085965618L)) {
                    C8BE c8be = (C8BE) C273418w.A0D(c8bc.A01);
                    final C8BF c8bf = new C8BF(str4, z7, zA04);
                    AnonymousClass469 anonymousClass469 = c8be.A01;
                    final ListenableFuture listenableFutureSubmit = anonymousClass469.submit(new LAp(c8be, 21));
                    anonymousClass469.execute(new Runnable() { // from class: X.8BG
                        public static final String __redex_internal_original_name = "NetworkConnectivityDnsResolver$resolve$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strA002;
                            try {
                                strA002 = (String) listenableFutureSubmit.get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                            } catch (InterruptedException unused) {
                                strA002 = AnonymousClass000.A00(239);
                            } catch (CancellationException unused2) {
                                strA002 = "canceled";
                            } catch (ExecutionException unused3) {
                                strA002 = "execution_exception";
                            } catch (TimeoutException unused4) {
                                listenableFutureSubmit.cancel(true);
                                strA002 = "timeout";
                            }
                            C78343kV.A03.A05("NetworkConnectivityDnsResolver", AbstractC10760Rg.A0x("DNS query of ", "messenger.com", " concluded with result: ", strA002), new Object[0]);
                            Function1 function1 = c8bf;
                            if (strA002 == null) {
                                C24750yX.A0F(strA002);
                            }
                            function1.invoke(strA002);
                        }
                    });
                } else {
                    AbstractC78323kT.A00(EnumC78313kS.A1T, null, str4, null, AbstractC165637oT.A10("MQTTAvailable", String.valueOf(zA04), C18N.A17("LoggingTraceId", String.valueOf(str4)), C18N.A17("NetworkAvailable", String.valueOf(!z7)), C18N.A17("ChatDAvailable", String.valueOf(C1SM.A00().A02()))));
                }
                if (strA00 != null) {
                    string2 = context.getString(2132035513);
                    string = context.getString(2132032219);
                } else if (i != -1) {
                    C0M4 c0m4A0I = AbstractC165607oQ.A0I(c8bc.A04);
                    if (i > 50) {
                        c0m4A0I.get();
                        string2 = context.getString(2132035511, AnonymousClass001.A1Z(50));
                        string = context.getString(2132035512);
                        strA00 = "GroupSizeExceedsMax";
                    } else {
                        if (threadKey2 != null && (c2m9 = threadKey2.A06) != null) {
                            int iOrdinal = c2m9.ordinal();
                            if (iOrdinal == 12) {
                                C273418w.A0G(c8bc.A03);
                                zA01 = C2W8.A01();
                            } else if (iOrdinal == 13) {
                                C273418w.A0G(c8bc.A03);
                                zA01 = C2W8.A00();
                            }
                            if (!zA01) {
                                strA00 = "CallingDisabled";
                            }
                        }
                        string = null;
                    }
                }
                if (z5 && strA00 != null) {
                    ((C125325v6) C273418w.A0D(c8bc.A07)).A01(context, string2, string, z4);
                }
                string2 = strA00;
            }
        }
        String str5 = rtcCallStartParams.A0E;
        C24750yX.A0C(str5);
        NetworkInfo networkInfoA012 = ((DeviceConditionHelper) C273418w.A0D(anonymousClass463.A05)).A01();
        c191158zEA01.A05(str5, 35, networkInfoA012 == null ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : networkInfoA012.isConnected() ? "CONNECTED" : networkInfoA012.isConnectedOrConnecting() ? "CONNECTING" : "DISCONNECTED");
        MessagingConnectionTimelineLogger messagingConnectionTimelineLogger = anonymousClass463.A0N;
        c191158zEA01.A05(str5, 36, C8BH.A00(messagingConnectionTimelineLogger.A09.A00));
        c191158zEA01.A05(str5, 37, C8BH.A00(messagingConnectionTimelineLogger.A06.A00));
        c191158zEA01.A05(str5, 38, C8BH.A00(messagingConnectionTimelineLogger.A07.A00));
        String strValueOf = null;
        if (string2 == null) {
            boolean zA1P = C18P.A1P(66155);
            C8BY c8by = (C8BY) AbstractC29061Hl.A06(fbUserSession, 66419);
            C49W c49wA0w = AbstractC165627oS.A0w(fbUserSession);
            AbstractC93764aE.A0j(0, fbUserSession, c8by, c49wA0w);
            C40531pn c40531pn = (C40531pn) c49wA0w;
            if (c40531pn.A00 == 0) {
                z = false;
                if (zA1P) {
                    string2 = "CallInProgress";
                    if ((!AnonymousClass001.A1N(c40531pn.A00) || z) && !AnonymousClass463.A0B(anonymousClass463)) {
                        AnonymousClass463.A0A(fbUserSession, anonymousClass463, rtcCallStartParams, null, jA00);
                        boolean z8 = rtcCallStartParams.A0M;
                        if (c8by.A0w(z8) || c8by.A1W.A00 != 0) {
                            anonymousClass463.A0J(fbUserSession, rtcCallStartParams);
                            z2 = true;
                        } else {
                            Context context2 = c8by.A0M;
                            Intent intentPutExtra = new Intent(context2, (Class<?>) CallPermissionsActivity.class).putExtra("StartParams", rtcCallStartParams);
                            C24750yX.A0C(intentPutExtra);
                            intentPutExtra.setFlags(268468224);
                            AbstractC93754aD.A0c(c8by.A1H).A0B(context2, intentPutExtra);
                            AbstractC79973nY.A01(fbUserSession, str5, false).A00.invoke(new C4M8(C1918091x.A00));
                            z2 = false;
                        }
                        c191158zEA01.A06(str5, 11, z2);
                        c191158zEA01.A06(str5, 18, z8);
                        callStartOutcome = new CallStartOutcome(C8BI.A03, null);
                    }
                } else {
                    string2 = "VoipDisabled";
                }
                ((C125325v6) C273418w.A0D(anonymousClass463.A0L)).A01(context, context.getString(string2.equals("VoipDisabled") ? 2132035510 : 2132035514), null, z4);
                C209379xT c209379xT = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
                String str6 = rtcCallStartParams.A0H;
                C24750yX.A0C(str6);
                c209379xT.A00(fbUserSession, str5, null, "GROUP", str6, string2, rtcCallStartParams.A0M);
                AnonymousClass463.A0A(fbUserSession, anonymousClass463, rtcCallStartParams, string2, jA00);
            } else if (threadKey2 == null || (threadKey = c40531pn.A05) == null) {
                z3 = true;
                str = rtcCallStartParams.A0G;
                if ((str != null || !Objects.equal(str, c40531pn.A0F) || !z3) && ((str2 = rtcCallStartParams.A0D) == null || !Objects.equal(str2, c49wA0w.Afi()) || !z3)) {
                    if (c49wA0w.Afi() == null) {
                        long j = rtcCallStartParams.A00;
                        if (j == 0 || j != c40531pn.A03 || !z3) {
                        }
                        if (zA1P) {
                        }
                        ((C125325v6) C273418w.A0D(anonymousClass463.A0L)).A01(context, context.getString(string2.equals("VoipDisabled") ? 2132035510 : 2132035514), null, z4);
                        C209379xT c209379xT2 = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
                        String str62 = rtcCallStartParams.A0H;
                        C24750yX.A0C(str62);
                        c209379xT2.A00(fbUserSession, str5, null, "GROUP", str62, string2, rtcCallStartParams.A0M);
                        AnonymousClass463.A0A(fbUserSession, anonymousClass463, rtcCallStartParams, string2, jA00);
                    }
                    z = false;
                    if (zA1P) {
                    }
                    ((C125325v6) C273418w.A0D(anonymousClass463.A0L)).A01(context, context.getString(string2.equals("VoipDisabled") ? 2132035510 : 2132035514), null, z4);
                    C209379xT c209379xT22 = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
                    String str622 = rtcCallStartParams.A0H;
                    C24750yX.A0C(str622);
                    c209379xT22.A00(fbUserSession, str5, null, "GROUP", str622, string2, rtcCallStartParams.A0M);
                    AnonymousClass463.A0A(fbUserSession, anonymousClass463, rtcCallStartParams, string2, jA00);
                }
                C8LM c8lm = c40531pn.A07;
                if (c8lm == null) {
                    List listEmptyList = Collections.emptyList();
                    C24750yX.A0C(listEmptyList);
                    AbstractC78323kT.A01("local_call_id_ui_binding", null, null, listEmptyList, Collections.singletonMap("RtcCallCollisionHandler", AbstractC76793hO.A00(596)), false);
                } else {
                    if (c8lm.A03.A00.isDone()) {
                        InterfaceC22266Aim interfaceC22266AimA00 = c8lm.A03.A00();
                        if (interfaceC22266AimA00 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        strAwk = ((C8LA) interfaceC22266AimA00).A00.Awk();
                    } else {
                        RtcCallStartParams rtcCallStartParams2 = c40531pn.A08;
                        if (rtcCallStartParams2 == null) {
                            boolean z9 = c40531pn.A0S;
                            ArrayList arrayListA1E = AbstractC16250gj.A1E("uninitialized_conference_call");
                            if (!z9) {
                                arrayListA1E.add("incoming");
                            }
                            AbstractC78323kT.A01("local_call_id_ui_binding", null, null, arrayListA1E, null, false);
                        } else {
                            strAwk = rtcCallStartParams2.A0E;
                        }
                    }
                    c8by.A0o(strAwk, "RtcCallCollisionHandler", false);
                    z = true;
                    if (zA1P) {
                    }
                    ((C125325v6) C273418w.A0D(anonymousClass463.A0L)).A01(context, context.getString(string2.equals("VoipDisabled") ? 2132035510 : 2132035514), null, z4);
                    C209379xT c209379xT222 = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
                    String str6222 = rtcCallStartParams.A0H;
                    C24750yX.A0C(str6222);
                    c209379xT222.A00(fbUserSession, str5, null, "GROUP", str6222, string2, rtcCallStartParams.A0M);
                    AnonymousClass463.A0A(fbUserSession, anonymousClass463, rtcCallStartParams, string2, jA00);
                }
                strAwk = null;
                c8by.A0o(strAwk, "RtcCallCollisionHandler", false);
                z = true;
                if (zA1P) {
                }
                ((C125325v6) C273418w.A0D(anonymousClass463.A0L)).A01(context, context.getString(string2.equals("VoipDisabled") ? 2132035510 : 2132035514), null, z4);
                C209379xT c209379xT2222 = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
                String str62222 = rtcCallStartParams.A0H;
                C24750yX.A0C(str62222);
                c209379xT2222.A00(fbUserSession, str5, null, "GROUP", str62222, string2, rtcCallStartParams.A0M);
                AnonymousClass463.A0A(fbUserSession, anonymousClass463, rtcCallStartParams, string2, jA00);
            } else {
                z3 = false;
                if (threadKey2.A06 == threadKey.A06) {
                }
                str = rtcCallStartParams.A0G;
                if (str != null) {
                    if (c49wA0w.Afi() == null) {
                    }
                    z = false;
                    if (zA1P) {
                    }
                    ((C125325v6) C273418w.A0D(anonymousClass463.A0L)).A01(context, context.getString(string2.equals("VoipDisabled") ? 2132035510 : 2132035514), null, z4);
                    C209379xT c209379xT22222 = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
                    String str622222 = rtcCallStartParams.A0H;
                    C24750yX.A0C(str622222);
                    c209379xT22222.A00(fbUserSession, str5, null, "GROUP", str622222, string2, rtcCallStartParams.A0M);
                    AnonymousClass463.A0A(fbUserSession, anonymousClass463, rtcCallStartParams, string2, jA00);
                } else {
                    if (c49wA0w.Afi() == null) {
                    }
                    z = false;
                    if (zA1P) {
                    }
                    ((C125325v6) C273418w.A0D(anonymousClass463.A0L)).A01(context, context.getString(string2.equals("VoipDisabled") ? 2132035510 : 2132035514), null, z4);
                    C209379xT c209379xT222222 = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
                    String str6222222 = rtcCallStartParams.A0H;
                    C24750yX.A0C(str6222222);
                    c209379xT222222.A00(fbUserSession, str5, null, "GROUP", str6222222, string2, rtcCallStartParams.A0M);
                    AnonymousClass463.A0A(fbUserSession, anonymousClass463, rtcCallStartParams, string2, jA00);
                }
            }
            return new C1FJ(callStartOutcome);
        }
        boolean z10 = jA00 == 1;
        C24750yX.A0G(fbUserSession, 0);
        C8BQ.A00(string2, AbstractC79973nY.A01(fbUserSession, str5, false).A00);
        C209379xT c209379xT3 = (C209379xT) C273418w.A0D(anonymousClass463.A0B);
        if (z10) {
            strValueOf = String.valueOf(rtcCallStartParams.A00);
            str3 = "P2P";
        } else {
            str3 = "GROUP";
        }
        String str7 = rtcCallStartParams.A0H;
        C24750yX.A0C(str7);
        c209379xT3.A00(fbUserSession, str5, strValueOf, str3, str7, string2, rtcCallStartParams.A0M);
        callStartOutcome = new CallStartOutcome(C8BI.A02, string2);
        return new C1FJ(callStartOutcome);
    }
}
