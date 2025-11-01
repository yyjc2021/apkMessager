package p000X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Vibrator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.impl.vcl.RemoveUserInterstitialDialogFragment;
import com.facebook.messaging.rtc.incall.impl.widgets.useractions.creating.UserActionsDialogFragment;
import com.facebook.messaging.rtc.safetywarning.BlockedParticipantAddedDialogFragment;
import com.facebook.messaging.rtc.safetywarning.SafetyWarningInterstitialViewState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.views.self.SelfOverlayContentView;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8r3 */
/* loaded from: classes5.dex */
public abstract class C8r3 implements C4AN {
    public InterfaceC21975AdY A00;
    public InterfaceC21880Abz A01;
    public String A02;
    public final Handler A04 = AnonymousClass001.A09();
    public final C273418w A03 = C273518x.A00(32776);

    public C8r3(String str) {
        this.A02 = str;
    }

    public static C40611px A0L(C176308Kz c176308Kz) {
        return (C40611px) AbstractC29061Hl.A04(c176308Kz.A00, c176308Kz.A01, 66479);
    }

    @NeverInline
    public static C80023nd A0M(AbstractC191338zW abstractC191338zW) {
        return (C80023nd) abstractC191338zW.A00.AqB().invoke();
    }

    @NeverInline
    public static Object A0N(C8r3 c8r3) {
        return Optional.fromNullable(c8r3.A00).get();
    }

    public static Object A0O(C8r3 c8r3) {
        return Optional.fromNullable(c8r3.A01).get();
    }

    public static final void A0P(C8r3 c8r3, InterfaceC21880Abz interfaceC21880Abz) {
        int i;
        C02M.A05("BasePresenter.renderInternal", -1010896515);
        try {
            InterfaceC21975AdY interfaceC21975AdY = (InterfaceC21975AdY) Optional.fromNullable(c8r3.A00).orNull();
            if (interfaceC21975AdY == null) {
                i = 1967284957;
            } else {
                interfaceC21975AdY.Cpq(interfaceC21880Abz);
                i = 1451688787;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-2072203022);
            throw th;
        }
    }

    public static void A0Q(InterfaceC21975AdY interfaceC21975AdY, C0K4 c0k4) throws Resources.NotFoundException, NumberFormatException {
        ((C8r3) c0k4.getValue()).A0Z(interfaceC21975AdY);
    }

    public static void A0R(C0K4 c0k4) {
        ((C8r3) c0k4.getValue()).A0X();
    }

    @NeverInline
    public static boolean A0S(C8r3 c8r3) {
        return Optional.fromNullable(c8r3.A00).isPresent();
    }

    public static boolean A0T(C8r3 c8r3) {
        return Optional.fromNullable(c8r3.A01).isPresent();
    }

    public final Optional A0U() {
        return Optional.fromNullable(this.A01);
    }

