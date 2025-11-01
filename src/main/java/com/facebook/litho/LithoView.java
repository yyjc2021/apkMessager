package com.facebook.litho;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import java.lang.ref.WeakReference;
import java.util.Deque;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC42311tU;
import p000X.AbstractC44311x6;
import p000X.AbstractC45221yi;
import p000X.AbstractC460220k;
import p000X.AbstractC52182Sx;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass050;
import p000X.AnonymousClass209;
import p000X.C0CM;
import p000X.C0MY;
import p000X.C0RG;
import p000X.C113535Ug;
import p000X.C18N;
import p000X.C18O;
import p000X.C1GB;
import p000X.C20H;
import p000X.C20L;
import p000X.C20X;
import p000X.C29Z;
import p000X.C2HB;
import p000X.C2IU;
import p000X.C2Nt;
import p000X.C35R;
import p000X.C41671s5;
import p000X.C41681s6;
import p000X.C42211tF;
import p000X.C459220a;
import p000X.C79313mN;
import p000X.InterfaceC48722Cv;
import p000X.InterfaceC75733dX;
import p000X.InterfaceC78153k7;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class LithoView extends BaseMountingView {
    public static final int[] A0D = new int[2];
    public ComponentTree A00;
    public ComponentTree A01;
    public C113535Ug A02;
    public InterfaceC75733dX A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C41681s6 A0A;
    public final AccessibilityManager A0B;
    public final C42211tF A0C;

    public LithoView(C41681s6 c41681s6) {
        this(c41681s6, (AttributeSet) null);
    }

    public static LithoView A00(Context context, LifecycleOwner lifecycleOwner, C1GB c1gb, InterfaceC78153k7 interfaceC78153k7) {
        return A02(lifecycleOwner, c1gb, new C41681s6(context), interfaceC78153k7);
    }

    public static LithoView A01(Context context, C1GB c1gb) {
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        lithoView.A13(ComponentTree.A01(c1gb, new C41681s6(context)).A00());
        return lithoView;
    }

    public static LithoView A02(LifecycleOwner lifecycleOwner, C1GB c1gb, C41681s6 c41681s6, InterfaceC78153k7 interfaceC78153k7) {
        LithoView lithoView = new LithoView(c41681s6, (AttributeSet) null);
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gb, c41681s6);
        anonymousClass209A01.A05 = interfaceC78153k7;
        anonymousClass209A01.A02 = lifecycleOwner;
        lithoView.A13(anonymousClass209A01.A00());
        return lithoView;
    }

    public static LithoView A03(C1GB c1gb, C41681s6 c41681s6) {
        LithoView lithoView = new LithoView(c41681s6, (AttributeSet) null);
        lithoView.A13(ComponentTree.A01(c1gb, c41681s6).A00());
        return lithoView;
    }

    public static LithoView A04(C41681s6 c41681s6, ComponentTree componentTree) {
        LithoView lithoView = new LithoView(c41681s6, (AttributeSet) null);
        lithoView.A13(componentTree);
        return lithoView;
    }

    private void A05() {
        A06(this, this.A07);
    }

    public static void A06(ViewGroup viewGroup, boolean z) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof LithoView) {
                LithoView lithoView = (LithoView) childAt;
                boolean z2 = lithoView.A07;
                if (z) {
                    if (!z2) {
                        lithoView.onAttachedToWindow();
                        lithoView.A07 = true;
                        lithoView.A05();
                    }
                } else if (z2) {
                    lithoView.A07 = false;
                    lithoView.onDetachedFromWindow();
                    lithoView.A05();
                }
            } else if (childAt instanceof ViewGroup) {
                A06((ViewGroup) childAt, z);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 com.facebook.litho.LithoView) */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean A07(LithoView lithoView) {
        boolean z;
        boolean z2;
        synchronized (lithoView) {
            ComponentTree componentTree = lithoView.A00;
            if (componentTree != null) {
                synchronized (componentTree) {
                    z2 = componentTree.A08 != null;
                }
                z = z2;
            }
        }
        return z;
    }

    @Override // p000X.AbstractC65272xU
    public String A0Q() {
        C1GB c1gb;
        ComponentTree componentTree = this.A00;
        if (componentTree != null) {
            synchronized (componentTree) {
                c1gb = componentTree.A03;
            }
            if (c1gb != null) {
                return C29Z.A00(c1gb.getClass());
            }
        }
        return null;
    }

    @Override // com.facebook.litho.BaseMountingView
    public C2HB A0e() {
        ComponentTree componentTree = this.A00;
        if (componentTree == null) {
            return null;
        }
        return componentTree.A06;
    }

    @Override // com.facebook.litho.BaseMountingView
    public C20H A0f() {
        ComponentTree componentTree = this.A00;
        if (componentTree == null) {
            return null;
        }
        return componentTree.BLf();
    }

    @Override // com.facebook.litho.BaseMountingView
    public AnonymousClass050 A0g() {
        ComponentTree componentTree = this.A00;
        if (componentTree != null) {
            return componentTree.A0V.A03.A01;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // com.facebook.litho.BaseMountingView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0h() {
        int i;
        int i2;
        boolean[] zArr;
        boolean[] zArr2;
        View view;
        int right;
        int width;
        int paddingRight;
        boolean[] zArr3;
        C113535Ug c113535Ug = this.A02;
        if (c113535Ug != null) {
            AbstractC52182Sx abstractC52182Sx = c113535Ug.A00;
            if (!AbstractC45221yi.A00(abstractC52182Sx) || (zArr3 = c113535Ug.A04) == null || zArr3[0]) {
                i = 0;
            } else {
                abstractC52182Sx.A01("_firstmount", "_start", c113535Ug.A01);
                i = 1;
            }
        }
        C113535Ug c113535Ug2 = this.A02;
        if (c113535Ug2 != null) {
            AbstractC52182Sx abstractC52182Sx2 = c113535Ug2.A00;
            if (!AbstractC45221yi.A00(abstractC52182Sx2) || (zArr = c113535Ug2.A04) == null || !zArr[0] || (zArr2 = c113535Ug2.A05) == null || zArr2[0] || (view = (View) getParent()) == null) {
                i2 = 0;
            } else {
                if (!c113535Ug2.A02) {
                    if (c113535Ug2.A03) {
                        right = getBottom();
                        width = view.getHeight();
                        paddingRight = view.getPaddingBottom();
                    } else {
                        right = getRight();
                        width = view.getWidth();
                        paddingRight = view.getPaddingRight();
                    }
                    if (right >= width - paddingRight) {
                    }
                }
                abstractC52182Sx2.A01("_lastmount", "_start", c113535Ug2.A01);
                i2 = 2;
            }
        }
        return Integer.valueOf(i | i2);
    }

    @Override // com.facebook.litho.BaseMountingView
    public void A0i() {
        ComponentTree componentTree = this.A00;
        if (componentTree != null) {
            componentTree.A0H();
        }
        A0c(true);
        AccessibilityManager accessibilityManager = this.A0B;
        C42211tF c42211tF = this.A0C;
        if (c42211tF != null) {
            C0CM c0cm = new C0CM();
            c0cm.A00 = c42211tF;
            accessibilityManager.addAccessibilityStateChangeListener(c0cm);
        }
    }

    @Override // com.facebook.litho.BaseMountingView
    public void A0j() {
        super.A0j();
        ComponentTree componentTree = this.A00;
        if (componentTree != null) {
            componentTree.A0I();
        }
        AccessibilityManager accessibilityManager = this.A0B;
        C42211tF c42211tF = this.A0C;
        if (c42211tF != null) {
            C0CM c0cm = new C0CM();
            c0cm.A00 = c42211tF;
            accessibilityManager.removeAccessibilityStateChangeListener(c0cm);
        }
    }

    @Override // com.facebook.litho.BaseMountingView
    public void A0o(int i, int i2, int i3, int i4) {
        ComponentTree componentTree = this.A00;
        if (componentTree == null || componentTree.BaW()) {
            throw AnonymousClass001.A0P("Trying to layout a LithoView holding onto a released ComponentTree");
        }
        if (this.A04 || this.A00.A06 == null) {
            int iMax = Math.max(0, ((i3 - i) - getPaddingRight()) - getPaddingLeft());
            int iMax2 = Math.max(0, ((i4 - i2) - getPaddingTop()) - getPaddingBottom());
            this.A00.A0T(A0D, View.MeasureSpec.makeMeasureSpec(iMax, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(iMax2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), false);
            this.A06 = false;
            this.A04 = false;
        }
    }

    @Override // com.facebook.litho.BaseMountingView
    public void A0q(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2) {
    }

    @Override // com.facebook.litho.BaseMountingView
    public void A0r(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0P("Should have received wether firs and last mount should be logged");
        }
        int iIntValue = ((Number) obj).intValue();
        if (this.A07) {
            A05();
        }
        if ((iIntValue & 1) != 0) {
            C113535Ug c113535Ug = this.A02;
            c113535Ug.A00.A01("_firstmount", "_end", c113535Ug.A01);
            c113535Ug.A04[0] = true;
        }
        if ((iIntValue & 2) != 0) {
            C113535Ug c113535Ug2 = this.A02;
            c113535Ug2.A00.A01("_lastmount", "_end", c113535Ug2.A01);
            c113535Ug2.A05[0] = true;
        }
    }

    @Override // com.facebook.litho.BaseMountingView
    public boolean A0u() {
        return this.A00 != null;
    }

    @Override // com.facebook.litho.BaseMountingView
    public boolean A0v() {
        ComponentTree componentTree = this.A00;
        return componentTree != null && componentTree.A0V.A03.A01.A0O;
    }

    @Override // com.facebook.litho.BaseMountingView
    public boolean A0w() {
        ComponentTree componentTree = this.A00;
        return componentTree != null && componentTree.A0V.A03.A01.A0a;
    }

    @Deprecated
    public void A0y() {
        AbstractC42311tU.A00();
        if (A07(this)) {
            C2Nt.A00(C0RG.A00, "lithoView:LithoVisibilityEventsControllerFound", "Trying to release a LithoView but a LithoVisibilityEventsController was found, ignoring.");
            return;
        }
        Iterator it = C41671s5.A01(((BaseMountingView) this).A0J).iterator();
        while (it.hasNext()) {
            BaseMountingView baseMountingView = (BaseMountingView) it.next();
            if (baseMountingView instanceof LithoView) {
                ((LithoView) baseMountingView).A0y();
            }
        }
        ComponentTree componentTree = this.A00;
        if (componentTree != null) {
            componentTree.A0J();
            this.A00 = null;
        }
        this.A09 = false;
    }

    public void A0z(LifecycleOwner lifecycleOwner) {
        ComponentTree componentTree = this.A00;
        if (componentTree == null || !AnonymousClass050.defaultInstance.A0M) {
            return;
        }
        ComponentTree.A03(lifecycleOwner, componentTree);
    }

    public void A10(C1GB c1gb) {
        ComponentTree componentTree = this.A00;
        if (componentTree == null) {
            A13(ComponentTree.A01(c1gb, this.A0A).A00());
        } else {
            componentTree.A0L(c1gb);
        }
    }

    public void A11(C1GB c1gb) {
        ComponentTree componentTree = this.A00;
        if (componentTree == null) {
            A13(ComponentTree.A01(c1gb, this.A0A).A00());
        } else {
            componentTree.A0M(c1gb);
        }
    }

    public void A12(ComponentTree componentTree) {
        A13(componentTree);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A13(ComponentTree componentTree) {
        boolean z;
        String str;
        boolean z2;
        AbstractC42311tU.A00();
        if (this.A08) {
            throw AnonymousClass001.A0T("Cannot update ComponentTree while in the middle of measure");
        }
        if (componentTree == null || !componentTree.BaW()) {
            this.A01 = null;
            ComponentTree componentTree2 = this.A00;
            if (componentTree2 == componentTree) {
                if (AnonymousClass050.bindOnSameComponentTree && ((BaseMountingView) this).A08) {
                    ((BaseMountingView) this).A0J.A0E();
                    return;
                }
                return;
            }
            if (componentTree2 == null || componentTree == null) {
                z = true;
            } else {
                int i = componentTree2.A0T;
                z = false;
                if (i != componentTree.A0T) {
                }
            }
            this.A06 = z;
            ((BaseMountingView) this).A09 = true;
            ((BaseMountingView) this).A0G.setEmpty();
            if (this.A00 != null) {
                if (componentTree == null) {
                    A0m();
                } else {
                    A0l();
                }
                ComponentTree componentTree3 = this.A00;
                if (componentTree3.A0F) {
                    componentTree3.A0I();
                }
                ComponentTree componentTree4 = this.A00;
                AbstractC42311tU.A00();
                if (componentTree4.A0F) {
                    throw AnonymousClass001.A0P("Clearing the LithoView while the ComponentTree is attached");
                }
                if (componentTree4.A08 != null) {
                    LithoView lithoView = componentTree4.A07;
                    ((BaseMountingView) lithoView).A07 = false;
                    ((BaseMountingView) lithoView).A0C = false;
                }
                if (componentTree4.A0E) {
                    throw AnonymousClass001.A0T("clearing LithoView while in attach");
                }
                componentTree4.A07 = null;
            }
            this.A00 = componentTree;
            A0n();
            ComponentTree componentTree5 = this.A00;
            if (componentTree5 != null) {
                if (componentTree5.BaW()) {
                    ComponentTree componentTree6 = this.A00;
                    synchronized (componentTree6) {
                        str = componentTree6.A0C;
                    }
                    throw C18O.A0W("Setting a released ComponentTree to a LithoView, released component was: ", str);
                }
                ComponentTree componentTree7 = this.A00;
                AbstractC42311tU.A00();
                if (componentTree7.A07 != this) {
                    InterfaceC78153k7 interfaceC78153k7 = componentTree7.A08;
                    if (interfaceC78153k7 != null) {
                        Integer numBOI = interfaceC78153k7.BOI();
                        if (numBOI != C0RG.A00) {
                            z2 = numBOI != C0RG.A01;
                        }
                        A0s(z2);
                    }
                    LithoView lithoView2 = componentTree7.A07;
                    if (lithoView2 != null) {
                        lithoView2.A13(null);
                    } else if (componentTree7.A0F) {
                        componentTree7.A0I();
                    }
                    Context context = componentTree7.A0V.A0C;
                    if (context != context.getApplicationContext()) {
                        Context context2 = getContext();
                        if (AbstractC460220k.A01(context2) != AbstractC460220k.A01(context)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Base view context differs, view context is: ");
                            sbA0k.append(context2);
                            throw AnonymousClass002.A05(context, ", ComponentTree context is: ", sbA0k);
                        }
                    }
                    componentTree7.A07 = this;
                }
                if (((BaseMountingView) this).A08) {
                    this.A00.A0H();
                } else {
                    requestLayout();
                }
            }
        }
    }

    public void A14(AbstractC52182Sx abstractC52182Sx, String str, boolean[] zArr, boolean[] zArr2, boolean z, boolean z2) {
        C113535Ug c113535Ug = new C113535Ug();
        c113535Ug.A00 = abstractC52182Sx;
        c113535Ug.A01 = str;
        c113535Ug.A04 = zArr;
        c113535Ug.A05 = zArr2;
        c113535Ug.A02 = z;
        c113535Ug.A03 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c113535Ug;
    }

    public synchronized void A15(InterfaceC78153k7 interfaceC78153k7) {
        boolean zA1S;
        ComponentTree componentTree = this.A00;
        if (componentTree != null) {
            synchronized (componentTree) {
                zA1S = AnonymousClass001.A1S(componentTree.A08);
            }
            if (!zA1S) {
                this.A00.A0P(interfaceC78153k7);
            }
        }
    }

    public void A16(boolean z) {
        if (A07(this)) {
            C2Nt.A00(C0RG.A00, "lithoView:LithoVisibilityEventsControllerFound", "Setting visibility hint but a LithoVisibilityEventsController was found, ignoring.");
        } else {
            BaseMountingView.A0F(this, z, true);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            try {
                ComponentsSystrace.A01("LithoView.draw");
            } finally {
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
            }
        }
        try {
            canvas.translate(getPaddingLeft(), getPaddingTop());
            super.draw(canvas);
            InterfaceC75733dX interfaceC75733dX = this.A03;
            if (interfaceC75733dX != null) {
                interfaceC75733dX.CLO();
            }
        } catch (Throwable th) {
            throw new C79313mN(this.A00, th);
        }
    }

    public Deque findTestItems(String str) {
        C35R c35r;
        C20X c20x = ((BaseMountingView) this).A04;
        if (c20x != null) {
            C459220a c459220a = c20x.A01;
            if (c459220a == null || (c35r = (C35R) c459220a.A01) == null) {
                throw AnonymousClass001.A0P("Trying to access TestItems while ComponentsConfiguration.isEndToEndTestRun is false.");
            }
            Map map = c35r.A02;
            if (map == null) {
                throw AnonymousClass001.A0q("Trying to access TestItems while ComponentsConfiguration.isEndToEndTestRun is false.");
            }
            Deque deque = (Deque) map.get(str);
            if (deque != null) {
                return deque;
            }
        }
        return C18N.A11();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x001d A[Catch: all -> 0x0124, PHI: r0
      0x001d: PHI (r0v34 boolean) = (r0v3 boolean), (r0v35 boolean) binds: [B:99:0x001a, B:97:0x0017] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0124, blocks: (B:93:0x0008, B:94:0x000d, B:96:0x0014, B:101:0x001d, B:102:0x0021, B:104:0x0025, B:105:0x0029, B:164:0x0115, B:166:0x0119, B:167:0x011c, B:108:0x0031, B:110:0x0039, B:113:0x0044, B:116:0x004b, B:118:0x0057, B:120:0x005b, B:121:0x0061, B:123:0x0065, B:125:0x006d, B:127:0x0073, B:128:0x007a, B:130:0x0080, B:132:0x0093, B:133:0x00a0, B:135:0x00af, B:136:0x00bc, B:137:0x00c7, B:139:0x00cb, B:141:0x00cf, B:143:0x00d5, B:145:0x00d9, B:148:0x00e5, B:150:0x00f0, B:151:0x00f2, B:156:0x00fe, B:158:0x0106, B:159:0x0108, B:147:0x00dd), top: B:175:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0019  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        C20H c20hA0f;
        C20L c20l;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            try {
                ComponentsSystrace.A01("LithoView.onMeasure");
            } finally {
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
            }
        }
        int width = ((BaseMountingView) this).A01;
        if (width == -1) {
            z = false;
            if (((BaseMountingView) this).A00 != -1) {
                z = true;
                if (width == -1) {
                    width = getWidth();
                }
            }
        }
        int height = ((BaseMountingView) this).A00;
        if (height == -1) {
            height = getHeight();
        }
        ((BaseMountingView) this).A01 = -1;
        ((BaseMountingView) this).A00 = -1;
        if (!z || ((BaseMountingView) this).A09) {
            Object layoutParams = getLayoutParams();
            if (layoutParams instanceof InterfaceC48722Cv) {
                InterfaceC48722Cv interfaceC48722Cv = (InterfaceC48722Cv) layoutParams;
                int iBOh = interfaceC48722Cv.BOh();
                int i3 = AbstractC44311x6.A00;
                if (iBOh != i3) {
                    i = iBOh;
                }
                int iArQ = interfaceC48722Cv.ArQ();
                if (iArQ != i3) {
                    i2 = iArQ;
                }
            }
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            ComponentTree componentTree = this.A01;
            if (componentTree != null && this.A00 == null) {
                A13(componentTree);
                this.A01 = null;
            }
            if (!this.A05 && View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
                this.A04 = true;
                setMeasuredDimension(size, size2);
            } else {
                this.A08 = true;
                ComponentTree componentTree2 = this.A00;
                if (componentTree2 != null) {
                    boolean z2 = this.A05;
                    this.A05 = false;
                    int paddingRight = getPaddingRight() + getPaddingLeft();
                    int mode = View.MeasureSpec.getMode(i);
                    if (mode != 0) {
                        i = View.MeasureSpec.makeMeasureSpec(Math.max(0, View.MeasureSpec.getSize(i) - paddingRight), mode);
                    }
                    int paddingTop = getPaddingTop() + getPaddingBottom();
                    int mode2 = View.MeasureSpec.getMode(i2);
                    if (mode2 != 0) {
                        i2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, View.MeasureSpec.getSize(i2) - paddingTop), mode2);
                    }
                    int[] iArr = A0D;
                    componentTree2.A0T(iArr, i, i2, z2);
                    size = iArr[0];
                    size2 = iArr[1];
                    this.A04 = false;
                }
                if (this.A00 != null && (!this.A06 || (c20hA0f = A0f()) == null || (c20l = c20hA0f.A05) == null || !c20l.A00)) {
                    A0k();
                    boolean z3 = this.A06;
                    C2HB c2hbA0e = A0e();
                    int iA08 = BaseMountingView.A08(this, c2hbA0e != null ? c2hbA0e.A01 : null, C2IU.A06, width, z3);
                    if (iA08 != -1) {
                        size = iA08;
                    }
                    boolean z4 = this.A06;
                    C2HB c2hbA0e2 = A0e();
                    int iA082 = BaseMountingView.A08(this, c2hbA0e2 != null ? c2hbA0e2.A00 : null, C2IU.A01, height, z4);
                    if (iA082 != -1) {
                        size2 = iA082;
                    }
                }
                setMeasuredDimension(size, size2);
                this.A06 = false;
                this.A08 = false;
            }
        } else {
            setMeasuredDimension(width, height);
        }
        this.A09 = true;
    }

    @Override // android.view.View
    public String toString() {
        return AbstractC10760Rg.A0Z(super.toString(), LithoViewTestHelper.viewToString(this, true));
    }

    public LithoView(Context context) {
        this(context, (AttributeSet) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LithoView(C41681s6 c41681s6, AttributeSet attributeSet) {
        Context context = c41681s6.A0C;
        super(context, attributeSet);
        this.A08 = false;
        this.A09 = false;
        this.A06 = false;
        this.A03 = null;
        this.A0C = new C0MY(this) { // from class: X.1tF
            public final WeakReference A00;

            public C42211tF(LithoView this) {
                this.A00 = new WeakReference(this);
            }

            @Override // p000X.C0Ld
            public void onAccessibilityStateChanged(boolean z) {
                synchronized (C466423l.class) {
                    C466423l.A02 = false;
                }
                LithoView lithoView = (LithoView) this.A00.get();
                if (lithoView != null) {
                    lithoView.A0c(z);
                    lithoView.A05 = true;
                    lithoView.requestLayout();
                }
            }
        };
        this.A0A = c41681s6;
        this.A0B = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public LithoView(Context context, AttributeSet attributeSet) {
        this(new C41681s6(context), attributeSet);
    }
}
