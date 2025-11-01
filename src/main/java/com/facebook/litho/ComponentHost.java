package com.facebook.litho;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import p000X.AbstractC061004r;
import p000X.AbstractC07690Bw;
import p000X.AbstractC11850Vz;
import p000X.AbstractC12100Xa;
import p000X.AbstractC42311tU;
import p000X.AbstractC63432tz;
import p000X.AbstractC63602uL;
import p000X.AbstractC63612uM;
import p000X.AbstractC65272xU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass050;
import p000X.AnonymousClass493;
import p000X.C0AF;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C133776Qc;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1GB;
import p000X.C1H9;
import p000X.C1HA;
import p000X.C24750yX;
import p000X.C2K8;
import p000X.C2Nt;
import p000X.C41681s6;
import p000X.C42041sn;
import p000X.C42051so;
import p000X.C42061sp;
import p000X.C49902Hr;
import p000X.C49912Hs;
import p000X.C4AR;
import p000X.C4MB;
import p000X.C4YI;
import p000X.C50372Jt;
import p000X.C79093lx;
import p000X.C79103ly;
import p000X.C79313mN;
import p000X.C81993rC;
import p000X.C82753sd;
import p000X.C89744Gn;
import p000X.InterfaceC75423d1;
import p000X.UBG;
import p000X.ViewOnFocusChangeListenerC112605Po;
import p000X.ViewOnLongClickListenerC50402Jw;
import p000X.ViewOnTouchListenerC86243zv;

/* loaded from: classes3.dex */
public class ComponentHost extends AbstractC65272xU implements UBG, InterfaceC75423d1 {
    public static boolean A0R;
    public float A00;
    public float A01;
    public SparseArray A02;
    public C0AF A03;
    public C0AF A04;
    public C0AF A05;
    public C42061sp A06;
    public ViewOnFocusChangeListenerC112605Po A07;
    public ViewOnLongClickListenerC50402Jw A08;
    public ViewOnTouchListenerC86243zv A09;
    public C89744Gn A0A;
    public C79093lx A0B;
    public ArrayList A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public int[] A0J;
    public CharSequence A0K;
    public final C0AF A0L;
    public final C0AF A0M;
    public final C0AF A0N;
    public final Integer A0O;
    public final C42041sn A0P;
    public final C0K4 A0Q;

    public ComponentHost(Context context, AttributeSet attributeSet, Integer num) {
        super(context, attributeSet);
        setClipChildren(true);
        this.A0O = num;
        this.A0M = new C0AF(10);
        this.A0N = new C0AF(10);
        this.A0L = new C0AF(10);
        this.A0P = new C42041sn(this);
        this.A0J = new int[0];
        this.A00 = Float.MIN_VALUE;
        this.A01 = Float.MIN_VALUE;
        this.A0Q = AnonymousClass016.A00(C0RG.A0C, new C4MB(context, 9));
        setWillNotDraw(AnonymousClass050.defaultInstance.A0I);
        setChildrenDrawingOrderEnabled(true);
        A0c(true);
    }

