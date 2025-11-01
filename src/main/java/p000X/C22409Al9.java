package p000X;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationrequesttojointoggleaccessory.CommunityCreationRequestToJoinToggleImplementation;
import com.facebook.messaging.customthreads.themepreview.ThemePreviewFragment;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.netobject.gen.NetObjectSession;
import com.facebook.xapp.messaging.composer.gallery.event.SendRemoteMediaEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Preconditions;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Al9 */
/* loaded from: classes6.dex */
public final class C22409Al9 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f888$t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22409Al9(int i, Object obj, boolean z) {
        super(1);
        this.f888$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    private final void A00(NetObjectSession netObjectSession) {
        JTB jtb;
        C24750yX.A0G(netObjectSession, 0);
        C36556HYj c36556HYj = (C36556HYj) this.A00;
        c36556HYj.A04 = false;
        JTB jtb2 = c36556HYj.A02;
        if (jtb2 == null) {
            long jCreateObjectWithTypeId = netObjectSession.createObjectWithTypeId(C0RG.A00.intValue() != 0 ? 2 : 1);
            jtb2 = new JTB();
            jtb2.A01 = jCreateObjectWithTypeId;
            jtb2.A02 = netObjectSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c36556HYj.A02 = jtb2;
        }
        if (jtb2 != null && !jtb2.A03) {
            jtb2.A00 = 0;
            jtb2.A02.setIntValue(jtb2.A01, AbstractC22358AkJ.A1Z(C0RG.A00.intValue()) ? 1 : 0, 0);
            JTB jtb3 = c36556HYj.A02;
            if (jtb3 != null) {
                jtb3.A03 = true;
                jtb3.A02.setBoolValue(jtb3.A01, AbstractC22358AkJ.A1Z(C0RG.A01.intValue()) ? 1 : 0, true);
            }
            netObjectSession.publishUpdates();
        }
        if (this.A01 || (jtb = c36556HYj.A02) == null || !jtb.A03) {
            return;
        }
        String ownerId = netObjectSession.getOwnerId(netObjectSession.createObjectWithTypeId(C0RG.A00.intValue() != 0 ? 2 : 1));
        C80113nm c80113nm = c36556HYj.A05;
        boolean z = !AbstractC22356AkH.A1Y((FbUserSession) c80113nm.A00(), ownerId);
        Function1 function1 = c80113nm.A00;
        C185258nU c185258nU = new C185258nU();
        c185258nU.A00 = !z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c185258nU);
    }

    private final void A01(FeedbackSuggestionPreviewState feedbackSuggestionPreviewState) {
        String str;
        FeedbackMedia feedbackMedia;
        C37455Hqz c37455Hqz = ((C39656Isk) this.A00).A0A;
        String str2 = null;
        if (c37455Hqz == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        if (feedbackSuggestionPreviewState == null || (feedbackMedia = feedbackSuggestionPreviewState.A00) == null) {
            str = null;
            if (feedbackSuggestionPreviewState != null) {
            }
            KMB kmb = new KMB();
            kmb.A00 = str;
            kmb.A01 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37455Hqz.A0E(kmb, this.A01);
        }
        str = feedbackMedia.A03;
        FeedbackMedia feedbackMedia2 = feedbackSuggestionPreviewState.A00;
        if (feedbackMedia2 != null) {
            str2 = feedbackMedia2.A04;
        }
        KMB kmb2 = new KMB();
        kmb2.A00 = str;
        kmb2.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37455Hqz.A0E(kmb2, this.A01);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x033d  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        C1508770g c1508770g;
        AnonymousClass709 anonymousClass709;
        List listA0e;
        Object objA08;
        short s;
        Function1 function1;
        String str2;
        C25236Bsn c25236Bsn;
        String str3;
        switch (this.f888$t) {
            case 0:
                C25239Bsr c25239Bsr = (C25239Bsr) this.A00;
                int[] iArr = C25239Bsr.A0O;
                AbstractC27651CzM abstractC27651CzM = c25239Bsr.A0A;
                boolean z = this.A01;
                C22456Alw c22456Alw = c25239Bsr.A06;
                String str4 = c22456Alw != null ? c22456Alw.A0G : null;
                C56332fO c56332fOA01 = D9Z.A01(((C0C) abstractC27651CzM).A07);
                boolean zA00 = C0JZ.A00(c56332fOA01);
                if (z) {
                    if (zA00) {
                        str3 = "creation_profile_eligible_cell_impression";
                        AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, str3, str4));
                    }
                } else if (zA00) {
                    str3 = "settings_main_screen_create_profile_button_view";
                    AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, str3, str4));
                }
                return C0Es.A00;
            case 1:
                c25236Bsn = (C25236Bsn) this.A00;
                int i = C25236Bsn.A0K;
                if (!c25236Bsn.A0F) {
                    c25236Bsn.A04.A0I(EnumC25960CLg.A02, EnumC25885CIf.A02, this.A01, true, false);
                }
                return C0Es.A00;
            case 2:
                c25236Bsn = (C25236Bsn) this.A00;
                int i2 = C25236Bsn.A0K;
                c25236Bsn.A04.A0I(EnumC25960CLg.A02, EnumC25885CIf.A02, this.A01, true, false);
                return C0Es.A00;
            case 3:
                function1 = ((CommunityCreationRequestToJoinToggleImplementation) this.A00).A07;
                AbstractC165617oR.A1Z(function1, this.A01);
                return C0Es.A00;
            case 4:
                if (this.A01) {
                    GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A00;
                    CXI cxi = generatedThemeCreationFragment.A0K;
                    if (cxi == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Object obj2 = cxi.A02;
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo");
                    ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) obj2;
                    C27397CuK c27397CuK = ThemePreviewFragment.A0C;
                    ThreadThemeInfo threadThemeInfo2 = generatedThemeCreationFragment.A0L;
                    ThreadKey threadKey = generatedThemeCreationFragment.A0C;
                    if (threadKey == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    GeneratedThemeCreationFragment.A06(generatedThemeCreationFragment);
                    Boolean bool = generatedThemeCreationFragment.A0O;
                    if (bool == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    boolean zBooleanValue = bool.booleanValue();
                    Boolean bool2 = generatedThemeCreationFragment.A0N;
                    if (bool2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c27397CuK.A00(threadKey, null, threadThemeInfo, threadThemeInfo2, null, zBooleanValue, true, bool2.booleanValue(), false, false, generatedThemeCreationFragment.A0W, generatedThemeCreationFragment.A0X).A0x(generatedThemeCreationFragment.getChildFragmentManager(), "GeneratedThemeCreationFragment");
                    ThreadKey threadKey2 = generatedThemeCreationFragment.A0C;
                    if (threadKey2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    str2 = "fbUserSession";
                    if (!threadKey2.A15()) {
                        C272118f.A01(100075);
                        if (generatedThemeCreationFragment.A03 != null) {
                            ThreadKey threadKey3 = generatedThemeCreationFragment.A0C;
                            if (threadKey3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            GSY.A01(EnumC26012CNm.AI_GENERATED_THEME, threadKey3, "create_with_ai", threadThemeInfo.A0S);
                        }
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    C272118f.A01(82593);
                    FbUserSession fbUserSession = generatedThemeCreationFragment.A03;
                    if (fbUserSession != null) {
                        ThreadKey threadKey4 = generatedThemeCreationFragment.A0C;
                        if (threadKey4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        AbstractC22359AkK.A0r(fbUserSession).A01(new GxF(fbUserSession, EnumC26012CNm.AI_GENERATED_THEME, threadKey4, "create_with_ai", 2, threadThemeInfo.A0S), threadKey4.A01);
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 5:
                C27569Cxn c27569Cxn = (C27569Cxn) C272118f.A01(83304);
                EVe eVe = (EVe) this.A00;
                FbUserSession fbUserSession2 = eVe.A01;
                str2 = "fbUserSession";
                if (fbUserSession2 != null) {
                    c27569Cxn.A01(eVe.A0B, AbstractC22355AkG.A06(fbUserSession2), this.A01);
                    eVe.A0C = true;
                    return C0Es.A00;
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 6:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                if (!this.A01) {
                    AbstractC167517se.A02((C137236bs) this.A00, new SendRemoteMediaEvent(mediaResource));
                }
                return C0Es.A00;
            case 7:
                C146986tT c146986tT = (C146986tT) obj;
                boolean z2 = this.A01;
                Boolean boolValueOf = Boolean.valueOf(z2);
                Boolean bool3 = boolValueOf;
                if (boolValueOf != null) {
                    c146986tT.A01 = z2;
                    InterfaceC36410HRk interfaceC36410HRkA0X = ((AbstractC22421AlL) this.A00).A0X();
                    bool3 = interfaceC36410HRkA0X;
                    if (interfaceC36410HRkA0X != 0) {
                        c146986tT.A00 = interfaceC36410HRkA0X;
                        return new C146996tU(c146986tT);
                    }
                }
                Preconditions.checkNotNull(bool3);
                throw C0RU.createAndThrow();
            case 8:
                function1 = ((C24534BhL) this.A00).A02;
                AbstractC165617oR.A1Z(function1, this.A01);
                return C0Es.A00;
            case 9:
                Boolean boolA0K = AnonymousClass001.A0K();
                if (C24750yX.areEqual(obj, boolA0K)) {
                    C34175GAv c34175GAv = (C34175GAv) this.A00;
                    boolean z3 = this.A01;
                    LobbyRootView lobbyRootView = c34175GAv.A02;
                    AbstractC49542Gf.A07(lobbyRootView.A00, lobbyRootView.getResources().getString(z3 ? 2132035206 : 2132035204));
                    C8JM.A06(LobbyRootView.A01(lobbyRootView), "rooms_lobby_toggle_video");
                    if (C24750yX.areEqual(c34175GAv.A03, boolA0K) && (str = c34175GAv.A04) != null) {
                        C209149wt c209149wt = new C209149wt();
                        c209149wt.A00 = z3 ? FOS.A0H : FOS.A0G;
                        c209149wt.A00(EnumC32517FNt.EMPTY_LOBBY);
                        c209149wt.A02 = FOQ.A01;
                        c209149wt.A05 = str;
                        ((C185128nE) C273418w.A0D(lobbyRootView.A0N)).A03(new C209619xx(c209149wt));
                    }
                }
                return Boolean.valueOf(C24750yX.areEqual(obj, boolA0K));
            case 10:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C176148Kd c176148Kd = (C176148Kd) this.A00;
                InterfaceC22288Aj8 interfaceC22288Aj8A0m = AbstractC165627oS.A0m(c176148Kd.A09);
                boolean z4 = this.A01;
                AbstractC165637oT.A0n().A03(((C191188zH) interfaceC22288Aj8A0m).A01, zA1U ? z4 ? "GROUP_QUICK_REPLY_CUSTOM_SELECTED" : "QUICK_REPLY_CUSTOM_SELECTED" : z4 ? "GROUP_QUICK_REPLY_CANNED_SELECTED" : "QUICK_REPLY_CANNED_SELECTED");
                c176148Kd.A0d(AbstractC165597oP.A00(349));
                return C0Es.A00;
            case 11:
                int iA01 = AnonymousClass001.A01(obj);
                C186958qt c186958qt = (C186958qt) this.A00;
                C186958qt.A00(c186958qt).markerPoint(16260658, iA01, "handoff_alert_to_engine");
                boolean z5 = this.A01;
                QuickPerformanceLogger quickPerformanceLoggerA00 = C186958qt.A00(c186958qt);
                if (z5) {
                    s = 2;
                } else {
                    quickPerformanceLoggerA00.markerAnnotate(16260658, iA01, "cancel_reason", "not an offer");
                    quickPerformanceLoggerA00 = C186958qt.A00(c186958qt);
                    s = 4;
                }
                quickPerformanceLoggerA00.markerEnd(16260658, iA01, s);
                return C0Es.A00;
            case 12:
                C26146CUb c26146CUb = (C26146CUb) obj;
                C23120AxW c23120AxW = (C23120AxW) this.A00;
                return new BT6(c23120AxW.A03, c26146CUb.A01, c23120AxW.A04.A00(c23120AxW.A02, c26146CUb.A00, this.A01), !C24750yX.areEqual(c26146CUb.A04, "SUCCESS"));
            case 13:
                C24750yX.A0G(obj, 0);
                C25050Bpf c25050Bpf = (C25050Bpf) this.A00;
                C2QP.A05(c25050Bpf.A01, null, null, null, null, null, null, c25050Bpf.A03, this.A01 ? C0RG.A06 : C0RG.A05, c25050Bpf.A04, Long.valueOf(c25050Bpf.A00), false, true, false, false);
                return C0Es.A00;
            case 14:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C25050Bpf c25050Bpf2 = (C25050Bpf) this.A00;
                boolean z6 = this.A01;
                long j = c25050Bpf2.A00;
                ThreadKey threadKey5 = c25050Bpf2.A02;
                FbUserSession fbUserSession3 = c25050Bpf2.A01;
                C125125um c125125um = (C125125um) AbstractC272018e.A05(66084);
                ((C208489vQ) AbstractC272018e.A05(67294)).A00("InboxTray", z6 ? C0RG.A04 : C0RG.A03, "tray_item_missed_call_badge");
                c125125um.A05(c4b5A0F.A00().getContext(), fbUserSession3, threadKey5, "tray_item_missed_call_badge", j, z6);
                return C0Es.A00;
            case 15:
                if (!AnonymousClass001.A1U(obj)) {
                    F4G f4g = (F4G) this.A00;
                    f4g.A1e(f4g.A04 ? FOB.ERROR_MESSAGE_TOGGLE_OFF : FOB.ERROR_MESSAGE_TOGGLE_ON);
                    if (f4g.isAdded() && f4g.getContext() != null) {
                        C93834aM c93834aM = f4g.A03;
                        if (c93834aM == null) {
                            C24750yX.A0O("snackbar");
                            throw C0RU.createAndThrow();
                        }
                        c93834aM.A04(f4g.requireView(), AbstractC22354AkF.A0k(f4g), AbstractC22354AkF.A0x(f4g, 2132023215));
                        f4g.A04 = !this.A01;
                        f4g.A1d();
                    }
                }
                return C0Es.A00;
            case 16:
                if (this.A01 && (function0 = ((C22888AtK) this.A00).A02) != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 17:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA02 = c27632Cyy.A02();
                C25012Bp3 c25012Bp3 = (C25012Bp3) this.A00;
                float f = C25012Bp3.A05;
                List list = c25012Bp3.A03;
                if (list != null) {
                    boolean z7 = list.isEmpty();
                    accessibilityNodeInfoCompatA02.A0J(!z7);
                    c27632Cyy.A02().A0K(this.A01);
                }
                return C0Es.A00;
            case 18:
                if (this.A01) {
                    C24748Bkn c24748Bkn = (C24748Bkn) this.A00;
                    C137236bs c137236bs = c24748Bkn.A06;
                    AbstractC167517se.A02(c137236bs, ActivateText.A04);
                    AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                    EB0 eb0 = c24748Bkn.A04;
                    if (eb0 != null) {
                        eb0.CZP();
                    }
                }
                return C0Es.A00;
            case 19:
                A00((NetObjectSession) obj);
                return C0Es.A00;
            case 20:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                if (this.A01) {
                    anonymousClass709 = AnonymousClass709.A0B;
                    C186848qi c186848qi = (C186848qi) this.A00;
                    objA08 = c186848qi.A00;
                    if (objA08 == null) {
                        objA08 = c186848qi.A08();
                    }
                    listA0e = (List) ((C86Z) objA08).A03.getValue();
                    c1508770g.A01(anonymousClass709, listA0e);
                }
                return C0Es.A00;
            case 21:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                if (this.A01) {
                    anonymousClass709 = AnonymousClass709.A0F;
                    C186848qi c186848qi2 = (C186848qi) this.A00;
                    objA08 = c186848qi2.A00;
                    if (objA08 == null) {
                    }
                    listA0e = (List) ((C86Z) objA08).A03.getValue();
                    c1508770g.A01(anonymousClass709, listA0e);
                }
                return C0Es.A00;
            case 22:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A0Q;
                EnumC149266xR enumC149266xR = EnumC149266xR.A0n;
                boolean z8 = this.A01;
                C168117th c168117th = new C168117th(z8);
                C140626hx c140626hx = (C140626hx) this.A00;
                listA0e = AbstractC12100Xa.A0e(((InterfaceC22255Aib) c140626hx.A08()).Aj8(), AbstractC16250gj.A1H(C186848qi.A01(enumC149266xR, c168117th, new C22430AlU(22, c140626hx, z8)), new C168137tj(c140626hx.AqS(), c140626hx.Af7(), AbstractC144746pK.A01, 255)));
                c1508770g.A01(anonymousClass709, listA0e);
                return C0Es.A00;
            case 23:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                if (this.A01) {
                    anonymousClass709 = AnonymousClass709.A0f;
                    C186848qi c186848qi22 = (C186848qi) this.A00;
                    objA08 = c186848qi22.A00;
                    if (objA08 == null) {
                    }
                    listA0e = (List) ((C86Z) objA08).A03.getValue();
                    c1508770g.A01(anonymousClass709, listA0e);
                }
                return C0Es.A00;
            case 24:
                List list2 = (List) obj;
                C24750yX.A0G(list2, 0);
                C186848qi c186848qi3 = (C186848qi) this.A00;
                C70s c70s = c186848qi3.A06;
                boolean z9 = this.A01;
                return c70s.A00("RenderingConfigBuilder.noBubbleDecoratorOrder()", list2, z9 ? c186848qi3.A0A : c186848qi3.A03, !z9);
            case 25:
                boolean z10 = this.A01;
                C39656Isk c39656Isk = (C39656Isk) this.A00;
                if (z10) {
                    C41805Jnw c41805Jnw = c39656Isk.A06;
                    c41805Jnw.A04.A0T();
                    c41805Jnw.A02();
                    c39656Isk.A0A();
                } else {
                    C37454Hqy c37454Hqy = c39656Isk.A0B;
                    if (c37454Hqy == null) {
                        C24750yX.A0O("editViewModel");
                        throw C0RU.createAndThrow();
                    }
                    JT5 jt5 = c37454Hqy.A01;
                    if (jt5 != null) {
                        JT5.A00(jt5, "back_button_tap");
                    }
                    c39656Isk.A0B();
                }
                return C0Es.A00;
            case 26:
                A01((FeedbackSuggestionPreviewState) obj);
                return C0Es.A00;
            case 27:
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj;
                C37455Hqz c37455Hqz = ((C39656Isk) this.A00).A0A;
                if (c37455Hqz == null) {
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                c37455Hqz.A0F(feedbackSuggestionPreviewState, this.A01);
                return C0Es.A00;
            default:
                if (this.A01) {
                    Function0 function0 = (Function0) this.A00;
                    function0.invoke();
                }
                return C0Es.A00;
        }
    }
}
