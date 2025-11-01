package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.widget.CustomFrameLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.72d */
/* loaded from: classes4.dex */
public final class C1513172d {
    public boolean A00;
    public boolean A01;
    public final C273418w A02;
    public final C1513272e A03;
    public final Integer A04;
    public final boolean A05;
    public final LifecycleOwner A06;
    public final LithoView A07;
    public final LithoView A08;
    public final LithoView A09;
    public final InterfaceC78153k7 A0A;

    public C1513172d(Context context, LifecycleOwner lifecycleOwner, Integer num, boolean z, boolean z2, boolean z3) {
        String str;
        C24750yX.A0G(lifecycleOwner, 2);
        this.A06 = lifecycleOwner;
        this.A05 = z;
        this.A04 = num;
        this.A02 = C273318u.A01(context, 65552);
        C1071551n c1071551n = new C1071551n(lifecycleOwner);
        this.A0A = c1071551n;
        final C1513272e c1513272e = new C1513272e(context);
        this.A03 = c1513272e;
        LithoView lithoViewA00 = LithoView.A00(context, lifecycleOwner, null, c1071551n);
        this.A08 = lithoViewA00;
        lithoViewA00.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        lithoViewA00.setVisibility(8);
        LithoView lithoViewA002 = LithoView.A00(context, lifecycleOwner, null, c1071551n);
        this.A09 = lithoViewA002;
        LithoView lithoViewA003 = LithoView.A00(context, lifecycleOwner, null, c1071551n);
        this.A07 = lithoViewA003;
        C1513572i c1513572iA0U = c1513272e.A06;
        C1513572i c1513572i = c1513572iA0U;
        c1513572iA0U = c1513572iA0U == null ? c1513272e.A0U() : c1513572iA0U;
        c1513572iA0U.A02 = lithoViewA003;
        CustomFrameLayout customFrameLayout = c1513572iA0U.A04;
        if (customFrameLayout != null) {
            customFrameLayout.addView(lithoViewA003);
        }
        C1513572i c1513572iA0U2 = c1513572i == null ? c1513272e.A0U() : c1513572i;
        ViewGroup viewGroup = (ViewGroup) lithoViewA002.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(lithoViewA002);
        }
        CustomFrameLayout customFrameLayout2 = c1513572iA0U2.A05;
        if (customFrameLayout2 == null) {
            str = "headerContainer";
        } else {
            customFrameLayout2.addView(lithoViewA002);
            FbFrameLayout fbFrameLayout = (c1513572i == null ? c1513272e.A0U() : c1513572i).A03;
            if (fbFrameLayout != null) {
                fbFrameLayout.addView(lithoViewA00);
                (c1513572i == null ? c1513272e.A0U() : c1513572i).setOnTouchListener(new View.OnTouchListener() { // from class: X.732
                    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
                    @Override // android.view.View.OnTouchListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        C24750yX.A0G(motionEvent, 1);
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        int rawY = (int) motionEvent.getRawY();
                        C1513272e c1513272e2 = c1513272e;
                        ViewGroup.LayoutParams layoutParams = c1513272e2.A0U().getLayoutParams();
                        if (layoutParams == null) {
                            throw AnonymousClass001.A0O();
                        }
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked == 0) {
                            c1513272e2.A03 = rawY;
                            VelocityTracker velocityTracker = c1513272e2.A04;
                            if (velocityTracker == null) {
                                c1513272e2.A04 = VelocityTracker.obtain();
                            } else {
                                velocityTracker.clear();
                            }
                            C1513272e.A01(motionEvent, c1513272e2);
                            c1513272e2.A03 = rawY;
                            return true;
                        }
                        boolean z4 = false;
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                C1513272e.A01(motionEvent, c1513272e2);
                                int i = c1513272e2.A03;
                                int iAbs = Math.abs(rawY - i);
                                int i2 = layoutParams.height;
                                int iMax = rawY > i ? Math.max(i2 - iAbs, c1513272e2.A00) : Math.min(i2 + iAbs, C1513272e.A00(c1513272e2));
                                c1513272e2.A03 = rawY;
                                if (i2 != iMax) {
                                    layoutParams.height = iMax;
                                    c1513272e2.A0U().requestLayout();
                                    C1513272e.A02(c1513272e2, (iMax - c1513272e2.A00) / (C1513272e.A00(c1513272e2) - c1513272e2.A00));
                                }
                                return true;
                            }
                            if (actionMasked != 3 && actionMasked != 4) {
                                return false;
                            }
                        }
                        if (c1513272e2.A04 != null) {
                            C1513272e.A01(motionEvent, c1513272e2);
                            VelocityTracker velocityTracker2 = c1513272e2.A04;
                            if (velocityTracker2 != null) {
                                velocityTracker2.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                float yVelocity = velocityTracker2.getYVelocity(pointerId);
                                velocityTracker2.recycle();
                                c1513272e2.A04 = null;
                                if (Math.abs(yVelocity) > 100.0f) {
                                    if (yVelocity > 0.0f) {
                                        z4 = true;
                                    }
                                } else if (layoutParams.height < (c1513272e2.A00 + C1513272e.A00(c1513272e2)) / 2) {
                                }
                            }
                        }
                        c1513272e2.A0V(z4);
                        return true;
                    }
                });
                (c1513572i == null ? c1513272e.A0U() : c1513572i).A07 = z2;
                (c1513572i == null ? c1513272e.A0U() : c1513572i).A0E = z3;
                c1513272e.A05 = new C1514772y(lithoViewA002, 100L);
                return;
            }
            str = "handleContainer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A00(ViewGroup viewGroup, C1513172d c1513172d) {
        viewGroup.removeView(c1513172d.A03);
        c1513172d.A08.A10(new C479929i());
        c1513172d.A09.A10(new C479929i());
        c1513172d.A07.A10(new C479929i());
        c1513172d.A00 = false;
        c1513172d.A01 = false;
    }

    public static final void A01(LifecycleOwner lifecycleOwner, C1GB c1gb, LithoView lithoView, InterfaceC78153k7 interfaceC78153k7) {
        ComponentTree componentTree = lithoView.A00;
        if (componentTree != null) {
            componentTree.A0L(c1gb);
            return;
        }
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gb, lithoView.A0A);
        anonymousClass209A01.A05 = interfaceC78153k7;
        anonymousClass209A01.A02 = lifecycleOwner;
        lithoView.A12(anonymousClass209A01.A00());
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(ViewGroup viewGroup, InterfaceC1518978u interfaceC1518978u) {
        boolean z;
        C24750yX.A0G(viewGroup, 0);
        boolean z2 = this.A00;
        int iIntValue = ((C70B) interfaceC1518978u.AW9(C70B.class)).A00;
        if (z2) {
            C1513272e c1513272e = this.A03;
            Integer num = this.A04;
            if (num != null) {
                iIntValue = num.intValue();
            }
            if (c1513272e.A00 != iIntValue) {
                c1513272e.A00 = iIntValue;
                if (c1513272e.A08) {
                    c1513272e.A0U().getLayoutParams().height = iIntValue;
                    c1513272e.A0U().requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        C1513272e c1513272e2 = this.A03;
        Integer num2 = this.A04;
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        C7Jb c7Jb = (C7Jb) interfaceC1518978u.AWb(C7Jb.class);
        C70B c70b = (C70B) interfaceC1518978u.AW9(C70B.class);
        if (!this.A05 || c70b.A01) {
            z = false;
        } else {
            z = true;
            if (c7Jb != null && c7Jb.A00) {
            }
        }
        c1513272e2.A00 = iIntValue;
        ViewGroup.LayoutParams layoutParams = c1513272e2.A0U().getLayoutParams();
        if (z) {
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            C56617SLs c56617SLs = new C56617SLs(c1513272e2, true, true);
            c1513272e2.A09.A00(c56617SLs, new C22405Al5(c1513272e2, 15), c1513272e2.A00);
        } else {
            if (layoutParams != null) {
                layoutParams.height = iIntValue;
            }
            InterfaceC60152UAw interfaceC60152UAw = c1513272e2.A07;
            if (interfaceC60152UAw != null) {
                interfaceC60152UAw.CLj(true);
                interfaceC60152UAw.C8K(iIntValue);
            }
            InterfaceC60152UAw interfaceC60152UAw2 = c1513272e2.A07;
            if (interfaceC60152UAw2 != null) {
                interfaceC60152UAw2.CIV(iIntValue);
            }
        }
        C1513272e.A02(c1513272e2, 0.0f);
        viewGroup.addView(c1513272e2);
        this.A00 = true;
    }

    public final void A03(ViewGroup viewGroup, InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(viewGroup, 0);
        if (!this.A00 || this.A01) {
            return;
        }
        this.A01 = true;
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A02);
        C7Jb c7Jb = (C7Jb) interfaceC1518978u.AWb(C7Jb.class);
        C70B c70b = (C70B) interfaceC1518978u.AW9(C70B.class);
        if (this.A05 && !c70b.A02 && (c7Jb == null || !c7Jb.A01)) {
            C1513272e c1513272e = this.A03;
            c1513272e.A09.A00(new C56616SLr(c1513272e, new C187438rn(16, viewGroup, this)), new C22405Al5(c1513272e, 14), 0);
            return;
        }
        C7Jb c7Jb2 = (C7Jb) interfaceC1518978u.AWb(C7Jb.class);
        AnonymousClass704 anonymousClass704 = (AnonymousClass704) interfaceC1518978u.AWb(AnonymousClass704.class);
        C70D c70d = (C70D) interfaceC1518978u.AWb(C70D.class);
        C70F c70f = (C70F) interfaceC1518978u.AWb(C70F.class);
        if (((anonymousClass704 == null || !anonymousClass704.A02 || (c70d != null && c70d.A03)) && (c70f == null || !c70f.A06)) || c7Jb2 == null || !c7Jb2.A01 || !c7Jb2.A00) {
            C1513272e c1513272e2 = this.A03;
            C24750yX.A0G(C160507fc.A00, 1);
            InterfaceC60152UAw interfaceC60152UAw = c1513272e2.A07;
            if (interfaceC60152UAw != null) {
                interfaceC60152UAw.CLj(false);
                interfaceC60152UAw.C8K(0);
            }
            InterfaceC60152UAw interfaceC60152UAw2 = c1513272e2.A07;
            if (interfaceC60152UAw2 != null) {
                interfaceC60152UAw2.Bw4();
            }
        }
        A00(viewGroup, this);
    }

    @NeverInline
    public final void A04(C1GB c1gb) {
        C24750yX.A0G(c1gb, 0);
        A01(this.A06, c1gb, this.A07, this.A0A);
    }

    @NeverInline
    public final void A05(C1GB c1gb) {
        LithoView lithoView = this.A08;
        if (lithoView.getVisibility() != 0) {
            lithoView.setVisibility(0);
        }
        A01(this.A06, c1gb, lithoView, this.A0A);
    }

    @NeverInline
    public final void A06(C1GB c1gb) {
        A01(this.A06, c1gb, this.A09, this.A0A);
    }

    public final void A07(InterfaceC163947lK interfaceC163947lK) {
        C24750yX.A0G(interfaceC163947lK, 0);
        C1513272e c1513272e = this.A03;
        C1513572i c1513572iA0U = c1513272e.A06;
        if (c1513572iA0U == null) {
            c1513572iA0U = c1513272e.A0U();
        }
        c1513572iA0U.A06 = interfaceC163947lK;
    }
}