    private final ArrayList A0H() {
        CharSequence charSequence;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C0AF c0af = this.A0L;
        int iA00 = c0af.A00();
        for (int i = 0; i < iA00; i++) {
            Object objA05 = c0af.A05(i);
            if (objA05 == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            C50372Jt c50372Jt = (C50372Jt) objA05;
            C24750yX.A0G(c50372Jt, 0);
            C42051so c42051so = AbstractC63612uM.A00(c50372Jt.A01).A05;
            if (c42051so != null && (charSequence = c42051so.A0g) != null) {
                arrayListA0t.add(charSequence);
            }
        }
        CharSequence charSequence2 = this.A0K;
        if (charSequence2 != null) {
            arrayListA0t.add(charSequence2);
        }
        return arrayListA0t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    private final void A0I() {
        Integer num;
        if (this.A0I || (num = this.A0O) == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                throw new C4YI("Should not modify component host outside of the Litho View Attributes Extensions. Let us know if your use case is valid");
            }
            return;
        }
        C1HA c1ha = C1HA.A02;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1ha.compareTo(C1H9.A00()) >= 0) {
            Set set = C1H9.A00;
            if (set.isEmpty()) {
                return;
            }
            ?? A0q = 0;
            for (Object obj : set) {
                String[] strArr = ((AnonymousClass493) obj).A00;
                if (AbstractC061004r.A0I("Litho.DebugInfo", strArr) || AbstractC061004r.A0I("*", strArr)) {
                    A0q = C18O.A0q(A0q);
                    A0q.add(obj);
                }
            }
            if (A0q == 0) {
                A0q = C17700kr.A00;
            }
            if (A0q.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put("name", "unsafe-component-host-modification");
            C81993rC c81993rC = new C81993rC(c1ha, "Litho.DebugInfo", "-1", linkedHashMapA10, jCurrentTimeMillis);
            Iterator it = A0q.iterator();
            while (it.hasNext()) {
                ((AnonymousClass493) it.next()).A01(c81993rC);
            }
        }
    }

    public static final void A0J(View view, ComponentHost componentHost) {
        componentHost.A0G = true;
        if (componentHost.A0F) {
            super.removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
        view.setDuplicateParentStateEnabled(false);
        if (view instanceof ComponentHost) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.addStatesFromChildren()) {
                viewGroup.setAddStatesFromChildren(false);
            }
        }
    }

    @NeverInline
    public static final void A0K(C0AF c0af, C0AF c0af2, int i) {
        Object objA00;
        if (c0af == null || c0af2 == null || (objA00 = AbstractC07690Bw.A00(c0af, i)) == null) {
            return;
        }
        c0af2.A08(i, objA00);
    }

    public static final void A0L(C0AF c0af, C0AF c0af2, int i, int i2) {
        Object objA00;
        C24750yX.A0G(c0af, 2);
        if (c0af2 == null || AbstractC07690Bw.A00(c0af2, i) == null) {
            objA00 = AbstractC07690Bw.A00(c0af, i);
            c0af.A07(i);
        } else {
            objA00 = AbstractC07690Bw.A00(c0af2, i);
            c0af2.A07(i);
        }
        if (objA00 != null) {
            c0af.A08(i2, objA00);
        }
    }

    public static final void A0M(ComponentHost componentHost) {
        C0AF c0af = componentHost.A04;
        if (c0af != null && c0af.A00() == 0) {
            componentHost.A04 = null;
        }
        C0AF c0af2 = componentHost.A05;
        if (c0af2 == null || c0af2.A00() != 0) {
            return;
        }
        componentHost.A05 = null;
    }

    public static final void A0N(ComponentHost componentHost) {
        componentHost.setPivotX((componentHost.getWidth() * componentHost.A00) / 100.0f);
        componentHost.setPivotY((componentHost.getHeight() * componentHost.A01) / 100.0f);
        if (componentHost.A00 == 50.0f && componentHost.A01 == 50.0f) {
            componentHost.A00 = Float.MIN_VALUE;
            componentHost.A01 = Float.MIN_VALUE;
        }
    }

    public static final void A0O(ComponentHost componentHost, AbstractC63602uL abstractC63602uL) {
        C42061sp c42061sp;
        C1GB c1gb = abstractC63602uL.A03;
        if (abstractC63602uL.A0O() && (c1gb instanceof AbstractC63432tz) && ((AbstractC63432tz) c1gb).A0e()) {
            componentHost.A0E = true;
        }
        if (componentHost.A0H && componentHost.A0E && (c42061sp = componentHost.A06) != null) {
            c42061sp.A0d();
        }
        if (componentHost.A0M.A00() == 0) {
            componentHost.A0E = false;
        }
    }

