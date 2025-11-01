package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.coordinator.CoordinatorLayoutBehaviorDelegator;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6V9 */
/* loaded from: classes4.dex */
public final class C6V9 extends C79Z {
    public double A00;
    public int A01;
    public FrameLayout A02;
    public LithoView A03;
    public InterfaceC187048r6 A04;
    public C134276Sb A05;
    public AppBarLayout A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final FbUserSession A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C41681s6 A0E;
    public final C6VF A0F;
    public final C6VE A0G;
    public final C41321rL A0H;
    public final InterfaceC141096ir A0I;
    public final InterfaceC164467mE A0J;
    public final InterfaceC165037nE A0K;
    public final InterfaceC163717ku A0L;
    public final InterfaceC164967n3 A0M;
    public final InterfaceC1519378y A0N;
    public final C6VB A0P;
    public static final Set A0R = C27C.A05(EnumC28021Bz.A1V, EnumC28021Bz.A1p);
    public static final Set A0Q = new HashSet();
    public final InterfaceC163297kD A0O = new InterfaceC163297kD() { // from class: X.6VA
        public C6VA() {
        }

        @Override // p000X.InterfaceC163297kD
        public void CID(AppBarLayout appBarLayout, int i) {
            int iAbs = Math.abs(i);
            if (iAbs < appBarLayout.A03()) {
                C6V9.A04(this.A00, true);
            }
            C6V9 c6v9 = this.A00;
            int iA03 = appBarLayout.A03();
            C135536Wz c135536WzA00 = C6V9.A00(c6v9);
            if (c135536WzA00 == null || !c135536WzA00.A1V()) {
                AppBarLayout appBarLayout2 = c6v9.A06;
                if (appBarLayout2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (appBarLayout2.A03() != 0) {
                    if (i != 0) {
                        if (iAbs == iA03) {
                            C6VE c6ve = c6v9.A0G;
                            FbUserSession fbUserSession = c6v9.A0B;
                            if (fbUserSession == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (c6ve.A00 == null || c6ve.A01) {
                                return;
                            }
                            C6VE.A00(fbUserSession, C39M.A03);
                            c6ve.A00 = null;
                            c6ve.A01 = false;
                            return;
                        }
                        return;
                    }
                    C6VE c6ve2 = c6v9.A0G;
                    FbUserSession fbUserSession2 = c6v9.A0B;
                    if (fbUserSession2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c6ve2.A00 == null && !c6ve2.A01) {
                        c6ve2.A00 = C18O.A0e();
                        C6VE.A00(fbUserSession2, C39M.A04);
                    }
                    C6VF c6vf = c6v9.A0F;
                    if (c6vf.A00 != null) {
                        c6vf.A08(C0RG.A00);
                    }
                    c6vf.A00 = C18O.A0e();
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1499));
                    if (c62112rgA0A.isSampled()) {
                        C152857Cw c152857Cw = new C152857Cw();
                        String str = c6vf.A00;
                        if (str == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c152857Cw.A07("instance_id", str);
                        c62112rgA0A.A7h(c152857Cw, "message_search");
                        c62112rgA0A.Beo();
                    }
                }
            }
        }
    };
    public final float A0A = -1.0f;

    public C6V9(FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, InterfaceC163717ku interfaceC163717ku, InterfaceC164967n3 interfaceC164967n3, InterfaceC1519378y interfaceC1519378y) {
        C6VE c6ve;
        C6VB c6vb = (C6VB) C272118f.A01(67337);
        this.A0P = c6vb;
        this.A0D = C273318u.A00(67372);
        this.A0C = C273518x.A00(131141);
        interfaceC163697ks.Cm5(this);
        this.A0N = interfaceC1519378y;
        this.A0J = interfaceC164467mE;
        Context context = interfaceC164467mE.getContext();
        this.A0E = new C41681s6(context);
        this.A0L = interfaceC163717ku;
        this.A0K = interfaceC165037nE;
        this.A0I = interfaceC141096ir;
        this.A0M = interfaceC164967n3;
        synchronized (c6vb) {
            c6ve = AbstractC31971Xk.A00(context) ? (C6VE) c6vb.A01.getValue() : (C6VE) c6vb.A00.getValue();
        }
        this.A0G = c6ve;
        this.A0F = (C6VF) AbstractC29061Hl.A04(context, fbUserSession, 67823);
        this.A0B = ((C19p) C272118f.A01(66011)).A02();
        this.A0H = (C41321rL) C272118f.A01(66086);
    }

    public static final C135536Wz A00(C6V9 c6v9) {
        C0X0 c0x0BH4 = c6v9.A0L.BH4();
        if (c0x0BH4.A0a("search_in_chat") != null) {
            return (C135536Wz) c0x0BH4.A0a("search_in_chat");
        }
        return null;
    }

    public static final void A01(C6V9 c6v9) {
        AppBarLayout appBarLayout = c6v9.A06;
        if (appBarLayout != null) {
            appBarLayout.A03 = 10;
            appBarLayout.requestLayout();
        }
        LithoView lithoView = c6v9.A03;
        if (lithoView != null) {
            lithoView.A10(new C479929i());
        }
        A05(c6v9, false);
        c6v9.A07 = false;
        A04(c6v9, false);
        AppBarLayout appBarLayout2 = c6v9.A06;
        if (appBarLayout2 != null && c6v9.A0A <= 0.0f) {
            InterfaceC163297kD interfaceC163297kD = c6v9.A0O;
            List list = appBarLayout2.A09;
            if (list != null && interfaceC163297kD != null) {
                list.remove(interfaceC163297kD);
            }
        }
        C6VF c6vf = c6v9.A0F;
        if (c6vf == null || c6vf.A02) {
            return;
        }
        FbUserSession fbUserSession = c6v9.A0B;
        if (fbUserSession == null || !c6v9.A0H.A0C(fbUserSession)) {
            c6vf.A08(C0RG.A00);
        } else {
            c6vf.A02();
        }
    }

    public static final void A02(C6V9 c6v9) {
        if (c6v9.A07) {
            return;
        }
        c6v9.A0M.CzX(new C0RD(c6v9.A0J.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.8kM
            public C183518kM() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (f2 < 9000.0f) {
                    return false;
                }
                C6V9 c6v92 = this.A00;
                Set set = C6V9.A0Q;
                if (C273418w.A0D(c6v92.A0C) == C02P.A0X || c6v92.A08) {
                    return false;
                }
                InterfaceC1519378y interfaceC1519378y = c6v92.A0N;
                ThreadSummary threadSummaryBJ8 = interfaceC1519378y.BJ8();
                if ((threadSummaryBJ8 != null && C2TH.A07(threadSummaryBJ8)) || interfaceC1519378y.BIw() == null || c6v92.A0I.BVI()) {
                    return false;
                }
                InterfaceC165037nE interfaceC165037nE = c6v92.A0K;
                if (interfaceC165037nE.BVH() || interfaceC165037nE.Bbz()) {
                    return false;
                }
                boolean zA00 = AbstractC31971Xk.A00(c6v92.A0J.getContext());
                double d = c6v92.A00;
                if (zA00 && d <= 0.0d) {
                    return false;
                }
                float f3 = c6v92.A0A;
                if (d < f3) {
                    return false;
                }
                C135536Wz c135536WzA00 = C6V9.A00(c6v92);
                if (c135536WzA00 != null && c135536WzA00.A1V()) {
                    return false;
                }
                AppBarLayout appBarLayout = c6v92.A06;
                if (appBarLayout == null) {
                    FrameLayout frameLayout = c6v92.A02;
                    if (frameLayout == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    appBarLayout = (AppBarLayout) frameLayout.findViewById(R.id._name_removed__res_0x7f0b13d7);
                    c6v92.A06 = appBarLayout;
                }
                if (appBarLayout != null) {
                    appBarLayout.setVisibility(0);
                    AppBarLayout appBarLayout2 = c6v92.A06;
                    if (appBarLayout2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    appBarLayout2.A0B = true;
                }
                if (c6v92.A03 == null) {
                    FrameLayout frameLayout2 = c6v92.A02;
                    if (frameLayout2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c6v92.A03 = (LithoView) frameLayout2.findViewById(R.id._name_removed__res_0x7f0b13d8);
                }
                C6V9.A03(c6v92);
                AppBarLayout appBarLayout3 = c6v92.A06;
                if (appBarLayout3 != null) {
                    appBarLayout3.A03 = 10;
                    appBarLayout3.requestLayout();
                }
                C6V9.A05(c6v92, true);
                c6v92.A07 = true;
                C6V9.A04(c6v92, false);
                AppBarLayout appBarLayout4 = c6v92.A06;
                if (appBarLayout4 == null || f3 > 0.0f) {
                    return false;
                }
                InterfaceC163297kD interfaceC163297kD = c6v92.A0O;
                List listA0t = appBarLayout4.A09;
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                    appBarLayout4.A09 = listA0t;
                }
                if (interfaceC163297kD == null || listA0t.contains(interfaceC163297kD)) {
                    return false;
                }
                appBarLayout4.A09.add(interfaceC163297kD);
                return false;
            }
        }));
    }

    public static final void A03(final C6V9 c6v9) {
        InterfaceC187048r6 interfaceC187048r6;
        LithoView lithoView = c6v9.A03;
        if (lithoView == null || (interfaceC187048r6 = c6v9.A04) == null) {
            return;
        }
        C41681s6 c41681s6 = c6v9.A0E;
        C480129k c480129kA05 = C29h.A05(c41681s6);
        FbUserSession fbUserSession = c6v9.A0B;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        c480129kA05.A2P(fbUserSession);
        C273418w.A0G(c6v9.A0D);
        c480129kA05.A15(C84583wT.A00(AbstractC93734aB.A0m(interfaceC187048r6), interfaceC187048r6.BIk()));
        c480129kA05.A2R(new C479829g(AbstractC93734aB.A0m(interfaceC187048r6)));
        String string = c41681s6.A0C.getResources().getString(2132026046);
        C29h c29h = c480129kA05.A01;
        c29h.A0A = string;
        c480129kA05.A2Q(new C45J() { // from class: X.7cn
            @Override // p000X.C45J
            public void Buc() {
                int i;
                C154917Le c154917Le;
                C154917Le c154917Le2;
                C6V9 c6v92 = this.A00;
                Set set = C6V9.A0Q;
                AppBarLayout appBarLayout = c6v92.A06;
                if (appBarLayout != null) {
                    appBarLayout.A03 = 10;
                    appBarLayout.requestLayout();
                }
                LithoView lithoView2 = c6v92.A03;
                if (lithoView2 != null) {
                    lithoView2.A10(new C479929i());
                }
                C0X0 c0x0BH4 = c6v92.A0L.BH4();
                InterfaceC1519378y interfaceC1519378y = c6v92.A0N;
                ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
                ThreadSummary threadSummary = interfaceC1519378y.AiQ().A03;
                InterfaceC187048r6 interfaceC187048r62 = c6v92.A04;
                ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r62 != null ? interfaceC187048r62.BIk() : null;
                C135536Wz c135536Wz = new C135536Wz();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("thread_key", threadKeyBIw);
                bundleA0G.putParcelable("thread_summary", threadSummary);
                bundleA0G.putParcelable("thread_theme_info", threadThemeInfoBIk);
                c135536Wz.setArguments(bundleA0G);
                C6VE c6ve = c6v92.A0G;
                C24750yX.A0G(c6ve, 0);
                c135536Wz.A07 = c6ve;
                C6VF c6vf = c6v92.A0F;
                C24750yX.A0G(c6vf, 0);
                c135536Wz.A06 = c6vf;
                C0A7 c0a7 = new C0A7(c0x0BH4);
                c0a7.A0S(c135536Wz, "search_in_chat", R.id._name_removed__res_0x7f0b16e8);
                c0a7.A0X("search_in_chat");
                c0a7.A06();
                C134276Sb c134276Sb = c6v92.A05;
                if (c134276Sb != null) {
                    C6SR c6sr = c134276Sb.A00;
                    ImmutableSet immutableSet = C6SR.A4C;
                    C135996Ze c135996Ze = c6sr.A0t;
                    if (c135996Ze != null && c135996Ze.A01 != null) {
                        C136016Zg.A01(c135996Ze.A0C);
                        C136026Zh c136026Zh = c135996Ze.A0D;
                        if (c136026Zh != null) {
                            if (c136026Zh.A03 && (c154917Le2 = c136026Zh.A01) != null) {
                                AbstractC41102JcB.A01(c154917Le2);
                            }
                            c136026Zh.A03 = false;
                        }
                        C136036Zi c136036Zi = c135996Ze.A0B;
                        c136036Zi.A07 = true;
                        C136036Zi.A01(c136036Zi);
                        C136036Zi.A02(c136036Zi);
                        C136046Zj c136046Zj = c135996Ze.A0F;
                        c136046Zj.A04 = true;
                        if (c136046Zj.A05 && (c154917Le = c136046Zj.A02) != null) {
                            AbstractC41102JcB.A01(c154917Le);
                        }
                        c136046Zj.A05 = false;
                        C136046Zj.A01(c136046Zj);
                        UnopenedContentPillController unopenedContentPillController = c135996Ze.A0E;
                        if (unopenedContentPillController != null) {
                            unopenedContentPillController.onEnterSearchInChat();
                        }
                    }
                }
                c6v92.A0I.BSI();
                FbUserSession fbUserSession2 = c6v92.A0B;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (c6ve.A00 != null) {
                    c6ve.A01 = true;
                    C6VE.A00(fbUserSession2, C39M.A02);
                }
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                if (c6vf.A00 != null) {
                    c6vf.A02 = true;
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_message_search_start");
                    if (c62112rgA0A.isSampled()) {
                        C152877Cy c152877Cy = new C152877Cy();
                        String str = c6vf.A00;
                        if (str == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c152877Cy.A07("instance_id", str);
                        AbstractC165607oQ.A1I(c152877Cy, "surface_name", AbstractC156097Tv.A00(num));
                        c62112rgA0A.A7h(c152877Cy, "message_search");
                        switch (num.intValue()) {
                            case 0:
                                i = 0;
                                break;
                            case 1:
                                i = 1;
                                break;
                            case 2:
                                i = 2;
                                break;
                            default:
                                i = 3;
                                break;
                        }
                        C62112rg.A07(c62112rgA0A, "entry_surface", i);
                        c62112rgA0A.Beo();
                    }
                }
            }
        });
        c29h.A07 = new InterfaceC82783sg() { // from class: X.7co
            @Override // p000X.InterfaceC82783sg
            public void CeU() {
            }
        };
        lithoView.A10(c480129kA05.A2N());
    }

    public static final void A04(C6V9 c6v9, boolean z) {
        c6v9.A08 = z;
        C135536Wz c135536WzA00 = A00(c6v9);
        c6v9.A0K.Crd(!(z || (c135536WzA00 != null && c135536WzA00.A1V())));
    }

    public static final void A05(C6V9 c6v9, boolean z) {
        ViewGroup viewGroupAzX = c6v9.A0M.AzX();
        if (viewGroupAzX != null) {
            C43461va c43461va = (C43461va) viewGroupAzX.getLayoutParams();
            CoordinatorLayout.Behavior behavior = c43461va != null ? c43461va.A0A : null;
            if (!(behavior instanceof CoordinatorLayoutBehaviorDelegator)) {
                throw AbstractC93744aC.A0V();
            }
            CoordinatorLayoutBehaviorDelegator coordinatorLayoutBehaviorDelegator = (CoordinatorLayoutBehaviorDelegator) behavior;
            EnumC65362xd enumC65362xd = EnumC65362xd.A03;
            Map map = coordinatorLayoutBehaviorDelegator.A01;
            if (!map.containsKey(enumC65362xd)) {
                coordinatorLayoutBehaviorDelegator.A00(new AppBarLayout.ScrollingViewBehavior(), enumC65362xd);
            }
            C152477Bg c152477Bg = (C152477Bg) map.get(enumC65362xd);
            if (c152477Bg != null) {
                c152477Bg.A00 = z;
            }
        }
    }

    public static final boolean A06(C6V9 c6v9) {
        if (AbstractC12100Xa.A15(A0R, c6v9.A0K.BJI())) {
            return false;
        }
        InterfaceC1519378y interfaceC1519378y = c6v9.A0N;
        ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
        return (C2TH.A07(interfaceC1519378y.BJ8()) || threadKeyBIw == null || A0Q.contains(threadKeyBIw.A06)) ? false : true;
    }

    public void A07() {
        if (A06(this)) {
            C135536Wz c135536WzA00 = A00(this);
            if (c135536WzA00 != null && c135536WzA00.A1V()) {
                C0X0 c0x0BH4 = this.A0L.BH4();
                if (AbstractC31971Xk.A00(this.A0J.getContext())) {
                    C0A7 c0a7 = new C0A7(c0x0BH4);
                    c0a7.A0L(c135536WzA00);
                    c0a7.A07();
                } else if (C0A8.A01(c0x0BH4) && c0x0BH4.A0T() >= 1) {
                    c0x0BH4.A1T();
                }
                FbUserSession fbUserSession = this.A0B;
                if (fbUserSession != null) {
                    boolean zA0C = this.A0H.A0C(fbUserSession);
                    C6VF c6vf = this.A0F;
                    if (zA0C) {
                        c6vf.A02();
                    } else {
                        c6vf.A08(C0RG.A00);
                    }
                }
            }
            this.A07 = false;
            A04(this, false);
            A02(this);
        }
    }
}
