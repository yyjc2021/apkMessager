package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.notification.NotificationView;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.audioevents.AudioEventsImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.audiooutput.AudioOutputImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.avatar.AvatarImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.connectionquality.ConnectionQualityImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive.InteractiveEffectNotificationFeature;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.groupescalation.GroupEscalationImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.localmediashare.LocalMediaShareImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols.ModeratorControlsImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.raisehand.RaiseHandImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.screensharing.ScreenSharingImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.voiceactivity.VoiceActivityImplementation;
import com.facebook.rtc.interfaces.WebrtcUiHandlerListenerParams;
import com.facebook.systrace.Systrace;
import com.google.common.base.Optional;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8Kj */
/* loaded from: classes5.dex */
public final class C176198Kj extends AbstractC191338zW {
    public C194939Hi A00;
    public C1919592s A01;
    public Future A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final InterfaceC22214Ahr A0C;
    public final C8KB A0D;
    public final C4JB A0E;
    public final Runnable A0F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176198Kj(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(context, 3);
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A07 = C273318u.A01(context, 65911);
        this.A0B = C273518x.A00(16426);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A09 = C273318u.A01(context, 66848);
        this.A0F = new Runnable() { // from class: X.8KA
            public static final String __redex_internal_original_name = "NotificationPresenter$hideNotificationRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C176198Kj c176198Kj = this.A00;
                c176198Kj.A0d();
                c176198Kj.A02 = null;
            }
        };
        this.A0E = new C188508ub(this, 9);
        this.A0C = new C1916791i(this, 12);
        this.A0D = new C8KB(this);
    }

    public static final void A00(C176198Kj c176198Kj, C194939Hi c194939Hi) {
        c176198Kj.A00 = c194939Hi;
        long j = c194939Hi.A02;
        Future future = c176198Kj.A02;
        if (j == -1) {
            if (future != null) {
                future.cancel(false);
            }
        } else {
            if (future != null) {
                future.cancel(false);
            }
            c176198Kj.A02 = AbstractC93754aD.A0z(c176198Kj.A0B).schedule(c176198Kj.A0F, j, TimeUnit.MILLISECONDS);
        }
    }

    @Override // p000X.C8r3
    public void A0W() {
        AbstractC165617oR.A0P(this.A0A).A03(this.A0E);
        Future future = this.A02;
        if (future != null) {
            future.cancel(false);
            this.A02 = null;
        }
        this.A00 = null;
        AbstractC165627oS.A0d(this.A06).Cov(this.A0C);
        C1919592s c1919592s = this.A01;
        if (c1919592s != null) {
            C1918992g c1918992g = c1919592s.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A05("messaging.rtc.incall.notification.feature.NotificationFeatureInterfaceSpec", "onDropped");
            try {
                try {
                    if (C1918992g.A07(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.effect.interactive.InteractiveEffectNotificationFeature", "onDropped");
                        try {
                            InteractiveEffectNotificationFeature interactiveEffectNotificationFeature = c1918992g.A06;
                            ((AbstractC199529br) interactiveEffectNotificationFeature).A00 = null;
                            ((C175558Hj) C273418w.A0D(interactiveEffectNotificationFeature.A04)).A03(interactiveEffectNotificationFeature.A02);
                            C8HY c8hy = (C8HY) C273418w.A0D(interactiveEffectNotificationFeature.A03);
                            C1919392p c1919392p = interactiveEffectNotificationFeature.A06;
                            C24750yX.A0G(c1919392p, 0);
                            c8hy.A09.remove(c1919392p);
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (C1918992g.A0E(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.userstateupdate.UserStateUpdateImplementation", "onDropped");
                        UserStateUpdateImplementation userStateUpdateImplementation = c1918992g.A0D;
                        ((AbstractC199529br) userStateUpdateImplementation).A00 = null;
                        AbstractC165627oS.A0v(userStateUpdateImplementation.A03).A0h(userStateUpdateImplementation.A0C);
                        ((EGE) userStateUpdateImplementation.A0D.getValue()).A02();
                        Future future2 = userStateUpdateImplementation.A00;
                        if (future2 != null) {
                            future2.cancel(false);
                        }
                        userStateUpdateImplementation.A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A03(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.avatar.AvatarImplementation", "onDropped");
                        AvatarImplementation avatarImplementation = c1918992g.A02;
                        AbstractC165627oS.A0f(avatarImplementation.A03).A0C(avatarImplementation.A05);
                        ((AbstractC199529br) avatarImplementation).A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A09(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.localmediashare.LocalMediaShareImplementation", "onDropped");
                        LocalMediaShareImplementation localMediaShareImplementation = c1918992g.A08;
                        ((AbstractC199529br) localMediaShareImplementation).A00 = null;
                        Function0 function0 = localMediaShareImplementation.A00;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A0D(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.screensharing.ScreenSharingImplementation", "onDropped");
                        ScreenSharingImplementation screenSharingImplementation = c1918992g.A0C;
                        ((AbstractC199529br) screenSharingImplementation).A00 = null;
                        Function0 function02 = screenSharingImplementation.A00;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A02(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.audiooutput.AudioOutputImplementation", "onDropped");
                        AudioOutputImplementation audioOutputImplementation = c1918992g.A01;
                        ((AbstractC199529br) audioOutputImplementation).A00 = null;
                        if (C174148Bf.A00(audioOutputImplementation.A03)) {
                            C9U0 c9u0 = (C9U0) C273418w.A0D(audioOutputImplementation.A01);
                            if (c9u0 != null) {
                                InterfaceC22017AeF interfaceC22017AeF = audioOutputImplementation.A04;
                                C24750yX.A0G(interfaceC22017AeF, 0);
                                c9u0.A02.A00.CoK(interfaceC22017AeF);
                            }
                        } else {
                            AbstractC165637oT.A0l(audioOutputImplementation.A02).CoK(audioOutputImplementation.A04);
                        }
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A0F(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.voiceactivity.VoiceActivityImplementation", "onDropped");
                        VoiceActivityImplementation voiceActivityImplementation = c1918992g.A0E;
                        AbstractC165617oR.A0M(voiceActivityImplementation.A00).A02(voiceActivityImplementation.A02);
                        ((AbstractC199529br) voiceActivityImplementation).A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A0B(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.moderatorcontrols.ModeratorControlsImplementation", "onDropped");
                        ModeratorControlsImplementation moderatorControlsImplementation = c1918992g.A0A;
                        C8MN c8mn = (C8MN) C273418w.A0D(moderatorControlsImplementation.A05);
                        C1919492q c1919492q = moderatorControlsImplementation.A0A;
                        C24750yX.A0G(c1919492q, 0);
                        c8mn.A0H.remove(c1919492q);
                        ((AbstractC199529br) moderatorControlsImplementation).A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A01(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.audioevents.AudioEventsImplementation", "onDropped");
                        AudioEventsImplementation audioEventsImplementation = c1918992g.A00;
                        ((AbstractC199529br) audioEventsImplementation).A00 = null;
                        AbstractC165617oR.A0M(audioEventsImplementation.A02).A02(audioEventsImplementation.A03);
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A05(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.coplay.CoplayImplementation", "onDropped");
                        CoplayImplementation coplayImplementation = c1918992g.A04;
                        AbstractC165627oS.A0g(coplayImplementation.A05).A06(coplayImplementation.A09);
                        C22709Aq9 c22709Aq9 = (C22709Aq9) C273418w.A0D(coplayImplementation.A04);
                        E7W e7w = coplayImplementation.A08;
                        if (e7w != null) {
                            c22709Aq9.A09.remove(e7w);
                        }
                        ((AbstractC199529br) coplayImplementation).A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A06(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.effect.EffectImplementation", "onDropped");
                        EffectImplementation effectImplementation = c1918992g.A05;
                        C1917391q c1917391q = (C1917391q) C273418w.A0D(effectImplementation.A05);
                        AnonymousClass932 anonymousClass932 = effectImplementation.A03;
                        C24750yX.A0G(anonymousClass932, 0);
                        c1917391q.A01.remove(anonymousClass932);
                        C1919092h c1919092h = (C1919092h) C273418w.A0D(effectImplementation.A08);
                        FbUserSession fbUserSession = effectImplementation.A02;
                        C1919292o c1919292o = effectImplementation.A0H;
                        C18O.A1K(fbUserSession, 0, c1919292o);
                        Set set = c1919092h.A07;
                        set.remove(c1919292o);
                        if (set.isEmpty()) {
                            InterfaceC76673fl interfaceC76673fl = c1919092h.A03.A00.A00;
                            C1919793a c1919793a = (C1919793a) C1C7.A03(interfaceC76673fl, fbUserSession, 67185);
                            AnonymousClass931 anonymousClass931 = c1919092h.A01;
                            C24750yX.A0G(anonymousClass931, 0);
                            c1919793a.A05.remove(anonymousClass931);
                            C1917391q c1917391q2 = (C1917391q) C1C7.A03(interfaceC76673fl, fbUserSession, 66495);
                            AbstractC200779fq abstractC200779fq = c1919092h.A00;
                            C24750yX.A0G(abstractC200779fq, 0);
                            c1917391q2.A01.remove(abstractC200779fq);
                        }
                        ((C175468Ha) C273418w.A0D(effectImplementation.A0C)).A05(effectImplementation.A0I);
                        AbstractC165627oS.A0O(effectImplementation.A09).A0A(effectImplementation.A04);
                        ((AbstractC199529br) effectImplementation).A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A08(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.groupescalation.GroupEscalationImplementation", "onDropped");
                        GroupEscalationImplementation groupEscalationImplementation = c1918992g.A07;
                        AbstractC165627oS.A0v(groupEscalationImplementation.A01).A0h(groupEscalationImplementation.A04);
                        ((AbstractC199529br) groupEscalationImplementation).A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A0C(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.raisehand.RaiseHandImplementation", "onDropped");
                        RaiseHandImplementation raiseHandImplementation = c1918992g.A0B;
                        ((C190238xc) C273418w.A0D(raiseHandImplementation.A03)).A02(raiseHandImplementation.A07);
                        ((EGE) raiseHandImplementation.A08.getValue()).A02();
                        ((AbstractC199529br) raiseHandImplementation).A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C1918992g.A0A(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation", "onDropped");
                        LowBatteryNotificationImplementation lowBatteryNotificationImplementation = c1918992g.A09;
                        ((AbstractC199529br) lowBatteryNotificationImplementation).A00 = null;
                        C99234kL c99234kL = (C99234kL) C273418w.A0D(lowBatteryNotificationImplementation.A01);
                        AnonymousClass933 anonymousClass933 = lowBatteryNotificationImplementation.A09;
                        synchronized (c99234kL.A03) {
                            c99234kL.A02.A03(anonymousClass933);
                        }
                        AbstractC165617oR.A0M(lowBatteryNotificationImplementation.A04).A02(lowBatteryNotificationImplementation.A0A);
                    }
                    if (C1918992g.A04(c1918992g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.incall.notification.feature.connectionquality.ConnectionQualityImplementation", "onDropped");
                        ConnectionQualityImplementation connectionQualityImplementation = c1918992g.A03;
                        ((AbstractC199529br) connectionQualityImplementation).A00 = null;
                        Function0 function03 = connectionQualityImplementation.A06;
                        if (function03 != null) {
                            function03.invoke();
                        }
                        connectionQualityImplementation.A06 = null;
                        C18P.A18(c1ye);
                    }
                    c1ye.A00();
                    this.A01 = null;
                } finally {
                    C18P.A18(c1ye);
                }
            } catch (Throwable th) {
                c1ye.A00();
                throw th;
            }
        }
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C24750yX.A0G(interfaceC21975AdY, 0);
        ((C40601pw) this.A0A.A00.get()).A02(this.A0E);
        ((InterfaceC22289Aj9) this.A06.A00.get()).A6M(this.A0C);
        A0d();
        C1919592s c1919592s = new C1919592s((C1918892f) C1Y5.A00("com_facebook_messaging_rtc_incall_plugins_interfaces_notification_feature_NotificationFeatureInterfaceSpec", "All", new Object[]{this.A04, this.A0D, this.A05, ((AbstractC191338zW) this).A01}));
        this.A01 = c1919592s;
        C1918992g c1918992g = c1919592s.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918992g.A0U;
        c1ye.A05("messaging.rtc.incall.notification.feature.NotificationFeatureInterfaceSpec", "onTaken");
        try {
            if (C1918992g.A07(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.effect.interactive.InteractiveEffectNotificationFeature", "onTaken");
                try {
                    try {
                        InteractiveEffectNotificationFeature interactiveEffectNotificationFeature = c1918992g.A06;
                        C8KB c8kb = c1918992g.A0V;
                        C24750yX.A0G(c8kb, 0);
                        ((AbstractC199529br) interactiveEffectNotificationFeature).A00 = c8kb;
                        ((C175558Hj) interactiveEffectNotificationFeature.A04.A00.get()).A02(interactiveEffectNotificationFeature.A02);
                        C8HY c8hy = (C8HY) interactiveEffectNotificationFeature.A03.A00.get();
                        C1919392p c1919392p = interactiveEffectNotificationFeature.A06;
                        C24750yX.A0G(c1919392p, 0);
                        c8hy.A09.add(c1919392p);
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            if (C1918992g.A0E(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.userstateupdate.UserStateUpdateImplementation", "onTaken");
                UserStateUpdateImplementation userStateUpdateImplementation = c1918992g.A0D;
                C8KB c8kb2 = c1918992g.A0V;
                C24750yX.A0G(c8kb2, 0);
                ((AbstractC199529br) userStateUpdateImplementation).A00 = c8kb2;
                ((C8BY) userStateUpdateImplementation.A03.A00.get()).A0i(userStateUpdateImplementation.A0C, new WebrtcUiHandlerListenerParams());
                long j2 = c1ye.A00;
                if (Systrace.A0F(j2)) {
                    C0CT.A00(j2, 820237276);
                }
            }
            if (C1918992g.A03(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.avatar.AvatarImplementation", "onTaken");
                AvatarImplementation avatarImplementation = c1918992g.A02;
                C8KB c8kb3 = c1918992g.A0V;
                C24750yX.A0G(c8kb3, 0);
                ((AbstractC199529br) avatarImplementation).A00 = c8kb3;
                ((C8I7) avatarImplementation.A03.A00.get()).A0B(avatarImplementation.A05);
                long j3 = c1ye.A00;
                if (Systrace.A0F(j3)) {
                    C0CT.A00(j3, 820237276);
                }
            }
            if (C1918992g.A09(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.localmediashare.LocalMediaShareImplementation", "onTaken");
                LocalMediaShareImplementation localMediaShareImplementation = c1918992g.A08;
                C8KB c8kb4 = c1918992g.A0V;
                C24750yX.A0G(c8kb4, 0);
                ((AbstractC199529br) localMediaShareImplementation).A00 = c8kb4;
                localMediaShareImplementation.A00 = AbstractC79973nY.A02(localMediaShareImplementation.A03).A01(new C190528y9(localMediaShareImplementation, 16), true);
                long j4 = c1ye.A00;
                if (Systrace.A0F(j4)) {
                    C0CT.A00(j4, 820237276);
                }
            }
            if (C1918992g.A0D(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.screensharing.ScreenSharingImplementation", "onTaken");
                ScreenSharingImplementation screenSharingImplementation = c1918992g.A0C;
                C8KB c8kb5 = c1918992g.A0V;
                C24750yX.A0G(c8kb5, 0);
                ((AbstractC199529br) screenSharingImplementation).A00 = c8kb5;
                screenSharingImplementation.A00 = ((C80113nm) screenSharingImplementation.A06.getValue()).A01(new C190528y9(screenSharingImplementation, 17), true);
                long j5 = c1ye.A00;
                if (Systrace.A0F(j5)) {
                    C0CT.A00(j5, 820237276);
                }
            }
            if (C1918992g.A02(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.audiooutput.AudioOutputImplementation", "onTaken");
                AudioOutputImplementation audioOutputImplementation = c1918992g.A01;
                C8KB c8kb6 = c1918992g.A0V;
                C24750yX.A0G(c8kb6, 0);
                ((AbstractC199529br) audioOutputImplementation).A00 = c8kb6;
                if (((C174148Bf) audioOutputImplementation.A03.A00.get()).A01()) {
                    C9U0 c9u0 = (C9U0) C273418w.A0D(audioOutputImplementation.A01);
                    if (c9u0 != null) {
                        InterfaceC22017AeF interfaceC22017AeF = audioOutputImplementation.A04;
                        C24750yX.A0G(interfaceC22017AeF, 0);
                        c9u0.A02.A00.A5L(interfaceC22017AeF);
                    }
                } else {
                    ((C8BY) audioOutputImplementation.A02.A00.get()).A0Y().A5L(audioOutputImplementation.A04);
                }
                long j6 = c1ye.A00;
                if (Systrace.A0F(j6)) {
                    C0CT.A00(j6, 820237276);
                }
            }
            if (C1918992g.A0F(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.voiceactivity.VoiceActivityImplementation", "onTaken");
                VoiceActivityImplementation voiceActivityImplementation = c1918992g.A0E;
                C8KB c8kb7 = c1918992g.A0V;
                C24750yX.A0G(c8kb7, 0);
                ((AbstractC199529br) voiceActivityImplementation).A00 = c8kb7;
                C0M4 c0m4 = voiceActivityImplementation.A00.A00;
                C40561pr c40561pr = (C40561pr) c0m4.get();
                C188518uc c188518uc = voiceActivityImplementation.A02;
                c40561pr.A03(c188518uc, C18170lm.A00);
                c188518uc.CFc(((C40561pr) c0m4.get()).A01());
                long j7 = c1ye.A00;
                if (Systrace.A0F(j7)) {
                    C0CT.A00(j7, 820237276);
                }
            }
            if (C1918992g.A0B(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.moderatorcontrols.ModeratorControlsImplementation", "onTaken");
                ModeratorControlsImplementation moderatorControlsImplementation = c1918992g.A0A;
                C8KB c8kb8 = c1918992g.A0V;
                C24750yX.A0G(c8kb8, 0);
                ((AbstractC199529br) moderatorControlsImplementation).A00 = c8kb8;
                C8MN c8mn = (C8MN) moderatorControlsImplementation.A05.A00.get();
                C1919492q c1919492q = moderatorControlsImplementation.A0A;
                C24750yX.A0G(c1919492q, 0);
                c8mn.A0H.add(c1919492q);
                long j8 = c1ye.A00;
                if (Systrace.A0F(j8)) {
                    C0CT.A00(j8, 820237276);
                }
            }
            if (C1918992g.A01(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.audioevents.AudioEventsImplementation", "onTaken");
                AudioEventsImplementation audioEventsImplementation = c1918992g.A00;
                C8KB c8kb9 = c1918992g.A0V;
                C24750yX.A0G(c8kb9, 0);
                ((AbstractC199529br) audioEventsImplementation).A00 = c8kb9;
                ((C40561pr) audioEventsImplementation.A02.A00.get()).A03(audioEventsImplementation.A03, C18170lm.A00);
                long j9 = c1ye.A00;
                if (Systrace.A0F(j9)) {
                    C0CT.A00(j9, 820237276);
                }
            }
            if (C1918992g.A05(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.coplay.CoplayImplementation", "onTaken");
                CoplayImplementation coplayImplementation = c1918992g.A04;
                C8KB c8kb10 = c1918992g.A0V;
                C24750yX.A0G(c8kb10, 0);
                ((AbstractC199529br) coplayImplementation).A00 = c8kb10;
                ((C8QA) coplayImplementation.A05.A00.get()).A05(coplayImplementation.A09);
                C22709Aq9 c22709Aq9 = (C22709Aq9) coplayImplementation.A04.A00.get();
                E7W e7w = coplayImplementation.A08;
                if (e7w != null) {
                    c22709Aq9.A09.add(e7w);
                }
                long j10 = c1ye.A00;
                if (Systrace.A0F(j10)) {
                    C0CT.A00(j10, 820237276);
                }
            }
            if (C1918992g.A06(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.effect.EffectImplementation", "onTaken");
                EffectImplementation effectImplementation = c1918992g.A05;
                C8KB c8kb11 = c1918992g.A0V;
                C24750yX.A0G(c8kb11, 0);
                C1917391q c1917391q = (C1917391q) effectImplementation.A05.A00.get();
                AnonymousClass932 anonymousClass932 = effectImplementation.A03;
                C24750yX.A0G(anonymousClass932, 0);
                c1917391q.A01.add(anonymousClass932);
                C1919092h c1919092h = (C1919092h) effectImplementation.A08.A00.get();
                FbUserSession fbUserSession = effectImplementation.A02;
                C1919292o c1919292o = effectImplementation.A0H;
                C24750yX.A0G(fbUserSession, 0);
                Set set = c1919092h.A07;
                if (c1919292o != null) {
                    set.add(c1919292o);
                    if (set.size() == 1) {
                        InterfaceC76673fl interfaceC76673fl = c1919092h.A03.A00.A00;
                        C1919793a c1919793a = (C1919793a) C1C7.A03(interfaceC76673fl, fbUserSession, 67185);
                        AnonymousClass931 anonymousClass931 = c1919092h.A01;
                        C24750yX.A0G(anonymousClass931, 0);
                        c1919793a.A05.add(anonymousClass931);
                        C1917391q c1917391q2 = (C1917391q) C1C7.A03(interfaceC76673fl, fbUserSession, 66495);
                        AbstractC200779fq abstractC200779fq = c1919092h.A00;
                        C24750yX.A0G(abstractC200779fq, 0);
                        c1917391q2.A01.add(abstractC200779fq);
                    }
                }
                ((C175468Ha) effectImplementation.A0C.A00.get()).A04(effectImplementation.A0I);
                ((C8HU) effectImplementation.A09.A00.get()).A09(effectImplementation.A04);
                ((AbstractC199529br) effectImplementation).A00 = c8kb11;
                long j11 = c1ye.A00;
                if (Systrace.A0F(j11)) {
                    C0CT.A00(j11, 820237276);
                }
            }
            if (C1918992g.A08(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.groupescalation.GroupEscalationImplementation", "onTaken");
                GroupEscalationImplementation groupEscalationImplementation = c1918992g.A07;
                C8KB c8kb12 = c1918992g.A0V;
                C24750yX.A0G(c8kb12, 0);
                ((AbstractC199529br) groupEscalationImplementation).A00 = c8kb12;
                ((C8BY) groupEscalationImplementation.A01.A00.get()).A0i(groupEscalationImplementation.A04, null);
                long j12 = c1ye.A00;
                if (Systrace.A0F(j12)) {
                    C0CT.A00(j12, 820237276);
                }
            }
            if (C1918992g.A0C(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.raisehand.RaiseHandImplementation", "onTaken");
                RaiseHandImplementation raiseHandImplementation = c1918992g.A0B;
                C8KB c8kb13 = c1918992g.A0V;
                C24750yX.A0G(c8kb13, 0);
                ((AbstractC199529br) raiseHandImplementation).A00 = c8kb13;
                ((C190238xc) raiseHandImplementation.A03.A00.get()).A01(raiseHandImplementation.A07);
                long j13 = c1ye.A00;
                if (Systrace.A0F(j13)) {
                    C0CT.A00(j13, 820237276);
                }
            }
            if (C1918992g.A0A(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation", "onTaken");
                LowBatteryNotificationImplementation lowBatteryNotificationImplementation = c1918992g.A09;
                C8KB c8kb14 = c1918992g.A0V;
                C24750yX.A0G(c8kb14, 0);
                ((AbstractC199529br) lowBatteryNotificationImplementation).A00 = c8kb14;
                ((C99234kL) lowBatteryNotificationImplementation.A01.A00.get()).A03(lowBatteryNotificationImplementation.A09);
                ((C40561pr) lowBatteryNotificationImplementation.A04.A00.get()).A03(lowBatteryNotificationImplementation.A0A, C18170lm.A00);
                long j14 = c1ye.A00;
                if (Systrace.A0F(j14)) {
                    C0CT.A00(j14, 820237276);
                }
            }
            if (C1918992g.A04(c1918992g)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.rtc.incall.notification.feature.connectionquality.ConnectionQualityImplementation", "onTaken");
                ConnectionQualityImplementation connectionQualityImplementation = c1918992g.A03;
                C8KB c8kb15 = c1918992g.A0V;
                C24750yX.A0G(c8kb15, 0);
                ((AbstractC199529br) connectionQualityImplementation).A00 = c8kb15;
                connectionQualityImplementation.A06 = connectionQualityImplementation.A05.A01(new C190528y9(connectionQualityImplementation, 15), true);
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public final void A0d() {
        InterfaceC22323Ajk interfaceC22323Ajk;
        this.A09.A00.get();
        this.A03 = true;
        if (Optional.fromNullable(((C8r3) this).A00).isPresent() && (interfaceC22323Ajk = (InterfaceC22323Ajk) Optional.fromNullable(((C8r3) this).A00).get()) != null) {
            NotificationView notificationView = (NotificationView) interfaceC22323Ajk;
            notificationView.animate().setDuration(250L).translationY(notificationView.A00).alpha(0.0f).withEndAction(new Runnable() { // from class: X.8xa
                public static final String __redex_internal_original_name = "NotificationPresenter$hideNotification$1";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A0a(new C190738yU(null, false));
                }
            }).start();
        }
        Future future = this.A02;
        if (future != null) {
            future.cancel(false);
        }
    }
}