    public static final void A0P(ComponentHost componentHost, C50372Jt c50372Jt, int i) {
        C79093lx c79093lx;
        C0AF c0af;
        if (componentHost.A0B == null || componentHost.equals(c50372Jt.A04) || (c79093lx = componentHost.A0B) == null) {
            return;
        }
        C0AF c0af2 = c79093lx.A00;
        if (c0af2 == null || AbstractC07690Bw.A00(c0af2, i) == null) {
            c0af = c79093lx.A01;
        } else {
            c0af = c79093lx.A00;
            if (c0af == null) {
                return;
            }
        }
        c0af.A07(i);
    }

    @Override // p000X.AbstractC65272xU
    public int A0R() {
        return this.A0M.A00();
    }

    @Override // p000X.AbstractC65272xU
    public C50372Jt A0S(int i) {
        return (C50372Jt) this.A0M.A05(i);
    }

    @Override // p000X.AbstractC65272xU
    public void A0T() {
        boolean z = this.A0I;
        try {
            this.A0I = true;
            setOnClickListener(null);
            ViewOnLongClickListenerC50402Jw viewOnLongClickListenerC50402Jw = this.A08;
            if (viewOnLongClickListenerC50402Jw != null) {
                viewOnLongClickListenerC50402Jw.A00 = null;
            }
            ViewOnFocusChangeListenerC112605Po viewOnFocusChangeListenerC112605Po = this.A07;
            if (viewOnFocusChangeListenerC112605Po != null) {
                viewOnFocusChangeListenerC112605Po.A00 = null;
            }
            ViewOnTouchListenerC86243zv viewOnTouchListenerC86243zv = this.A09;
            if (viewOnTouchListenerC86243zv != null) {
                viewOnTouchListenerC86243zv.A00 = null;
            }
            this.A0A = null;
        } finally {
            this.A0I = z;
        }
    }

    @Override // p000X.AbstractC65272xU
    public void A0U() {
        this.A0F = true;
    }

    @Override // p000X.AbstractC65272xU
    public void A0V() {
        this.A0F = false;
    }

    @Override // p000X.AbstractC65272xU
    public void A0W(C50372Jt c50372Jt) {
        int iA02;
        C0AF c0af = this.A0M;
        int iA03 = c0af.A03(c50372Jt);
        if (iA03 == -1) {
            C0AF c0af2 = this.A04;
            if (c0af2 == null) {
                c0af2 = new C0AF(4);
                this.A04 = c0af2;
            }
            iA02 = c0af2.A02(c0af2.A03(c50372Jt));
        } else {
            iA02 = c0af.A01 ? c0af.A02(iA03) : c0af.A02[iA03];
        }
        Object obj = c50372Jt.A04;
        if (obj instanceof Drawable) {
            Drawable drawable = (Drawable) obj;
            AbstractC42311tU.A00();
            drawable.setCallback(null);
            invalidate(drawable.getBounds());
            A0M(this);
            C2K8.A01(this.A0L, this.A03, iA02);
        } else if (obj instanceof View) {
            A0J((View) obj, this);
            C2K8.A01(this.A0N, this.A05, iA02);
            this.A0G = true;
            A0P(this, c50372Jt, iA02);
        }
        C2K8.A01(c0af, this.A04, iA02);
        A0M(this);
        A0O(this, AbstractC63612uM.A00(c50372Jt.A01));
        c50372Jt.A00 = null;
    }