    public final Optional A0V() {
        return Optional.fromNullable(this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:424:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x02a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0W() {
        InterfaceC22289Aj9 interfaceC22289Aj9A00;
        InterfaceC22214Ahr interfaceC22214Ahr;
        Function0 function0;
        C8IH c8ih;
        Object obj;
        C40561pr c40561prA0M;
        C4BO c4bo;
        C8LI c8li;
        InterfaceC21970AdT interfaceC21970AdT;
        Set set;
        DialogC39082Ift dialogC39082Ift;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        String str;
        C51176Olb c51176OlbA00;
        IHeraHost iHeraHostA02;
        IHeraCallManager callManager;
        String str2;
        String str3;
        String str4;
        if (this instanceof C176118Ka) {
            C176118Ka c176118Ka = (C176118Ka) this;
            ((C40561pr) c176118Ka.A0J.A00.get()).A02(c176118Ka.A0P);
            Function0 function02 = c176118Ka.A07;
            if (function02 != null) {
                function02.invoke();
            }
            c176118Ka.A07 = null;
            return;
        }
        if (!(this instanceof C176138Kc)) {
            if (this instanceof C176128Kb) {
                C176128Kb c176128Kb = (C176128Kb) this;
                C201179gc c201179gc = (C201179gc) C273418w.A0D(c176128Kb.A0O);
                RemoveUserInterstitialDialogFragment removeUserInterstitialDialogFragment = c201179gc.A05;
                if (removeUserInterstitialDialogFragment != null) {
                    removeUserInterstitialDialogFragment.A02 = null;
                    c201179gc.A05 = null;
                }
                C200239dl c200239dl = (C200239dl) c176128Kb.A0n.getValue();
                UserActionsDialogFragment userActionsDialogFragment = c200239dl.A02;
                if (userActionsDialogFragment != null) {
                    userActionsDialogFragment.A09 = null;
                    c200239dl.A02 = null;
                }
                C176128Kb.A04(c176128Kb).CpX(c176128Kb.A0i);
                AbstractC165617oR.A0M(c176128Kb.A0R).A02(c176128Kb.A0h);
                ((InterfaceC89804Gu) C273418w.A0D(c176128Kb.A0B)).Coy(c176128Kb.A0j);
                C8L5 c8l5 = (C8L5) C273418w.A0D(c176128Kb.A0W);
                C98K c98k = c176128Kb.A0d;
                C24750yX.A0G(c98k, 0);
                c8l5.A00.remove(c98k);
                AbstractC165617oR.A0N(c176128Kb.A08).A09(c176128Kb.A0Y);
                C176128Kb.A02(c176128Kb).Cow(c176128Kb.A0a);
                InterfaceC22199AhX interfaceC22199AhX = c176128Kb.A03;
                if (interfaceC22199AhX != null) {
                    interfaceC22199AhX.DDI();
                }
                C189568wO c189568wO = (C189568wO) C273418w.A0D(c176128Kb.A0M);
                InterfaceC21971AdU interfaceC21971AdU = c176128Kb.A0g;
                C24750yX.A0G(interfaceC21971AdU, 0);
                C189568wO.A00();
                c189568wO.A01.remove(interfaceC21971AdU);
                ((C190388xs) c176128Kb.A0k.getValue()).A02();
                C1928097t c1928097t = (C1928097t) c176128Kb.A0l.getValue();
                c1928097t.A01 = null;
                c1928097t.A00 = null;
                ((C190238xc) C273418w.A0D(c1928097t.A03)).A02(c1928097t.A04);
                c176128Kb.A0f.A05 = null;
                c176128Kb.A02 = null;
                c176128Kb.A01 = null;
                return;
            }
            if (this instanceof C8KY) {
                C8KY c8ky = (C8KY) this;
                C78353kW c78353kW = C78343kV.A03;
                String str5 = ((FbUserSessionImpl) c8ky.A02).A02;
                int i = c8ky.A00;
                if (i >= 0) {
                    str4 = i < 7 ? AbstractC204559nJ.A00[i] : AbstractC204559nJ.A00[0];
                }
                c78353kW.A05("SelfVideoParticipantPresenter", "onViewDropped (id %s), renderLocation: %s", str5, str4);
                C8KY.A02(c8ky);
                AbstractC165617oR.A0V(c8ky.A08).CpX(c8ky.A0R);
                if (!C18P.A1Z(c8ky.A0U)) {
                    ((C8HR) C273418w.A0D(c8ky.A0I)).A01(c8ky.A0P);
                }
                AbstractC165627oS.A0k(c8ky.A0G).Cow(c8ky.A0O);
                AbstractC165627oS.A0h(c8ky.A0C).A0M(c8ky.A0N);
                AbstractC165617oR.A0N(c8ky.A04).A09(c8ky.A0L);
                if (c8ky.A03 != null) {
                    C8HU c8huA0O = AbstractC165627oS.A0O(c8ky.A0B);
                    AbstractC1919993c abstractC1919993c = c8ky.A03;
                    if (abstractC1919993c == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c8huA0O.A0A(abstractC1919993c);
                    c8ky.A03 = null;
                }
                C175548Hi c175548Hi = (C175548Hi) C273418w.A0D(c8ky.A0F);
                Object value = c8ky.A0T.getValue();
                C24750yX.A0G(value, 0);
                c175548Hi.A03.remove(value);
                AbstractC165627oS.A0f(c8ky.A07).A0C(c8ky.A0M);
                AbstractC93754aD.A0I(c8ky.A0K).removeCallbacks(c8ky.A0S);
                return;
            }
            if (this instanceof C8KZ) {
                C8KZ c8kz = (C8KZ) this;
                C78353kW c78353kW2 = C78343kV.A03;
                UserKey userKey = c8kz.A0J;
                if (userKey == null || (str2 = userKey.f3830id) == null) {
                    str2 = StrictModeDI.empty;
                }
                int i2 = c8kz.A00;
                if (i2 >= 0) {
                    str3 = i2 < 7 ? AbstractC204559nJ.A00[i2] : AbstractC204559nJ.A00[0];
                }
                c78353kW2.A05("RemoteVideoParticipantPresenter", "onViewDropped (id %s), renderLocation: %s", str2, str3);
                Function0 function03 = c8kz.A0K;
                if (function03 != null) {
                    function03.invoke();
                }
                c8kz.A0K = null;
                AbstractC165617oR.A0N(c8kz.A03).A09(c8kz.A0D);
                AbstractC165627oS.A0k(c8kz.A07).Cow(c8kz.A0E);
                AbstractC165627oS.A0v(c8kz.A04).A0h(c8kz.A0I);
                AbstractC165617oR.A0P(c8kz.A09).A03(c8kz.A0F);
                C189568wO c189568wO2 = (C189568wO) C273418w.A0D(c8kz.A08);
                InterfaceC21971AdU interfaceC21971AdU2 = c8kz.A0G;
                C24750yX.A0G(interfaceC21971AdU2, 0);
                C189568wO.A00();
                c189568wO2.A01.remove(interfaceC21971AdU2);
                C8KZ.A04(c8kz, "view is dropped");
                c8kz.A0J = null;
                return;
            }
            if (this instanceof C8Kq) {
                C8Kq c8Kq = (C8Kq) this;
                c8li = (C8LI) C273418w.A0D(c8Kq.A06);
                interfaceC21970AdT = c8Kq.A08;
            } else {
                if (!(this instanceof C176158Ke)) {
                    if (!(this instanceof C176218Ko)) {
                        if (this instanceof C176168Kf) {
                            C176168Kf c176168Kf = (C176168Kf) this;
                            AbstractC191428zf abstractC191428zf = (AbstractC191428zf) C273418w.A0D(c176168Kf.A07);
                            InterfaceC21961AdK interfaceC21961AdK = c176168Kf.A0J;
                            C24750yX.A0G(interfaceC21961AdK, 0);
                            abstractC191428zf.A01.remove(interfaceC21961AdK);
                            AbstractC165627oS.A0k(c176168Kf.A09).Cow(c176168Kf.A0P);
                            AbstractC165617oR.A0V(c176168Kf.A0D).CpX(c176168Kf.A0S);
                            AbstractC165617oR.A0M(c176168Kf.A02).A02(c176168Kf.A0H);
                            ((InterfaceC89804Gu) C273418w.A0D(c176168Kf.A0C)).Coy(c176168Kf.A0T);
                            AbstractC165627oS.A0h(c176168Kf.A06).A0M(c176168Kf.A0M);
                            C8HT c8htA0O = AbstractC165617oR.A0O(c176168Kf.A0F);
                            AbstractC201249gl abstractC201249gl = c176168Kf.A0O;
                            C24750yX.A0G(abstractC201249gl, 0);
                            c8htA0O.A09.remove(abstractC201249gl);
                            ((C189598wT) C273418w.A0D(c176168Kf.A04)).A02(c176168Kf.A0L);
                            C176168Kf.A00(c176168Kf).Cov(c176168Kf.A0I);
                            C176168Kf.A02(c176168Kf).A09(c176168Kf.A0K);
                            AbstractC165627oS.A0j(c176168Kf.A0G).A0D(c176168Kf.A0N);
                            ((C189808wr) C273418w.A0D(c176168Kf.A0A)).A02(c176168Kf.A0Q);
                            AbstractC165637oT.A0l(c176168Kf.A03).CoK(c176168Kf.A0R);
                            return;
                        }
                        if (this instanceof C176178Kg) {
                            C176178Kg c176178Kg = (C176178Kg) this;
                            AbstractC165617oR.A0N(c176178Kg.A03).A09(c176178Kg.A0S);
                            AbstractC165627oS.A0d(c176178Kg.A04).Cov(c176178Kg.A0R);
                            C175338Gh c175338Gh = (C175338Gh) C273418w.A0D(c176178Kg.A0A);
                            InterfaceC21965AdO interfaceC21965AdO = c176178Kg.A0U;
                            C24750yX.A0G(interfaceC21965AdO, 0);
                            c175338Gh.A03.remove(interfaceC21965AdO);
                            AbstractC165617oR.A0V(c176178Kg.A09).CpX(c176178Kg.A0Y);
                            Function0 function04 = c176178Kg.A00;
                            if (function04 != null) {
                                function04.invoke();
                            }
                            c176178Kg.A00 = null;
                            if (!C18N.A1X(C1CO.A08(), 36323895631958869L)) {
                                AbstractC165617oR.A0M(c176178Kg.A05).A02(c176178Kg.A0Q);
                            }
                            if (C174148Bf.A00(c176178Kg.A0M)) {
                                C9U0 c9u0 = (C9U0) C273318u.A05(c176178Kg.A01, 66759);
                                if (c9u0 != null) {
                                    InterfaceC22017AeF interfaceC22017AeF = c176178Kg.A0X;
                                    C24750yX.A0G(interfaceC22017AeF, 0);
                                    c9u0.A02.A00.CoK(interfaceC22017AeF);
                                }
                            } else {
                                AbstractC165637oT.A0l(c176178Kg.A07).CoK(c176178Kg.A0X);
                            }
                            AbstractC165627oS.A0f(c176178Kg.A06).A0C(c176178Kg.A0T);
                            AbstractC165627oS.A0j(c176178Kg.A0N).A0D(c176178Kg.A0V);
                            AbstractC165617oR.A0P(c176178Kg.A0H).A03(c176178Kg.A0W);
                            AbstractC165627oS.A0v(c176178Kg.A07).A0h(c176178Kg.A0Z);
                            C175548Hi c175548Hi2 = (C175548Hi) C273418w.A0D(c176178Kg.A0G);
                            Object value2 = c176178Kg.A0e.getValue();
                            C24750yX.A0G(value2, 0);
                            c175548Hi2.A03.remove(value2);
                            C95764e4 c95764e4 = (C95764e4) C273418w.A0D(c176178Kg.A0P);
                            if (c95764e4 == null || (c51176OlbA00 = c95764e4.A00()) == null || !c51176OlbA00.A06() || (iHeraHostA02 = c51176OlbA00.A02()) == null || (callManager = iHeraHostA02.getCallManager()) == null) {
                                return;
                            }
                            callManager.removeCameraStateEventListener((IHeraCallEngineStateListener.ICameraStateListener) c176178Kg.A0f.getValue());
                            return;
                        }
                        if (this instanceof C8HP) {
                            C8HP c8hp = (C8HP) this;
                            AbstractC165617oR.A0N(c8hp.A03).A09(c8hp.A0D);
                            AbstractC165627oS.A0d(c8hp.A04).Cov(c8hp.A0B);
                            C273418w.A0B(c8hp.A0A).DH1(c8hp.A0E, C8KF.A00);
                            AbstractC191428zf abstractC191428zf2 = (AbstractC191428zf) c8hp.A02.get();
                            InterfaceC21961AdK interfaceC21961AdK2 = c8hp.A0C;
                            C24750yX.A0G(interfaceC21961AdK2, 0);
                            abstractC191428zf2.A01.remove(interfaceC21961AdK2);
                            return;
                        }
                        if (!(this instanceof C176188Kh)) {
                            if (this instanceof C8GH) {
                                C8GH c8gh = (C8GH) this;
                                C1929098e c1929098e = (C1929098e) C273418w.A0D(c8gh.A0Z);
                                BlockedParticipantAddedDialogFragment blockedParticipantAddedDialogFragment = c1929098e.A00;
                                if (blockedParticipantAddedDialogFragment != null) {
                                    blockedParticipantAddedDialogFragment.A00 = null;
                                    c1929098e.A00 = null;
                                }
                                C8GH.A02(c8gh).CpX(c8gh.A0n);
                                C0M4 c0m4 = c8gh.A0E.A00;
                                ((C8BY) c0m4.get()).A0h(c8gh.A0o);
                                ((C8BY) c0m4.get()).A0h(c8gh.A0p);
                                C8HQ c8hq = (C8HQ) C273418w.A0D(c8gh.A0S);
                                int i3 = c8hq.A01 - 1;
                                c8hq.A01 = i3;
                                if (i3 <= 0) {
                                    AbstractC165627oS.A0d(c8hq.A0L).Cov(c8hq.A0W);
                                    AbstractC165617oR.A0P(c8hq.A0U).A03(c8hq.A0Y);
                                    C8HT c8htA0O2 = AbstractC165617oR.A0O(c8hq.A0T);
                                    C1916491f c1916491f = c8hq.A0X;
                                    C24750yX.A0G(c1916491f, 0);
                                    c8htA0O2.A09.remove(c1916491f);
                                    AbstractC165627oS.A0O(c8hq.A0P).A0A(c8hq.A0K);
                                    ((C4N0) C273418w.A0D(c8hq.A0M)).A04(c8hq);
                                    c8hq.A08 = null;
                                    RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                                    c8hq.A0F = regularImmutableSet;
                                    c8hq.A0G = regularImmutableSet;
                                    c8hq.A04(ImmutableList.m410of());
                                    c8hq.A03(ImmutableList.m410of());
                                    ImmutableList immutableListM410of = ImmutableList.m410of();
                                    C24750yX.A0G(immutableListM410of, 0);
                                    c8hq.A0B = immutableListM410of;
                                    c8hq.A06 = c8hq.A0J;
                                    if (c8hq.A00 != 1.0f) {
                                        c8hq.A00 = 1.0f;
                                        for (AbstractC190198xY abstractC190198xY : c8hq.A0Z) {
                                            if (abstractC190198xY instanceof C9RL) {
                                                C9RL c9rl = (C9RL) abstractC190198xY;
                                                if (5 - c9rl.f694$t == 0) {
                                                    SelfOverlayContentView selfOverlayContentView = (SelfOverlayContentView) c9rl.A00;
                                                    SelfOverlayContentView.A03(selfOverlayContentView, selfOverlayContentView.getWidth(), selfOverlayContentView.getHeight());
                                                    int width = selfOverlayContentView.getWidth();
                                                    int height = selfOverlayContentView.getHeight();
                                                    if (selfOverlayContentView.A08.A05()) {
                                                        selfOverlayContentView.BSS();
                                                        SelfOverlayContentView.A02(selfOverlayContentView, width, height);
                                                    }
                                                }
                                            } else if (abstractC190198xY instanceof C1916391e) {
                                                C1916391e c1916391e = (C1916391e) abstractC190198xY;
                                                if (7 - c1916391e.f621$t == 0) {
                                                    ((C176128Kb) c1916391e.A00).A0e();
                                                }
                                            }
                                        }
                                        C8HQ.A00(c8hq);
                                    }
                                    Integer num = C0RG.A00;
                                    C24750yX.A0G(num, 0);
                                    if (c8hq.A0C != num) {
                                        c8hq.A0C = num;
                                        Iterator it = c8hq.A0Z.iterator();
                                        while (it.hasNext()) {
                                            it.next();
                                        }
                                    }
                                    c8hq.A0I = false;
                                    c8hq.D2a(C18N.A10());
                                }
                                C175678Hw c175678Hw = (C175678Hw) C273418w.A0D(c8gh.A0J);
                                if (c175678Hw.A01 != null) {
                                    int i4 = c175678Hw.A00 - 1;
                                    c175678Hw.A00 = i4;
                                    if (i4 <= 0) {
                                        c175678Hw.A00 = 0;
                                        C8HU c8hu = c175678Hw.A03;
                                        if (c8hu == null) {
                                            str = "effectSharedState";
                                        } else {
                                            c8hu.A0A(c175678Hw.A09);
                                            InterfaceC89804Gu interfaceC89804Gu = c175678Hw.A06;
                                            if (interfaceC89804Gu == null) {
                                                str = "rtcCallParticipantsStateReader";
                                            } else {
                                                interfaceC89804Gu.Coy(c175678Hw.A0G);
                                                C49W c49w = c175678Hw.A07;
                                                if (c49w == null) {
                                                    str = "callState";
                                                } else {
                                                    c49w.CpX(c175678Hw.A0F);
                                                    C175488Hc c175488Hc = c175678Hw.A02;
                                                    if (c175488Hc == null) {
                                                        str = "videoExpressionLoader";
                                                    } else {
                                                        C175688Hx c175688Hx = c175678Hw.A0E;
                                                        C24750yX.A0G(c175688Hx, 0);
                                                        ((C8I1) C273418w.A0D(c175488Hc.A0S)).A02.remove(c175688Hx);
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str);
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                C8I4 c8i4 = (C8I4) C273418w.A0D(c8gh.A0K);
                                FbUserSession fbUserSession = c8gh.A06;
                                C24750yX.A0G(fbUserSession, 0);
                                int i5 = c8i4.A00 - 1;
                                c8i4.A00 = i5;
                                if (i5 <= 0) {
                                    c8i4.A00 = 0;
                                    ((C49W) AbstractC93754aD.A0m(c8i4.A01, fbUserSession, 65713)).CpX(c8i4.A05);
                                }
                                C8I6 c8i6 = (C8I6) C273418w.A0D(c8gh.A0a);
                                C8GJ c8gj = c8gh.A0l;
                                C24750yX.A0G(c8gj, 0);
                                c8i6.A01.remove(c8gj);
                                C8GH.A00(c8gh).Cov(c8gh.A0g);
                                C8N9 c8n9 = (C8N9) C273418w.A0D(c8gh.A0D);
                                C8GO c8go = c8gh.A0m;
                                C24750yX.A0G(c8go, 0);
                                c8n9.A02.remove(c8go);
                                if (!A0S(c8gh)) {
                                    throw C18N.A0k();
                                }
                                Context contextRequireContext = ((Fragment) A0N(c8gh)).requireContext();
                                C8GR c8grA00 = C8GH.A00(c8gh);
                                if (C24750yX.areEqual(c8grA00.A0A.get(), contextRequireContext)) {
                                    c8grA00.A0A.clear();
                                    c8grA00.A02 = 0;
                                }
                                ComponentCallbacks2 componentCallbacks2A1Q = ((C62082rd) A0N(c8gh)).A1Q();
                                if (componentCallbacks2A1Q != null) {
                                    C8IB c8ib = (C8IB) AbstractC165627oS.A0f(c8gh.A0B).A0R.getValue();
                                    if (C24750yX.areEqual(c8ib.A02.get(), componentCallbacks2A1Q)) {
                                        c8ib.A02.clear();
                                    }
                                    C8HT c8htA0O3 = AbstractC165617oR.A0O(c8gh.A0X);
                                    if (C24750yX.areEqual(c8htA0O3.A00, componentCallbacks2A1Q)) {
                                        C0M4 c0m42 = c8htA0O3.A05.A00;
                                        C8Q7 c8q7 = (C8Q7) c0m42.get();
                                        AbstractC165617oR.A0V(c8q7.A0C).CpX(c8q7.A0F);
                                        AbstractC165617oR.A0M(c8q7.A0B).A02(c8q7.A0D);
                                        C0M4 c0m43 = c8htA0O3.A04.A00;
                                        ((C8QA) c0m43.get()).A01();
                                        ((C8Q7) c0m42.get()).A02(c8htA0O3.A08);
                                        ((C8QA) c0m43.get()).A06(c8htA0O3.A07);
                                        if (false != c8htA0O3.A02) {
                                            C8HT.A01(c8htA0O3, false);
                                        }
                                        if ((componentCallbacks2A1Q instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2A1Q) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                                            lifecycle.removeObserver(c8htA0O3);
                                        }
                                        c8htA0O3.A00 = null;
                                    }
                                    C8IO c8io = (C8IO) c8gh.A0q.getValue();
                                    if (C24750yX.areEqual(c8io.A00, componentCallbacks2A1Q)) {
                                        AbstractC165617oR.A0P(c8io.A05).A03(c8io.A07);
                                        C175798Ik c175798Ik = c8io.A01;
                                        if (c175798Ik != null) {
                                            c175798Ik.A01(c8io.A03);
                                        }
                                        c8io.A00 = null;
                                        c8io.A02 = null;
                                    }
                                }
                                C8HT c8htA0O4 = AbstractC165617oR.A0O(c8gh.A0X);
                                AbstractC201249gl abstractC201249gl2 = c8gh.A0h;
                                C24750yX.A0G(abstractC201249gl2, 0);
                                c8htA0O4.A09.remove(abstractC201249gl2);
                                C91H c91h = (C91H) C273418w.A0D(c8gh.A0G);
                                C8GL c8gl = c8gh.A0k;
                                C24750yX.A0G(c8gl, 0);
                                c91h.A00.remove(c8gl);
                                if (!C18N.A1X(C1CO.A03(), 72342431974171418L)) {
                                    return;
                                }
                                C91I c91i = (C91I) C273418w.A0D(c8gh.A0F);
                                obj = c8gh.A0j;
                                C24750yX.A0G(obj, 0);
                                set = c91i.A06;
                            } else if (this instanceof C8Ki) {
                                C8Ki c8Ki = (C8Ki) this;
                                AbstractC165617oR.A0M(c8Ki.A0E).A02(c8Ki.A0K);
                                C189568wO c189568wO3 = (C189568wO) C273418w.A0D(c8Ki.A0A);
                                InterfaceC21971AdU interfaceC21971AdU3 = c8Ki.A0J;
                                C24750yX.A0G(interfaceC21971AdU3, 0);
                                C189568wO.A00();
                                c189568wO3.A01.remove(interfaceC21971AdU3);
                                C8Ki.A01(c8Ki).Cow(c8Ki.A0I);
                                AbstractC165627oS.A0d(c8Ki.A03).Cov(c8Ki.A0H);
                                function0 = c8Ki.A01;
                            } else {
                                if (this instanceof C176228Kp) {
                                    C176228Kp c176228Kp = (C176228Kp) this;
                                    ((C91Z) AbstractC29061Hl.A04(c176228Kp.A00, c176228Kp.A01, 66501)).A03(c176228Kp.A02);
                                    return;
                                }
                                if (this instanceof C176148Kd) {
                                    C176148Kd c176148Kd = (C176148Kd) this;
                                    AbstractC165627oS.A0h(c176148Kd.A07).A0M(c176148Kd.A0A);
                                    return;
                                }
                                if (this instanceof C176238Kr) {
                                    C176238Kr c176238Kr = (C176238Kr) this;
                                    Function0 function05 = c176238Kr.A02;
                                    if (function05 != null) {
                                        function05.invoke();
                                    }
                                    c176238Kr.A02 = null;
                                    ((C40591pv) C273418w.A0D(c176238Kr.A0A)).A02(c176238Kr.A0J);
                                    AbstractC165617oR.A0P(c176238Kr.A08).A03(c176238Kr.A0F);
                                    AbstractC165627oS.A0j(c176238Kr.A0D).A0D(c176238Kr.A0E);
                                    ((C8LI) C273418w.A0D(c176238Kr.A0B)).A03(c176238Kr.A0G);
                                    C40531pn c40531pn = (C40531pn) C273418w.A0D(c176238Kr.A06);
                                    if (c40531pn.A0J) {
                                        c40531pn.A0J = false;
                                        C40531pn.A00(C185098nA.A00, c40531pn);
                                    }
                                    AbstractC165617oR.A0M(c176238Kr.A05).A02(c176238Kr.A0I);
                                    c176238Kr.A00 = 0;
                                    c176238Kr.A01 = 0;
                                    c176238Kr.A03 = false;
                                    return;
                                }
                                if (this instanceof C197329Rf) {
                                    C197329Rf c197329Rf = (C197329Rf) this;
                                    A5t.A00("VOICEMAIL_FLOW_END");
                                    ThreadKey threadKey = c197329Rf.A0A;
                                    A5t.A01("THREAD_TYPE", String.valueOf(threadKey != null ? threadKey.A06 : null));
                                    A5t.A03((short) 2);
                                    c197329Rf.A0A = null;
                                    c197329Rf.A0B = null;
                                    return;
                                }
                                if (this instanceof C197359Ri) {
                                    C197359Ri c197359Ri = (C197359Ri) this;
                                    FbUserSession fbUserSession2 = c197359Ri.A01;
                                    Context context = c197359Ri.A00;
                                    ((InterfaceC22289Aj9) AbstractC29061Hl.A04(context, fbUserSession2, 68165)).Cov(c197359Ri.A0A);
                                    C8II c8ii = (C8II) AbstractC29061Hl.A04(context, fbUserSession2, 65974);
                                    C208719vt c208719vt = c197359Ri.A09;
                                    if (c208719vt != null) {
                                        c8ii.A0I.remove(c208719vt);
                                    }
                                    ((C8QA) AbstractC29061Hl.A04(context, fbUserSession2, 67469)).A06(c197359Ri.A0B);
                                    c8ii.A0J.clear();
                                    C22709Aq9 c22709Aq9 = (C22709Aq9) AbstractC29061Hl.A06(fbUserSession2, 69040);
                                    E7W e7w = c197359Ri.A08;
                                    if (e7w != null) {
                                        c22709Aq9.A09.remove(e7w);
                                    }
                                    c8ih = (C8IH) AbstractC29061Hl.A04(context, fbUserSession2, 66482);
                                    obj = c197359Ri.A0C;
                                } else if (this instanceof C197369Rj) {
                                    C197369Rj c197369Rj = (C197369Rj) this;
                                    c40561prA0M = AbstractC165617oR.A0M(c197369Rj.A06);
                                    c4bo = c197369Rj.A0C;
                                } else {
                                    if (this instanceof C197309Rd) {
                                        C197309Rd c197309Rd = (C197309Rd) this;
                                        Function0 function06 = c197309Rd.A04;
                                        if (function06 != null) {
                                            function06.invoke();
                                        }
                                        c197309Rd.A04 = null;
                                        return;
                                    }
                                    if (this instanceof C176208Kl) {
                                        C176208Kl c176208Kl = (C176208Kl) this;
                                        C8JB c8jbA0h = AbstractC165627oS.A0h(c176208Kl.A02);
                                        AbstractC200799fs abstractC200799fs = c176208Kl.A03;
                                        c8jbA0h.A0M(abstractC200799fs);
                                        abstractC200799fs.A00();
                                        return;
                                    }
                                    if (this instanceof C8Km) {
                                        C8Km c8Km = (C8Km) this;
                                        AbstractC165627oS.A0O(c8Km.A08).A0A(c8Km.A02);
                                        AbstractC165627oS.A0h(c8Km.A09).A0M(c8Km.A0C);
                                        C0M4 c0m44 = c8Km.A07.A00;
                                        C91K c91k = (C91K) c0m44.get();
                                        InterfaceC22165Agt interfaceC22165Agt = c8Km.A01;
                                        C24750yX.A0G(interfaceC22165Agt, 0);
                                        c91k.A04.remove(interfaceC22165Agt);
                                        AbstractC165617oR.A0P(c8Km.A0B).A03(c8Km.A0D);
                                        if (((C91K) c0m44.get()).A02 || (dialogC39082Ift = c8Km.A00) == null) {
                                            return;
                                        }
                                        dialogC39082Ift.dismiss();
                                        return;
                                    }
                                    if (this instanceof C8Kn) {
                                        C8Kn c8Kn = (C8Kn) this;
                                        AbstractC165627oS.A0h(c8Kn.A05).A0M(c8Kn.A06);
                                        AbstractC165627oS.A0O(c8Kn.A04).A0A(c8Kn.A01);
                                        return;
                                    }
                                    if (this instanceof C197299Rc) {
                                        C197299Rc c197299Rc = (C197299Rc) this;
                                        AbstractC165627oS.A0d(c197299Rc.A00).Cov(c197299Rc.A02);
                                        C207009rs c207009rs = (C207009rs) C273418w.A0D(c197299Rc.A01);
                                        obj = c197299Rc.A03;
                                        C24750yX.A0G(obj, 0);
                                        set = c207009rs.A00;
                                    } else if (this instanceof AnonymousClass984) {
                                        AnonymousClass984 anonymousClass984 = (AnonymousClass984) this;
                                        c40561prA0M = AbstractC165617oR.A0M(anonymousClass984.A04);
                                        c4bo = anonymousClass984.A08;
                                    } else {
                                        if (this instanceof C197289Rb) {
                                            C197289Rb c197289Rb = (C197289Rb) this;
                                            Context context2 = c197289Rb.A01;
                                            if (C273318u.A05(context2, 66763) != null) {
                                                ((MediaStatsApi) C273318u.A05(context2, 66763)).unregisterListener(c197289Rb.A04);
                                                return;
                                            }
                                            return;
                                        }
                                        if (this instanceof C197279Ra) {
                                            C197279Ra c197279Ra = (C197279Ra) this;
                                            ((C189808wr) AbstractC29061Hl.A04(c197279Ra.A00, c197279Ra.A01, 68180)).A02(c197279Ra.A03);
                                            return;
                                        }
                                        if (this instanceof C176258Ku) {
                                            C176258Ku c176258Ku = (C176258Ku) this;
                                            c8li = (C8LI) C273418w.A0D(c176258Ku.A02);
                                            interfaceC21970AdT = c176258Ku.A04;
                                        } else {
                                            if (this instanceof C8Kt) {
                                                C8Kt c8Kt = (C8Kt) this;
                                                FbUserSession fbUserSession3 = c8Kt.A01;
                                                Context context3 = c8Kt.A00;
                                                ((InterfaceC22287Aj7) AbstractC29061Hl.A04(context3, fbUserSession3, 66477)).Cow(c8Kt.A03);
                                                ((InterfaceC89804Gu) AbstractC29061Hl.A04(context3, fbUserSession3, 65714)).Coy(c8Kt.A07);
                                                ((C40601pw) AbstractC29061Hl.A04(context3, fbUserSession3, 68132)).A03(c8Kt.A05);
                                                ((C8Q7) AbstractC29061Hl.A04(context3, fbUserSession3, 66476)).A02(c8Kt.A02);
                                                ((C189808wr) AbstractC29061Hl.A04(context3, fbUserSession3, 68180)).A02(c8Kt.A06);
                                                ((C41994JtP) AbstractC29061Hl.A04(context3, fbUserSession3, 115085)).A06(c8Kt.A04);
                                                return;
                                            }
                                            if (this instanceof C176278Kw) {
                                                C176278Kw c176278Kw = (C176278Kw) this;
                                                FbUserSession fbUserSession4 = c176278Kw.A01;
                                                Context context4 = c176278Kw.A00;
                                                ((C8J7) AbstractC29061Hl.A04(context4, fbUserSession4, 66071)).A09(c176278Kw.A03);
                                                C8HT c8ht = (C8HT) AbstractC29061Hl.A04(context4, fbUserSession4, 68146);
                                                AbstractC201249gl abstractC201249gl3 = c176278Kw.A04;
                                                C24750yX.A0G(abstractC201249gl3, 0);
                                                c8ht.A09.remove(abstractC201249gl3);
                                                ((C40601pw) AbstractC29061Hl.A04(context4, fbUserSession4, 68132)).A03(c176278Kw.A06);
                                                ((C8HR) AbstractC29061Hl.A04(context4, fbUserSession4, 66483)).A01(c176278Kw.A07);
                                                ((InterfaceC22287Aj7) AbstractC29061Hl.A04(context4, fbUserSession4, 66477)).Cow(c176278Kw.A05);
                                                return;
                                            }
                                            if (this instanceof C1921193q) {
                                                C1921193q c1921193q = (C1921193q) this;
                                                C273418w.A0G(c1921193q.A03);
                                                ((C8LI) C273418w.A0D(c1921193q.A09)).A03((InterfaceC21970AdT) c1921193q.A0E.getValue());
                                                AbstractC165617oR.A0P(c1921193q.A04).A03((C4JB) c1921193q.A0D.getValue());
                                                c40561prA0M = AbstractC165617oR.A0M(c1921193q.A06);
                                                c4bo = c1921193q.A0C;
                                            } else if (this instanceof C176248Ks) {
                                                C176248Ks c176248Ks = (C176248Ks) this;
                                                AbstractC165617oR.A0M(c176248Ks.A0F).A02(c176248Ks.A0H);
                                                AbstractC165617oR.A0N(c176248Ks.A05).A09(c176248Ks.A0I);
                                                AbstractC165627oS.A0g(c176248Ks.A0B).A06(c176248Ks.A0J);
                                                ((C48412N3v) C273418w.A0D(c176248Ks.A0E)).A01 = AbstractC93734aB.A1C(null);
                                                c176248Ks.A03.removeCallbacksAndMessages(null);
                                                C22709Aq9 c22709Aq92 = (C22709Aq9) C273418w.A0D(c176248Ks.A0A);
                                                E7W e7w2 = c176248Ks.A0G;
                                                if (e7w2 != null) {
                                                    c22709Aq92.A09.remove(e7w2);
                                                }
                                                c8ih = (C8IH) C273418w.A0D(c176248Ks.A0D);
                                                obj = c176248Ks.A0L;
                                            } else {
                                                if (this instanceof C8L0) {
                                                    C8L0 c8l0 = (C8L0) this;
                                                    ((C46M) C273418w.A0D(c8l0.A04)).CpP(c8l0.A0D);
                                                    GPr gPr = c8l0.A0B;
                                                    FbUserSession fbUserSession5 = c8l0.A00;
                                                    C24750yX.A0G(fbUserSession5, 0);
                                                    ((C40601pw) C1C7.A02(null, fbUserSession5, 68132)).A03(gPr.A09);
                                                    ((G8R) C273418w.A0D(gPr.A03)).A00.remove(gPr);
                                                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog = gPr.A01;
                                                    if (dialogInterfaceC37358Hog != null) {
                                                        dialogInterfaceC37358Hog.dismiss();
                                                        gPr.A01 = null;
                                                    }
                                                    AbstractC165627oS.A0j(c8l0.A07).A0D(c8l0.A0A);
                                                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                                    builderA0x.addAll(c8l0.A0F);
                                                    builderA0x.addAll(c8l0.A0G);
                                                    C4GG c4ggA0e = C18N.A0e(C1C4.A01(builderA0x));
                                                    while (c4ggA0e.hasNext()) {
                                                        InterfaceC22215Ahs interfaceC22215Ahs = (InterfaceC22215Ahs) c4ggA0e.next();
                                                        interfaceC22215Ahs.D0r(null);
                                                        interfaceC22215Ahs.AEA();
                                                    }
                                                    return;
                                                }
                                                if (this instanceof C197379Rk) {
                                                    C197379Rk c197379Rk = (C197379Rk) this;
                                                    AbstractC165617oR.A0M(c197379Rk.A0F).A02(c197379Rk.A0I);
                                                    c197379Rk.A0H.A0B.remove(new AWC(c197379Rk.A0J));
                                                    AbstractC165627oS.A0g(c197379Rk.A06).A06(c197379Rk.A0G);
                                                    c197379Rk.A01.removeCallbacksAndMessages(null);
                                                    return;
                                                }
                                                if (this instanceof C197389Rl) {
                                                    C197389Rl c197389Rl = (C197389Rl) this;
                                                    AbstractC165627oS.A0O(c197389Rl.A0L).A0A(c197389Rl.A04);
                                                    AbstractC165617oR.A0M(c197389Rl.A08).A02(c197389Rl.A0W);
                                                    AbstractC165627oS.A0h(c197389Rl.A0N).A0M(c197389Rl.A0b);
                                                    AbstractC165617oR.A0N(c197389Rl.A05).A09(c197389Rl.A0Y);
                                                    AbstractC165627oS.A0k(c197389Rl.A0R).Cow(c197389Rl.A0d);
                                                    AbstractC165627oS.A0d(c197389Rl.A06).Cov(c197389Rl.A0X);
                                                    AbstractC165617oR.A0V(c197389Rl.A0G).CpX(c197389Rl.A0f);
                                                    AbstractC165627oS.A0f(c197389Rl.A0D).A0C(c197389Rl.A0Z);
                                                    AbstractC165627oS.A0g(c197389Rl.A0H).A06(c197389Rl.A0a);
                                                    ((C8HR) C273418w.A0D(c197389Rl.A0S)).A01(c197389Rl.A0e);
                                                    ((AbstractC21063A0r) C273418w.A0D(c197389Rl.A0E)).A00 = null;
                                                    C175548Hi c175548Hi3 = (C175548Hi) C273418w.A0D(c197389Rl.A0Q);
                                                    Object value3 = c197389Rl.A0i.getValue();
                                                    C24750yX.A0G(value3, 0);
                                                    c175548Hi3.A03.remove(value3);
                                                    function0 = c197389Rl.A0j;
                                                } else {
                                                    if (this instanceof C176268Kv) {
                                                        C176268Kv c176268Kv = (C176268Kv) this;
                                                        AbstractC165627oS.A0k(c176268Kv.A03).Cow(c176268Kv.A07);
                                                        AbstractC165627oS.A0v(c176268Kv.A02).A0h(c176268Kv.A0A);
                                                        AbstractC165617oR.A0V(c176268Kv.A06).CpX(c176268Kv.A09);
                                                        AbstractC165617oR.A0P(c176268Kv.A04).A03(c176268Kv.A08);
                                                        ((C201099gO) AbstractC165627oS.A12(c176268Kv.A00, 66911)).A01.clear();
                                                        return;
                                                    }
                                                    if (this instanceof C176298Ky) {
                                                        C176298Ky c176298Ky = (C176298Ky) this;
                                                        AbstractC165627oS.A0v(c176298Ky.A02).A0h(c176298Ky.A05);
                                                        return;
                                                    }
                                                    if (this instanceof C176308Kz) {
                                                        C176308Kz c176308Kz = (C176308Kz) this;
                                                        FbUserSession fbUserSession6 = c176308Kz.A01;
                                                        Context context5 = c176308Kz.A00;
                                                        InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A04(context5, fbUserSession6, 68165);
                                                        C40611px c40611px = (C40611px) AbstractC29061Hl.A04(context5, fbUserSession6, 66479);
                                                        C190238xc c190238xc = (C190238xc) AbstractC29061Hl.A04(context5, fbUserSession6, 66503);
                                                        interfaceC22289Aj9.Cov(c176308Kz.A0F);
                                                        InterfaceC22021AeJ interfaceC22021AeJ = c176308Kz.A0I;
                                                        if (interfaceC22021AeJ != null) {
                                                            ((C8LV) C273418w.A0D(c176308Kz.A04)).A02(interfaceC22021AeJ);
                                                        }
                                                        c40611px.A0D(c176308Kz.A0G);
                                                        c190238xc.A02(c176308Kz.A0H);
                                                        if (A0L(c176308Kz).A0I()) {
                                                            ((C200419eK) AbstractC29061Hl.A04(context5, fbUserSession6, 66975)).A02 = null;
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof C9RZ) {
                                                        C9RZ c9rz = (C9RZ) this;
                                                        FbUserSession fbUserSession7 = C19p.A07;
                                                        FbUserSession fbUserSessionA04 = C273418w.A04(c9rz.A02);
                                                        InterfaceC76673fl interfaceC76673fl = c9rz.A01.A00.A00;
                                                        ((C8HU) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA04, 66018)).A0A(c9rz.A00);
                                                        interfaceC22289Aj9A00 = (InterfaceC22289Aj9) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA04, 68165);
                                                        interfaceC22214Ahr = c9rz.A03;
                                                    } else {
                                                        if (!(this instanceof C9RY)) {
                                                            return;
                                                        }
                                                        C9RY c9ry = (C9RY) this;
                                                        FbUserSession fbUserSession8 = C19p.A07;
                                                        FbUserSession fbUserSessionA042 = C273418w.A04(c9ry.A02);
                                                        InterfaceC76673fl interfaceC76673fl2 = c9ry.A01.A00.A00;
                                                        ((C8HU) AbstractC29061Hl.A05(interfaceC76673fl2, fbUserSessionA042, 66018)).A0A(c9ry.A00);
                                                        interfaceC22289Aj9A00 = (InterfaceC22289Aj9) AbstractC29061Hl.A05(interfaceC76673fl2, fbUserSessionA042, 68165);
                                                        interfaceC22214Ahr = c9ry.A03;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (obj == null) {
                                    return;
                                } else {
                                    set = c8ih.A04;
                                }
                            }
                            set.remove(obj);
                            return;
                        }
                        C176188Kh c176188Kh = (C176188Kh) this;
                        c40561prA0M = AbstractC165617oR.A0M(c176188Kh.A05);
                        c4bo = c176188Kh.A07;
                        c40561prA0M.A02(c4bo);
                        return;
                    }
                    C176218Ko c176218Ko = (C176218Ko) this;
                    interfaceC22289Aj9A00 = C176218Ko.A00(c176218Ko);
                    interfaceC22214Ahr = c176218Ko.A07;
                    interfaceC22289Aj9A00.Cov(interfaceC22214Ahr);
                    return;
                }
                C176158Ke c176158Ke = (C176158Ke) this;
                C176158Ke.A00(c176158Ke).A0A(c176158Ke.A06);
                AbstractC165627oS.A0h(c176158Ke.A0G).A0M(c176158Ke.A0P);
                AbstractC165627oS.A0d(c176158Ke.A08).Cov(c176158Ke.A0M);
                AbstractC165617oR.A0N(c176158Ke.A07).A09(c176158Ke.A0N);
                AbstractC165627oS.A0k(c176158Ke.A0J).Cow(c176158Ke.A0Q);
                AbstractC165627oS.A0g(c176158Ke.A0B).A06(c176158Ke.A0O);
                C175548Hi c175548Hi4 = (C175548Hi) C273418w.A0D(c176158Ke.A0I);
                Object value4 = c176158Ke.A0S.getValue();
                C24750yX.A0G(value4, 0);
                c175548Hi4.A03.remove(value4);
                function0 = c176158Ke.A01;
            }
            c8li.A03(interfaceC21970AdT);
            return;
        }
        C176138Kc c176138Kc = (C176138Kc) this;
        C176138Kc.A01(c176138Kc).CpX(c176138Kc.A0V);
        AbstractC165617oR.A0M(c176138Kc.A07).A02(c176138Kc.A0T);
        AbstractC165627oS.A0k(c176138Kc.A0D).Cow(c176138Kc.A0P);
        ((InterfaceC89804Gu) C273418w.A0D(c176138Kc.A09)).Coy(c176138Kc.A0W);
        ((C8LI) C273418w.A0D(c176138Kc.A0I)).A03(c176138Kc.A0S);
        AbstractC165627oS.A0j(c176138Kc.A0K).A0D(c176138Kc.A0N);
        C8HT c8htA0O5 = AbstractC165617oR.A0O(c176138Kc.A0C);
        AbstractC201249gl abstractC201249gl4 = c176138Kc.A0O;
        C24750yX.A0G(abstractC201249gl4, 0);
        c8htA0O5.A09.remove(abstractC201249gl4);
        AbstractC165617oR.A0P(c176138Kc.A0F).A03(c176138Kc.A0Q);
        AbstractC165627oS.A0d(c176138Kc.A06).Cov(c176138Kc.A0L);
        ((C8HR) C273418w.A0D(c176138Kc.A0G)).A01(c176138Kc.A0R);
        AbstractC165627oS.A0g(c176138Kc.A0A).A06(c176138Kc.A0M);
        ((C190388xs) c176138Kc.A0X.getValue()).A02();
        function0 = c176138Kc.A02;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void A0X() {
        if (this.A00 != null) {
            ((C4N0) C273418w.A0D(this.A03)).A04(this);
            if (this instanceof AbstractC191338zW) {
                List list = ((AbstractC191338zW) this).A02;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                list.clear();
            }
            A0W();
            this.A00 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1019:0x11ef  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:809:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x0b45 A[PHI: r2
      0x0b45: PHI (r2v60 int) = (r2v62 int), (r2v63 int), (r2v64 int), (r2v67 int), (r2v69 int), (r2v70 int) binds: [B:828:0x0b43, B:846:0x0b86, B:847:0x0b88, B:842:0x0b72, B:835:0x0b5e, B:836:0x0b60] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:844:0x0b77 A[PHI: r2
      0x0b77: PHI (r2v58 int) = (r2v62 int), (r2v65 int), (r2v66 int), (r2v68 int), (r2v71 int), (r2v72 int) binds: [B:828:0x0b43, B:839:0x0b69, B:840:0x0b6b, B:843:0x0b74, B:832:0x0b55, B:833:0x0b57] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:848:0x0b8c  */
    /* JADX WARN: Removed duplicated region for block: B:874:0x0c30  */
    /* JADX WARN: Removed duplicated region for block: B:925:0x0de9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Y(InterfaceC21975AdY interfaceC21975AdY) throws Resources.NotFoundException, NumberFormatException {
        C188518uc c188518uc;
        AbstractC186988qx abstractC186988qxA0k;
        C8LI c8li;
        InterfaceC21970AdT interfaceC21970AdT;
        C8p4 c8p4A0n;
        FbUserSession fbUserSession;
        String str;
        C208109uK c208109uK;
        Map map;
        ImmutableMap immutableMapCopyOf;
        String str2;
        String str3;
        EndedModel endedModel;
        Integer num;
        C185368ng c185368ng;
        String str4;
        int i;
        String string;
        Resources resources;
        int i2;
        boolean z;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        CallModel callModelA01;
        C51176Olb c51176OlbA00;
        IHeraHost iHeraHostA02;
        IHeraCallManager callManager;
        String str5;
        String str6;
        AbstractC1919993c abstractC1919993c;
        if (this instanceof C176118Ka) {
            C176118Ka c176118Ka = (C176118Ka) this;
            C24750yX.A0G(interfaceC21975AdY, 0);
            C0M4 c0m4 = c176118Ka.A0J.A00;
            C40561pr c40561pr = (C40561pr) c0m4.get();
            C188478uY c188478uY = c176118Ka.A0P;
            c40561pr.A03(c188478uY, AbstractC23750vr.A07(EnumC175668Hv.A0H, EnumC175668Hv.A0G, EnumC175668Hv.A0L));
            c188478uY.CFc(((C40561pr) c0m4.get()).A01());
            c176118Ka.A07 = ((AbstractC191338zW) c176118Ka).A00.A01(new C186618qK(c176118Ka, 28), true);
            return;
        }
        if (this instanceof C176138Kc) {
            C176138Kc c176138Kc = (C176138Kc) this;
            Object obj = (InterfaceC22311AjY) interfaceC21975AdY;
            C24750yX.A0G(obj, 0);
            C176138Kc.A01(c176138Kc).A7U(c176138Kc.A0V);
            AbstractC165617oR.A0M(c176138Kc.A07).A03(c176138Kc.A0T, AnonymousClass001.A0x());
            AbstractC165627oS.A0k(c176138Kc.A0D).A6N(c176138Kc.A0P);
            ((InterfaceC89804Gu) C273418w.A0D(c176138Kc.A09)).A6Q(c176138Kc.A0W);
            ((C8LI) C273418w.A0D(c176138Kc.A0I)).A02(c176138Kc.A0S);
            AbstractC165627oS.A0j(c176138Kc.A0K).A0C(c176138Kc.A0N);
            C8HT c8htA0O = AbstractC165617oR.A0O(c176138Kc.A0C);
            AbstractC201249gl abstractC201249gl = c176138Kc.A0O;
            C24750yX.A0G(abstractC201249gl, 0);
            c8htA0O.A09.add(abstractC201249gl);
            AbstractC165617oR.A0P(c176138Kc.A0F).A02(c176138Kc.A0Q);
            AbstractC165627oS.A0d(c176138Kc.A06).A6M(c176138Kc.A0L);
            ((C8HR) C273418w.A0D(c176138Kc.A0G)).A00(c176138Kc.A0R);
            AbstractC165627oS.A0g(c176138Kc.A0A).A05(c176138Kc.A0M);
            c176138Kc.A02 = ((AbstractC191338zW) c176138Kc).A00.A01(new C186618qK(c176138Kc, 24), true);
            C208249ue c208249ueA00 = C176138Kc.A00(c176138Kc);
            c208249ueA00.A00 = ((View) obj).getResources().getConfiguration().orientation;
            c176138Kc.A0a(new C189768wk(c208249ueA00));
            C176138Kc.A04(c176138Kc);
            C176138Kc.A03(c176138Kc);
            C176138Kc.A05(c176138Kc);
            C176138Kc.A06(c176138Kc);
            return;
        }
        if (this instanceof C176128Kb) {
            final C176128Kb c176128Kb = (C176128Kb) this;
            C24750yX.A0G(interfaceC21975AdY, 0);
            C186858qj.A00(C176128Kb.A03(c176128Kb), c176128Kb);
            if (A0S(c176128Kb)) {
                c176128Kb.A01 = new GestureDetector(((InterfaceC22321Aji) A0N(c176128Kb)).getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.982
                    public boolean A00;

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                    public boolean onDoubleTap(MotionEvent motionEvent) {
                        return ((C190598yG) C273418w.A0D(c176128Kb.A0H)).A04();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean onDown(MotionEvent motionEvent) {
                        boolean z2;
                        C24750yX.A0G(motionEvent, 0);
                        C176128Kb c176128Kb2 = c176128Kb;
                        C98E c98e = c176128Kb2.A0f;
                        if (c98e.A07 && ((c98e.A04 == 1 || c98e.A04 == 5) && C8JB.A09(AbstractC165627oS.A0h(c176128Kb2.A0E)))) {
                            z2 = true;
                            if (!C176128Kb.A0I(motionEvent, c176128Kb2)) {
                            }
                        } else {
                            z2 = false;
                        }
                        this.A00 = z2;
                        return z2;
                    }

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public void onLongPress(MotionEvent motionEvent) throws Resources.NotFoundException {
                        C24750yX.A0G(motionEvent, 0);
                        if (this.A00) {
                            C176128Kb c176128Kb2 = c176128Kb;
                            if (C176128Kb.A0I(motionEvent, c176128Kb2)) {
                                C200129dF c200129dF = (C200129dF) C273318u.A05(c176128Kb2.A06, 67473);
                                FbUserSession fbUserSession2 = c176128Kb2.A07;
                                C24750yX.A0G(fbUserSession2, 0);
                                C193709Ch c193709Ch = new C193709Ch((Context) AbstractC93744aC.A0f(c200129dF.A00, 66026));
                                if (C273418w.A0K(c200129dF.A02)) {
                                    InterfaceC76673fl interfaceC76673fl = c200129dF.A00.A00.A00;
                                    C273418w.A0E(c200129dF.A01).execute(new ART(fbUserSession2, C273318u.A03(interfaceC76673fl, 67720)));
                                    ((NiS) C1C7.A03(interfaceC76673fl, fbUserSession2, 131779)).AlA(Ni3.A00);
                                    C175488Hc c175488Hc = (C175488Hc) C1C7.A03(interfaceC76673fl, fbUserSession2, 67691);
                                    c175488Hc.A0X.add(new AAW(c193709Ch, c175488Hc));
                                    c175488Hc.A06(new C209399xV(C8I5.A0A, C9Y2.A03, AbstractC165607oQ.A0y(new EnumMap(C8I3.class)), null, null));
                                }
                            }
                        }
                    }

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public boolean onSingleTapUp(MotionEvent motionEvent) {
                        C24750yX.A0G(motionEvent, 0);
                        C176128Kb c176128Kb2 = c176128Kb;
                        if (C176128Kb.A0I(motionEvent, c176128Kb2)) {
                            C98E c98e = c176128Kb2.A0f;
                            if (c98e.A07 && (c98e.A04 == 1 || c98e.A04 == 5)) {
                                C273418w c273418w = c176128Kb2.A0E;
                                if (C8JB.A09(AbstractC165627oS.A0h(c273418w))) {
                                    C8JB c8jbA0h = AbstractC165627oS.A0h(c273418w);
                                    if (C8JB.A09(c8jbA0h)) {
                                        C191188zH c191188zHA0l = AbstractC165627oS.A0l(c8jbA0h.A0g);
                                        if (!C191188zH.A04(c191188zHA0l)) {
                                            AbstractC165637oT.A0n().A03(c191188zHA0l.A01, "effects_self_view_tapped");
                                        }
                                        AbstractC272018e.A05(66848);
                                        AbstractC165617oR.A0N(c8jbA0h.A0J).A0A(C0RG.A00);
                                        for (AbstractC200799fs abstractC200799fs : c8jbA0h.A0q) {
                                            if (abstractC200799fs instanceof C9RJ) {
                                                C9RJ c9rj = (C9RJ) abstractC200799fs;
                                                if (c9rj.f693$t == 0) {
                                                    C197389Rl c197389Rl = (C197389Rl) c9rj.A00;
                                                    AbstractC165627oS.A0d(c197389Rl.A06).BpI();
                                                    c197389Rl.A0l = true;
                                                    C197389Rl.A03(c197389Rl);
                                                }
                                            } else {
                                                C1916591g c1916591g = (C1916591g) abstractC200799fs;
                                                if (5 - c1916591g.f623$t == 0) {
                                                    C176158Ke c176158Ke = (C176158Ke) c1916591g.A00;
                                                    AbstractC165627oS.A0d(c176158Ke.A08).BpI();
                                                    c176158Ke.A02 = true;
                                                    C176158Ke.A02(c176158Ke);
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                }
                            }
                        }
                        return false;
                    }
                });
            }
            if (A0S(c176128Kb)) {
                C98E c98e = c176128Kb.A0f;
                if (c98e.A07 && c98e.A04 != 4) {
                    InterfaceC22250AiV interfaceC22250AiV = ((C8QT) AbstractC29061Hl.A04(c176128Kb.A06, c176128Kb.A07, 66451)).A01;
                    Object obj2 = (InterfaceC22321Aji) A0N(c176128Kb);
                    if (interfaceC22250AiV != null && (obj2 instanceof View)) {
                        c176128Kb.A02 = (TGW) interfaceC22250AiV.BKT((View) obj2);
                    }
                }
            }
            C176128Kb.A04(c176128Kb).A7U(c176128Kb.A0i);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            hashSetA0x.add(EnumC175668Hv.A0L);
            AbstractC165617oR.A0M(c176128Kb.A0R).A03(c176128Kb.A0h, hashSetA0x);
            ((InterfaceC89804Gu) C273418w.A0D(c176128Kb.A0B)).A6Q(c176128Kb.A0j);
            C8L5 c8l5 = (C8L5) C273418w.A0D(c176128Kb.A0W);
            C98K c98k = c176128Kb.A0d;
            C24750yX.A0G(c98k, 0);
            c8l5.A00.add(c98k);
            AbstractC165617oR.A0N(c176128Kb.A08).A08(c176128Kb.A0Y);
            C176128Kb.A02(c176128Kb).A6N(c176128Kb.A0a);
            InterfaceC22199AhX interfaceC22199AhX = c176128Kb.A03;
            if (interfaceC22199AhX != null) {
                interfaceC22199AhX.DCK(c176128Kb.A0b);
            }
            C189568wO c189568wO = (C189568wO) C273418w.A0D(c176128Kb.A0M);
            InterfaceC21971AdU interfaceC21971AdU = c176128Kb.A0g;
            C24750yX.A0G(interfaceC21971AdU, 0);
            C189568wO.A00();
            c189568wO.A01.add(interfaceC21971AdU);
            UserKey userKey = c176128Kb.A0f.A06;
            if (userKey != null) {
                C190388xs c190388xs = (C190388xs) c176128Kb.A0k.getValue();
                String str7 = userKey.f3830id;
                C24750yX.A0C(str7);
                c190388xs.A03(c176128Kb.A0Z, str7);
                C1928097t c1928097t = (C1928097t) c176128Kb.A0l.getValue();
                String str8 = userKey.f3830id;
                C24750yX.A0C(str8);
                C98I c98i = c176128Kb.A0c;
                C24750yX.A0G(c98i, 1);
                c1928097t.A00 = c98i;
                c1928097t.A01 = str8;
                ((C190238xc) C273418w.A0D(c1928097t.A03)).A01(c1928097t.A04);
                boolean zA00 = C1928097t.A00(c1928097t);
                c1928097t.A02 = zA00;
                if (zA00) {
                    C176128Kb.A0A(c98i.A00);
                }
            }
            c176128Kb.A0c(new C186618qK(c176128Kb, 26), true);
            C176128Kb.A08(c176128Kb);
            return;
        }
        if (this instanceof C8KY) {
            C8KY c8ky = (C8KY) this;
            C78353kW c78353kW = C78343kV.A03;
            FbUserSession fbUserSession2 = c8ky.A02;
            String str9 = ((FbUserSessionImpl) fbUserSession2).A02;
            int i3 = c8ky.A00;
            if (i3 >= 0) {
                str6 = i3 < 7 ? AbstractC204559nJ.A00[i3] : AbstractC204559nJ.A00[0];
            }
            c78353kW.A05("SelfVideoParticipantPresenter", "onViewTaken (id: %s), renderLocation: %s", str9, str6);
            C49W c49wA0V = AbstractC165617oR.A0V(c8ky.A08);
            AbstractC191298zS abstractC191298zS = c8ky.A0R;
            c49wA0V.A7U(abstractC191298zS);
            if (!C18P.A1Z(c8ky.A0U)) {
                ((C8HR) C273418w.A0D(c8ky.A0I)).A00(c8ky.A0P);
            }
            InterfaceC22287Aj7 interfaceC22287Aj7A0k = AbstractC165627oS.A0k(c8ky.A0G);
            AbstractC190198xY abstractC190198xY = c8ky.A0O;
            interfaceC22287Aj7A0k.A6N(abstractC190198xY);
            AbstractC165627oS.A0h(c8ky.A0C).A0L(c8ky.A0N);
            C8J7 c8j7A0N = AbstractC165617oR.A0N(c8ky.A04);
            AbstractC190188xX abstractC190188xX = c8ky.A0L;
            c8j7A0N.A08(abstractC190188xX);
            C175548Hi c175548Hi = (C175548Hi) C273418w.A0D(c8ky.A0F);
            Object value = c8ky.A0T.getValue();
            C24750yX.A0G(value, 0);
            c175548Hi.A03.add(value);
            boolean zAc7 = C273418w.A0B(c8ky.A0E).Ac7(AbstractC114915ar.A02, false);
            C53465QIp c53465QIp = null;
            if (!zAc7) {
                C273418w.A0G(c8ky.A0D);
                if (C18N.A1X(C1CO.A0A(fbUserSession2), 36325222776854729L)) {
                }
                C8I7 c8i7A0f = AbstractC165627oS.A0f(c8ky.A07);
                AbstractC200789fr abstractC200789fr = c8ky.A0M;
                c8i7A0f.A0B(abstractC200789fr);
                abstractC191298zS.A06(C0RG.A0N, AbstractC165637oT.A0m(c8ky.A08).A09);
                abstractC191298zS.A01();
                if (C18P.A1Z(c8ky.A0U)) {
                    AbstractC200829fv abstractC200829fv = c8ky.A0P;
                    if (abstractC200829fv instanceof C9RN) {
                        C9RN c9rn = (C9RN) abstractC200829fv;
                        if (2 - c9rn.f696$t == 0) {
                            C8KY.A01((C8KY) c9rn.A00);
                        }
                    }
                } else {
                    c8ky.A0c(new C190528y9(c8ky, 13), true);
                }
                abstractC190198xY.A05();
                abstractC190198xY.A02();
                abstractC190198xY.A04();
                abstractC190188xX.A05();
                abstractC1919993c = c8ky.A03;
                if (abstractC1919993c != null) {
                    abstractC1919993c.A00();
                }
                abstractC200789fr.A00(AbstractC165627oS.A0f(c8ky.A07).A03, AbstractC165627oS.A0f(c8ky.A07).A03);
                c8ky.A0c(new C190528y9(c8ky, 14), true);
                return;
            }
            c53465QIp = new C53465QIp(c8ky);
            if (c8ky.A03 == null) {
                c8ky.A03 = new C51731OzY(c53465QIp, c8ky, zAc7);
            }
            C8HU c8huA0O = AbstractC165627oS.A0O(c8ky.A0B);
            AbstractC1919993c abstractC1919993c2 = c8ky.A03;
            if (abstractC1919993c2 == null) {
                throw AnonymousClass001.A0O();
            }
            c8huA0O.A09(abstractC1919993c2);
            C8I7 c8i7A0f2 = AbstractC165627oS.A0f(c8ky.A07);
            AbstractC200789fr abstractC200789fr2 = c8ky.A0M;
            c8i7A0f2.A0B(abstractC200789fr2);
            abstractC191298zS.A06(C0RG.A0N, AbstractC165637oT.A0m(c8ky.A08).A09);
            abstractC191298zS.A01();
            if (C18P.A1Z(c8ky.A0U)) {
            }
            abstractC190198xY.A05();
            abstractC190198xY.A02();
            abstractC190198xY.A04();
            abstractC190188xX.A05();
            abstractC1919993c = c8ky.A03;
            if (abstractC1919993c != null) {
            }
            abstractC200789fr2.A00(AbstractC165627oS.A0f(c8ky.A07).A03, AbstractC165627oS.A0f(c8ky.A07).A03);
            c8ky.A0c(new C190528y9(c8ky, 14), true);
            return;
        }
        if (this instanceof C8KZ) {
            C8KZ c8kz = (C8KZ) this;
            C78353kW c78353kW2 = C78343kV.A03;
            UserKey userKey2 = c8kz.A0J;
            String str10 = userKey2 == null ? StrictModeDI.empty : userKey2.f3830id;
            int i4 = c8kz.A00;
            if (i4 >= 0) {
                str5 = i4 < 7 ? AbstractC204559nJ.A00[i4] : AbstractC204559nJ.A00[0];
            }
            c78353kW2.A05("RemoteVideoParticipantPresenter", "onViewTaken (id: %s), renderLocation: %s", str10, str5);
            c8kz.A0K = ((AbstractC191338zW) c8kz).A00.A01(new C190528y9(c8kz, 12), true);
            C8J7 c8j7A0N2 = AbstractC165617oR.A0N(c8kz.A03);
            AbstractC190188xX abstractC190188xX2 = c8kz.A0D;
            c8j7A0N2.A08(abstractC190188xX2);
            AbstractC165627oS.A0k(c8kz.A07).A6N(c8kz.A0E);
            C8BY c8byA0v = AbstractC165627oS.A0v(c8kz.A04);
            C4I1 c4i1 = c8kz.A0I;
            c8byA0v.A0i(c4i1, null);
            AbstractC165617oR.A0P(c8kz.A09).A02(c8kz.A0F);
            C189568wO c189568wO2 = (C189568wO) C273418w.A0D(c8kz.A08);
            InterfaceC21971AdU interfaceC21971AdU2 = c8kz.A0G;
            C24750yX.A0G(interfaceC21971AdU2, 0);
            C189568wO.A00();
            c189568wO2.A01.add(interfaceC21971AdU2);
            AnonymousClass001.A0x().add(EnumC175668Hv.A0O);
            C208159uR c208159uRA00 = C8KZ.A00(c8kz);
            c208159uRA00.A08 = false;
            C186878ql.A00(c208159uRA00, c8kz);
            abstractC190188xX2.A03();
            c4i1.A07();
            C8KZ.A03(c8kz);
            C8KZ.A02(c8kz);
            return;
        }
        if (!(this instanceof C8Kq)) {
            if (this instanceof C176158Ke) {
                C176158Ke c176158Ke = (C176158Ke) this;
                C24750yX.A0G(interfaceC21975AdY, 0);
                Object systemService = c176158Ke.A04.getSystemService("vibrator");
                C24750yX.A0K(systemService, C18M.A00(13));
                c176158Ke.A00 = (Vibrator) systemService;
                C176158Ke.A00(c176158Ke).A09(c176158Ke.A06);
                AbstractC165627oS.A0h(c176158Ke.A0G).A0L(c176158Ke.A0P);
                AbstractC165617oR.A0N(c176158Ke.A07).A08(c176158Ke.A0N);
                AbstractC165627oS.A0d(c176158Ke.A08).A6M(c176158Ke.A0M);
                AbstractC165627oS.A0k(c176158Ke.A0J).A6N(c176158Ke.A0Q);
                AbstractC165627oS.A0g(c176158Ke.A0B).A05(c176158Ke.A0O);
                C175548Hi c175548Hi2 = (C175548Hi) C273418w.A0D(c176158Ke.A0I);
                Object value2 = c176158Ke.A0S.getValue();
                C24750yX.A0G(value2, 0);
                c175548Hi2.A03.add(value2);
                C80113nm c80113nm = ((AbstractC191338zW) c176158Ke).A00;
                c176158Ke.A01 = c80113nm.A01(new C186618qK(c176158Ke, 17), false);
                if (C8r5.A00(c80113nm)) {
                    C176158Ke.A03(c176158Ke, true);
                }
                C176158Ke.A02(c176158Ke);
                return;
            }
            if (this instanceof C176218Ko) {
                C176218Ko c176218Ko = (C176218Ko) this;
                C24750yX.A0G(interfaceC21975AdY, 0);
                C176218Ko.A00(c176218Ko).A6M(c176218Ko.A07);
                C176218Ko.A01(c176218Ko);
                return;
            }
            if (this instanceof C176168Kf) {
                C176168Kf c176168Kf = (C176168Kf) this;
                Object obj3 = (InterfaceC22307AjU) interfaceC21975AdY;
                C24750yX.A0G(obj3, 0);
                AbstractC191428zf abstractC191428zf = (AbstractC191428zf) C273418w.A0D(c176168Kf.A07);
                InterfaceC21961AdK interfaceC21961AdK = c176168Kf.A0J;
                C24750yX.A0G(interfaceC21961AdK, 0);
                abstractC191428zf.A01.add(interfaceC21961AdK);
                interfaceC21961AdK.CD7();
                C8J7 c8j7A02 = C176168Kf.A02(c176168Kf);
                AbstractC190188xX abstractC190188xX3 = c176168Kf.A0K;
                c8j7A02.A08(abstractC190188xX3);
                C176168Kf.A00(c176168Kf).A6M(c176168Kf.A0I);
                C189598wT c189598wT = (C189598wT) C273418w.A0D(c176168Kf.A04);
                InterfaceC21964AdN interfaceC21964AdN = c176168Kf.A0L;
                c189598wT.A01(interfaceC21964AdN);
                C8HT c8htA0O2 = AbstractC165617oR.A0O(c176168Kf.A0F);
                AbstractC201249gl abstractC201249gl2 = c176168Kf.A0O;
                C24750yX.A0G(abstractC201249gl2, 0);
                c8htA0O2.A09.add(abstractC201249gl2);
                C8JB c8jbA0h = AbstractC165627oS.A0h(c176168Kf.A06);
                AbstractC200799fs abstractC200799fs = c176168Kf.A0M;
                c8jbA0h.A0L(abstractC200799fs);
                ((InterfaceC89804Gu) C273418w.A0D(c176168Kf.A0C)).A6Q(c176168Kf.A0T);
                C0M4 c0m42 = c176168Kf.A0D.A00;
                ((C49W) c0m42.get()).A7U(c176168Kf.A0S);
                AbstractC165617oR.A0M(c176168Kf.A02).A03(c176168Kf.A0H, C18170lm.A00);
                AbstractC165627oS.A0j(c176168Kf.A0G).A0C(c176168Kf.A0N);
                C189808wr c189808wr = (C189808wr) C273418w.A0D(c176168Kf.A0A);
                InterfaceC22110Afs interfaceC22110Afs = c176168Kf.A0Q;
                c189808wr.A01(interfaceC22110Afs);
                AbstractC165627oS.A0k(c176168Kf.A09).A6N(c176168Kf.A0P);
                AbstractC165637oT.A0l(c176168Kf.A03).A5L(c176168Kf.A0R);
                abstractC190188xX3.A05();
                abstractC190188xX3.A01();
                interfaceC21964AdN.Bsc();
                abstractC200799fs.A00();
                interfaceC22110Afs.CUG();
                abstractC201249gl2.A00();
                if (AbstractC165627oS.A0u(c0m42).A0Q) {
                    c176168Kf.A0f(0, "none", 0);
                } else {
                    c176168Kf.A0f(3, "none", 0);
                }
                c176168Kf.A0a(C176168Kf.A01(c176168Kf, Boolean.valueOf(AbstractC93734aB.A0B((View) obj3).getResources().getBoolean(R.bool._name_removed__res_0x7f050006)), null));
                return;
            }
            if (this instanceof C176178Kg) {
                C176178Kg c176178Kg = (C176178Kg) this;
                C24750yX.A0G(interfaceC21975AdY, 0);
                AbstractC165617oR.A0N(c176178Kg.A03).A08(c176178Kg.A0S);
                AbstractC165627oS.A0d(c176178Kg.A04).A6M(c176178Kg.A0R);
                C175338Gh c175338Gh = (C175338Gh) C273418w.A0D(c176178Kg.A0A);
                InterfaceC21965AdO interfaceC21965AdO = c176178Kg.A0U;
                C24750yX.A0G(interfaceC21965AdO, 0);
                c175338Gh.A03.add(interfaceC21965AdO);
                AbstractC165617oR.A0V(c176178Kg.A09).A7U(c176178Kg.A0Y);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                c176178Kg.A00 = ((AbstractC191338zW) c176178Kg).A00.A01(new C186668qQ(27, interfaceC90164IoA08, c176178Kg), true);
                if (!C18N.A1X(interfaceC90164IoA08, 36323895631958869L)) {
                    AbstractC165617oR.A0M(c176178Kg.A05).A03(c176178Kg.A0Q, C18170lm.A00);
                }
                if (C174148Bf.A00(c176178Kg.A0M)) {
                    C9U0 c9u0 = (C9U0) C273318u.A05(c176178Kg.A01, 66759);
                    if (c9u0 != null) {
                        InterfaceC22017AeF interfaceC22017AeF = c176178Kg.A0X;
                        C24750yX.A0G(interfaceC22017AeF, 0);
                        c9u0.A02.A00.A5L(interfaceC22017AeF);
                    }
                } else {
                    AbstractC165637oT.A0l(c176178Kg.A07).A5L(c176178Kg.A0X);
                }
                AbstractC165627oS.A0f(c176178Kg.A06).A0B(c176178Kg.A0T);
                AbstractC165627oS.A0j(c176178Kg.A0N).A0C(c176178Kg.A0V);
                AbstractC165617oR.A0P(c176178Kg.A0H).A02(c176178Kg.A0W);
                AbstractC165627oS.A0v(c176178Kg.A07).A0i(c176178Kg.A0Z, null);
                C175548Hi c175548Hi3 = (C175548Hi) C273418w.A0D(c176178Kg.A0G);
                Object value3 = c176178Kg.A0e.getValue();
                C24750yX.A0G(value3, 0);
                c175548Hi3.A03.add(value3);
                C95764e4 c95764e4 = (C95764e4) C273418w.A0D(c176178Kg.A0P);
                if (c95764e4 != null && (c51176OlbA00 = c95764e4.A00()) != null && c51176OlbA00.A07() && c51176OlbA00.A06() && (iHeraHostA02 = c51176OlbA00.A02()) != null && (callManager = iHeraHostA02.getCallManager()) != null) {
                    callManager.addCameraStateEventListener((IHeraCallEngineStateListener.ICameraStateListener) c176178Kg.A0f.getValue());
                }
                C176178Kg.A01(c176178Kg);
                return;
            }
            if (this instanceof C176188Kh) {
                C176188Kh c176188Kh = (C176188Kh) this;
                C0M4 c0m43 = c176188Kh.A05.A00;
                C40561pr c40561pr2 = (C40561pr) c0m43.get();
                C188478uY c188478uY2 = c176188Kh.A07;
                c40561pr2.A03(c188478uY2, C18N.A13(EnumC175668Hv.A0H));
                c188478uY2.CFc(AbstractC165627oS.A0s(c0m43));
                return;
            }
            if (this instanceof C8Ki) {
                C8Ki c8Ki = (C8Ki) this;
                AbstractC165617oR.A0M(c8Ki.A0E).A03(c8Ki.A0K, AbstractC23750vr.A07(EnumC175668Hv.A0G, EnumC175668Hv.A08, EnumC175668Hv.A0A, EnumC175668Hv.A02, EnumC175668Hv.A03, EnumC175668Hv.A0H, EnumC175668Hv.A0L, EnumC175668Hv.A0D, EnumC175668Hv.A0C));
                C189568wO c189568wO3 = (C189568wO) C273418w.A0D(c8Ki.A0A);
                InterfaceC21971AdU interfaceC21971AdU3 = c8Ki.A0J;
                C24750yX.A0G(interfaceC21971AdU3, 0);
                C189568wO.A00();
                c189568wO3.A01.add(interfaceC21971AdU3);
                C8Ki.A01(c8Ki).A6N(c8Ki.A0I);
                AbstractC165627oS.A0d(c8Ki.A03).A6M(c8Ki.A0H);
                c8Ki.A01 = ((AbstractC191338zW) c8Ki).A00.A01(new C186618qK(c8Ki, 19), true);
                return;
            }
            if (this instanceof C176228Kp) {
                C176228Kp c176228Kp = (C176228Kp) this;
                C24750yX.A0G(interfaceC21975AdY, 0);
                ((C91Z) AbstractC29061Hl.A04(c176228Kp.A00, c176228Kp.A01, 66501)).A02(c176228Kp.A02);
                return;
            }
            if (this instanceof C176148Kd) {
                C176148Kd c176148Kd = (C176148Kd) this;
                C24750yX.A0G(interfaceC21975AdY, 0);
                if (C18N.A1X(c176148Kd.A0B, 36326176259595235L)) {
                    AbstractC165627oS.A0h(c176148Kd.A07).A0L(c176148Kd.A0A);
                }
                c176148Kd.A0c(new C186618qK(c176148Kd, 18), true);
                C80113nm c80113nm2 = ((AbstractC191338zW) c176148Kd).A00;
                AbstractC186988qx abstractC186988qx = AbstractC165607oQ.A0u(c80113nm2).A00;
                if (abstractC186988qx != null && (callModelA01 = C8QN.A01(abstractC186988qx)) != null && callModelA01.inviteRequestedVideo && C8r5.A00(c80113nm2) && !(AbstractC189448wA.A00(AbstractC165607oQ.A0u(c80113nm2)) instanceof C197679Ty)) {
                    ((C8GQ) C273418w.A0D(c176148Kd.A05)).A04("powder_room", false);
                }
                C191188zH.A03(AbstractC165627oS.A0l(c176148Kd.A09), "CALL_UI", "SHOW_INCOMING_CALL", null);
                return;
            }
            if (this instanceof C176238Kr) {
                C176238Kr c176238Kr = (C176238Kr) this;
                boolean z2 = false;
                c176238Kr.A02 = c176238Kr.A0H.A02(new C186588qH(c176238Kr, 0), false);
                ((C40591pv) C273418w.A0D(c176238Kr.A0A)).A01(c176238Kr.A0J);
                AbstractC165617oR.A0P(c176238Kr.A08).A02(c176238Kr.A0F);
                C0M4 c0m44 = c176238Kr.A05.A00;
                ((C40561pr) c0m44.get()).A03(c176238Kr.A0I, C18170lm.A00);
                ((C8LI) C273418w.A0D(c176238Kr.A0B)).A02(c176238Kr.A0G);
                State state = (State) AbstractC186988qx.A04(State.CONVERTER, AbstractC165627oS.A0s(c0m44));
                c176238Kr.A00 = state != null ? state.callState : 0;
                CallModel callModelA00 = AbstractC186988qx.A00(c0m44);
                c176238Kr.A01 = callModelA00 != null ? callModelA00.inCallState : 0;
                if (callModelA00 != null && (C8R2.A0K(callModelA00) || callModelA00.inviteRequestedVideo)) {
                    z2 = true;
                }
                c176238Kr.A03 = z2;
                if (((AnonymousClass463) C273418w.A0D(c176238Kr.A09)).A0M(c176238Kr.A04)) {
                    AbstractC165627oS.A0j(c176238Kr.A0D).A0C(c176238Kr.A0E);
                }
                c176238Kr.A0b();
                return;
            }
            if (this instanceof C8HP) {
                C8HP c8hp = (C8HP) this;
                C24750yX.A0G(interfaceC21975AdY, 0);
                C191188zH.A03((C191188zH) ((InterfaceC22288Aj8) c8hp.A01.get()), "CALL_UI", "SHOW_IN_CALL", null);
                C8J7 c8j7A0N3 = AbstractC165617oR.A0N(c8hp.A03);
                AbstractC190188xX abstractC190188xX4 = c8hp.A0D;
                c8j7A0N3.A08(abstractC190188xX4);
                AbstractC165627oS.A0d(c8hp.A04).A6M(c8hp.A0B);
                C273418w.A0B(c8hp.A0A).CmX(c8hp.A0E, C8KF.A00);
                AbstractC191428zf abstractC191428zf2 = (AbstractC191428zf) c8hp.A02.get();
                InterfaceC21961AdK interfaceC21961AdK2 = c8hp.A0C;
                C24750yX.A0G(interfaceC21961AdK2, 0);
                abstractC191428zf2.A01.add(interfaceC21961AdK2);
                interfaceC21961AdK2.CD7();
                abstractC190188xX4.A02();
                interfaceC21961AdK2.CD7();
                return;
            }
            if (this instanceof C8GH) {
                C8GH c8gh = (C8GH) this;
                C62082rd c62082rd = (C62082rd) interfaceC21975AdY;
                C24750yX.A0G(c62082rd, 0);
                C8GH.A02(c8gh).A7U(c8gh.A0n);
                C0M4 c0m45 = c8gh.A0E.A00;
                ((C8BY) c0m45.get()).A0i(c8gh.A0o, null);
                ((C8BY) c0m45.get()).A0i(c8gh.A0p, null);
                C8HQ c8hq = (C8HQ) C273418w.A0D(c8gh.A0S);
                String str11 = ((AbstractC191338zW) c8gh).A01;
                int i5 = c8hq.A01;
                boolean zA1T = C18O.A1T(i5);
                c8hq.A01 = i5 + 1;
                if (!zA1T) {
                    AbstractC165627oS.A0d(c8hq.A0L).A6M(c8hq.A0W);
                    AbstractC165617oR.A0P(c8hq.A0U).A02(c8hq.A0Y);
                    C8HT c8htA0O3 = AbstractC165617oR.A0O(c8hq.A0T);
                    C1916491f c1916491f = c8hq.A0X;
                    C24750yX.A0G(c1916491f, 0);
                    c8htA0O3.A09.add(c1916491f);
                    AbstractC165627oS.A0O(c8hq.A0P).A09(c8hq.A0K);
                    ((C4N0) C273418w.A0D(c8hq.A0M)).A03(c8hq);
                    C80113nm c80113nmA01 = AbstractC79973nY.A01(null, str11, false);
                    c8hq.A08 = c80113nmA01;
                    if (c80113nmA01 != null) {
                        c80113nmA01.A01(new C186618qK(c8hq, 20), false);
                    }
                    c8hq.A05(null);
                    C8HQ.A01(c8hq);
                }
                C175678Hw c175678Hw = (C175678Hw) C273418w.A0D(c8gh.A0J);
                FbUserSession fbUserSession3 = c8gh.A06;
                C24750yX.A0G(fbUserSession3, 0);
                if (c175678Hw.A00 == 0) {
                    c175678Hw.A01 = fbUserSession3;
                    InterfaceC76673fl interfaceC76673fl = c175678Hw.A0A.A00.A00;
                    c175678Hw.A07 = (C49W) C1C7.A03(interfaceC76673fl, fbUserSession3, 65713);
                    c175678Hw.A06 = (InterfaceC89804Gu) C1C7.A03(interfaceC76673fl, fbUserSession3, 65714);
                    c175678Hw.A05 = (C40561pr) C1C7.A03(interfaceC76673fl, fbUserSession3, 68177);
                    c175678Hw.A02 = (C175488Hc) C1C7.A03(interfaceC76673fl, fbUserSession3, 67691);
                    c175678Hw.A03 = (C8HU) C1C7.A03(interfaceC76673fl, fbUserSession3, 66018);
                    c175678Hw.A04 = (C8I0) C1C7.A03(interfaceC76673fl, fbUserSession3, 114751);
                    C49W c49w = c175678Hw.A07;
                    if (c49w == null) {
                        str3 = "callState";
                    } else {
                        c49w.A7U(c175678Hw.A0F);
                        C8HU c8hu = c175678Hw.A03;
                        if (c8hu == null) {
                            str3 = "effectSharedState";
                        } else {
                            c8hu.A09(c175678Hw.A09);
                            InterfaceC89804Gu interfaceC89804Gu = c175678Hw.A06;
                            if (interfaceC89804Gu == null) {
                                str3 = "rtcCallParticipantsStateReader";
                            } else {
                                interfaceC89804Gu.A6Q(c175678Hw.A0G);
                                C175488Hc c175488Hc = c175678Hw.A02;
                                if (c175488Hc == null) {
                                    str3 = "videoExpressionLoader";
                                } else {
                                    C175688Hx c175688Hx = c175678Hw.A0E;
                                    C24750yX.A0G(c175688Hx, 0);
                                    ((C8I1) C273418w.A0D(c175488Hc.A0S)).A02.add(c175688Hx);
                                }
                            }
                        }
                    }
                }
                c175678Hw.A00++;
                C8I4 c8i4 = (C8I4) C273418w.A0D(c8gh.A0K);
                if (c8i4.A00 == 0) {
                    ((C49W) AbstractC93754aD.A0m(c8i4.A01, fbUserSession3, 65713)).A7U(c8i4.A05);
                    c8i4.A03(fbUserSession3, C8I5.A05);
                }
                c8i4.A00++;
                C8I6 c8i6 = (C8I6) C273418w.A0D(c8gh.A0a);
                C8GJ c8gj = c8gh.A0l;
                C24750yX.A0G(c8gj, 0);
                c8i6.A01.add(c8gj);
                C8GH.A00(c8gh).A0A = AbstractC93734aB.A1C(c62082rd.requireContext());
                C8GH.A00(c8gh).A6M(c8gh.A0g);
                C8N9 c8n9 = (C8N9) C273418w.A0D(c8gh.A0D);
                C8GO c8go = c8gh.A0m;
                C24750yX.A0G(c8go, 0);
                c8n9.A02.add(c8go);
                Activity activityA1Q = c62082rd.A1Q();
                if (activityA1Q != 0) {
                    C8IB c8ib = (C8IB) AbstractC165627oS.A0f(c8gh.A0B).A0R.getValue();
                    c8ib.A02 = AbstractC93734aB.A1C(activityA1Q);
                    EffectItem effectItem = c8ib.A00;
                    if (effectItem != null) {
                        C8IB.A03(effectItem, c8ib);
                        c8ib.A00 = null;
                    }
                    C0M4 c0m46 = c8gh.A0X.A00;
                    C8HT c8ht = (C8HT) c0m46.get();
                    if (!((C8ID) AbstractC272018e.A05(68186)).A00(c8ht.A03)) {
                        c8ht.A00 = activityA1Q;
                        C0M4 c0m47 = c8ht.A05.A00;
                        C8Q7 c8q7 = (C8Q7) c0m47.get();
                        AbstractC165617oR.A0M(c8q7.A0B).A03(c8q7.A0D, C18170lm.A00);
                        AbstractC165617oR.A0V(c8q7.A0C).A7U(c8q7.A0F);
                        C0M4 c0m48 = c8ht.A04.A00;
                        ((C8QA) c0m48.get()).A03();
                        ((C8Q7) c0m47.get()).A01(c8ht.A08);
                        ((C8QA) c0m48.get()).A05(c8ht.A07);
                        if ((activityA1Q instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) activityA1Q) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                            lifecycle.addObserver(c8ht);
                        }
                    }
                    C8HT c8ht2 = (C8HT) c0m46.get();
                    AbstractC201249gl abstractC201249gl3 = c8gh.A0h;
                    C24750yX.A0G(abstractC201249gl3, 0);
                    c8ht2.A09.add(abstractC201249gl3);
                    C8IO c8io = (C8IO) c8gh.A0q.getValue();
                    C8GK c8gk = c8gh.A0i;
                    C24750yX.A0G(c8gk, 1);
                    C175798Ik c175798Ik = new C175798Ik(C8IQ.A00.A00(activityA1Q));
                    c8io.A01 = c175798Ik;
                    c8io.A00 = activityA1Q;
                    c175798Ik.A00(activityA1Q, c8io.A03, C273418w.A0E(c8io.A06));
                    c8io.A02 = c8gk;
                    AbstractC165617oR.A0P(c8io.A05).A02(c8io.A07);
                }
                C8GH.A03(c62082rd.requireContext(), c8gh);
                C273418w.A0G(((C123985sb) C273418w.A0D(c8gh.A0A)).A01);
                if (C123995sc.A00()) {
                    ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36313901243309987L);
                }
                C03G c03g = new C03G();
                c03g.element = c8gh.A0c(new C186668qQ(28, c03g, c8gh), false);
                C03G c03g2 = new C03G();
                c03g2.element = c8gh.A0c(new C186668qQ(29, c03g2, c8gh), true);
                return;
            }
            if (this instanceof C197329Rf) {
                C197329Rf c197329Rf = (C197329Rf) this;
                if (A5t.A01) {
                    A5t.A00.markerStart(454302975);
                }
                A5t.A00("VOICEMAIL_FLOW_START");
                A5t.A01("IS_BIZ_CALLING", String.valueOf(((C8GN) C273418w.A0D(c197329Rf.A07)).A03()));
                C191188zH.A03(AbstractC165627oS.A0l(c197329Rf.A08), "CALL_UI", "SHOW_REDIAL", null);
                AbstractC186988qx abstractC186988qxA0k2 = AbstractC165637oT.A0k(c197329Rf.A09);
                CallModel callModelA012 = AbstractC186988qx.A01(abstractC186988qxA0k2);
                if (callModelA012 != null && (endedModel = (EndedModel) AbstractC186988qx.A04(EndedModel.CONVERTER, abstractC186988qxA0k2)) != null) {
                    boolean zA0K = C8R2.A0K(callModelA012);
                    C8GN c8gn = (C8GN) C273418w.A0D(c197329Rf.A07);
                    C80113nm c80113nm3 = ((AbstractC191338zW) c197329Rf).A00;
                    if (c8gn.A04(AbstractC165607oQ.A0u(c80113nm3))) {
                        num = C0RG.A01;
                    } else {
                        Object objA00 = AbstractC165607oQ.A0u(c80113nm3).A00(AbstractC191478zr.class);
                        if (!(objA00 instanceof C185368ng) || (c185368ng = (C185368ng) objA00) == null) {
                            num = C0RG.A00;
                        } else {
                            ThreadKey threadKey = c185368ng.A00.A0i;
                            if (!threadKey.A1C()) {
                                c197329Rf.A0A = threadKey;
                                int i6 = endedModel.reason;
                                if (((C8GN) C273418w.A0D(c197329Rf.A07)).A05(AbstractC165607oQ.A0u(c80113nm3))) {
                                    AbstractC64482w2 abstractC64482w2 = (AbstractC64482w2) C273418w.A0D(c197329Rf.A03);
                                    String strValueOf = String.valueOf(i6);
                                    String strA00 = AbstractC202399it.A00(zA0K ? C0RG.A01 : C0RG.A00);
                                    C62112rg c62112rgA0A = C18O.A0A(abstractC64482w2.A03(), C18M.A00(AppLinksTransportProvider.DATAX_OUTGOING_MTU));
                                    if (c62112rgA0A.isSampled()) {
                                        if (strValueOf != null) {
                                            AbstractC93734aB.A1M(c62112rgA0A, strValueOf);
                                        }
                                        c62112rgA0A.A7f(C18M.A00(2086), strA00);
                                        c62112rgA0A.Beo();
                                    }
                                    num = C18N.A1X(C187038r2.A00(), 36326610051357869L) ? C0RG.A0N : C0RG.A0C;
                                }
                            }
                        }
                    }
                    String strA0k = AbstractC93744aC.A0k(c197329Rf.A01.getResources(), callModelA012.initialDirection == 0 ? 2132035414 : 2132035418);
                    ArrayList arrayList = callModelA012.remoteParticipants;
                    boolean zA1O = AnonymousClass001.A1O(callModelA012.initialDirection);
                    int size = arrayList.size();
                    boolean z3 = false;
                    if (((C8GN) C273418w.A0D(c197329Rf.A07)).A03()) {
                        z = size <= 2;
                        z3 = true;
                        if (z3) {
                            if (arrayList.isEmpty()) {
                                str4 = null;
                            } else {
                                str4 = ((CallParticipant) arrayList.get(0)).userProfile.firstName;
                                if (str4 == null) {
                                    str4 = ((CallParticipant) arrayList.get(0)).userProfile.name;
                                }
                            }
                            int i7 = endedModel.reason;
                            if (i7 == 0) {
                                i = 2132035460;
                                string = str4 != null ? c197329Rf.A01.getResources().getString(i) : AbstractC93744aC.A0l(c197329Rf.A01.getResources(), str4, i);
                            } else if (i7 != 8) {
                                if (i7 != 13 && i7 != 17) {
                                    if (i7 != 2) {
                                        if (i7 != 3) {
                                            if (i7 == 10 && C18N.A1X(C1CO.A03(), 72342131326656797L)) {
                                                i = 2132035498;
                                            } else if (str4 != null) {
                                                i = 2132035421;
                                                if (zA1O) {
                                                    i = 2132035500;
                                                }
                                            } else {
                                                i = 2132035423;
                                                if (zA1O) {
                                                    i = 2132035499;
                                                }
                                            }
                                        }
                                        if (str4 != null) {
                                        }
                                    } else {
                                        i = 2132035462;
                                        if (str4 != null) {
                                            i = 2132035461;
                                        }
                                    }
                                }
                            } else if (str4 != null) {
                                i = 2132035420;
                                if (zA1O) {
                                    i = 2132035416;
                                }
                            } else {
                                i = 2132035422;
                                if (zA1O) {
                                    i = 2132035417;
                                }
                            }
                        } else {
                            if (endedModel.reason == 10 && C18N.A1X(C1CO.A03(), 72342131326656797L)) {
                                resources = c197329Rf.A01.getResources();
                                i2 = 2132035498;
                            } else {
                                resources = c197329Rf.A01.getResources();
                                i2 = 2132035502;
                            }
                            string = resources.getString(i2);
                        }
                        C24750yX.A0C(string);
                        C24750yX.A0G(num, 4);
                        C9I5 c9i5 = new C9I5();
                        c9i5.A02 = string;
                        c9i5.A01 = strA0k;
                        c9i5.A03 = zA0K;
                        c9i5.A00 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c197329Rf.A0a(c9i5);
                    }
                    if (size > 1 && !z) {
                        z3 = true;
                    }
                    if (z3) {
                    }
                    C24750yX.A0C(string);
                    C24750yX.A0G(num, 4);
                    C9I5 c9i52 = new C9I5();
                    c9i52.A02 = string;
                    c9i52.A01 = strA0k;
                    c9i52.A03 = zA0K;
                    c9i52.A00 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c197329Rf.A0a(c9i52);
                }
                CallApi callApi = (CallApi) C273418w.A0D(c197329Rf.A04);
                if (callApi != null) {
                    callApi.removeWhenEnded();
                    return;
                }
                return;
            }
            if (!(this instanceof C1921193q)) {
                if (this instanceof AnonymousClass984) {
                    AnonymousClass984 anonymousClass984 = (AnonymousClass984) this;
                    AbstractC165617oR.A0M(anonymousClass984.A04).A03(anonymousClass984.A08, AbstractC23750vr.A07(EnumC175668Hv.A02, EnumC175668Hv.A03));
                    if (AnonymousClass984.A01(anonymousClass984.A00, anonymousClass984)) {
                        EnumC78313kS enumC78313kS = EnumC78313kS.A0y;
                        String str12 = ((AbstractC191338zW) anonymousClass984).A01;
                        CallModel callModelA0i = AbstractC165637oT.A0i(((AbstractC191338zW) anonymousClass984).A00);
                        AbstractC78323kT.A00(enumC78313kS, null, str12, callModelA0i != null ? callModelA0i.sharedCallId : null, C05A.A0E());
                    }
                    if (C18N.A1X(C1CO.A03(), 72341890808881031L)) {
                        anonymousClass984.A0c(new C22819AsD(anonymousClass984, 18), true);
                    } else {
                        ((AbstractC191338zW) anonymousClass984).A00.A01(new C22819AsD(anonymousClass984, 19), true);
                    }
                    AnonymousClass984.A00(anonymousClass984);
                    return;
                }
                if (this instanceof C197359Ri) {
                    C197359Ri c197359Ri = (C197359Ri) this;
                    C24750yX.A0G(interfaceC21975AdY, 0);
                    FbUserSession fbUserSession4 = c197359Ri.A01;
                    Context context = c197359Ri.A00;
                    ((InterfaceC22289Aj9) AbstractC29061Hl.A04(context, fbUserSession4, 68165)).A6M(c197359Ri.A0A);
                    C8II c8ii = (C8II) AbstractC29061Hl.A04(context, fbUserSession4, 65974);
                    C208719vt c208719vt = c197359Ri.A09;
                    if (c208719vt != null) {
                        c8ii.A0I.add(c208719vt);
                    }
                    if (c8ii.A0J.isEmpty()) {
                        c8ii.A05(CLC.A04);
                    }
                    ((C8QA) AbstractC29061Hl.A04(context, fbUserSession4, 67469)).A05(c197359Ri.A0B);
                    C22709Aq9 c22709Aq9 = (C22709Aq9) AbstractC29061Hl.A06(fbUserSession4, 69040);
                    E7W e7w = c197359Ri.A08;
                    if (e7w != null) {
                        c22709Aq9.A09.add(e7w);
                    }
                    C8IH c8ih = (C8IH) AbstractC29061Hl.A04(context, fbUserSession4, 66482);
                    InterfaceC21967AdQ interfaceC21967AdQ = c197359Ri.A0C;
                    if (interfaceC21967AdQ != null) {
                        c8ih.A04.add(interfaceC21967AdQ);
                    }
                    c197359Ri.A0c(new C22819AsD(c197359Ri, 2), true);
                    C197359Ri.A00(fbUserSession4, c197359Ri);
                    return;
                }
                if (this instanceof C197319Re) {
                    C197319Re c197319Re = (C197319Re) this;
                    C24750yX.A0G(interfaceC21975AdY, 0);
                    if (A0T(c197319Re)) {
                        SafetyWarningInterstitialViewState safetyWarningInterstitialViewState = (SafetyWarningInterstitialViewState) A0O(c197319Re);
                        c208109uK = new C208109uK();
                        c208109uK.A07 = AnonymousClass001.A0x();
                        C2N6.A06(safetyWarningInterstitialViewState);
                        if (safetyWarningInterstitialViewState == null) {
                            throw AnonymousClass001.A0R("getAcceptIcon");
                        }
                        c208109uK.A00 = safetyWarningInterstitialViewState.A00;
                        c208109uK.A03 = safetyWarningInterstitialViewState.A03;
                        c208109uK.A04 = safetyWarningInterstitialViewState.A04;
                        c208109uK.A01 = safetyWarningInterstitialViewState.A01;
                        c208109uK.A05 = safetyWarningInterstitialViewState.A05;
                        c208109uK.A06 = safetyWarningInterstitialViewState.A06;
                        c208109uK.A02 = safetyWarningInterstitialViewState.A02;
                        c208109uK.A07 = C18N.A0y(safetyWarningInterstitialViewState.A07);
                    } else {
                        c208109uK = new C208109uK();
                    }
                    C8JU c8ju = (C8JU) C273418w.A0D(((C208239uc) C273418w.A0D(c197319Re.A07)).A04);
                    int iIntValue = c8ju.A01.intValue();
                    if (iIntValue == 0) {
                        map = c8ju.A0A;
                    } else if (iIntValue != 1) {
                        immutableMapCopyOf = RegularImmutableMap.A03;
                        C24750yX.A0C(immutableMapCopyOf);
                        c208109uK.A02 = C18N.A0d(immutableMapCopyOf.keySet());
                        str2 = ((C208239uc) C273418w.A0D(c197319Re.A07)).A0C;
                        if (str2 == null) {
                            c208109uK.A04 = str2;
                            String str13 = ((C208239uc) C273418w.A0D(c197319Re.A07)).A0E;
                            if (str13 != null) {
                                c208109uK.A06 = str13;
                                String str14 = ((C208239uc) C273418w.A0D(c197319Re.A07)).A0A;
                                if (str14 != null) {
                                    c208109uK.A03 = str14;
                                    String str15 = ((C208239uc) C273418w.A0D(c197319Re.A07)).A0D;
                                    if (str15 != null) {
                                        c208109uK.A05 = str15;
                                        c208109uK.A00 = ((C208239uc) C273418w.A0D(c197319Re.A07)).A0F ? EnumC34141dR.A0i : EnumC34141dR.A2h;
                                        if (!c208109uK.A07.contains("acceptIcon")) {
                                            HashSet hashSetA0y = C18N.A0y(c208109uK.A07);
                                            c208109uK.A07 = hashSetA0y;
                                            hashSetA0y.add("acceptIcon");
                                        }
                                        C273418w.A0G(c197319Re.A07);
                                        c208109uK.A01 = EnumC34141dR.A14;
                                        if (!c208109uK.A07.contains("rejectIcon")) {
                                            HashSet hashSetA0y2 = C18N.A0y(c208109uK.A07);
                                            c208109uK.A07 = hashSetA0y2;
                                            hashSetA0y2.add("rejectIcon");
                                        }
                                        SafetyWarningInterstitialViewState safetyWarningInterstitialViewState2 = new SafetyWarningInterstitialViewState();
                                        safetyWarningInterstitialViewState2.A00 = c208109uK.A00;
                                        String str16 = c208109uK.A03;
                                        C2N6.A07(str16, "acceptText");
                                        safetyWarningInterstitialViewState2.A03 = str16;
                                        String str17 = c208109uK.A04;
                                        C2N6.A07(str17, "primaryText");
                                        safetyWarningInterstitialViewState2.A04 = str17;
                                        safetyWarningInterstitialViewState2.A01 = c208109uK.A01;
                                        String str18 = c208109uK.A05;
                                        C2N6.A07(str18, "rejectText");
                                        safetyWarningInterstitialViewState2.A05 = str18;
                                        String str19 = c208109uK.A06;
                                        C2N6.A07(str19, "secondaryText");
                                        safetyWarningInterstitialViewState2.A06 = str19;
                                        ImmutableList immutableList = c208109uK.A02;
                                        C2N6.A07(immutableList, "userKeys");
                                        safetyWarningInterstitialViewState2.A02 = immutableList;
                                        safetyWarningInterstitialViewState2.A07 = Collections.unmodifiableSet(c208109uK.A07);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c197319Re.A0a(safetyWarningInterstitialViewState2);
                                        ThreadKey threadKey2 = AbstractC165637oT.A0m(c197319Re.A05).A05;
                                        if (((C8JU) C273418w.A0D(c197319Re.A08)).A01 == C0RG.A01 && threadKey2 != null) {
                                            GSk.A05(AbstractC165637oT.A0m(c197319Re.A05).A0S ? FOX.A0U : FOX.A0V, c197319Re.A01, threadKey2, (GSk) C273418w.A0D(c197319Re.A04));
                                            return;
                                        } else {
                                            C191188zH c191188zHA0l = AbstractC165627oS.A0l(c197319Re.A06);
                                            c8p4A0n = AbstractC165637oT.A0n();
                                            fbUserSession = c191188zHA0l.A01;
                                            str = "SAFETY_WARNING_INTERSTITIAL_SHOWN";
                                        }
                                    } else {
                                        str3 = "rejectText";
                                    }
                                } else {
                                    str3 = "acceptText";
                                }
                            } else {
                                str3 = "secondaryText";
                            }
                        } else {
                            str3 = "primaryText";
                        }
                    } else {
                        map = c8ju.A0B;
                    }
                    immutableMapCopyOf = ImmutableMap.copyOf(map);
                    C24750yX.A0C(immutableMapCopyOf);
                    c208109uK.A02 = C18N.A0d(immutableMapCopyOf.keySet());
                    str2 = ((C208239uc) C273418w.A0D(c197319Re.A07)).A0C;
                    if (str2 == null) {
                    }
                } else {
                    if (this instanceof C176208Kl) {
                        C176208Kl c176208Kl = (C176208Kl) this;
                        C24750yX.A0G(interfaceC21975AdY, 0);
                        C8JB c8jbA0h2 = AbstractC165627oS.A0h(c176208Kl.A02);
                        AbstractC200799fs abstractC200799fs2 = c176208Kl.A03;
                        c8jbA0h2.A0L(abstractC200799fs2);
                        abstractC200799fs2.A00();
                        return;
                    }
                    if (this instanceof C8Km) {
                        C8Km c8Km = (C8Km) this;
                        C24750yX.A0G(interfaceC21975AdY, 0);
                        AbstractC165627oS.A0O(c8Km.A08).A09(c8Km.A02);
                        AbstractC165627oS.A0h(c8Km.A09).A0L(c8Km.A0C);
                        C91K c91k = (C91K) C273418w.A0D(c8Km.A07);
                        InterfaceC22165Agt interfaceC22165Agt = c8Km.A01;
                        C24750yX.A0G(interfaceC22165Agt, 0);
                        c91k.A04.add(interfaceC22165Agt);
                        C40601pw c40601pwA0P = AbstractC165617oR.A0P(c8Km.A0B);
                        C4JB c4jb = c8Km.A0D;
                        c40601pwA0P.A02(c4jb);
                        c4jb.CK3();
                        AbstractC165627oS.A0f(c8Km.A03).A0E(true);
                        C8Km.A02(c8Km);
                        return;
                    }
                    if (this instanceof C8Kn) {
                        C8Kn c8Kn = (C8Kn) this;
                        C24750yX.A0G(interfaceC21975AdY, 0);
                        AbstractC165627oS.A0h(c8Kn.A05).A0L(c8Kn.A06);
                        AbstractC165627oS.A0O(c8Kn.A04).A09(c8Kn.A01);
                        C8Kn.A00(c8Kn);
                        return;
                    }
                    if (this instanceof C197299Rc) {
                        C197299Rc c197299Rc = (C197299Rc) this;
                        C24750yX.A0G(interfaceC21975AdY, 0);
                        AbstractC165627oS.A0d(c197299Rc.A00).A6M(c197299Rc.A02);
                        C207009rs c207009rs = (C207009rs) C273418w.A0D(c197299Rc.A01);
                        C205999pu c205999pu = c197299Rc.A03;
                        C24750yX.A0G(c205999pu, 0);
                        c207009rs.A00.add(c205999pu);
                        C197299Rc.A00(c197299Rc, null);
                        return;
                    }
                    if (this instanceof C197289Rb) {
                        C197289Rb c197289Rb = (C197289Rb) this;
                        C24750yX.A0G(interfaceC21975AdY, 0);
                        Context context2 = c197289Rb.A01;
                        if (C273318u.A05(context2, 66763) != null) {
                            ((MediaStatsApi) C273318u.A05(context2, 66763)).registerListener(c197289Rb.A04);
                        }
                        C191188zH c191188zHA0l2 = AbstractC165627oS.A0l(c197289Rb.A02);
                        c8p4A0n = AbstractC165637oT.A0n();
                        fbUserSession = c191188zHA0l2.A01;
                        str = "STATS_OVERLAY_SHOWN";
                    } else {
                        if (this instanceof C197279Ra) {
                            C197279Ra c197279Ra = (C197279Ra) this;
                            C189808wr c189808wr2 = (C189808wr) AbstractC29061Hl.A04(c197279Ra.A00, c197279Ra.A01, 68180);
                            InterfaceC22110Afs interfaceC22110Afs2 = c197279Ra.A03;
                            c189808wr2.A01(interfaceC22110Afs2);
                            interfaceC22110Afs2.Bnn();
                            return;
                        }
                        if (this instanceof C176258Ku) {
                            C176258Ku c176258Ku = (C176258Ku) this;
                            c8li = (C8LI) C273418w.A0D(c176258Ku.A02);
                            interfaceC21970AdT = c176258Ku.A04;
                        } else {
                            if (this instanceof C8Kt) {
                                C8Kt c8Kt = (C8Kt) this;
                                FbUserSession fbUserSession5 = c8Kt.A01;
                                Context context3 = c8Kt.A00;
                                ((InterfaceC22287Aj7) AbstractC29061Hl.A04(context3, fbUserSession5, 66477)).A6N(c8Kt.A03);
                                ((InterfaceC89804Gu) AbstractC29061Hl.A04(context3, fbUserSession5, 65714)).A6Q(c8Kt.A07);
                                ((C40601pw) AbstractC29061Hl.A04(context3, fbUserSession5, 68132)).A02(c8Kt.A05);
                                ((C8Q7) AbstractC29061Hl.A04(context3, fbUserSession5, 66476)).A01(c8Kt.A02);
                                ((C189808wr) AbstractC29061Hl.A04(context3, fbUserSession5, 68180)).A01(c8Kt.A06);
                                ((C41994JtP) AbstractC29061Hl.A04(context3, fbUserSession5, 115085)).A05(c8Kt.A04);
                                C8Kt.A00(c8Kt);
                                return;
                            }
                            if (this instanceof C176278Kw) {
                                C176278Kw c176278Kw = (C176278Kw) this;
                                FbUserSession fbUserSession6 = c176278Kw.A01;
                                Context context4 = c176278Kw.A00;
                                ((C8J7) AbstractC29061Hl.A04(context4, fbUserSession6, 66071)).A08(c176278Kw.A03);
                                C8HT c8ht3 = (C8HT) AbstractC29061Hl.A04(context4, fbUserSession6, 68146);
                                AbstractC201249gl abstractC201249gl4 = c176278Kw.A04;
                                C24750yX.A0G(abstractC201249gl4, 0);
                                c8ht3.A09.add(abstractC201249gl4);
                                ((C40601pw) AbstractC29061Hl.A04(context4, fbUserSession6, 68132)).A02(c176278Kw.A06);
                                ((C8HR) AbstractC29061Hl.A04(context4, fbUserSession6, 66483)).A00(c176278Kw.A07);
                                ((InterfaceC22287Aj7) AbstractC29061Hl.A04(context4, fbUserSession6, 66477)).A6N(c176278Kw.A05);
                                C176278Kw.A00(c176278Kw);
                                return;
                            }
                            if (this instanceof C176248Ks) {
                                C176248Ks c176248Ks = (C176248Ks) this;
                                C24750yX.A0G(interfaceC21975AdY, 0);
                                c176248Ks.A0Q = true;
                                AbstractC165617oR.A0M(c176248Ks.A0F).A03(c176248Ks.A0H, AnonymousClass001.A0x());
                                AbstractC165617oR.A0N(c176248Ks.A05).A08(c176248Ks.A0I);
                                AbstractC165627oS.A0g(c176248Ks.A0B).A05(c176248Ks.A0J);
                                ((C48412N3v) C273418w.A0D(c176248Ks.A0E)).A01 = AbstractC93734aB.A1C(c176248Ks);
                                C8IH c8ih2 = (C8IH) C273418w.A0D(c176248Ks.A0D);
                                InterfaceC21967AdQ interfaceC21967AdQ2 = c176248Ks.A0L;
                                if (interfaceC21967AdQ2 != null) {
                                    c8ih2.A04.add(interfaceC21967AdQ2);
                                }
                                C176248Ks.A03(c176248Ks);
                                return;
                            }
                            if (this instanceof C8L0) {
                                C8L0 c8l0 = (C8L0) this;
                                C24750yX.A0G(interfaceC21975AdY, 0);
                                ((C46M) C273418w.A0D(c8l0.A04)).A7L(c8l0.A0D);
                                GPr gPr = c8l0.A0B;
                                FbUserSession fbUserSession7 = c8l0.A00;
                                C24750yX.A0G(fbUserSession7, 0);
                                ((C40601pw) C1C7.A05(fbUserSession7, 68132)).A02(gPr.A09);
                                ((G8R) C273418w.A0D(gPr.A03)).A00.add(gPr);
                                AbstractC165627oS.A0j(c8l0.A07).A0C(c8l0.A0A);
                                List list = c8l0.A0F;
                                if (list.isEmpty()) {
                                    list.add(AbstractC165627oS.A12(c8l0.A0b(), 99819));
                                }
                                List list2 = c8l0.A0G;
                                if (list2.isEmpty()) {
                                    list2.add(c8l0.A0C);
                                }
                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                builderA0x.addAll(c8l0.A0F);
                                builderA0x.addAll(c8l0.A0G);
                                C4GG c4ggA0e = C18N.A0e(C1C4.A01(builderA0x));
                                while (c4ggA0e.hasNext()) {
                                    ((InterfaceC22215Ahs) c4ggA0e.next()).D0r(c8l0);
                                }
                                C4GG c4ggA0e2 = C18N.A0e(C8L0.A00(c8l0));
                                while (c4ggA0e2.hasNext()) {
                                    InterfaceC22215Ahs interfaceC22215Ahs = (InterfaceC22215Ahs) c4ggA0e2.next();
                                    if (interfaceC22215Ahs.AwK().isEmpty()) {
                                        interfaceC22215Ahs.DCM(c8l0.A00);
                                    } else {
                                        interfaceC22215Ahs.ClA();
                                    }
                                }
                                C8L0.A01(c8l0);
                                return;
                            }
                            if (!(this instanceof C197369Rj)) {
                                if (this instanceof C197309Rd) {
                                    C197309Rd c197309Rd = (C197309Rd) this;
                                    c197309Rd.A04 = ((AbstractC191338zW) c197309Rd).A00.A01(new C190528y9(c197309Rd, 8), true);
                                    return;
                                }
                                if (this instanceof C197379Rk) {
                                    C197379Rk c197379Rk = (C197379Rk) this;
                                    AbstractC165617oR.A0M(c197379Rk.A0F).A03(c197379Rk.A0I, AbstractC23750vr.A07(EnumC175668Hv.A02, EnumC175668Hv.A03, EnumC175668Hv.A0A, EnumC175668Hv.A0D, EnumC175668Hv.A0E, EnumC175668Hv.A0G, EnumC175668Hv.A0H, EnumC175668Hv.A0L));
                                    c197379Rk.A0H.A0B.add(new AWC(c197379Rk.A0J));
                                    AbstractC165627oS.A0g(c197379Rk.A06).A05(c197379Rk.A0G);
                                    C197379Rk.A00(c197379Rk, AbstractC165637oT.A0k(c197379Rk.A0F));
                                    return;
                                }
                                if (this instanceof C197389Rl) {
                                    C197389Rl c197389Rl = (C197389Rl) this;
                                    InterfaceC22319Ajg interfaceC22319Ajg = (InterfaceC22319Ajg) interfaceC21975AdY;
                                    C24750yX.A0G(interfaceC22319Ajg, 0);
                                    AbstractC165627oS.A0O(c197389Rl.A0L).A09(c197389Rl.A04);
                                    AbstractC165617oR.A0M(c197389Rl.A08).A03(c197389Rl.A0W, C18170lm.A00);
                                    AbstractC165627oS.A0h(c197389Rl.A0N).A0L(c197389Rl.A0b);
                                    AbstractC165617oR.A0N(c197389Rl.A05).A08(c197389Rl.A0Y);
                                    AbstractC165627oS.A0k(c197389Rl.A0R).A6N(c197389Rl.A0d);
                                    AbstractC165627oS.A0d(c197389Rl.A06).A6M(c197389Rl.A0X);
                                    AbstractC165617oR.A0V(c197389Rl.A0G).A7U(c197389Rl.A0f);
                                    AbstractC165627oS.A0f(c197389Rl.A0D).A0B(c197389Rl.A0Z);
                                    AbstractC165627oS.A0g(c197389Rl.A0H).A05(c197389Rl.A0a);
                                    ((C8HR) C273418w.A0D(c197389Rl.A0S)).A00(c197389Rl.A0e);
                                    ((AbstractC21063A0r) C273418w.A0D(c197389Rl.A0E)).A00 = c197389Rl.A0c;
                                    Object systemService2 = interfaceC22319Ajg.getContext().getSystemService("vibrator");
                                    C24750yX.A0K(systemService2, C18M.A00(13));
                                    c197389Rl.A02 = (Vibrator) systemService2;
                                    C8I7 c8i7A0f3 = AbstractC165627oS.A0f(c197389Rl.A0D);
                                    Integer numA00 = C8I7.A00(c8i7A0f3);
                                    c8i7A0f3.A04 = numA00;
                                    if (numA00 == C0RG.A00) {
                                        C123985sb c123985sb = (C123985sb) C273418w.A0D(c197389Rl.A09);
                                        FbUserSession fbUserSession8 = c197389Rl.A03;
                                        C24750yX.A0G(fbUserSession8, 0);
                                        if (c123985sb.A03(fbUserSession8) && ((C8BV) C273418w.A0D(c123985sb.A00)).A01(fbUserSession8, C0RG.A01) && C18N.A1X(C1CO.A08(), 36313901244424102L)) {
                                            AbstractC93754aD.A0I(c197389Rl.A0V).postDelayed(new AQA(c197389Rl), C18N.A0B(C273418w.A09(c197389Rl.A09), 36595376225323787L));
                                        }
                                    }
                                    C175548Hi c175548Hi4 = (C175548Hi) C273418w.A0D(c197389Rl.A0Q);
                                    Object value4 = c197389Rl.A0i.getValue();
                                    C24750yX.A0G(value4, 0);
                                    c175548Hi4.A03.add(value4);
                                    c197389Rl.A0j = ((AbstractC191338zW) c197389Rl).A00.A01(new C190528y9(c197389Rl, 2), false);
                                    C197389Rl.A05(c197389Rl, null);
                                    return;
                                }
                                if (this instanceof C176268Kv) {
                                    C176268Kv c176268Kv = (C176268Kv) this;
                                    AbstractC165627oS.A0k(c176268Kv.A03).A6N(c176268Kv.A07);
                                    AbstractC165627oS.A0v(c176268Kv.A02).A0i(c176268Kv.A0A, null);
                                    AbstractC165617oR.A0V(c176268Kv.A06).A7U(c176268Kv.A09);
                                    AbstractC165617oR.A0P(c176268Kv.A04).A02(c176268Kv.A08);
                                    c176268Kv.A0c(new C22819AsD(c176268Kv, 38), true);
                                    C176268Kv.A00(c176268Kv);
                                    return;
                                }
                                if (this instanceof C176298Ky) {
                                    C176298Ky c176298Ky = (C176298Ky) this;
                                    C8BY c8byA0v2 = AbstractC165627oS.A0v(c176298Ky.A02);
                                    C4I1 c4i12 = c176298Ky.A05;
                                    c8byA0v2.A0i(c4i12, null);
                                    c4i12.A07();
                                    return;
                                }
                                if (this instanceof C197349Rh) {
                                    C197349Rh c197349Rh = (C197349Rh) this;
                                    C24750yX.A0G(interfaceC21975AdY, 0);
                                    c197349Rh.A0c(new C29707Dx0(44, new C0BN(), c197349Rh), true);
                                    C197349Rh.A00(c197349Rh);
                                    return;
                                }
                                if (this instanceof C176308Kz) {
                                    C176308Kz c176308Kz = (C176308Kz) this;
                                    C24750yX.A0G(interfaceC21975AdY, 0);
                                    FbUserSession fbUserSession9 = c176308Kz.A01;
                                    Context context5 = c176308Kz.A00;
                                    InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A04(context5, fbUserSession9, 68165);
                                    C40611px c40611px = (C40611px) AbstractC29061Hl.A04(context5, fbUserSession9, 66479);
                                    C190238xc c190238xc = (C190238xc) AbstractC29061Hl.A04(context5, fbUserSession9, 66503);
                                    c176308Kz.A0c(new C22819AsD(c176308Kz, 15), true);
                                    interfaceC22289Aj9.A6M(c176308Kz.A0F);
                                    c40611px.A0C(c176308Kz.A0G);
                                    c190238xc.A01(c176308Kz.A0H);
                                    if (A0L(c176308Kz).A0I()) {
                                        C200419eK c200419eK = (C200419eK) AbstractC29061Hl.A04(context5, fbUserSession9, 66975);
                                        C205979ps c205979ps = c176308Kz.A0E;
                                        C24750yX.A0G(c205979ps, 0);
                                        c200419eK.A02 = c205979ps;
                                    }
                                    C176308Kz.A02(c176308Kz);
                                    C176308Kz.A04(c176308Kz);
                                    C176308Kz.A03(c176308Kz);
                                    return;
                                }
                                if (this instanceof C9RZ) {
                                    C9RZ c9rz = (C9RZ) this;
                                    C24750yX.A0G(interfaceC21975AdY, 0);
                                    FbUserSession fbUserSession10 = C19p.A07;
                                    FbUserSession fbUserSessionA04 = C273418w.A04(c9rz.A02);
                                    InterfaceC76673fl interfaceC76673fl2 = c9rz.A01.A00.A00;
                                    ((C8HU) AbstractC29061Hl.A05(interfaceC76673fl2, fbUserSessionA04, 66018)).A09(c9rz.A00);
                                    ((InterfaceC22289Aj9) AbstractC29061Hl.A05(interfaceC76673fl2, fbUserSessionA04, 68165)).A6M(c9rz.A03);
                                    C9RZ.A00(c9rz);
                                    return;
                                }
                                if (this instanceof C9RY) {
                                    C9RY c9ry = (C9RY) this;
                                    C24750yX.A0G(interfaceC21975AdY, 0);
                                    InterfaceC76673fl interfaceC76673fl3 = c9ry.A01.A00.A00;
                                    FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(AbstractC165607oQ.A07(interfaceC76673fl3));
                                    ((InterfaceC22289Aj9) AbstractC29061Hl.A05(interfaceC76673fl3, fbUserSessionA0M, 68165)).A6M(c9ry.A03);
                                    ((C8HU) AbstractC29061Hl.A05(interfaceC76673fl3, fbUserSessionA0M, 66018)).A09(c9ry.A00);
                                    C9RY.A00(fbUserSessionA0M, c9ry);
                                    return;
                                }
                                return;
                            }
                            C197369Rj c197369Rj = (C197369Rj) this;
                            C40561pr c40561prA0M = AbstractC165617oR.A0M(c197369Rj.A06);
                            c188518uc = c197369Rj.A0C;
                            c40561prA0M.A03(c188518uc, AbstractC23750vr.A07(EnumC175668Hv.A0H, EnumC175668Hv.A0G, EnumC175668Hv.A05));
                            abstractC186988qxA0k = AbstractC165637oT.A0k(c197369Rj.A06);
                        }
                    }
                }
                c8p4A0n.A04(fbUserSession, str, "CALL_UI");
                return;
            }
            C1921193q c1921193q = (C1921193q) this;
            C273418w.A0G(c1921193q.A03);
            ((C8LI) C273418w.A0D(c1921193q.A09)).A02((InterfaceC21970AdT) c1921193q.A0E.getValue());
            AbstractC165617oR.A0P(c1921193q.A04).A02((C4JB) c1921193q.A0D.getValue());
            C0M4 c0m49 = c1921193q.A06.A00;
            C40561pr c40561pr3 = (C40561pr) c0m49.get();
            c188518uc = c1921193q.A0C;
            c40561pr3.A03(c188518uc, C18N.A13(EnumC175668Hv.A0L));
            abstractC186988qxA0k = AbstractC165627oS.A0s(c0m49);
            c188518uc.CFc(abstractC186988qxA0k);
            return;
            C24750yX.A0O(str3);
            throw C0RU.createAndThrow();
        }
        C8Kq c8Kq = (C8Kq) this;
        c8li = (C8LI) C273418w.A0D(c8Kq.A06);
        interfaceC21970AdT = c8Kq.A08;
        c8li.A02(interfaceC21970AdT);
        interfaceC21970AdT.CZf();
    }

    public final void A0Z(InterfaceC21975AdY interfaceC21975AdY) throws Resources.NotFoundException, NumberFormatException {
        C24750yX.A0G(interfaceC21975AdY, 0);
        InterfaceC21975AdY interfaceC21975AdY2 = this.A00;
        if (interfaceC21975AdY2 != interfaceC21975AdY) {
            if (interfaceC21975AdY2 != null) {
                A0X();
            }
            this.A00 = interfaceC21975AdY;
            InterfaceC21880Abz interfaceC21880Abz = this.A01;
            if (interfaceC21880Abz != null) {
                A0P(this, interfaceC21880Abz);
            }
            ((C4N0) C273418w.A0D(this.A03)).A03(this);
            A0Y(interfaceC21975AdY);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0a(final InterfaceC21880Abz interfaceC21880Abz) {
        TriState triState;
        boolean zA00;
        C24750yX.A0G(interfaceC21880Abz, 0);
        boolean z = !C24750yX.areEqual(this.A01, interfaceC21880Abz) || (this instanceof C176198Kj) || (this instanceof C8Kt) || (this instanceof C176148Kd) || (this instanceof C176228Kp) || (this instanceof C176208Kl) || (this instanceof C8Kn) || (this instanceof C176258Ku) || (this instanceof C176278Kw) || (this instanceof C176288Kx) || (this instanceof C176268Kv) || (this instanceof C176298Ky) || (this instanceof C176308Kz) || (this instanceof C8L0);
        this.A01 = interfaceC21880Abz;
        if (z) {
            if (this instanceof C176128Kb) {
                triState = TriState.YES;
            } else {
                if (this instanceof C176218Ko) {
                    C273418w.A0G(((C176218Ko) this).A04);
                    zA00 = C189668wa.A00();
                } else if (this instanceof C176208Kl) {
                    triState = TriState.NO;
                } else {
                    zA00 = this instanceof C176248Ks;
                }
                if (!zA00) {
                    triState = TriState.UNSET;
                }
            }
            if (triState.isSet() && triState.asBoolean()) {
                this.A04.post(new Runnable() { // from class: X.93B
                    public static final String __redex_internal_original_name = "BasePresenter$render$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C8r3.A0P(this.A00, interfaceC21880Abz);
                    }
                });
            } else {
                A0P(this, interfaceC21880Abz);
            }
        }
    }

    @Override // p000X.C4AN
    public Map Cih() {
        String string;
        Boolean bool = (Boolean) C272118f.A01(98454);
        if (bool == null || !bool.booleanValue()) {
            Map mapEmptyMap = Collections.emptyMap();
            C24750yX.A0C(mapEmptyMap);
            return mapEmptyMap;
        }
        InterfaceC21880Abz interfaceC21880Abz = this.A01;
        if (interfaceC21880Abz == null || (string = interfaceC21880Abz.toString()) == null) {
            string = "No current ViewState";
        }
        return C18O.A0x(this.A02, AbstractC10760Rg.A0Z("ViewState: ", string));
    }
}
