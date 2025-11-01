package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.theme.customization.event.OpenThemeCustomizationEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.6pH */
/* loaded from: classes4.dex */
public final class C144716pH {
    public final Fragment A00;
    public final InterfaceC90084Ig A01;
    public final AbstractC10740Re A02;
    public final ThreadKey A03;
    public final InterfaceC164637mW A04;

    public C144716pH(AbstractC10740Re abstractC10740Re, Fragment fragment, ThreadKey threadKey, InterfaceC164637mW interfaceC164637mW, InterfaceC90084Ig interfaceC90084Ig) {
        this.A03 = threadKey;
        this.A01 = interfaceC90084Ig;
        this.A04 = interfaceC164637mW;
        this.A00 = fragment;
        this.A02 = abstractC10740Re;
    }

    public static final void A00(ThreadKey threadKey) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "p2b_diff_msgr_consumer_actions_click");
        if (c62112rgA0A.isSampled()) {
            AbstractC93754aD.A19(c62112rgA0A, threadKey);
            AbstractC93744aC.A1A(c62112rgA0A, threadKey.A02);
            c62112rgA0A.A5q(C8VO.IN_NULL_STATE, "entrypoint");
            c62112rgA0A.A5q(C9ZY.VIEW_PROFILE, "action_type");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(Context context, FbUserSession fbUserSession, E81 e81, C1CQ c1cq, InterfaceC1519178w interfaceC1519178w, C4H5 c4h5, C6Fb c6Fb, String str) {
        Uri uriA04;
        HeterogeneousMap heterogeneousMapA02;
        HeterogeneousMap heterogeneousMapA022;
        C5TO c5to;
        String str2;
        HeterogeneousMap heterogeneousMapA023;
        C5TO c5to2;
        String str3;
        InterfaceC90084Ig interfaceC90084Ig = this.A01;
        C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ != null) {
            boolean zA00 = c6Fb.A00.A00(21);
            C41321rL c41321rL = (C41321rL) C272118f.A01(66086);
            C27746D2h c27746D2h = (C27746D2h) C272118f.A01(66944);
            C122035or c122035or = (C122035or) C272118f.A01(98402);
            C1C7.A02(null, fbUserSession, 68134);
            C272118f.A01(147547);
            C5TV c5tv = (C5TV) C1C7.A02(null, fbUserSession, 49281);
            AbstractC272018e.A05(67335);
            C2BJ c2bjA00 = C2B3.A00(context, fbUserSession, C2B8.A0O);
            if (interfaceC1519178w == C6FS.A03) {
                GA5 ga5 = (GA5) C1C7.A02(null, fbUserSession, 99860);
                ThreadKey threadKey = this.A03;
                ga5.A01(FO4.THREAD_VIEW, threadKey, null);
                ((C27403CuQ) AbstractC272018e.A05(81938)).A00(context, this.A02, this.A00, fbUserSession, threadKey);
                return;
            }
            if (interfaceC1519178w == C6FS.A0T) {
                GEi.A00(c0x0BjJ, CallerContext.A0C("ThreadHeaderMessageActionHandler", ECE.A00(178)), this.A03, c6Fb.A06);
                return;
            }
            if (interfaceC1519178w == C6FS.A1o) {
                AbstractC272018e.A05(81938);
                this.A04.BdU(this.A00, this.A03, null, 1002, true);
                return;
            }
            if (interfaceC1519178w == C6FS.A0b) {
                C9IL c9il = (C9IL) c6Fb.B09(AM5.A00);
                if (c9il != null) {
                    Object obj = c9il.A01;
                    Object obj2 = c9il.A00;
                    if (obj == null || obj2 == null) {
                        return;
                    }
                    AbstractC272018e.A05(147653);
                    ThreadKey threadKey2 = this.A03;
                    View view = this.A00.mView;
                    String string = obj.toString();
                    String string2 = obj2.toString();
                    AbstractC272018e.A05(82871);
                    String strA0i = C18P.A0i();
                    DAA.A01(context, Pj8.A0u, fbUserSession, threadKey2, string, string2, strA0i, "messenger", "thread_view", AbstractC76793hO.A00(73), AbstractC22351AkC.A00(707));
                    DAA.A03(fbUserSession, AbstractC44921yC.A00(view), CLR.A09, threadKey2, string2, strA0i);
                    return;
                }
                return;
            }
            if (interfaceC1519178w == C6FS.A2B) {
                if (c2bjA00.A0G() && C18N.A1X(C1CO.A03(), 72343308147566409L)) {
                    c2bjA00.A03();
                }
                if (c5tv.A0P() && C18N.A1X(C1CO.A03(), 72343308147566409L)) {
                    c5tv.A05();
                }
                C22583Ao2 c22583Ao2 = new C22583Ao2();
                ImmutableList immutableList = c6Fb.A01;
                C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0V(immutableList);
                if (c5w0 != null) {
                    C8VI c8vi = (C8VI) AbstractC272018e.A07(context, 65790);
                    if (C7VT.A00(c5w0.A05) && immutableList.size() == 1) {
                        ThreadKey threadKey3 = this.A03;
                        A00(threadKey3);
                        this.A04.BdS(this.A00, threadKey3);
                    } else {
                        ThreadKey threadKey4 = this.A03;
                        C1CP c1cp = new C1CP();
                        c1cp.A04(c5w0.A06);
                        c1cp.A0v = c5w0.A07;
                        c1cp.A20 = threadKey4.A13();
                        c1cp.A1U = c5w0.A09;
                        c8vi.A03(context, interfaceC90084Ig.BjJ(), fbUserSession, threadKey4, new User(c1cp), new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "thread_view_profile", "button", true));
                    }
                    if (c41321rL.A0A(fbUserSession)) {
                        c22583Ao2.A03(EnumC81693qi.A1Q, C2KN.A0W, C2KO.A1H, C2KS.A06, C2KL.SINGLE_CLICK, AbstractC93734aB.A09(c5w0.A06), zA00);
                        return;
                    }
                    return;
                }
                return;
            }
            if (interfaceC1519178w == C6FS.A0s) {
                if (c2bjA00.A0G() && C18N.A1X(C1CO.A03(), 72343308147894094L) && c2bjA00.A07) {
                    C2BP.A00(EnumC1722082m.ADD_FRIEND, (C2BP) c2bjA00.A03.get(), C05A.A0E());
                    C2BJ.A01(c2bjA00).A01();
                    c2bjA00.A01 = true;
                }
                if (c5tv.A0P() && C18N.A1X(C1CO.A03(), 72343308147631946L)) {
                    c5tv.A03();
                }
                C5W0 c5w02 = (C5W0) AbstractC12100Xa.A0V(c6Fb.A01);
                if (c5w02 != null) {
                    C2BR c2br = (C2BR) AbstractC272018e.A07(context, 66826);
                    DAU dau = (DAU) AbstractC272018e.A05(82533);
                    C34218GDb c34218GDb = (C34218GDb) C28231Dh.A01(context, 100128);
                    String str4 = c5w02.A06;
                    c34218GDb.A03(null, null, null, str4, ECE.A00(630));
                    c2br.A00(context, fbUserSession, C18N.A0a(str4)).A02(new C35092GkS(context, c0x0BjJ, fbUserSession, c27746D2h, this, e81, dau, c1cq, c34218GDb, c5w02, zA00));
                    return;
                }
                return;
            }
            if (interfaceC1519178w == C6FS.A0f) {
                C5W0 c5w03 = (C5W0) AbstractC12100Xa.A0V(c6Fb.A01);
                if (c5w03 == null || (heterogeneousMapA023 = c5w03.A02()) == null || (c5to2 = (C5TO) heterogeneousMapA023.A00(C5TO.A0D)) == null) {
                    return;
                }
                ((D9J) AbstractC93744aC.A0a(82349)).A06(C2ON.A0s);
                Long l = c5to2.A02;
                if (l != null) {
                    long jLongValue = l.longValue();
                    C8VI c8vi2 = (C8VI) new C271918d(context, 65790).get();
                    C1CP c1cp2 = new C1CP();
                    c1cp2.A04(String.valueOf(jLongValue));
                    c1cp2.A0v = c5to2.A05;
                    c1cp2.A20 = false;
                    c1cp2.A1U = c5to2.A06;
                    c8vi2.A03(context, c0x0BjJ, fbUserSession, this.A03, new User(c1cp2), new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "thread_view_profile", "button", true));
                }
                if (c5to2.A03 == null || (str3 = c5to2.A05) == null) {
                    return;
                }
                ((C34120G7w) C272118f.A01(99675)).A00(context, fbUserSession, str3);
                return;
            }
            if (interfaceC1519178w == C6FS.A1x) {
                C5W0 c5w04 = (C5W0) AbstractC12100Xa.A0V(c6Fb.A01);
                if (c5w04 == null || (heterogeneousMapA022 = c5w04.A02()) == null || (c5to = (C5TO) heterogeneousMapA022.A00(C5TO.A0D)) == null || (str2 = c5to.A08) == null) {
                    return;
                }
                C45611zV c45611zV = (C45611zV) AbstractC272018e.A05(98361);
                Integer num = C0RG.A15;
                try {
                    Uri uriA042 = C0C4.A04(str2);
                    if (uriA042 != null) {
                        c45611zV.A0G(context, uriA042, fbUserSession, num, ((FbUserSessionImpl) fbUserSession).A00);
                        return;
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                throw AnonymousClass001.A0O();
            }
            if (interfaceC1519178w == C6FS.A1t) {
                C5W0 c5w05 = (C5W0) AbstractC12100Xa.A0V(c6Fb.A01);
                if (c5w05 != null) {
                    C5TO c5to3 = (C5TO) c5w05.A02().A00(C5TO.A0D);
                    C34202GCf c34202GCf = (C34202GCf) AbstractC93744aC.A0a(101328);
                    C1CP c1cp3 = new C1CP();
                    c1cp3.A04(c5w05.A06);
                    c1cp3.A0v = c5w05.A07;
                    ThreadKey threadKey5 = this.A03;
                    c1cp3.A20 = threadKey5.A13();
                    c1cp3.A1U = c5w05.A09;
                    c34202GCf.A00(context, C2ON.A0s, fbUserSession, new User(c1cp3), c5to3, C18O.A0g(threadKey5));
                    return;
                }
                return;
            }
            if (interfaceC1519178w == C6FS.A23) {
                C5W0 c5w06 = (C5W0) AbstractC12100Xa.A0V(c6Fb.A01);
                if (c5w06 == null || (heterogeneousMapA02 = c5w06.A02()) == null || heterogeneousMapA02.A00(C5TO.A0D) == null) {
                    return;
                }
                C273318u.A05(context, 65790);
                return;
            }
            if (interfaceC1519178w == C6FS.A1E) {
                String str5 = c6Fb.A05;
                if (str5 != null) {
                    AbstractC18000lS.A02(context, str5, null);
                    Fragment fragment = this.A00;
                    Context context2 = fragment.getContext();
                    View view2 = fragment.mView;
                    Context contextA00 = AnonymousClass039.A00(fragment.getContext(), Activity.class);
                    if (context2 == null || view2 == null || view2.getParent() == null || contextA00 == null) {
                        return;
                    }
                    ((C93834aM) AbstractC272018e.A07(context2, 67082)).A03(view2, AbstractC93754aD.A0Y(context2), C18N.A0t(context2, 2132019878));
                    return;
                }
                return;
            }
            if (interfaceC1519178w == C6FS.A0o) {
                ThreadKey threadKey6 = this.A03;
                Fragment fragment2 = this.A00;
                EnumC25891CIl enumC25891CIl = threadKey6.A18() ? EnumC25891CIl.A03 : EnumC25891CIl.A02;
                int i = C23337B4h.A0i;
                AbstractC22407Al7.A01(context, AbstractC44921yC.A00(fragment2.mView), enumC25891CIl, threadKey6, null, "EDIT", null, null, "thread_view", null, null, true, false);
                return;
            }
            if (interfaceC1519178w == C6FS.A0m) {
                Fragment fragment3 = this.A00;
                Context context3 = fragment3.getContext();
                if (context3 != null) {
                    ThreadKey threadKey7 = this.A03;
                    View view3 = fragment3.mView;
                    if (view3 != null) {
                        ((EBI) AbstractC272018e.A05(81953)).DAS(context3, fbUserSession, AbstractC44921yC.A00(view3), threadKey7.A18() ? FLX.A05 : FLX.A06, threadKey7, "thread_view", c6Fb.A05);
                        return;
                    }
                    return;
                }
                return;
            }
            if (interfaceC1519178w == C6FS.A1s) {
                Context context4 = this.A00.getContext();
                if (context4 != null) {
                    ThreadKey threadKey8 = this.A03;
                    String str6 = c6Fb.A05;
                    FLX flx = threadKey8.A1J() ? FLX.A05 : FLX.A06;
                    String str7 = c6Fb.A03;
                    if (str7 != null) {
                        try {
                            uriA04 = C0C4.A04(str7);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                            uriA04 = null;
                        }
                    } else {
                        uriA04 = null;
                    }
                    if (str6 != null) {
                        C34345GJc.A00.A00(context4, uriA04, fbUserSession, flx, threadKey8, c6Fb.A02, str6, c6Fb.A06, "thread_view", "MessengerThreadHeaderActionHandler", null, null, c6Fb.A04, true, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (interfaceC1519178w == C6FS.A0V) {
                Intent intentA04 = c122035or.A04(ThreadKey.A07(6689234147839938L));
                ThreadKey threadKey9 = this.A03;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "p2b_diff_msgr_consumer_actions_click");
                C272118f.A01(68126);
                if (c62112rgA0A.isSampled()) {
                    AbstractC93754aD.A19(c62112rgA0A, threadKey9);
                    AbstractC93744aC.A1A(c62112rgA0A, threadKey9.A02);
                    c62112rgA0A.A5q(C8VO.IN_NULL_STATE, "entrypoint");
                    c62112rgA0A.A5q(C9ZY.PUBLIC_BROADCAST_CHANNEL, "action_type");
                    c62112rgA0A.Beo();
                }
                C118315hS.A09(1, threadKey9.A04);
                AbstractC10200Or.A09(this.A00.getContext(), intentA04);
                return;
            }
            if (interfaceC1519178w == C6FS.A1b) {
                if (str != null) {
                    ThreadKey threadKey10 = this.A03;
                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "p2b_diff_msgr_consumer_actions_click");
                    if (c62112rgA0A2.isSampled()) {
                        AbstractC93754aD.A19(c62112rgA0A2, threadKey10);
                        AbstractC93744aC.A1A(c62112rgA0A2, threadKey10.A02);
                        c62112rgA0A2.A5q(C8VO.IN_NULL_STATE, "entrypoint");
                        c62112rgA0A2.A5q(C9ZY.PUBLIC_BROADCAST_CHANNEL, "action_type");
                        c62112rgA0A2.Beo();
                    }
                    Intent intent = new Intent();
                    AbstractC93734aB.A1H(intent, str);
                    intent.putExtra(ECE.A00(155), Pj8.A0m.mValue);
                    AbstractC10200Or.A09(context, intent);
                    return;
                }
                return;
            }
            if (interfaceC1519178w == C6FS.A1u) {
                ThreadKey threadKey11 = this.A03;
                A00(threadKey11);
                this.A04.BdS(this.A00, threadKey11);
            } else {
                if (interfaceC1519178w == C6FS.A0W) {
                    this.A04.BdS(this.A00, this.A03);
                    return;
                }
                if (interfaceC1519178w != C6FS.A0U || c4h5 == null) {
                    return;
                }
                Integer num2 = C0RG.A0N;
                C24750yX.A0G(num2, 0);
                OpenThemeCustomizationEvent openThemeCustomizationEvent = new OpenThemeCustomizationEvent();
                openThemeCustomizationEvent.A00 = num2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4h5.ARf(openThemeCustomizationEvent);
            }
        }
    }
}
