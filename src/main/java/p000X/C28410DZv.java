package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.proactivenudging.eventhandler.AiBotProactiveNudgingHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DZv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28410DZv implements C4EK, C4F9 {
    public static final Map A0T;
    public Context A00;
    public LifecycleOwner A01;
    public ViewModelStoreOwner A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C142976mM A05;
    public C142976mM A06;
    public C144056oC A07;
    public C144206oR A08;
    public C143926nz A09;
    public C144166oN A0A;
    public C28401DZm A0B;
    public C143946o1 A0C;
    public C28397DZi A0D;
    public C3UC A0E;
    public C3UC A0F;
    public C28398DZj A0G;
    public ThreadKey A0H;
    public InterfaceC89624Gb A0I;
    public AbstractC1727184t A0J;
    public C143966o3 A0K;
    public C143996o6 A0L;
    public EnumC28021Bz A0M;
    public C135086Ve A0N;
    public C87Q A0O;
    public C144196oQ A0P;
    public HeterogeneousMap A0Q;
    public C143536nK A0R;
    public C143636nW A0S;

    static {
        C03R[] c03rArr = new C03R[47];
        System.arraycopy(new C03R[]{C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate", AbstractC22362AkN.A0t(new C1OS[]{AbstractC22352AkD.A0i(0), AbstractC22352AkD.A0i(1), AbstractC22352AkD.A0i(9)}, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnResume", AbstractC22357AkI.A0e(new C1OT(AbstractC16250gj.A1H(AbstractC22352AkD.A0i(1), AbstractC22352AkD.A0i(3), AbstractC22352AkD.A0i(6), AbstractC22352AkD.A0i(7), AbstractC22352AkD.A0i(12), AbstractC22352AkD.A0i(13)), 0), AbstractC22362AkN.A0r(23, 1))), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnPause", AbstractC22357AkI.A0e(new C1OT(AbstractC16250gj.A1H(AbstractC22352AkD.A0i(1), AbstractC22352AkD.A0i(3), AbstractC22352AkD.A0i(6), AbstractC22352AkD.A0i(7), AbstractC22352AkD.A0i(12), AbstractC22352AkD.A0i(13)), 0), AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(15), 23, 1))), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(2, 0), AbstractC22362AkN.A0r(24, 2))), C18N.A17("com.facebook.xapp.messaging.threadview.theme.event.OnThemeChanged", AbstractC22363AkO.A0e(2, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(4, 0), new C1OT(AbstractC16250gj.A1H(AbstractC22352AkD.A0i(18), AbstractC22352AkD.A0i(21), AbstractC22352AkD.A0i(23)), 1))), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(4, 0), AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(21), 23, 1))), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated", AbstractC22362AkN.A0t(AbstractC22361AkM.A1b(5, 12), 0)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed", new C1OU(AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(8), 11, 0), AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(21), 22, 1), AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(24), 25, 2))), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(9, 0), AbstractC22362AkN.A0r(22, 1))), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnStart", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(9, 0), AbstractC22362AkN.A0r(23, 1))), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnSentMessageDelivered", AbstractC22363AkO.A0e(10, 0)), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent", new C1OU(AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(10), 11, 0), AbstractC22362AkN.A0r(22, 1), AbstractC22362AkN.A0r(34, 3))), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageFailedToSent", AbstractC22363AkO.A0e(10, 0)), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered", new C1OU(AbstractC22362AkN.A0r(11, 0), AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(17), 22, 1), AbstractC22362AkN.A0r(34, 3))), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened", AbstractC22363AkO.A0e(11, 0)), C18N.A17("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessageStartedStreaming", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(11, 0), AbstractC22362AkN.A0r(21, 1))), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollStarted", AbstractC22363AkO.A0e(11, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollEnded", AbstractC22363AkO.A0e(11, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadBackgrounded", AbstractC22363AkO.A0e(11, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadForegrounded", AbstractC22363AkO.A0e(11, 0)), C18N.A17("com.facebook.xapp.messaging.aibot.digest.event.LaunchDigestSettingsEvent", AbstractC22363AkO.A0e(14, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(15, 1), AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(29), 32, 2))), C18N.A17("com.facebook.xapp.messaging.aibot.logging.events.OnAIButtonRailTap", AbstractC22363AkO.A0e(16, 1)), C18N.A17("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated", new C1OU(AbstractC22362AkN.A0r(17, 1), AbstractC22362AkN.A0r(33, 2), AbstractC22362AkN.A0r(35, 3))), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered", AbstractC22357AkI.A0e(AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(17), 22, 1), AbstractC22362AkN.A0r(34, 3))), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessagesRenderStart", AbstractC22363AkO.A0e(17, 1))}, 0, c03rArr, 0, 27);
        System.arraycopy(new C03R[]{C18N.A17("com.facebook.xapp.messaging.xma.event.OnXmaRendered", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(17, 1), AbstractC22362AkN.A0r(27, 2))), C18N.A17("com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered", AbstractC22363AkO.A0e(17, 1)), C18N.A17("com.facebook.xapp.messaging.aibot.logging.events.OnNullStateVisible", AbstractC22363AkO.A0e(19, 1)), C18N.A17("com.facebook.xapp.messaging.aibot.logging.events.OnSwipeDownFromAiNullState", AbstractC22363AkO.A0e(19, 1)), C18N.A17("com.facebook.xapp.messaging.aibot.logging.events.OnAINuxInlineDisclosureImpression", AbstractC22363AkO.A0e(19, 1)), C18N.A17("com.facebook.xapp.messaging.xma.event.XmaClickEvent", AbstractC22363AkO.A0e(20, 1)), C18N.A17("com.facebook.xapp.messaging.xma.event.XmaImpressionEvent", AbstractC22363AkO.A0e(20, 1)), C18N.A17("com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked", AbstractC22363AkO.A0e(20, 1)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnStop", AbstractC22362AkN.A0t(AbstractC22361AkM.A1b(21, 23), 1)), C18N.A17("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessageFinishedStreaming", AbstractC22362AkN.A0t(AbstractC22361AkM.A1b(21, 22), 1)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(22, 1), AbstractC22362AkN.A0s(AbstractC22352AkD.A0i(25), 28, 2))), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(22, 1), AbstractC22362AkN.A0r(26, 2))), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnBeforePause", AbstractC22363AkO.A0e(23, 1)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible", AbstractC22362AkN.A0t(AbstractC22361AkM.A1b(29, 32), 2)), C18N.A17("com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderDescriptionFullImpressionEvent", AbstractC22363AkO.A0e(30, 2)), C18N.A17("com.facebook.xapp.messaging.admin.event.OnAdminTextFullImpressionEvent", AbstractC22363AkO.A0e(31, 2)), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged", AbstractC22363AkO.A0e(32, 2)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadDestroyed", AbstractC22363AkO.A0e(32, 2)), C18N.A17("com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared", AbstractC22363AkO.A0e(35, 3)), C18N.A17("com.facebook.xapp.messaging.aibot.psi.event.OnOptInRenderedEvent", AbstractC22363AkO.A0e(35, 3))}, 0, c03rArr, 27, 20);
        A0T = C05A.A0D(c03rArr);
    }

    @Override // p000X.C4EK
    public InterfaceC90464Kc AnF(int i) {
        InterfaceC89224Eb interfaceC89224Eb;
        if (i == 0) {
            interfaceC89224Eb = this.A09;
        } else if (i == 1) {
            interfaceC89224Eb = this.A07;
        } else if (i == 2) {
            interfaceC89224Eb = this.A08;
        } else {
            if (i != 3) {
                throw C18N.A16();
            }
            interfaceC89224Eb = this.A0A;
        }
        return interfaceC89224Eb.AnB();
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 36;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A0T.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        C40071ov c40071ov;
        InterfaceC30531Og c8a8;
        C40071ov c40071ov2;
        InterfaceC30531Og aki;
        InterfaceC30531Og akl;
        C40071ov c40071ov3;
        Object obj;
        Object c141636jw;
        C40071ov c40071ov4;
        C40071ov c40071ov5;
        if (i == 0) {
            if (this.A0F.isEnabled()) {
                C142976mM c142976mM = this.A05;
                Context context = c142976mM.A00;
                HeterogeneousMap heterogeneousMap = c142976mM.A09;
                FbUserSession fbUserSession = c142976mM.A02;
                AbstractC93764aE.A0j(1, context, heterogeneousMap, fbUserSession);
                Da6 da6 = new Da6();
                da6.A00 = context;
                da6.A04 = heterogeneousMap;
                da6.A01 = fbUserSession;
                da6.A02 = C273318u.A00(49152);
                da6.A03 = (C43331vN) C272118f.A01(68296);
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
                da6.A05 = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0S : false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c40071ov5 = da6;
            } else {
                c40071ov5 = C40071ov.A00;
            }
            return c40071ov5;
        }
        if (i == 1) {
            if (this.A0E.isEnabled()) {
                C142976mM c142976mM2 = this.A05;
                Context context2 = c142976mM2.A00;
                ThreadKey threadKey = c142976mM2.A03;
                FbUserSession fbUserSession2 = c142976mM2.A02;
                LifecycleOwner lifecycleOwner = this.A09.A00;
                HeterogeneousMap heterogeneousMap2 = c142976mM2.A09;
                AbstractC93764aE.A0j(1, context2, threadKey, fbUserSession2);
                C24750yX.A0G(heterogeneousMap2, 5);
                C28418DaA c28418DaA = new C28418DaA();
                c28418DaA.A00 = context2;
                c28418DaA.A05 = threadKey;
                c28418DaA.A04 = fbUserSession2;
                c28418DaA.A01 = lifecycleOwner;
                c28418DaA.A06 = heterogeneousMap2;
                c28418DaA.A03 = new DGJ(c28418DaA, 37);
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) heterogeneousMap2.A00(ThreadViewAiBotParamsMetadata.A10);
                c28418DaA.A07 = threadViewAiBotParamsMetadata2 != null ? threadViewAiBotParamsMetadata2.A04 : null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c40071ov4 = c28418DaA;
            } else {
                c40071ov4 = C40071ov.A00;
            }
            return c40071ov4;
        }
        if (i == 2) {
            c141636jw = new C74K(this.A05.A00);
        } else if (i == 3) {
            C142976mM c142976mM3 = this.A05;
            c141636jw = new C77z(c142976mM3.A00, c142976mM3.A02, c142976mM3.A03);
        } else {
            if (i == 4) {
                C143946o1 c143946o1 = this.A0C;
                C142976mM c142976mM4 = this.A05;
                return new C77n(c142976mM4.A02, c143946o1, c142976mM4.A09);
            }
            if (i == 5) {
                C142976mM c142976mM5 = this.A05;
                c141636jw = new C77c(c142976mM5.A02, c142976mM5.A03, c142976mM5.A07);
            } else {
                if (i == 6) {
                    return this.A0L.isEnabled() ? new C78H(this.A05.A02) : C40071ov.A00;
                }
                if (i == 7) {
                    InterfaceC89624Gb interfaceC89624Gb = this.A09.A03;
                    C142976mM c142976mM6 = this.A05;
                    c141636jw = new AnonymousClass782(c142976mM6.A00, c142976mM6.A02, c142976mM6.A03, interfaceC89624Gb, c142976mM6.A0A);
                } else if (i == 8) {
                    C142976mM c142976mM7 = this.A05;
                    c141636jw = new C81v(c142976mM7.A00, this.A09.A00, c142976mM7.A02, c142976mM7.A03);
                } else {
                    if (i == 9) {
                        C142976mM c142976mM8 = this.A05;
                        Context context3 = c142976mM8.A00;
                        ThreadKey threadKey2 = c142976mM8.A03;
                        EnumC28021Bz enumC28021Bz = c142976mM8.A06;
                        HeterogeneousMap heterogeneousMap3 = c142976mM8.A09;
                        C4H5 c4h5 = c142976mM8.A07;
                        InterfaceC90084Ig interfaceC90084Ig = c142976mM8.A0B;
                        FbUserSession fbUserSession3 = c142976mM8.A02;
                        C143926nz c143926nz = this.A09;
                        InterfaceC875145m interfaceC875145m = c143926nz.A02;
                        InterfaceC89624Gb interfaceC89624Gb2 = c143926nz.A03;
                        C24750yX.A0G(context3, 1);
                        AbstractC22363AkO.A1V(threadKey2, enumC28021Bz, heterogeneousMap3, c4h5, interfaceC90084Ig);
                        C24750yX.A0G(fbUserSession3, 7);
                        C28439Dac c28439Dac = new C28439Dac();
                        c28439Dac.A00 = context3;
                        c28439Dac.A05 = threadKey2;
                        c28439Dac.A09 = heterogeneousMap3;
                        c28439Dac.A08 = c4h5;
                        c28439Dac.A0A = interfaceC90084Ig;
                        c28439Dac.A02 = fbUserSession3;
                        c28439Dac.A03 = interfaceC875145m;
                        c28439Dac.A06 = interfaceC89624Gb2;
                        c28439Dac.A07 = (C113225St) C272118f.A01(68529);
                        c28439Dac.A01 = AbstractC70593Md.A00(enumC28021Bz);
                        c28439Dac.A04 = (C2O0) AbstractC272018e.A05(67759);
                        obj = c28439Dac;
                    } else if (i == 10) {
                        c141636jw = new C1720381e(this.A05.A00);
                    } else if (i == 11) {
                        C142976mM c142976mM9 = this.A05;
                        C4H5 c4h52 = c142976mM9.A07;
                        ThreadKey threadKey3 = c142976mM9.A03;
                        Context context4 = c142976mM9.A00;
                        FbUserSession fbUserSession4 = c142976mM9.A02;
                        LifecycleOwner lifecycleOwner2 = this.A09.A00;
                        C18Q.A0J(1, c4h52, threadKey3, context4, fbUserSession4);
                        AiBotProactiveNudgingHandler aiBotProactiveNudgingHandler = new AiBotProactiveNudgingHandler();
                        aiBotProactiveNudgingHandler.A08 = c4h52;
                        aiBotProactiveNudgingHandler.A07 = threadKey3;
                        aiBotProactiveNudgingHandler.A00 = context4;
                        aiBotProactiveNudgingHandler.A02 = fbUserSession4;
                        aiBotProactiveNudgingHandler.A01 = lifecycleOwner2;
                        aiBotProactiveNudgingHandler.A03 = AbstractC22354AkF.A0G();
                        aiBotProactiveNudgingHandler.A04 = AbstractC22354AkF.A0H();
                        aiBotProactiveNudgingHandler.A06 = (C5Rw) AbstractC272018e.A07(context4, 99300);
                        aiBotProactiveNudgingHandler.A05 = AbstractC93734aB.A0d();
                        obj = aiBotProactiveNudgingHandler;
                    } else if (i == 12) {
                        C142976mM c142976mM10 = this.A05;
                        ThreadKey threadKey4 = c142976mM10.A03;
                        Context context5 = c142976mM10.A00;
                        FbUserSession fbUserSession5 = c142976mM10.A02;
                        C143926nz c143926nz2 = this.A09;
                        LifecycleOwner lifecycleOwner3 = c143926nz2.A00;
                        ViewModelStoreOwner viewModelStoreOwner = c143926nz2.A01;
                        AbstractC93764aE.A0j(1, threadKey4, context5, fbUserSession5);
                        C28420DaC c28420DaC = new C28420DaC();
                        c28420DaC.A09 = threadKey4;
                        c28420DaC.A00 = context5;
                        c28420DaC.A04 = fbUserSession5;
                        c28420DaC.A02 = lifecycleOwner3;
                        c28420DaC.A03 = viewModelStoreOwner;
                        c28420DaC.A05 = AbstractC22354AkF.A0G();
                        c28420DaC.A07 = AbstractC22354AkF.A0R();
                        c28420DaC.A0A = AbstractC22352AkD.A0C(C29682Dwb.A01(c28420DaC, 21), C29682Dwb.A01(c28420DaC, 20), new C43227KbE(0), AbstractC93734aB.A1G(C23103AxA.class));
                        c28420DaC.A06 = AbstractC22354AkF.A0U(context5);
                        c28420DaC.A08 = AbstractC22354AkF.A0O();
                        obj = c28420DaC;
                    } else if (i == 13) {
                        C142976mM c142976mM11 = this.A05;
                        c141636jw = new AnonymousClass784(c142976mM11.A00, c142976mM11.A09);
                    } else if (i == 14) {
                        InterfaceC90084Ig interfaceC90084Ig2 = this.A05.A0B;
                        C24750yX.A0G(interfaceC90084Ig2, 1);
                        C28413DZy c28413DZy = new C28413DZy();
                        c28413DZy.A00 = interfaceC90084Ig2;
                        obj = c28413DZy;
                    } else if (i == 15) {
                        c141636jw = new C141606jt();
                    } else if (i == 16) {
                        c141636jw = new AKC(this.A05.A03);
                    } else if (i == 17) {
                        C142976mM c142976mM12 = this.A05;
                        c141636jw = new C169197vX(c142976mM12.A02, c142976mM12.A03, c142976mM12.A08);
                    } else if (i == 18) {
                        C142976mM c142976mM13 = this.A05;
                        c141636jw = new C168577uS(c142976mM13.A00, c142976mM13.A02, c142976mM13.A03, c142976mM13.A06);
                    } else if (i == 19) {
                        C142976mM c142976mM14 = this.A05;
                        Context context6 = c142976mM14.A00;
                        FbUserSession fbUserSession6 = c142976mM14.A02;
                        ThreadKey threadKey5 = c142976mM14.A03;
                        EnumC28021Bz enumC28021Bz2 = c142976mM14.A06;
                        HeterogeneousMap heterogeneousMap4 = c142976mM14.A09;
                        AbstractC93764aE.A0j(1, context6, fbUserSession6, threadKey5);
                        C24750yX.A0G(heterogeneousMap4, 5);
                        Da5 da5 = new Da5();
                        da5.A00 = context6;
                        da5.A01 = fbUserSession6;
                        da5.A03 = threadKey5;
                        da5.A04 = enumC28021Bz2;
                        da5.A05 = heterogeneousMap4;
                        da5.A02 = AbstractC22354AkF.A0Q();
                        obj = da5;
                    } else if (i == 20) {
                        C142976mM c142976mM15 = this.A05;
                        c141636jw = new AnonymousClass871(c142976mM15.A00, c142976mM15.A02, c142976mM15.A03, c142976mM15.A06);
                    } else if (i == 21) {
                        C142976mM c142976mM16 = this.A05;
                        c141636jw = new C168597uU(c142976mM16.A00, c142976mM16.A02, c142976mM16.A03, c142976mM16.A06);
                    } else if (i == 22) {
                        C142976mM c142976mM17 = this.A05;
                        ThreadKey threadKey6 = c142976mM17.A03;
                        FbUserSession fbUserSession7 = c142976mM17.A02;
                        C24750yX.A0H(threadKey6, 1, fbUserSession7);
                        C28415Da3 c28415Da3 = new C28415Da3();
                        c28415Da3.A02 = threadKey6;
                        c28415Da3.A00 = fbUserSession7;
                        c28415Da3.A01 = AbstractC29061Hl.A02(fbUserSession7, 82613);
                        obj = c28415Da3;
                    } else {
                        if (i == 23) {
                            return new C77o(this.A0K);
                        }
                        if (i == 24) {
                            C142976mM c142976mM18 = this.A05;
                            Context context7 = c142976mM18.A00;
                            FbUserSession fbUserSession8 = c142976mM18.A02;
                            ThreadKey threadKey7 = c142976mM18.A03;
                            AbstractC93764aE.A0j(1, context7, fbUserSession8, threadKey7);
                            Da1 da1 = new Da1();
                            da1.A00 = context7;
                            da1.A01 = fbUserSession8;
                            da1.A02 = threadKey7;
                            obj = da1;
                        } else {
                            if (i == 25) {
                                if (this.A0B.isEnabled()) {
                                    C142976mM c142976mM19 = this.A05;
                                    Context context8 = c142976mM19.A00;
                                    FbUserSession fbUserSession9 = c142976mM19.A02;
                                    ThreadKey threadKey8 = c142976mM19.A03;
                                    InterfaceC90084Ig interfaceC90084Ig3 = c142976mM19.A0B;
                                    C18Q.A0J(1, context8, fbUserSession9, threadKey8, interfaceC90084Ig3);
                                    Da4 da4 = new Da4();
                                    da4.A00 = context8;
                                    da4.A01 = fbUserSession9;
                                    da4.A02 = threadKey8;
                                    da4.A04 = interfaceC90084Ig3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c40071ov3 = da4;
                                } else {
                                    c40071ov3 = C40071ov.A00;
                                }
                                return c40071ov3;
                            }
                            if (i == 26) {
                                C142976mM c142976mM20 = this.A05;
                                C4H5 c4h53 = c142976mM20.A07;
                                ThreadKey threadKey9 = c142976mM20.A03;
                                HeterogeneousMap heterogeneousMap5 = c142976mM20.A09;
                                AbstractC93764aE.A0j(1, c4h53, threadKey9, heterogeneousMap5);
                                Da2 da2 = new Da2();
                                da2.A01 = c4h53;
                                da2.A00 = threadKey9;
                                da2.A02 = heterogeneousMap5;
                                obj = da2;
                            } else {
                                if (i == 27) {
                                    if (this.A0O.isEnabled()) {
                                        C142976mM c142976mM21 = this.A05;
                                        akl = new AKL(c142976mM21.A00, c142976mM21.A02, c142976mM21.A03);
                                    } else {
                                        akl = C40071ov.A00;
                                    }
                                    return akl;
                                }
                                if (i == 28) {
                                    C142976mM c142976mM22 = this.A05;
                                    ThreadKey threadKey10 = c142976mM22.A03;
                                    FbUserSession fbUserSession10 = c142976mM22.A02;
                                    C24750yX.A0H(threadKey10, 1, fbUserSession10);
                                    C28414DZz c28414DZz = new C28414DZz();
                                    c28414DZz.A01 = threadKey10;
                                    c28414DZz.A00 = fbUserSession10;
                                    obj = c28414DZz;
                                } else if (i == 29) {
                                    C142976mM c142976mM23 = this.A05;
                                    c141636jw = new C141636jw(c142976mM23.A02, c142976mM23.A00);
                                } else if (i == 30) {
                                    C142976mM c142976mM24 = this.A05;
                                    Context context9 = c142976mM24.A00;
                                    ThreadKey threadKey11 = c142976mM24.A03;
                                    FbUserSession fbUserSession11 = c142976mM24.A02;
                                    EnumC28021Bz enumC28021Bz3 = c142976mM24.A06;
                                    C18Q.A0J(1, context9, threadKey11, fbUserSession11, enumC28021Bz3);
                                    C28417Da9 c28417Da9 = new C28417Da9();
                                    c28417Da9.A00 = context9;
                                    c28417Da9.A07 = threadKey11;
                                    c28417Da9.A02 = fbUserSession11;
                                    c28417Da9.A03 = AbstractC22354AkF.A0G();
                                    c28417Da9.A06 = AbstractC22354AkF.A0H();
                                    c28417Da9.A05 = C273318u.A01(context9, 82658);
                                    c28417Da9.A04 = AbstractC22354AkF.A0Q();
                                    c28417Da9.A01 = AbstractC70593Md.A00(enumC28021Bz3);
                                    obj = c28417Da9;
                                } else {
                                    if (i != 31) {
                                        if (i == 32) {
                                            if (this.A0N.isEnabled()) {
                                                C142976mM c142976mM25 = this.A05;
                                                aki = new AKI(c142976mM25.A02, c142976mM25.A00);
                                            } else {
                                                aki = C40071ov.A00;
                                            }
                                            return aki;
                                        }
                                        if (i == 33) {
                                            if (this.A0D.isEnabled()) {
                                                C142976mM c142976mM26 = this.A05;
                                                Context context10 = c142976mM26.A00;
                                                ThreadKey threadKey12 = c142976mM26.A03;
                                                InterfaceC90084Ig interfaceC90084Ig4 = c142976mM26.A0B;
                                                EnumC28021Bz enumC28021Bz4 = c142976mM26.A06;
                                                FbUserSession fbUserSession12 = c142976mM26.A02;
                                                C4H5 c4h54 = c142976mM26.A07;
                                                C24750yX.A0G(context10, 1);
                                                AbstractC22363AkO.A1V(threadKey12, interfaceC90084Ig4, enumC28021Bz4, fbUserSession12, c4h54);
                                                Da7 da7 = new Da7();
                                                da7.A00 = context10;
                                                da7.A04 = threadKey12;
                                                da7.A06 = interfaceC90084Ig4;
                                                da7.A02 = fbUserSession12;
                                                da7.A05 = c4h54;
                                                da7.A03 = AbstractC29061Hl.A02(fbUserSession12, 82906);
                                                da7.A01 = AbstractC70593Md.A00(enumC28021Bz4);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c40071ov2 = da7;
                                            } else {
                                                c40071ov2 = C40071ov.A00;
                                            }
                                            return c40071ov2;
                                        }
                                        if (i == 34) {
                                            if (this.A0P.isEnabled()) {
                                                C142976mM c142976mM27 = this.A05;
                                                c8a8 = new C8A8(c142976mM27.A02, c142976mM27.A03);
                                            } else {
                                                c8a8 = C40071ov.A00;
                                            }
                                            return c8a8;
                                        }
                                        if (i != 35) {
                                            throw C18N.A16();
                                        }
                                        if (this.A0G.isEnabled()) {
                                            C142976mM c142976mM28 = this.A05;
                                            Context context11 = c142976mM28.A00;
                                            FbUserSession fbUserSession13 = c142976mM28.A02;
                                            EnumC28021Bz enumC28021Bz5 = c142976mM28.A06;
                                            C4H5 c4h55 = c142976mM28.A07;
                                            InterfaceC90084Ig interfaceC90084Ig5 = c142976mM28.A0B;
                                            ThreadKey threadKey13 = c142976mM28.A03;
                                            C24750yX.A0G(context11, 1);
                                            AbstractC22363AkO.A1V(fbUserSession13, enumC28021Bz5, c4h55, interfaceC90084Ig5, threadKey13);
                                            C42702KHu c42702KHu = new C42702KHu();
                                            c42702KHu.A00 = context11;
                                            c42702KHu.A01 = fbUserSession13;
                                            c42702KHu.A06 = enumC28021Bz5;
                                            c42702KHu.A07 = c4h55;
                                            c42702KHu.A08 = interfaceC90084Ig5;
                                            c42702KHu.A05 = threadKey13;
                                            c42702KHu.A02 = AbstractC22354AkF.A0G();
                                            c42702KHu.A04 = AbstractC29061Hl.A02(fbUserSession13, 68530);
                                            c42702KHu.A03 = C273518x.A00(69237);
                                            c42702KHu.A09 = AbstractC165607oQ.A1B();
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c40071ov = c42702KHu;
                                        } else {
                                            c40071ov = C40071ov.A00;
                                        }
                                        return c40071ov;
                                    }
                                    C142976mM c142976mM29 = this.A05;
                                    Context context12 = c142976mM29.A00;
                                    ThreadKey threadKey14 = c142976mM29.A03;
                                    EnumC28021Bz enumC28021Bz6 = c142976mM29.A06;
                                    FbUserSession fbUserSession14 = c142976mM29.A02;
                                    C18Q.A0J(1, context12, threadKey14, enumC28021Bz6, fbUserSession14);
                                    C28419DaB c28419DaB = new C28419DaB();
                                    c28419DaB.A00 = context12;
                                    c28419DaB.A08 = threadKey14;
                                    c28419DaB.A02 = fbUserSession14;
                                    c28419DaB.A03 = AbstractC22354AkF.A0G();
                                    c28419DaB.A05 = C273318u.A01(context12, 82658);
                                    c28419DaB.A06 = AbstractC22354AkF.A0H();
                                    c28419DaB.A04 = AbstractC22354AkF.A0Q();
                                    c28419DaB.A07 = C273318u.A00(82351);
                                    c28419DaB.A01 = AbstractC70593Md.A00(enumC28021Bz6);
                                    obj = c28419DaB;
                                }
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c141636jw = obj;
                }
            }
        }
        return (InterfaceC30531Og) c141636jw;
    }
}