    @Override // p000X.AbstractC65272xU
    public void A0X(C50372Jt c50372Jt, int i) {
        Rect rect = c50372Jt.A01.A03;
        C24750yX.A0G(rect, 2);
        Object obj = c50372Jt.A04;
        AbstractC63602uL abstractC63602uLA00 = AbstractC63612uM.A00(c50372Jt.A01);
        if (obj instanceof Drawable) {
            AbstractC42311tU.A00();
            this.A0L.A08(i, c50372Jt);
            Drawable drawable = (Drawable) obj;
            drawable.setVisible(getVisibility() == 0, false);
            drawable.setCallback(this);
            invalidate(rect);
        } else if (obj instanceof View) {
            this.A0N.A08(i, c50372Jt);
            View view = (View) obj;
            int i2 = abstractC63602uLA00.A00;
            C41681s6 c41681s6 = abstractC63602uLA00.A04;
            if ((i2 & 1) == 1) {
                view.setDuplicateParentStateEnabled(true);
                this.A0D = true;
            }
            boolean z = view instanceof ComponentHost;
            if (z && (i2 & 16) == 16) {
                try {
                    ((ViewGroup) view).setAddStatesFromChildren(true);
                } catch (IllegalStateException e) {
                    C82753sd.A03(c41681s6, e);
                }
            }
            this.A0G = true;
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(generateDefaultLayoutParams());
            }
            boolean z2 = this.A0F;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (z2) {
                super.addViewInLayout(view, -1, layoutParams, true);
                invalidate();
            } else {
                super.addView(view, -1, layoutParams);
            }
            Object obj2 = c50372Jt.A01.A08;
            if (((obj2 == null || !(obj2 instanceof C49902Hr)) ? C49912Hs.A00(obj2) : (C49902Hr) obj2).A04 != null && !equals(obj)) {
                if (this.A0B == null) {
                    C79093lx c79093lx = new C79093lx(this);
                    this.A0B = c79093lx;
                    setTouchDelegate(c79093lx);
                }
                C79093lx c79093lx2 = this.A0B;
                if (c79093lx2 != null) {
                    c79093lx2.A01.A08(i, new C79103ly(view, c50372Jt));
                }
            }
            if (!z) {
                Object tag = view.getTag(R.id._name_removed__res_0x7f0b0526);
                C42051so c42051so = tag instanceof C42051so ? (C42051so) tag : null;
                if (this.A0H && c42051so != null) {
                    int focusable = view.getFocusable();
                    Rect rect2 = C42061sp.A03;
                    C0AH.A0B(view, new C42061sp(view, c42051so, focusable, view.getImportantForAccessibility()));
                }
            }
        }
        this.A0M.A08(i, c50372Jt);
        c50372Jt.A00 = this;
        A0O(this, abstractC63602uLA00);
    }

    @Override // p000X.AbstractC65272xU
    public void A0Y(C50372Jt c50372Jt, int i, int i2) {
        C0AF c0af;
        C0AF c0af2 = this.A0M;
        if (!c50372Jt.equals(AbstractC07690Bw.A00(c0af2, i)) && ((c0af = this.A04) == null || !c50372Jt.equals(AbstractC07690Bw.A00(c0af, i)))) {
            String strA01 = c50372Jt.A01.A01(null);
            C50372Jt c50372Jt2 = (C50372Jt) AbstractC07690Bw.A00(c0af2, i);
            String strA012 = c50372Jt2 != null ? c50372Jt2.A01.A01(null) : StrictModeDI.empty;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Attempting to move MountItem from index: ");
            sbA0k.append(i);
            sbA0k.append(" to index: ");
            sbA0k.append(i2);
            sbA0k.append(", but given MountItem does not exist at provided old index.\nGiven MountItem: ");
            sbA0k.append(strA01);
            throw AnonymousClass001.A0P(C18P.A0n("\nExisting MountItem at old index: ", strA012, sbA0k));
        }
        Object obj = c50372Jt.A01.A08;
        Rect rect = ((obj == null || !(obj instanceof C49902Hr)) ? C49912Hs.A00(obj) : (C49902Hr) obj).A04;
        C79093lx c79093lx = this.A0B;
        if (rect != null && c79093lx != null) {
            C0AF c0af3 = c79093lx.A01;
            if (AbstractC07690Bw.A00(c0af3, i2) != null) {
                C0AF c0af4 = c79093lx.A00;
                if (c0af4 == null) {
                    c0af4 = new C0AF(4);
                    c79093lx.A00 = c0af4;
                }
                A0K(c0af3, c0af4, i2);
            }
            A0L(c0af3, c79093lx.A00, i, i2);
            C0AF c0af5 = c79093lx.A00;
            if (c0af5 != null && c0af5.A00() == 0) {
                c79093lx.A00 = null;
            }
        }
        Object obj2 = c50372Jt.A04;
        if (obj2 instanceof Drawable) {
            AbstractC42311tU.A00();
            C0AF c0af6 = this.A0L;
            if (AbstractC07690Bw.A00(c0af6, i2) != null) {
                C0AF c0af7 = this.A03;
                if (c0af7 == null) {
                    c0af7 = new C0AF(4);
                    this.A03 = c0af7;
                }
                A0K(c0af6, c0af7, i2);
            }
            A0L(c0af6, this.A03, i, i2);
            invalidate();
            A0M(this);
        } else if (obj2 instanceof View) {
            this.A0G = true;
            C0AF c0af8 = this.A0N;
            if (AbstractC07690Bw.A00(c0af8, i2) != null) {
                C0AF c0af9 = this.A05;
                if (c0af9 == null) {
                    c0af9 = new C0AF(4);
                    this.A05 = c0af9;
                }
                A0K(c0af8, c0af9, i2);
            }
            A0L(c0af8, this.A05, i, i2);
        }
        if (AbstractC07690Bw.A00(c0af2, i2) != null) {
            C0AF c0af10 = this.A04;
            if (c0af10 == null) {
                c0af10 = new C0AF(4);
                this.A04 = c0af10;
            }
            A0K(c0af2, c0af10, i2);
        }
        A0L(c0af2, this.A04, i, i2);
        A0M(this);
    }

    public final List A0Z() {
        List textContent = getTextContent();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = textContent.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05(((TextContent) it.next()).BIb(), arrayListA0t);
        }
        return arrayListA0t;
    }

    public final void A0a() {
        this.A0M.A06();
        this.A0N.A06();
        this.A0L.A06();
        this.A05 = null;
        this.A04 = null;
        this.A03 = null;
        this.A0K = null;
        this.A02 = null;
        this.A0F = false;
        this.A06 = null;
        this.A0H = false;
        this.A08 = null;
        this.A0A = null;
        this.A00 = Float.MIN_VALUE;
        this.A01 = Float.MIN_VALUE;
        this.A0E = false;
        this.A0I = false;
        this.A09 = null;
        try {
            this.A0I = true;
            setOnTouchListener(null);
            this.A0I = false;
            this.A0B = null;
        } catch (Throwable th) {
            this.A0I = false;
            throw th;
        }
    }

    public void A0b(int i, int i2, int i3, int i4) {
    }

    public final void A0c(boolean z) {
        C42061sp c42061sp;
        C42051so c42051so;
        if (z != this.A0H) {
            if (z) {
                c42061sp = this.A06;
                if (c42061sp == null) {
                    Object tag = getTag(R.id._name_removed__res_0x7f0b0526);
                    C42051so c42051so2 = tag instanceof C42051so ? (C42051so) tag : null;
                    int focusable = getFocusable();
                    Rect rect = C42061sp.A03;
                    c42061sp = new C42061sp(this, c42051so2, focusable, getImportantForAccessibility());
                    this.A06 = c42061sp;
                }
            } else {
                c42061sp = null;
            }
            C0AH.A0B(this, c42061sp);
            this.A0H = z;
            if (z) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof ComponentHost) {
                        ((ComponentHost) childAt).A0c(true);
                    } else {
                        Object tag2 = childAt.getTag(R.id._name_removed__res_0x7f0b0526);
                        if ((tag2 instanceof C42051so) && (c42051so = (C42051so) tag2) != null) {
                            int focusable2 = childAt.getFocusable();
                            Rect rect2 = C42061sp.A03;
                            C0AH.A0B(childAt, new C42061sp(childAt, c42051so, focusable2, childAt.getImportantForAccessibility()));
                        }
                    }
                }
            }
        }
    }

    public boolean A0d() {
        return !this.A0F;
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void addView(View view) {
        throw AnonymousClass001.A0q("Adding Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        throw AnonymousClass001.A0q("Adding Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void attachViewToParent(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw AnonymousClass001.A0q("Adding Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        try {
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01("ComponentHost:dispatchDraw");
            }
            int i = 0;
            try {
                C42041sn c42041sn = this.A0P;
                c42041sn.A02 = canvas;
                c42041sn.A00 = 0;
                c42041sn.A01 = c42041sn.A03.A0M.A00();
                super.dispatchDraw(canvas);
                if (c42041sn.A02 != null && c42041sn.A00 < c42041sn.A01) {
                    c42041sn.A00();
                }
                c42041sn.A02 = null;
                ArrayList arrayList = this.A0C;
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        ArrayList arrayList2 = this.A0C;
                        if (arrayList2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C50372Jt c50372Jt = (C50372Jt) arrayList2.get(i);
                        Object obj = c50372Jt != null ? c50372Jt.A04 : null;
                        if (obj instanceof Drawable) {
                            ((Drawable) obj).draw(canvas);
                        }
                        i++;
                    }
                }
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A00();
                }
            } catch (C79313mN e) {
                C0AF c0af = this.A0M;
                int iA00 = c0af.A00();
                StringBuilder sb = new StringBuilder("[");
                while (i < iA00) {
                    C50372Jt c50372Jt2 = (C50372Jt) AbstractC07690Bw.A00(c0af, i);
                    sb.append(c50372Jt2 != null ? AbstractC63612uM.A00(c50372Jt2.A01).A03.getSimpleName() : StrictModeDI.empty);
                    if (i < iA00 - 1) {
                        sb.append(", ");
                    } else {
                        sb.append("]");
                    }
                    i++;
                }
                e.customMetadata.put("component_names_from_mount_items", C24750yX.A03(sb));
            }
        } catch (Throwable th) {
            C18P.A0u();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        C42061sp c42061sp = this.A06;
        return (c42061sp != null && this.A0E && c42061sp.A0o(motionEvent)) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        C42061sp c42061sp = this.A06;
        return (c42061sp != null && this.A0E && c42061sp.A0n(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0AF c0af = this.A0L;
        int iA00 = c0af.A00();
        for (int i = 0; i < iA00; i++) {
            C50372Jt c50372Jt = (C50372Jt) c0af.A05(i);
            C24750yX.A0G(c50372Jt, 0);
            C2K8.A00((Drawable) c50372Jt.A04, this, AbstractC63612uM.A00(c50372Jt.A01).A00);
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.A0G) {
            int childCount = getChildCount();
            if (this.A0J.length < childCount) {
                this.A0J = new int[childCount + 5];
            }
            C0AF c0af = this.A0N;
            int iA00 = c0af.A00();
            int i3 = 0;
            int i4 = 0;
            while (i3 < iA00) {
                this.A0J[i4] = indexOfChild((View) ((C50372Jt) c0af.A05(i3)).A04);
                i3++;
                i4++;
            }
            ArrayList arrayList = this.A0C;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ArrayList arrayList2 = this.A0C;
                    if (arrayList2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C50372Jt c50372Jt = (C50372Jt) arrayList2.get(i5);
                    Object obj = c50372Jt != null ? c50372Jt.A04 : null;
                    if (obj instanceof View) {
                        this.A0J[i4] = indexOfChild((View) obj);
                        i4++;
                    }
                }
            }
            this.A0G = false;
        }
        C42041sn c42041sn = this.A0P;
        if (c42041sn.A02 != null && c42041sn.A00 < c42041sn.A01) {
            c42041sn.A00();
        }
        return this.A0J[i2];
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        return this.A0K;
    }

    @Override // android.view.View
    public Object getTag(int i) {
        Object obj;
        SparseArray sparseArray = this.A02;
        return (sparseArray == null || (obj = sparseArray.get(i)) == null) ? super.getTag(i) : obj;
    }

    public final List getTextContent() {
        C0AF c0af = this.A0M;
        C24750yX.A0G(c0af, 0);
        int iA00 = c0af.A00();
        ArrayList arrayListA0u = AnonymousClass001.A0u(iA00);
        for (int i = 0; i < iA00; i++) {
            arrayListA0u.add(((C50372Jt) c0af.A05(i)).A04);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : arrayListA0u) {
            if (obj instanceof TextContent) {
                arrayListA0t.add(obj);
            }
        }
        return arrayListA0t;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        if (getWidth() <= 0 || getHeight() <= 0 || getWidth() > AnonymousClass050.overlappingRenderingViewSizeLimit || getHeight() > AnonymousClass050.overlappingRenderingViewSizeLimit) {
            return false;
        }
        return super.hasOverlappingRendering();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        C0AF c0af = this.A0L;
        int iA00 = c0af.A00();
        for (int i = 0; i < iA00; i++) {
            ((Drawable) ((C50372Jt) c0af.A05(i)).A04).jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        int iA06 = C0DX.A06(-921366992);
        super.onFocusChanged(z, i, rect);
        C42061sp c42061sp = this.A06;
        if (c42061sp != null && this.A0E) {
            c42061sp.A0l(z, i, rect);
        }
        C0DX.A0C(1911265296, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        C89744Gn c89744Gn = this.A0A;
        if (c89744Gn == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        AbstractC42311tU.A00();
        C133776Qc c133776Qc = new C133776Qc();
        c133776Qc.A00 = motionEvent;
        c133776Qc.A01 = this;
        Object objA00 = c89744Gn.A00(c133776Qc);
        return (objA00 instanceof Boolean) && ((Boolean) objA00).booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.A0F = true;
        A0b(i, i2, i3, i4);
        this.A0F = false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1851574840);
        if (this.A00 != Float.MIN_VALUE && this.A01 != Float.MIN_VALUE) {
            A0N(this);
        }
        C0DX.A0C(-1326411130, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int iA05 = C0DX.A05(483675907);
        C24750yX.A0G(motionEvent, 0);
        AbstractC42311tU.A00();
        if (isEnabled()) {
            C0AF c0af = this.A0L;
            zOnTouchEvent = true;
            for (int iA00 = c0af.A00() - 1; -1 < iA00; iA00--) {
                C50372Jt c50372Jt = (C50372Jt) c0af.A05(iA00);
                Object obj = c50372Jt != null ? c50372Jt.A04 : null;
                if (obj instanceof C4AR) {
                    C24750yX.A0G(c50372Jt, 0);
                    if ((AbstractC63612uM.A00(c50372Jt.A01).A00 & 2) != 2) {
                        C4AR c4ar = (C4AR) obj;
                        if (c4ar.D7t(motionEvent) && c4ar.Cad(this, motionEvent)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        C0DX.A0B(-1079944834, iA05);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        List listA0Z;
        CharSequence charSequenceA0b;
        if (i == 256 || i == 512) {
            CharSequence charSequence = this.A0K;
            if (charSequence == null || charSequence.length() == 0) {
                if (A0H().isEmpty()) {
                    listA0Z = A0Z();
                    if (listA0Z.isEmpty()) {
                        return false;
                    }
                } else {
                    listA0Z = A0H();
                }
                charSequenceA0b = AbstractC12100Xa.A0b(", ", "", "", listA0Z, null, -1);
            } else {
                charSequenceA0b = this.A0K;
            }
            if (charSequenceA0b == null) {
                return false;
            }
            this.A0K = charSequenceA0b;
            super.setContentDescription(charSequenceA0b);
        }
        return super.performAccessibilityAction(i, bundle);
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void removeAllViewsInLayout() {
        throw AnonymousClass001.A0q("Removing Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void removeDetachedView(View view, boolean z) {
        throw AnonymousClass001.A0q("Removing Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    @Deprecated(message = "")
    public void removeView(View view) {
        throw AnonymousClass001.A0q("Removing Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void removeViewAt(int i) {
        throw AnonymousClass001.A0q("Removing Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void removeViewInLayout(View view) {
        throw AnonymousClass001.A0q("Removing Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void removeViews(int i, int i2) {
        throw AnonymousClass001.A0q("Removing Views manually within LithoViews is not supported");
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void removeViewsInLayout(int i, int i2) {
        throw AnonymousClass001.A0q("Removing Views manually within LithoViews is not supported");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        for (Object parent = this; parent instanceof ComponentHost; parent = ((View) parent).getParent()) {
            if (!((ComponentHost) parent).A0d()) {
                return;
            }
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void resetPivot() {
        this.A00 = Float.MIN_VALUE;
        this.A01 = Float.MIN_VALUE;
        super.resetPivot();
    }

    @Override // android.view.View
    public void setAccessibilityDelegate(View.AccessibilityDelegate accessibilityDelegate) {
        super.setAccessibilityDelegate(accessibilityDelegate);
        this.A0H = false;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (f != 0.0f && f != 1.0f && (getWidth() >= AnonymousClass050.partialAlphaWarningSizeThresold || getHeight() >= AnonymousClass050.partialAlphaWarningSizeThresold)) {
            if (A0R) {
                return;
            }
            A0R = true;
            Integer num = C0RG.A01;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Partial alpha (");
            sbA0k.append(f);
            sbA0k.append(") with large view (");
            sbA0k.append(getWidth());
            sbA0k.append(", ");
            sbA0k.append(getHeight());
            C2Nt.A01(num, "PartialAlphaTextureTooBig", C18P.A0o(sbA0k));
        }
        super.setAlpha(f);
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) {
        super.setContentDescription(charSequence);
        if (C24750yX.areEqual(this.A0K, charSequence)) {
            return;
        }
        if (charSequence != null && charSequence.length() != 0 && isAccessibilityFocused()) {
            sendAccessibilityEvent(4);
        }
        this.A0K = charSequence;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (!this.A0I && this.A0O != null) {
            A0I();
        }
        super.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (!this.A0I && this.A0O != null) {
            A0I();
        }
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        A0I();
        super.setOnFocusChangeListener(onFocusChangeListener);
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        A0I();
        super.setOnKeyListener(onKeyListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!this.A0I && this.A0O != null) {
            A0I();
        }
        super.setOnLongClickListener(onLongClickListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        if (!this.A0I && this.A0O != null) {
            A0I();
        }
        super.setOnTouchListener(onTouchListener);
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        if (!this.A0I && this.A0O != null) {
            A0I();
        }
        super.setTag(obj);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        C0AF c0af = this.A0L;
        int iA00 = c0af.A00();
        if (iA00 > 0) {
            AbstractC42311tU.A00();
            int i2 = 0;
            do {
                ((Drawable) ((C50372Jt) c0af.A05(i2)).A04).setVisible(i == 0, false);
                i2++;
            } while (i2 < iA00);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return true;
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw AnonymousClass001.A0q("Adding Views manually within LithoViews is not supported");
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        C42051so c42051so;
        super.setTag(i, obj);
        if (i == R.id._name_removed__res_0x7f0b0526 && obj != null) {
            A0c(true);
            C42061sp c42061sp = this.A06;
            if (c42061sp != null && (obj instanceof C42051so) && (c42051so = (C42051so) obj) != null) {
                c42061sp.A00 = c42051so;
            }
        }
    }

    @Override // android.view.ViewGroup
    @Deprecated(message = "")
    public void addView(View view, int i) {
        throw AnonymousClass001.A0q("Adding Views manually within LithoViews is not supported");
    }
}
