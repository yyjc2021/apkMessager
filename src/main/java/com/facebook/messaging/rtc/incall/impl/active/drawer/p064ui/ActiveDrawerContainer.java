package com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.ActiveDrawerContainer;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import com.facebook.messaging.rtc.incall.impl.widgets.overflow.ParticipantOverflowPill;
import com.facebook.messaging.rtc.incall.impl.widgets.overflow.ParticipantOverflowPillForScrollableGrid;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbTextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p000X.ADK;
import p000X.AS2;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC190188xX;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass209;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C176068Jv;
import p000X.C176098Jy;
import p000X.C176108Jz;
import p000X.C176168Kf;
import p000X.C186548qD;
import p000X.C189698wd;
import p000X.C18N;
import p000X.C190598yG;
import p000X.C191348zX;
import p000X.C1916691h;
import p000X.C1916791i;
import p000X.C196619Og;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28231Dh;
import p000X.C43461va;
import p000X.C78343kV;
import p000X.C8G1;
import p000X.C8GI;
import p000X.C8GR;
import p000X.C8J7;
import p000X.C8r3;
import p000X.C8r4;
import p000X.C90W;
import p000X.C9JX;
import p000X.C9PZ;
import p000X.C9R8;
import p000X.C9RD;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22107Afp;
import p000X.InterfaceC22214Ahr;
import p000X.InterfaceC22286Aj6;
import p000X.InterfaceC22289Aj9;
import p000X.InterfaceC22307AjU;
import p000X.InterfaceC90164Io;
import p000X.RunnableC21513APp;
import p000X.RunnableC21514APq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ActiveDrawerContainer extends CoordinatorLayout implements InterfaceC22307AjU {
    public int A00;
    public int A01;
    public int A02;
    public LithoView A03;
    public C176098Jy A04;
    public C9RD A05;
    public C191348zX A06;
    public ParticipantOverflowPill A07;
    public ParticipantOverflowPillForScrollableGrid A08;
    public FbTextView A09;
    public ViewGroup A0A;
    public final FbUserSession A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final InterfaceC22107Afp A0E;
    public final InterfaceC22107Afp A0F;
    public final InterfaceC22107Afp A0G;
    public final C0K4 A0H;
    public final C273418w A0I;
    public final InterfaceC22214Ahr A0J;
    public final InterfaceC22107Afp A0K;
    public final AbstractC190188xX A0L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveDrawerContainer(Context context) {
        super(context, null);
        final int i = 1;
        C24750yX.A0G(context, 1);
        this.A0B = AbstractC175878It.A01(this, "ActiveDrawerContainer");
        this.A0D = AbstractC165607oQ.A0O();
        this.A0C = C273318u.A01(AbstractC93734aB.A0B(this), 66204);
        this.A0I = C273318u.A00(66848);
        this.A0H = C186548qD.A00(C0RG.A0C, this, 14);
        final int i2 = 3;
        this.A0L = new C1916691h(this, 3);
        final int i3 = 0;
        this.A0K = new InterfaceC22107Afp(this, i3) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i3;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i4, int i5) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i4 == 4 && ((i5 == 3 || i5 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i4, str, i5);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i4 == 0 || i4 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer3 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr3 = CoordinatorLayout.A0M;
                            C0K4 c0k42 = activeDrawerContainer3.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42)).A04(i4);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i4 != 4) {
                            if (i4 == 0 || i4 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer5 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr5 = CoordinatorLayout.A0M;
                            C0K4 c0k43 = activeDrawerContainer5.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k43)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k43)).A04(i4);
                            C176168Kf c176168KfA0k2 = AbstractC165607oQ.A0k(c0k43);
                            if (i4 != 1) {
                                C176168Kf.A00(c176168KfA0k2).Cfm(((C8QY) C273418w.A0D(c176168KfA0k2.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer52 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr52 = CoordinatorLayout.A0M;
                        C0K4 c0k432 = activeDrawerContainer52.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k432)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k432)).A04(i4);
                        C176168Kf c176168KfA0k22 = AbstractC165607oQ.A0k(c0k432);
                        if (i4 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i4 == 0 || i4 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i4 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer32 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr32 = CoordinatorLayout.A0M;
                            C0K4 c0k422 = activeDrawerContainer32.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422)).A04(i4);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer322 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr322 = CoordinatorLayout.A0M;
                C0K4 c0k4222 = activeDrawerContainer322.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222)).A04(i4);
            }
        };
        this.A0G = new InterfaceC22107Afp(this, i2) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i2;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i4, int i5) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i4 == 4 && ((i5 == 3 || i5 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i4, str, i5);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i4 == 0 || i4 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer322 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr322 = CoordinatorLayout.A0M;
                            C0K4 c0k4222 = activeDrawerContainer322.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222)).A04(i4);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i4 != 4) {
                            if (i4 == 0 || i4 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer52 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr52 = CoordinatorLayout.A0M;
                            C0K4 c0k432 = activeDrawerContainer52.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k432)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k432)).A04(i4);
                            C176168Kf c176168KfA0k22 = AbstractC165607oQ.A0k(c0k432);
                            if (i4 != 1) {
                                C176168Kf.A00(c176168KfA0k22).Cfm(((C8QY) C273418w.A0D(c176168KfA0k22.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer522 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr522 = CoordinatorLayout.A0M;
                        C0K4 c0k4322 = activeDrawerContainer522.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322)).A04(i4);
                        C176168Kf c176168KfA0k222 = AbstractC165607oQ.A0k(c0k4322);
                        if (i4 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i4 == 0 || i4 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i4 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer3222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr3222 = CoordinatorLayout.A0M;
                            C0K4 c0k42222 = activeDrawerContainer3222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222)).A04(i4);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer32222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr32222 = CoordinatorLayout.A0M;
                C0K4 c0k422222 = activeDrawerContainer32222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222)).A04(i4);
            }
        };
        final int i4 = 2;
        this.A0F = new InterfaceC22107Afp(this, i4) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i4;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i5) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i5 == 3 || i5 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i5);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer32222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr32222 = CoordinatorLayout.A0M;
                            C0K4 c0k422222 = activeDrawerContainer32222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer522 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr522 = CoordinatorLayout.A0M;
                            C0K4 c0k4322 = activeDrawerContainer522.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322)).A04(i42);
                            C176168Kf c176168KfA0k222 = AbstractC165607oQ.A0k(c0k4322);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer5222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr5222 = CoordinatorLayout.A0M;
                        C0K4 c0k43222 = activeDrawerContainer5222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222)).A04(i42);
                        C176168Kf c176168KfA0k2222 = AbstractC165607oQ.A0k(c0k43222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer322222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr322222 = CoordinatorLayout.A0M;
                            C0K4 c0k4222222 = activeDrawerContainer322222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer3222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr3222222 = CoordinatorLayout.A0M;
                C0K4 c0k42222222 = activeDrawerContainer3222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222)).A04(i42);
            }
        };
        this.A0E = new InterfaceC22107Afp(this, i) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i5) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i5 == 3 || i5 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i5);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer3222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr3222222 = CoordinatorLayout.A0M;
                            C0K4 c0k42222222 = activeDrawerContainer3222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer5222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr5222 = CoordinatorLayout.A0M;
                            C0K4 c0k43222 = activeDrawerContainer5222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222)).A04(i42);
                            C176168Kf c176168KfA0k2222 = AbstractC165607oQ.A0k(c0k43222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k2222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k2222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer52222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr52222 = CoordinatorLayout.A0M;
                        C0K4 c0k432222 = activeDrawerContainer52222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222)).A04(i42);
                        C176168Kf c176168KfA0k22222 = AbstractC165607oQ.A0k(c0k432222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer32222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr32222222 = CoordinatorLayout.A0M;
                            C0K4 c0k422222222 = activeDrawerContainer32222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer322222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr322222222 = CoordinatorLayout.A0M;
                C0K4 c0k4222222222 = activeDrawerContainer322222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222)).A04(i42);
            }
        };
        this.A0J = new C1916791i(this, 4);
        A03();
    }

    private final ViewGroup A00() {
        ViewGroup viewGroup = this.A0A;
        ViewGroup viewGroup2 = viewGroup;
        if (viewGroup == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 81;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
            this.A0A = linearLayout;
            viewGroup2 = linearLayout;
        }
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        C24750yX.A0K(viewGroup2, "null cannot be cast to non-null type android.view.ViewGroup");
        throw C0RU.createAndThrow();
    }

    public static final C8G1 A01(ActiveDrawerContainer activeDrawerContainer) {
        return (C8G1) activeDrawerContainer.A0I.A00.get();
    }

    private final DrawerBehavior A02(C43461va c43461va, InterfaceC22107Afp interfaceC22107Afp) {
        DrawerBehavior drawerBehavior = new DrawerBehavior(getContext(), (C0NH) this.A0D.A00.get());
        if (!drawerBehavior.A0C) {
            drawerBehavior.A0C = true;
        }
        drawerBehavior.A0E = true;
        ArrayList arrayList = drawerBehavior.A0O;
        arrayList.clear();
        if (interfaceC22107Afp != null) {
            arrayList.add(interfaceC22107Afp);
        }
        drawerBehavior.A05(0);
        C78343kV.A03.A05("DrawerBehavior", "setBehavior", new Object[0]);
        c43461va.A01(drawerBehavior);
        return drawerBehavior;
    }

    private final void A03() {
        A01(this);
        A01(this);
        if (this.A04 == null) {
            C43461va c43461va = new C43461va(-1, -1);
            Context context = getContext();
            C24750yX.A0C(context);
            C176098Jy c176098Jy = new C176098Jy(context, null, A02(c43461va, this.A0F));
            C176108Jz c176108Jz = new C176108Jz(context);
            c176098Jy.A00 = c176108Jz;
            LinearLayout linearLayout = c176098Jy.A01;
            if (linearLayout == null) {
                C24750yX.A0F(linearLayout);
            }
            linearLayout.addView(c176108Jz);
            this.A04 = c176098Jy;
            c176098Jy.setLayoutParams(c43461va);
        }
    }

    private final void A04(C189698wd c189698wd) {
        DrawerBehavior drawerBehavior;
        if (this.A05 == null) {
            C43461va c43461va = new C43461va(-1, -1);
            Context contextA0B = AbstractC93734aB.A0B(this);
            C9RD c9rd = new C9RD(contextA0B, null, A02(c43461va, this.A0E));
            C196619Og c196619Og = new C196619Og(contextA0B, null);
            c196619Og.A01 = AnonymousClass016.A01(new C90W(25, contextA0B, c196619Og));
            AbstractC165627oS.A1J(new AnonymousClass209(((LithoView) c196619Og).A0A), c196619Og, false);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9rd.A00 = c196619Og;
            c196619Og.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            C196619Og c196619Og2 = c9rd.A00;
            LinearLayout linearLayout = c9rd.A01;
            if (linearLayout == null) {
                C24750yX.A0F(linearLayout);
            }
            linearLayout.addView(c196619Og2);
            this.A05 = c9rd;
            c9rd.setLayoutParams(c43461va);
        }
        C191348zX c191348zX = this.A06;
        if (c191348zX != this.A05) {
            if (c191348zX != null) {
                removeView(c191348zX);
            }
            C9RD c9rd2 = this.A05;
            if (c9rd2 == null || c9rd2.getParent() == null) {
                addView(this.A05);
            }
            A06(c189698wd);
            C9RD c9rd3 = this.A05;
            C24750yX.A0K(c9rd3, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.active.drawer.ui.sheet.ActiveDrawerSheet");
            A07(c189698wd, c9rd3);
        }
        C9RD c9rd4 = this.A05;
        if (c9rd4 == null || (drawerBehavior = c9rd4.A05) == null || drawerBehavior.A02 != 0) {
            return;
        }
        post(new RunnableC21513APp(drawerBehavior));
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x001b A[PHI: r1
      0x001b: PHI (r1v23 boolean) = (r1v0 boolean), (r1v24 boolean) binds: [B:133:0x0019, B:131:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0020 A[PHI: r1
      0x0020: PHI (r1v22 boolean) = (r1v0 boolean), (r1v23 boolean) binds: [B:133:0x0019, B:135:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0023 A[PHI: r1 r7
      0x0023: PHI (r1v1 boolean) = (r1v22 boolean), (r1v23 boolean) binds: [B:137:0x0021, B:135:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r7v0 boolean) = (r7v3 boolean), (r7v4 boolean) binds: [B:137:0x0021, B:135:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0028 A[PHI: r1 r7
      0x0028: PHI (r1v21 boolean) = (r1v1 boolean), (r1v22 boolean) binds: [B:139:0x0026, B:137:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r7v2 boolean) = (r7v0 boolean), (r7v3 boolean) binds: [B:139:0x0026, B:137:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A05(C189698wd c189698wd) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        DrawerBehavior drawerBehavior;
        C176068Jv c176068Jv;
        boolean z5;
        C191348zX c191348zX;
        C176098Jy c176098Jy;
        DrawerBehavior drawerBehavior2;
        C176068Jv c176068Jv2;
        boolean z6;
        Iterator it;
        C176098Jy c176098Jy2;
        int i;
        boolean z7 = false;
        if (c189698wd == null || (i = c189698wd.A03) == 1) {
            z = false;
        } else {
            z = true;
            if (i == 3) {
            }
        }
        C8G1 c8g1A01 = A01(this);
        if (c189698wd != null) {
            z2 = true;
            if (!c189698wd.A0F) {
                z2 = false;
                if (c189698wd != null) {
                    z3 = true;
                    if (!c189698wd.A0D) {
                        z3 = false;
                        if (c189698wd != null) {
                            z4 = c189698wd.A0B;
                        }
                    }
                }
            }
        }
        if (!z2 || !C18N.A1X(AbstractC93744aC.A0L(c8g1A01.A00), 36314910564820046L)) {
            C0M4 c0m4 = c8g1A01.A00.A00;
            if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36314910561215559L) || ((z3 && ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36314910565147731L)) || (z4 && ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36314910565213268L)))) {
                C176098Jy c176098Jy3 = this.A04;
                if (c176098Jy3 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.A05);
                    arrayList.add(this.A06);
                    DrawerBehavior drawerBehavior3 = c176098Jy3.A05;
                    C176068Jv c176068Jv3 = drawerBehavior3 != null ? drawerBehavior3.A0L : null;
                    if (c176098Jy3.getParent() == null || (c176098Jy2 = this.A04) == null) {
                        z6 = false;
                        if (c189698wd != null && c189698wd.A0E && z6 && z) {
                            if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    C191348zX c191348zX2 = (C191348zX) it.next();
                                    if (c191348zX2 == null || c191348zX2.A05.A02 == 0) {
                                    }
                                }
                            }
                            if (c176068Jv3 == null) {
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(this), 67472)).A03(c176068Jv3, 11);
                                return;
                            }
                            return;
                        }
                        c176098Jy = this.A04;
                        if (c176098Jy != null && (drawerBehavior2 = c176098Jy.A05) != null && (c176068Jv2 = drawerBehavior2.A0L) != null) {
                            Context context = getContext();
                            C24750yX.A0C(context);
                            ((C190598yG) C28231Dh.A01(context, 67472)).A02(c176068Jv2);
                        }
                    } else {
                        z6 = true;
                        if (c176098Jy2.getParent() != this) {
                        }
                        if (c189698wd != null) {
                            if (arrayList instanceof Collection) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                }
                                if (c176068Jv3 == null) {
                                }
                            }
                        }
                        c176098Jy = this.A04;
                        if (c176098Jy != null) {
                            Context context2 = getContext();
                            C24750yX.A0C(context2);
                            ((C190598yG) C28231Dh.A01(context2, 67472)).A02(c176068Jv2);
                        }
                    }
                }
            } else {
                C8G1 c8g1A012 = A01(this);
                if ((c189698wd == null || !c189698wd.A0B) && ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c8g1A012.A00.A00.get())).Ac4(36314910565213268L)) {
                    c176098Jy = this.A04;
                    if (c176098Jy != null) {
                    }
                }
            }
        }
        if (this.A06 != null) {
            A01(this);
        }
        C191348zX c191348zX3 = this.A06;
        if (c191348zX3 == null || (drawerBehavior = c191348zX3.A05) == null || (c176068Jv = drawerBehavior.A0L) == null) {
            return;
        }
        if (c189698wd != null) {
            InterfaceC22286Aj6 interfaceC22286Aj6 = c189698wd.A05;
            boolean zA1P = AnonymousClass001.A1P(c189698wd.A03, 3);
            if (interfaceC22286Aj6 == null || interfaceC22286Aj6 != c191348zX3.A00()) {
                z5 = false;
            } else {
                z5 = true;
                if (!zA1P) {
                }
            }
        }
        if (c191348zX3.getParent() != null && (c191348zX = this.A06) != null && c191348zX.getParent() == this) {
            z7 = true;
        }
        if ((z || z5) && z7) {
            ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(this), 67472)).A03(c176068Jv, 11);
        } else {
            ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(this), 67472)).A02(c176068Jv);
        }
    }

    private final void A06(C189698wd c189698wd) {
        boolean z;
        int i;
        Rect rect = c189698wd.A04;
        Resources resources = getResources();
        if (resources.getConfiguration().orientation == 2) {
            z = true;
            i = 0;
        } else {
            z = false;
            i = rect.bottom;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && childAt != this.A0A && childAt != this.A07 && childAt != this.A08 && childAt != this.A03) {
                childAt.setPadding(0, 0, 0, i);
            }
        }
        int i3 = rect.bottom;
        int i4 = this.A00;
        if (i4 != i3 && c189698wd.A02 != 0) {
            int i5 = this.A02 + (i3 - i4);
            if (i5 < 0) {
                i5 = 0;
            }
            ((C176168Kf) this.A0H.getValue()).A0e(i5);
            this.A02 = i5;
            this.A00 = i3;
        }
        this.A01 = z ? resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070008) : 0;
        ((C176168Kf) this.A0H.getValue()).A0e(this.A02 + this.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A07(C189698wd c189698wd, C191348zX c191348zX) {
        int i;
        boolean z = ((C8GR) ((InterfaceC22289Aj9) AbstractC29061Hl.A06(this.A0B, 68165))).A02 == 2;
        if (c191348zX == null) {
            throw AnonymousClass001.A0R("drawerBehavior");
        }
        InterfaceC22286Aj6 interfaceC22286Aj6 = c189698wd.A05;
        if (interfaceC22286Aj6 == null || interfaceC22286Aj6.getType() != 34) {
            if (!z) {
                boolean z2 = c189698wd.A0C;
                i = C01903.active_drawer_sheet_background;
                if (z2) {
                    i = C01903.active_drawer_sheet_background_land;
                }
            }
            c191348zX.setBackgroundResource(i);
            return;
        }
        float fA03 = AbstractC165627oS.A03(getContext());
        float[] fArr = {fA03, fA03, fA03, fA03, 0.0f, 0.0f, 0.0f, 0.0f};
        AbstractC165637oT.A1U(fArr, z ? fA03 : 0.0f);
        ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
        shapeDrawableA0E.getPaint().setColor(AbstractC165627oS.A0o(this.A0C).BIm());
        c191348zX.setBackground(shapeDrawableA0E);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        C176098Jy c176098Jy;
        Runnable as2;
        DrawerBehavior drawerBehavior;
        int i;
        DrawerBehavior drawerBehavior2;
        int i2;
        DrawerBehavior drawerBehavior3;
        DrawerBehavior drawerBehavior4;
        int i3;
        int i4;
        DrawerBehavior drawerBehavior5;
        InterfaceC22286Aj6 interfaceC22286Aj6A00;
        C189698wd c189698wd = (C189698wd) interfaceC21880Abz;
        C24750yX.A0G(c189698wd, 0);
        A06(c189698wd);
        A01(this);
        InterfaceC22286Aj6 interfaceC22286Aj6 = c189698wd.A05;
        C191348zX c191348zX = this.A06;
        if ((c191348zX == null || (interfaceC22286Aj6A00 = c191348zX.A00()) == null || (interfaceC22286Aj6 != null && interfaceC22286Aj6A00.getType() != interfaceC22286Aj6.getType())) && (c176098Jy = this.A04) != null && c191348zX != c176098Jy) {
            if (c191348zX != null) {
                removeView(c191348zX);
            }
            if (c176098Jy.getParent() == null) {
                addView(c176098Jy);
            }
            A06(c189698wd);
            A07(c189698wd, c176098Jy);
        }
        A01(this);
        if (interfaceC22286Aj6 == null || !interfaceC22286Aj6.BY1()) {
            C176098Jy c176098Jy2 = this.A04;
            if ((c176098Jy2 == null || (drawerBehavior4 = c176098Jy2.A05) == null || drawerBehavior4.A02 != 0) && interfaceC22286Aj6 == null && c176098Jy2 != null) {
                c176098Jy2.A01();
            }
            A01(this);
            if (interfaceC22286Aj6 == null || !interfaceC22286Aj6.BY0()) {
                C9RD c9rd = this.A05;
                if (c9rd != null && (((drawerBehavior3 = c9rd.A05) == null || drawerBehavior3.A02 != 0) && interfaceC22286Aj6 == null)) {
                    c9rd.A01();
                }
                C191348zX c191348zX2 = this.A06;
                if (c191348zX2 != null && (drawerBehavior2 = c191348zX2.A05) != null && (((i2 = drawerBehavior2.A02) == 3 || i2 == 0) && c191348zX2.A00() == interfaceC22286Aj6)) {
                    A01(this);
                }
                C191348zX c191348zX3 = this.A06;
                if (interfaceC22286Aj6 != (c191348zX3 != null ? c191348zX3.A00() : null)) {
                    if (c191348zX3 != null && (drawerBehavior = c191348zX3.A05) != null && ((i = drawerBehavior.A02) == 4 || i == 1)) {
                        c191348zX3.A01();
                    }
                    if (interfaceC22286Aj6 != null && interfaceC22286Aj6.getType() != 0) {
                        if (this.A06 != null) {
                            A01(this);
                        }
                        C43461va c43461va = new C43461va(-1, interfaceC22286Aj6 instanceof C9R8 ? -2 : -1);
                        DrawerBehavior drawerBehaviorA02 = A02(c43461va, this.A0G);
                        Context context = getContext();
                        C24750yX.A0F(context);
                        C191348zX c191348zX4 = new C191348zX(context, interfaceC22286Aj6, drawerBehaviorA02);
                        this.A06 = c191348zX4;
                        View viewB1r = interfaceC22286Aj6.B1r(context);
                        LinearLayout linearLayout = c191348zX4.A01;
                        if (linearLayout == null) {
                            C24750yX.A0F(linearLayout);
                        }
                        linearLayout.addView(viewB1r);
                        addView(this.A06, c43461va);
                        A06(c189698wd);
                        C191348zX c191348zX5 = this.A06;
                        C24750yX.A0K(c191348zX5, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.active.drawer.ui.sheet.ActiveDrawerSheet");
                        A07(c189698wd, c191348zX5);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestLayout();
                        }
                        as2 = new AS2(this, drawerBehaviorA02);
                        post(as2);
                    }
                } else if (c191348zX3 != null) {
                    if (c191348zX3.getParent() == null) {
                        addView(this.A06);
                    }
                    C191348zX c191348zX6 = this.A06;
                    C24750yX.A0K(c191348zX6, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.active.drawer.ui.sheet.ActiveDrawerSheet");
                    A07(c189698wd, c191348zX6);
                }
            } else {
                A04(c189698wd);
            }
        } else {
            C176098Jy c176098Jy3 = this.A04;
            if (c176098Jy3 != null && (drawerBehavior5 = c176098Jy3.A05) != null && drawerBehavior5.A02 == 0) {
                as2 = new RunnableC21514APq(drawerBehavior5);
                post(as2);
            }
        }
        int i5 = c189698wd.A03;
        if (i5 != 0 && (i5 == 1 || i5 == 3 || c189698wd.A02 == 0)) {
            for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = getChildAt(childCount);
                if (childAt instanceof C191348zX) {
                    C191348zX c191348zX7 = (C191348zX) childAt;
                    DrawerBehavior drawerBehavior6 = c191348zX7.A05;
                    InterfaceC22286Aj6 interfaceC22286Aj6A002 = c191348zX7.A00();
                    if (drawerBehavior6.A0C && (interfaceC22286Aj6 == null || ((interfaceC22286Aj6A002 != interfaceC22286Aj6 && (interfaceC22286Aj6A002 == null || ((!interfaceC22286Aj6A002.BY1() || !interfaceC22286Aj6.BY1()) && (!interfaceC22286Aj6A002.BY0() || !interfaceC22286Aj6.BY0())))) || i5 == 1))) {
                        if (drawerBehavior6.A02 == 4 || drawerBehavior6.A02 == 3 || drawerBehavior6.A02 == 1) {
                            drawerBehavior6.A05(0);
                        }
                        if (childCount == 0) {
                            break;
                        }
                        if (interfaceC22286Aj6A002 != null && interfaceC22286Aj6A002 != interfaceC22286Aj6 && childAt == this.A06) {
                            AbstractC165607oQ.A0k(this.A0H).A0g(interfaceC22286Aj6A002, "none");
                        }
                    }
                }
            }
        }
        A05(c189698wd);
        if (c189698wd.A08) {
            if (this.A07 == null) {
                this.A07 = new ParticipantOverflowPill(AbstractC93734aB.A0B(this));
                A00().addView(this.A07, AbstractC165647oU.A0I(this));
            }
            ParticipantOverflowPill participantOverflowPill = this.A07;
            if (participantOverflowPill != null) {
                participantOverflowPill.setVisibility(0);
            }
            ParticipantOverflowPill participantOverflowPill2 = this.A07;
            if (participantOverflowPill2 != null) {
                participantOverflowPill2.setAlpha(c189698wd.A00);
            }
            ParticipantOverflowPill participantOverflowPill3 = this.A07;
            if (participantOverflowPill3 != null) {
                participantOverflowPill3.A02 = new ADK(this);
            }
        } else {
            ParticipantOverflowPill participantOverflowPill4 = this.A07;
            if (participantOverflowPill4 != null) {
                participantOverflowPill4.setVisibility(8);
            }
        }
        boolean z = c189698wd.A07;
        ParticipantOverflowPillForScrollableGrid participantOverflowPillForScrollableGrid = this.A08;
        if (z) {
            if (participantOverflowPillForScrollableGrid == null) {
                this.A08 = new ParticipantOverflowPillForScrollableGrid(AbstractC93734aB.A0B(this));
                ViewGroup viewGroupA00 = A00();
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                viewGroupA00.addView(this.A08, marginLayoutParams);
            }
            participantOverflowPillForScrollableGrid = this.A08;
            if (participantOverflowPillForScrollableGrid != null) {
                i3 = 0;
                participantOverflowPillForScrollableGrid.setVisibility(i3);
            }
        } else if (participantOverflowPillForScrollableGrid != null) {
            i3 = 4;
            participantOverflowPillForScrollableGrid.setVisibility(i3);
        }
        if (c189698wd.A09) {
            if (this.A03 == null) {
                this.A03 = new LithoView(getContext(), (AttributeSet) null);
                A00().addView(this.A03, AbstractC165647oU.A0I(this));
            }
            LithoView lithoView = this.A03;
            if (lithoView != null) {
                lithoView.setVisibility(0);
            }
            LithoView lithoView2 = this.A03;
            if (lithoView2 != null) {
                lithoView2.setAlpha(c189698wd.A01);
            }
            LithoView lithoView3 = this.A03;
            if (lithoView3 != null) {
                C9JX c9jxA05 = C9PZ.A05(lithoView3.A0A);
                c9jxA05.A01.A01 = this.A0B;
                c9jxA05.A02.set(1);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0C);
                C9PZ c9pz = c9jxA05.A01;
                c9pz.A02 = migColorSchemeA0o;
                c9jxA05.A02.set(0);
                c9pz.A00 = C8r4.A00(this, 30);
                lithoView3.A11(c9jxA05.A2N());
            }
        } else {
            LithoView lithoView4 = this.A03;
            if (lithoView4 != null) {
                lithoView4.setVisibility(8);
            }
        }
        ViewGroup.LayoutParams layoutParams = A00().getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            int i6 = c189698wd.A02;
            Resources resources = getResources();
            marginLayoutParams2.bottomMargin = i6 == 0 ? resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d) : resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d) + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190072);
        }
        boolean z2 = c189698wd.A06;
        FbTextView fbTextView = this.A09;
        if (z2) {
            if (fbTextView == null) {
                Context context2 = getContext();
                FbTextView fbTextView2 = new FbTextView(context2);
                this.A09 = fbTextView2;
                fbTextView2.setText(2132025425);
                FbTextView fbTextView3 = this.A09;
                if (fbTextView3 != null) {
                    fbTextView3.setTextColor(context2.getColor(C01872._name_removed__res_0x7f1801fb));
                }
                FbTextView fbTextView4 = this.A09;
                if (fbTextView4 != null) {
                    fbTextView4.setTextSize(2, 12.0f);
                }
                FbTextView fbTextView5 = this.A09;
                if (fbTextView5 != null) {
                    fbTextView5.setGravity(17);
                }
                int dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                FbTextView fbTextView6 = this.A09;
                if (fbTextView6 != null) {
                    fbTextView6.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                    return;
                }
                return;
            }
            i4 = 0;
        } else if (fbTextView == null) {
            return;
        } else {
            i4 = 8;
        }
        fbTextView.setVisibility(i4);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(254775322);
        super.onAttachedToWindow();
        FbUserSession fbUserSession = this.A0B;
        InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(fbUserSession, 68165);
        C8GR c8gr = (C8GR) interfaceC22289Aj9;
        c8gr.A02 = getResources().getConfiguration().orientation;
        for (InterfaceC22214Ahr interfaceC22214Ahr : c8gr.A0d) {
            if (interfaceC22214Ahr instanceof C1916791i) {
                C1916791i c1916791i = (C1916791i) interfaceC22214Ahr;
                if (c1916791i.f625$t == 0) {
                    C8GI.A0C((C8GI) c1916791i.A00);
                }
            }
        }
        C8GR.A03(c8gr);
        ((C8r3) this.A0H.getValue()).A0Z(this);
        interfaceC22289Aj9.A6M(this.A0J);
        ((C8J7) AbstractC29061Hl.A06(fbUserSession, 66071)).A08(this.A0L);
        C0DX.A0C(1686329983, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(this.A0H);
        c176168KfA0k.A0a(C176168Kf.A01(c176168KfA0k, Boolean.valueOf(AbstractC93734aB.A0B(this).getResources().getBoolean(R.bool._name_removed__res_0x7f050006)), null));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(493064023);
        FbUserSession fbUserSession = this.A0B;
        ((InterfaceC22289Aj9) AbstractC29061Hl.A06(fbUserSession, 68165)).Cov(this.A0J);
        ((C8J7) AbstractC29061Hl.A06(fbUserSession, 66071)).A09(this.A0L);
        A05((C189698wd) null);
        if (this.A06 != null) {
            A01(this);
        }
        ((C8r3) this.A0H.getValue()).A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-1370577344, iA06);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1142179957);
        super.onSizeChanged(i, i2, i3, i4);
        C8GR c8grA00 = C176168Kf.A00((C176168Kf) this.A0H.getValue());
        if (c8grA00.A04 != i) {
            c8grA00.A04 = i;
            Iterator it = c8grA00.A0d.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        C0DX.A0C(1772692553, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveDrawerContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        final int i2 = 1;
        C24750yX.A0G(context, 1);
        this.A0B = AbstractC175878It.A01(this, "ActiveDrawerContainer");
        this.A0D = AbstractC165607oQ.A0O();
        this.A0C = C273318u.A01(AbstractC93734aB.A0B(this), 66204);
        this.A0I = C273318u.A00(66848);
        this.A0H = C186548qD.A00(C0RG.A0C, this, 14);
        final int i3 = 3;
        this.A0L = new C1916691h(this, 3);
        final int i4 = 0;
        this.A0K = new InterfaceC22107Afp(this, i4) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i4;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i5) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i5 == 3 || i5 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i5);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer322222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr322222222 = CoordinatorLayout.A0M;
                            C0K4 c0k4222222222 = activeDrawerContainer322222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer52222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr52222 = CoordinatorLayout.A0M;
                            C0K4 c0k432222 = activeDrawerContainer52222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222)).A04(i42);
                            C176168Kf c176168KfA0k22222 = AbstractC165607oQ.A0k(c0k432222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k22222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k22222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer522222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr522222 = CoordinatorLayout.A0M;
                        C0K4 c0k4322222 = activeDrawerContainer522222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222)).A04(i42);
                        C176168Kf c176168KfA0k222222 = AbstractC165607oQ.A0k(c0k4322222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer3222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr3222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k42222222222 = activeDrawerContainer3222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer32222222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr32222222222 = CoordinatorLayout.A0M;
                C0K4 c0k422222222222 = activeDrawerContainer32222222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222)).A04(i42);
            }
        };
        this.A0G = new InterfaceC22107Afp(this, i3) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i3;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i5) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i5 == 3 || i5 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i5);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer32222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr32222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k422222222222 = activeDrawerContainer32222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer522222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr522222 = CoordinatorLayout.A0M;
                            C0K4 c0k4322222 = activeDrawerContainer522222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222)).A04(i42);
                            C176168Kf c176168KfA0k222222 = AbstractC165607oQ.A0k(c0k4322222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k222222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k222222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer5222222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr5222222 = CoordinatorLayout.A0M;
                        C0K4 c0k43222222 = activeDrawerContainer5222222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222)).A04(i42);
                        C176168Kf c176168KfA0k2222222 = AbstractC165607oQ.A0k(c0k43222222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer322222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr322222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k4222222222222 = activeDrawerContainer322222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer3222222222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr3222222222222 = CoordinatorLayout.A0M;
                C0K4 c0k42222222222222 = activeDrawerContainer3222222222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222)).A04(i42);
            }
        };
        final int i5 = 2;
        this.A0F = new InterfaceC22107Afp(this, i5) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i5;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i52) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i52 == 3 || i52 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i52);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer3222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr3222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k42222222222222 = activeDrawerContainer3222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer5222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr5222222 = CoordinatorLayout.A0M;
                            C0K4 c0k43222222 = activeDrawerContainer5222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222)).A04(i42);
                            C176168Kf c176168KfA0k2222222 = AbstractC165607oQ.A0k(c0k43222222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k2222222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k2222222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer52222222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr52222222 = CoordinatorLayout.A0M;
                        C0K4 c0k432222222 = activeDrawerContainer52222222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222222)).A04(i42);
                        C176168Kf c176168KfA0k22222222 = AbstractC165607oQ.A0k(c0k432222222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer32222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr32222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k422222222222222 = activeDrawerContainer32222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer322222222222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr322222222222222 = CoordinatorLayout.A0M;
                C0K4 c0k4222222222222222 = activeDrawerContainer322222222222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222)).A04(i42);
            }
        };
        this.A0E = new InterfaceC22107Afp(this, i2) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i2;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i52) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i52 == 3 || i52 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i52);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer322222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr322222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k4222222222222222 = activeDrawerContainer322222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer52222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr52222222 = CoordinatorLayout.A0M;
                            C0K4 c0k432222222 = activeDrawerContainer52222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222222)).A04(i42);
                            C176168Kf c176168KfA0k22222222 = AbstractC165607oQ.A0k(c0k432222222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k22222222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k22222222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer522222222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr522222222 = CoordinatorLayout.A0M;
                        C0K4 c0k4322222222 = activeDrawerContainer522222222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222222)).A04(i42);
                        C176168Kf c176168KfA0k222222222 = AbstractC165607oQ.A0k(c0k4322222222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer3222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr3222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k42222222222222222 = activeDrawerContainer3222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer32222222222222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr32222222222222222 = CoordinatorLayout.A0M;
                C0K4 c0k422222222222222222 = activeDrawerContainer32222222222222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222)).A04(i42);
            }
        };
        this.A0J = new C1916791i(this, 4);
        A03();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveDrawerContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        final int i = 1;
        C24750yX.A0G(context, 1);
        this.A0B = AbstractC175878It.A01(this, "ActiveDrawerContainer");
        this.A0D = C273518x.A00(65727);
        Context context2 = getContext();
        C24750yX.A0C(context2);
        this.A0C = C273318u.A01(context2, 66204);
        this.A0I = C273318u.A00(66848);
        this.A0H = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 14));
        final int i2 = 3;
        this.A0L = new C1916691h(this, 3);
        final int i3 = 0;
        this.A0K = new InterfaceC22107Afp(this, i3) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i3;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i52) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i52 == 3 || i52 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i52);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer32222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr32222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k422222222222222222 = activeDrawerContainer32222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer522222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr522222222 = CoordinatorLayout.A0M;
                            C0K4 c0k4322222222 = activeDrawerContainer522222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222222)).A04(i42);
                            C176168Kf c176168KfA0k222222222 = AbstractC165607oQ.A0k(c0k4322222222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k222222222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k222222222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer5222222222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr5222222222 = CoordinatorLayout.A0M;
                        C0K4 c0k43222222222 = activeDrawerContainer5222222222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222222)).A04(i42);
                        C176168Kf c176168KfA0k2222222222 = AbstractC165607oQ.A0k(c0k43222222222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer322222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr322222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k4222222222222222222 = activeDrawerContainer322222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer3222222222222222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr3222222222222222222 = CoordinatorLayout.A0M;
                C0K4 c0k42222222222222222222 = activeDrawerContainer3222222222222222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222222)).A04(i42);
            }
        };
        this.A0G = new InterfaceC22107Afp(this, i2) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i2;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i52) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i52 == 3 || i52 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i52);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer3222222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr3222222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k42222222222222222222 = activeDrawerContainer3222222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer5222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr5222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k43222222222 = activeDrawerContainer5222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222222)).A04(i42);
                            C176168Kf c176168KfA0k2222222222 = AbstractC165607oQ.A0k(c0k43222222222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k2222222222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k2222222222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer52222222222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr52222222222 = CoordinatorLayout.A0M;
                        C0K4 c0k432222222222 = activeDrawerContainer52222222222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222222222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222222222)).A04(i42);
                        C176168Kf c176168KfA0k22222222222 = AbstractC165607oQ.A0k(c0k432222222222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer32222222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr32222222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k422222222222222222222 = activeDrawerContainer32222222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer322222222222222222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr322222222222222222222 = CoordinatorLayout.A0M;
                C0K4 c0k4222222222222222222222 = activeDrawerContainer322222222222222222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222222222)).A04(i42);
            }
        };
        final int i4 = 2;
        this.A0F = new InterfaceC22107Afp(this, i4) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i4;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i52) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i52 == 3 || i52 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i52);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer322222222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr322222222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k4222222222222222222222 = activeDrawerContainer322222222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer52222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr52222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k432222222222 = activeDrawerContainer52222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k432222222222)).A04(i42);
                            C176168Kf c176168KfA0k22222222222 = AbstractC165607oQ.A0k(c0k432222222222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k22222222222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k22222222222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer522222222222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr522222222222 = CoordinatorLayout.A0M;
                        C0K4 c0k4322222222222 = activeDrawerContainer522222222222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222222222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222222222)).A04(i42);
                        C176168Kf c176168KfA0k222222222222 = AbstractC165607oQ.A0k(c0k4322222222222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer3222222222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr3222222222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k42222222222222222222222 = activeDrawerContainer3222222222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer32222222222222222222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr32222222222222222222222 = CoordinatorLayout.A0M;
                C0K4 c0k422222222222222222222222 = activeDrawerContainer32222222222222222222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222222222)).A04(i42);
            }
        };
        this.A0E = new InterfaceC22107Afp(this, i) { // from class: X.8sq

            /* renamed from: $t */
            public final int f544$t;
            public final Object A00;

            {
                this.f544$t = i;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22107Afp
            public void CUs(View view, float f) {
                switch (this.f544$t) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    default:
                        ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0d(f);
                        break;
                    case 3:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr2 = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        AbstractC165607oQ.A0k(c0k4).A0d(f);
                        AbstractC29061Hl.A06(activeDrawerContainer2.A0B, 68165);
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        view.getHeight();
                        C176168Kf.A00(c176168KfA0k);
                        break;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // p000X.InterfaceC22107Afp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CWJ(View view, String str, int i42, int i52) {
                InterfaceC22286Aj6 interfaceC22286Aj6A00;
                ActiveDrawerContainer activeDrawerContainer;
                ViewGroup viewGroup;
                int i6;
                InterfaceC22286Aj6 interfaceC22286Aj6;
                switch (this.f544$t) {
                    case 0:
                        ActiveDrawerContainer activeDrawerContainer2 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr = CoordinatorLayout.A0M;
                        C0K4 c0k4 = activeDrawerContainer2.A0H;
                        C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(c0k4);
                        if (i42 == 4 && ((i52 == 3 || i52 == 0) && (str.equals("outside_swipe") || str.equals("inside_swipe")))) {
                            AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c176168KfA0k.A0E).A01, "DRAWER_SWIPE_OPEN");
                        }
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k4)).BpI();
                        AbstractC165607oQ.A0k(c0k4).A0f(i42, str, i52);
                        return;
                    case 1:
                        if (view instanceof C191348zX) {
                            interfaceC22286Aj6A00 = ((C191348zX) view).A00();
                            if ((i42 == 0 || i42 == 3) && interfaceC22286Aj6A00 != null) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                Class[] clsArr2 = CoordinatorLayout.A0M;
                                break;
                            }
                            ActiveDrawerContainer activeDrawerContainer32222222222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr32222222222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k422222222222222222222222 = activeDrawerContainer32222222222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k422222222222222222222222)).A04(i42);
                        }
                        return;
                    case 2:
                        if (!(view instanceof C191348zX)) {
                            return;
                        }
                        InterfaceC22286Aj6 interfaceC22286Aj6A002 = ((C191348zX) view).A00();
                        if (i42 != 4) {
                            if (i42 == 0 || i42 == 3) {
                                if (interfaceC22286Aj6A002 != null) {
                                    ActiveDrawerContainer activeDrawerContainer4 = (ActiveDrawerContainer) this.A00;
                                    Class[] clsArr4 = CoordinatorLayout.A0M;
                                    AbstractC165607oQ.A0k(activeDrawerContainer4.A0H).A0g(interfaceC22286Aj6A002, str);
                                }
                                viewGroup = (ViewGroup) view;
                                i6 = 393216;
                            }
                            viewGroup.setDescendantFocusability(i6);
                            ActiveDrawerContainer activeDrawerContainer522222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr522222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k4322222222222 = activeDrawerContainer522222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4322222222222)).A04(i42);
                            C176168Kf c176168KfA0k222222222222 = AbstractC165607oQ.A0k(c0k4322222222222);
                            if (i42 != 1) {
                                C176168Kf.A00(c176168KfA0k222222222222).Cfm(((C8QY) C273418w.A0D(c176168KfA0k222222222222.A05)).A02());
                                return;
                            }
                            return;
                        }
                        ActiveDrawerContainer activeDrawerContainer6 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr6 = CoordinatorLayout.A0M;
                        AbstractC29061Hl.A06(activeDrawerContainer6.A0B, 66071);
                        view.getHeight();
                        C176168Kf.A00(AbstractC165607oQ.A0k(activeDrawerContainer6.A0H));
                        viewGroup = (ViewGroup) view;
                        i6 = 131072;
                        viewGroup.setDescendantFocusability(i6);
                        ActiveDrawerContainer activeDrawerContainer5222222222222 = (ActiveDrawerContainer) this.A00;
                        Class[] clsArr5222222222222 = CoordinatorLayout.A0M;
                        C0K4 c0k43222222222222 = activeDrawerContainer5222222222222.A0H;
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222222222)).BpI();
                        C176168Kf.A00(AbstractC165607oQ.A0k(c0k43222222222222)).A04(i42);
                        C176168Kf c176168KfA0k2222222222222 = AbstractC165607oQ.A0k(c0k43222222222222);
                        if (i42 != 1) {
                        }
                        break;
                    default:
                        if (view instanceof C191348zX) {
                            C191348zX c191348zX = (C191348zX) view;
                            interfaceC22286Aj6A00 = c191348zX.A00();
                            if (i42 == 0 || i42 == 3) {
                                activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                                ActiveDrawerContainer.A01(activeDrawerContainer);
                                activeDrawerContainer.removeView(view);
                                InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(activeDrawerContainer.A0B, 68165);
                                if (interfaceC22286Aj6A00 == null || (interfaceC22286Aj6 = ((C8GR) interfaceC22289Aj9).A08) == null || interfaceC22286Aj6A00.equals(interfaceC22286Aj6)) {
                                    activeDrawerContainer.A06 = null;
                                }
                                ((C190598yG) C28231Dh.A01(AbstractC93734aB.A0B(activeDrawerContainer), 67472)).A02(c191348zX.A05.A0L);
                                if (interfaceC22286Aj6A00 != null) {
                                }
                            } else if (i42 == 4) {
                                ActiveDrawerContainer.A01((ActiveDrawerContainer) this.A00);
                            }
                            ActiveDrawerContainer activeDrawerContainer322222222222222222222222 = (ActiveDrawerContainer) this.A00;
                            Class[] clsArr322222222222222222222222 = CoordinatorLayout.A0M;
                            C0K4 c0k4222222222222222222222222 = activeDrawerContainer322222222222222222222222.A0H;
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222222222222)).BpI();
                            C176168Kf.A00(AbstractC165607oQ.A0k(c0k4222222222222222222222222)).A04(i42);
                        }
                        return;
                }
                AbstractC165607oQ.A0k(activeDrawerContainer.A0H).A0g(interfaceC22286Aj6A00, str);
                ActiveDrawerContainer activeDrawerContainer3222222222222222222222222 = (ActiveDrawerContainer) this.A00;
                Class[] clsArr3222222222222222222222222 = CoordinatorLayout.A0M;
                C0K4 c0k42222222222222222222222222 = activeDrawerContainer3222222222222222222222222.A0H;
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222222222222)).BpI();
                C176168Kf.A00(AbstractC165607oQ.A0k(c0k42222222222222222222222222)).A04(i42);
            }
        };
        this.A0J = new C1916791i(this, 4);
        A03();
    }
}
