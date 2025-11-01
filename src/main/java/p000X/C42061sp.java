package p000X;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.ComponentHost;
import com.facebook.orca.R;
import com.facebook.rendercore.RenderTreeNode;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.1sp */
/* loaded from: classes2.dex */
public final class C42061sp extends C4Ev {
    public static final Rect A03 = new Rect(0, 0, 1, 1);
    public C42051so A00;
    public final C0U5 A01;
    public final View A02;

    public C42061sp(View view, C42051so c42051so, int i, int i2) {
        super(view);
        this.A02 = view;
        this.A00 = c42051so;
        this.A01 = new C0U5() { // from class: X.1ss
            public C42091ss() {
            }

            @Override // p000X.C0U5
            public void A0S(View view2, int i3) {
                super.A0S(view2, i3);
            }

            @Override // p000X.C0U5
            public void A0T(View view2, AccessibilityEvent accessibilityEvent) {
                super.A0T(view2, accessibilityEvent);
            }

            @Override // p000X.C0U5
            public void A0U(View view2, AccessibilityEvent accessibilityEvent) {
                super.A0U(view2, accessibilityEvent);
            }

            @Override // p000X.C0U5
            public void A0V(View view2, AccessibilityEvent accessibilityEvent) {
                super.A0V(view2, accessibilityEvent);
            }

            @Override // p000X.C0U5
            public boolean A0W(View view2, int i3, Bundle bundle) {
                return super.A0W(view2, i3, bundle);
            }

            @Override // p000X.C0U5
            public boolean A0X(View view2, AccessibilityEvent accessibilityEvent) {
                C42061sp c42061sp = this.A00;
                Rect rect = C42061sp.A03;
                return ((C0U5) c42061sp).A01.dispatchPopulateAccessibilityEvent(view2, accessibilityEvent);
            }

            @Override // p000X.C0U5
            public boolean A0Y(ViewGroup viewGroup, View view2, AccessibilityEvent accessibilityEvent) {
                return super.A0Y(viewGroup, view2, accessibilityEvent);
            }

            @Override // p000X.C0U5
            public void A0Z(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super/*X.4Ev*/.A0Z(view2, accessibilityNodeInfoCompat);
            }
        };
        view.setFocusable(i);
        view.setImportantForAccessibility(i2);
    }

    public static C50372Jt A00(View view) {
        if (view instanceof ComponentHost) {
            ComponentHost componentHost = (ComponentHost) view;
            int iA00 = componentHost.A0M.A00();
            for (int i = 0; i < iA00; i++) {
                C50372Jt c50372JtA0S = componentHost.A0S(i);
                C24750yX.A0G(c50372JtA0S, 0);
                if (AbstractC63612uM.A00(c50372JtA0S.A01).A0O()) {
                    return c50372JtA0S;
                }
            }
        } else {
            ViewParent parent = view.getParent();
            if (parent != null) {
                return ((AbstractC65272xU) parent).A0S(((ViewGroup) parent).indexOfChild(view));
            }
        }
        return null;
    }

    @Override // p000X.C0U5
    public void A0S(View view, int i) {
        C89744Gn c89744Gn;
        C42051so c42051so = this.A00;
        if (c42051so == null || (c89744Gn = c42051so.A0X) == null) {
            super.A0S(view, i);
            return;
        }
        C0U5 c0u5 = this.A01;
        C18P.A1J(view, c0u5);
        AbstractC42311tU.A00();
        C3HE c3he = new C3HE();
        c3he.A00 = view;
        c3he.A01 = c0u5;
        c89744Gn.A00(c3he);
    }

    @Override // p000X.C0U5
    public void A0T(View view, AccessibilityEvent accessibilityEvent) {
        C89744Gn c89744Gn;
        C42051so c42051so = this.A00;
        if (c42051so == null || (c89744Gn = c42051so.A0P) == null) {
            super.A0T(view, accessibilityEvent);
            return;
        }
        C0U5 c0u5 = this.A01;
        C18Q.A0W(view, accessibilityEvent, c0u5);
        AbstractC42311tU.A00();
        C3Hl c3Hl = new C3Hl();
        c3Hl.A00 = view;
        c3Hl.A01 = accessibilityEvent;
        c3Hl.A02 = c0u5;
        c89744Gn.A00(c3Hl);
    }

    @Override // p000X.C0U5
    public void A0U(View view, AccessibilityEvent accessibilityEvent) {
        C89744Gn c89744Gn;
        C42051so c42051so = this.A00;
        if (c42051so == null || (c89744Gn = c42051so.A0S) == null) {
            super.A0U(view, accessibilityEvent);
            return;
        }
        C0U5 c0u5 = this.A01;
        C18Q.A0W(view, accessibilityEvent, c0u5);
        AbstractC42311tU.A00();
        JRR jrr = new JRR();
        jrr.A00 = view;
        jrr.A01 = accessibilityEvent;
        jrr.A02 = c0u5;
        c89744Gn.A00(jrr);
    }

    @Override // p000X.C0U5
    public void A0V(View view, AccessibilityEvent accessibilityEvent) {
        C89744Gn c89744Gn;
        C42051so c42051so = this.A00;
        if (c42051so == null || (c89744Gn = c42051so.A0Y) == null) {
            super.A0V(view, accessibilityEvent);
            return;
        }
        C0U5 c0u5 = this.A01;
        C18Q.A0W(view, accessibilityEvent, c0u5);
        AbstractC42311tU.A00();
        C69813Hm c69813Hm = new C69813Hm();
        c69813Hm.A00 = view;
        c69813Hm.A01 = accessibilityEvent;
        c69813Hm.A02 = c0u5;
        c89744Gn.A00(c69813Hm);
    }

    @Override // p000X.C0U5
    public boolean A0W(View view, int i, Bundle bundle) {
        C89744Gn c89744Gn;
        C42051so c42051so = this.A00;
        if (c42051so == null || (c89744Gn = c42051so.A0W) == null) {
            return super.A0W(view, i, bundle);
        }
        C0U5 c0u5 = this.A01;
        C18O.A1M(view, 1, c0u5);
        AbstractC42311tU.A00();
        C3I8 c3i8 = new C3I8();
        c3i8.A02 = view;
        c3i8.A00 = i;
        c3i8.A01 = bundle;
        c3i8.A03 = c0u5;
        Object objA00 = c89744Gn.A00(c3i8);
        return (objA00 instanceof Boolean) && AnonymousClass001.A1U(objA00);
    }

    @Override // p000X.C0U5
    public boolean A0X(View view, AccessibilityEvent accessibilityEvent) {
        C89744Gn c89744Gn;
        C42051so c42051so = this.A00;
        if (c42051so == null || (c89744Gn = c42051so.A0L) == null) {
            return ((C0U5) this).A01.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        C0U5 c0u5 = this.A01;
        C18Q.A0W(view, accessibilityEvent, c0u5);
        AbstractC42311tU.A00();
        C69803Hk c69803Hk = new C69803Hk();
        c69803Hk.A00 = view;
        c69803Hk.A01 = accessibilityEvent;
        c69803Hk.A02 = c0u5;
        Object objA00 = c89744Gn.A00(c69803Hk);
        return (objA00 instanceof Boolean) && AnonymousClass001.A1U(objA00);
    }

    @Override // p000X.C0U5
    public boolean A0Y(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C89744Gn c89744Gn;
        C42051so c42051so = this.A00;
        if (c42051so == null || (c89744Gn = c42051so.A0U) == null) {
            return super.A0Y(viewGroup, view, accessibilityEvent);
        }
        C0U5 c0u5 = this.A01;
        C18Q.A0J(1, viewGroup, view, accessibilityEvent, c0u5);
        AbstractC42311tU.A00();
        C3I7 c3i7 = new C3I7();
        c3i7.A01 = viewGroup;
        c3i7.A00 = view;
        c3i7.A02 = accessibilityEvent;
        c3i7.A03 = c0u5;
        Object objA00 = c89744Gn.A00(c3i7);
        return (objA00 instanceof Boolean) && AnonymousClass001.A1U(objA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x011d A[EDGE_INSN: B:226:0x011d->B:197:0x011d BREAK  A[LOOP:0: B:183:0x00e6->B:227:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[LOOP:0: B:183:0x00e6->B:227:?, LOOP_END, SYNTHETIC] */
    @Override // p000X.C4Ev, p000X.C0U5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        C89744Gn c89744Gn;
        CTA cta;
        View viewB19;
        Object obj;
        View viewA04;
        Long l;
        int i;
        CharSequence charSequence;
        CharSequence charSequence2;
        String str;
        int i2;
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C50372Jt c50372JtA00 = A00(this.A02);
        C42051so c42051so = this.A00;
        if (c42051so != null && (c89744Gn2 = c42051so.A0Q) != null) {
            C0U5 c0u5 = this.A01;
            C24750yX.A0G(view, 1);
            C24750yX.A0G(accessibilityNodeInfoCompat, 2);
            C24750yX.A0G(c0u5, 3);
            AbstractC42311tU.A00();
            C27632Cyy c27632Cyy = new C27632Cyy();
            c27632Cyy.A00 = view;
            c27632Cyy.A02 = accessibilityNodeInfoCompat;
            c27632Cyy.A01 = c0u5;
            c89744Gn2.A00(c27632Cyy);
            C42051so c42051so2 = this.A00;
            if (c42051so2 != null && (c89744Gn3 = c42051so2.A0T) != null) {
                AbstractC42311tU.A00();
                C3HD c3hd = new C3HD();
                c3hd.A00 = view;
                c3hd.A01 = accessibilityNodeInfoCompat;
                c89744Gn3.A00(c3hd);
            }
        } else if (c50372JtA00 != null) {
            super.A0Z(view, accessibilityNodeInfoCompat);
            C1GB c1gb = AbstractC63612uM.A00(c50372JtA00.A01).A03;
            C41681s6 c41681s6 = ((AbstractC63602uL) c50372JtA00.A01.A07).A04;
            try {
                C42051so c42051so3 = this.A00;
                if (c42051so3 != null && (c89744Gn = c42051so3.A0T) != null) {
                    C18P.A1I(view, accessibilityNodeInfoCompat);
                    AbstractC42311tU.A00();
                    C3HD c3hd2 = new C3HD();
                    c3hd2.A00 = view;
                    c3hd2.A01 = accessibilityNodeInfoCompat;
                    c89744Gn.A00(c3hd2);
                }
                if (c1gb instanceof AbstractC63432tz) {
                    C49902Hr.A08.A01(c50372JtA00.A01.A08);
                    ((AbstractC63432tz) c1gb).A0R(view, accessibilityNodeInfoCompat);
                }
            } catch (Exception e) {
                if (c41681s6 != null) {
                    C82753sd.A03(c41681s6, e);
                }
            }
        } else {
            super.A0Z(view, accessibilityNodeInfoCompat);
        }
        C42051so c42051so4 = this.A00;
        if (c42051so4 != null && (i2 = c42051so4.A0F) != 0) {
            accessibilityNodeInfoCompat.A02.setScreenReaderFocusable(AnonymousClass001.A1P(i2, 1));
        }
        C42051so c42051so5 = this.A00;
        if (c42051so5 != null && c42051so5.A0D != 0) {
            accessibilityNodeInfoCompat.A0M(AnonymousClass001.A1P(c42051so5.A0F, 1));
        }
        C42051so c42051so6 = this.A00;
        if (c42051so6 != null && (str = c42051so6.A0m) != null) {
            accessibilityNodeInfoCompat.A0C(str);
        }
        C42051so c42051so7 = this.A00;
        if (c42051so7 != null && (charSequence2 = c42051so7.A0e) != null) {
            accessibilityNodeInfoCompat.A0F(charSequence2);
            if (this.A00.A0m == null) {
                accessibilityNodeInfoCompat.A0C("android.view.View");
            }
        }
        C42051so c42051so8 = this.A00;
        if (c42051so8 != null && (charSequence = c42051so8.A0h) != null) {
            accessibilityNodeInfoCompat.A0G(charSequence);
        }
        C42051so c42051so9 = this.A00;
        if (c42051so9 != null && (i = c42051so9.A09) != 0) {
            accessibilityNodeInfoCompat.A02.setHeading(i == 1);
        }
        C42051so c42051so10 = this.A00;
        if (c42051so10 != null && (l = c42051so10.A0j) != null) {
            accessibilityNodeInfoCompat.A09(l.longValue());
        }
        C42051so c42051so11 = this.A00;
        if (c42051so11 != null && (obj = c42051so11.A0k) != null && c50372JtA00 != null && (viewA04 = ((AbstractC63602uL) c50372JtA00.A01.A07).A04.A04(obj)) != null) {
            accessibilityNodeInfoCompat.A02.setLabeledBy(viewA04);
        }
        C42051so c42051so12 = this.A00;
        if (c42051so12 != null && (cta = c42051so12.A0a) != null && c50372JtA00 != null) {
            C41681s6 c41681s62 = ((AbstractC63602uL) c50372JtA00.A01.A07).A04;
            if (cta.A00 != null) {
                loop0: while (true) {
                    if (cta.A00 != null) {
                        String str2 = cta.A00.A02;
                        C20F c20f = c41681s62.A0D;
                        if (c20f == null || (viewB19 = c20f.A02.B19()) == null) {
                            cta = cta.A00;
                            if (cta != null) {
                                break;
                            }
                        } else {
                            LinkedList linkedListA11 = C18N.A11();
                            linkedListA11.add(viewB19);
                            while (!linkedListA11.isEmpty()) {
                                View view2 = (View) linkedListA11.poll();
                                if (view2 != null) {
                                    if (view2.getTag(R.id._name_removed__res_0x7f0b0524) == str2) {
                                        accessibilityNodeInfoCompat.A02.setTraversalBefore(view2);
                                        break loop0;
                                    } else if (view2 instanceof ViewGroup) {
                                        ViewGroup viewGroup = (ViewGroup) view2;
                                        int childCount = viewGroup.getChildCount();
                                        for (int i3 = 0; i3 < childCount; i3++) {
                                            linkedListA11.add(viewGroup.getChildAt(i3));
                                        }
                                    }
                                }
                            }
                            cta = cta.A00;
                            if (cta != null) {
                            }
                        }
                    }
                }
            }
        }
        C42051so c42051so13 = this.A00;
        if (c42051so13 != null) {
            accessibilityNodeInfoCompat.A0D(c42051so13.A0f);
        }
    }

    @Override // p000X.C4Ev, p000X.C0U5
    public C11780Vs A0a(View view) {
        C50372Jt c50372JtA00 = A00(this.A02);
        if (c50372JtA00 == null || AbstractC63612uM.A00(c50372JtA00.A01) == null) {
            return null;
        }
        C1GB c1gb = AbstractC63612uM.A00(c50372JtA00.A01).A03;
        if ((c1gb instanceof AbstractC63432tz) && ((AbstractC63432tz) c1gb).A0e()) {
            return super.A0a(view);
        }
        return null;
    }

    @Override // p000X.C4Ev
    public int A0b(float f, float f2) {
        C50372Jt c50372JtA00 = A00(this.A02);
        if (c50372JtA00 != null) {
            C1GB c1gb = AbstractC63612uM.A00(c50372JtA00.A01).A03;
            if (c1gb instanceof AbstractC63432tz) {
                AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
                RenderTreeNode renderTreeNode = c50372JtA00.A01;
                C41681s6 c41681s6 = ((AbstractC63602uL) renderTreeNode.A07).A04;
                try {
                    Object obj = renderTreeNode.A08;
                    C49912Hs c49912Hs = C49902Hr.A08;
                    if (abstractC63432tz.A0H(c49912Hs.A01(obj)) != 0) {
                        Rect bounds = ((Drawable) c50372JtA00.A04).getBounds();
                        int i = ((int) f) - bounds.left;
                        int i2 = ((int) f2) - bounds.top;
                        InterfaceC49842Hl interfaceC49842HlA01 = c49912Hs.A01(c50372JtA00.A01.A08);
                        if (abstractC63432tz instanceof C2IL) {
                            CharSequence charSequence = ((C2IL) abstractC63432tz).A0d;
                            C50102Io c50102Io = (C50102Io) interfaceC49842HlA01;
                            Layout layout = c50102Io.A01;
                            ClickableSpan[] clickableSpanArr = c50102Io.A08;
                            C18P.A1K(layout, clickableSpanArr);
                            if (charSequence instanceof Spanned) {
                                int length = clickableSpanArr.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length) {
                                        break;
                                    }
                                    ClickableSpan clickableSpan = clickableSpanArr[i3];
                                    Spanned spanned = (Spanned) charSequence;
                                    int spanStart = spanned.getSpanStart(clickableSpan);
                                    int spanEnd = spanned.getSpanEnd(clickableSpan);
                                    Path path = C2IL.A0m;
                                    layout.getSelectionPath(spanStart, spanEnd, path);
                                    RectF rectF = C2IL.A0o;
                                    path.computeBounds(rectF, true);
                                    if (!rectF.contains(i, i2)) {
                                        i3++;
                                    } else if (i3 >= 0) {
                                        return i3;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    if (c41681s6 != null) {
                        C82753sd.A03(c41681s6, e);
                    }
                }
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override // p000X.C4Ev
    public void A0g(int i, boolean z) {
        C89744Gn c89744Gn;
        View view = this.A02;
        C11780Vs c11780VsA0a = A0a(view);
        if (c11780VsA0a != null) {
            c11780VsA0a.A01(1);
            C50372Jt c50372JtA00 = A00(view);
            if (c50372JtA00 != null) {
                C1GB c1gb = AbstractC63612uM.A00(c50372JtA00.A01).A03;
                if (!(c1gb instanceof AbstractC63432tz)) {
                    C42051so c42051so = this.A00;
                    if (c42051so == null || (c89744Gn = c42051so.A0V) == null) {
                        return;
                    }
                    C18O.A1N(view, 1, this.A01);
                    AbstractC42311tU.A00();
                    c89744Gn.A00(new C684139w());
                    return;
                }
                AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
                RenderTreeNode renderTreeNode = c50372JtA00.A01;
                C41681s6 c41681s6 = ((AbstractC63602uL) renderTreeNode.A07).A04;
                if (c41681s6 != null) {
                    try {
                        Object obj = renderTreeNode.A08;
                        C49912Hs c49912Hs = C49902Hr.A08;
                        if (i >= abstractC63432tz.A0H(c49912Hs.A01(obj)) || !(abstractC63432tz instanceof C2IL)) {
                            return;
                        }
                        ClickableSpan[] clickableSpanArr = ((C50102Io) c49912Hs.A01(c50372JtA00.A01.A08)).A08;
                        C18O.A1N(view, 1, clickableSpanArr);
                        ClickableSpan clickableSpan = clickableSpanArr[i];
                        if (clickableSpan instanceof AbstractC30254EFd) {
                            ((AbstractC30254EFd) clickableSpan).A03 = z;
                            view.invalidate();
                        }
                    } catch (Exception e) {
                        C82753sd.A03(c41681s6, e);
                    }
                }
            }
        }
    }

    @Override // p000X.C4Ev
    public void A0h(AccessibilityEvent accessibilityEvent, int i) {
        accessibilityEvent.setContentDescription("");
    }

    @Override // p000X.C4Ev
    public void A0j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i) {
        C50372Jt c50372JtA00 = A00(this.A02);
        if (c50372JtA00 == null) {
            accessibilityNodeInfoCompat.A0E("");
            accessibilityNodeInfoCompat.A02.setBoundsInParent(A03);
            return;
        }
        Rect bounds = ((Drawable) c50372JtA00.A04).getBounds();
        C1GB c1gb = AbstractC63612uM.A00(c50372JtA00.A01).A03;
        if (c1gb instanceof AbstractC63432tz) {
            AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
            C41681s6 c41681s6 = ((AbstractC63602uL) c50372JtA00.A01.A07).A04;
            accessibilityNodeInfoCompat.A0C(AnonymousClass001.A0Y(abstractC63432tz));
            try {
                Object obj = c50372JtA00.A01.A08;
                C49912Hs c49912Hs = C49902Hr.A08;
                if (i >= abstractC63432tz.A0H(c49912Hs.A01(obj))) {
                    accessibilityNodeInfoCompat.A0E("");
                    accessibilityNodeInfoCompat.A02.setBoundsInParent(A03);
                    return;
                }
                int i2 = bounds.left;
                int i3 = bounds.top;
                InterfaceC49842Hl interfaceC49842HlA01 = c49912Hs.A01(c50372JtA00.A01.A08);
                if (abstractC63432tz instanceof C2IL) {
                    CharSequence charSequence = ((C2IL) abstractC63432tz).A0d;
                    C50102Io c50102Io = (C50102Io) interfaceC49842HlA01;
                    Layout layout = c50102Io.A01;
                    ClickableSpan[] clickableSpanArr = c50102Io.A08;
                    C18O.A1P(layout, 6, clickableSpanArr);
                    if (charSequence instanceof Spanned) {
                        ClickableSpan clickableSpan = clickableSpanArr[i];
                        Spanned spanned = (Spanned) charSequence;
                        int spanStart = spanned.getSpanStart(clickableSpan);
                        int spanEnd = spanned.getSpanEnd(clickableSpan);
                        int lineForOffset = layout.getLineForOffset(spanStart);
                        int lineVisibleEnd = lineForOffset == layout.getLineForOffset(spanEnd) ? spanEnd : layout.getLineVisibleEnd(lineForOffset);
                        Path path = C2IL.A0m;
                        layout.getSelectionPath(spanStart, lineVisibleEnd, path);
                        RectF rectF = C2IL.A0o;
                        path.computeBounds(rectF, true);
                        Rect rect = C2IL.A0n;
                        rect.set(((int) rectF.left) + i2, ((int) rectF.top) + i3, i2 + ((int) rectF.right), i3 + ((int) rectF.bottom));
                        if (rect.isEmpty()) {
                            rect.set(0, 0, 1, 1);
                            accessibilityNodeInfoCompat.A02.setBoundsInParent(rect);
                            accessibilityNodeInfoCompat.A0E("");
                            return;
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                        accessibilityNodeInfo.setBoundsInParent(rect);
                        accessibilityNodeInfoCompat.A0L(true);
                        accessibilityNodeInfo.setFocusable(true);
                        accessibilityNodeInfo.setEnabled(true);
                        accessibilityNodeInfo.setVisibleToUser(true);
                        accessibilityNodeInfo.setText(charSequence.subSequence(spanStart, spanEnd));
                        if (clickableSpan instanceof AbstractC30254EFd) {
                            AbstractC30254EFd abstractC30254EFd = (AbstractC30254EFd) clickableSpan;
                            String str = abstractC30254EFd.A00;
                            String str2 = abstractC30254EFd.A02;
                            String str3 = abstractC30254EFd.A01;
                            if (str != null) {
                                accessibilityNodeInfoCompat.A0E(str);
                            }
                            if (str2 != null) {
                                accessibilityNodeInfoCompat.A0F(str2);
                            }
                            if (str3 != null) {
                                accessibilityNodeInfoCompat.A0C(str3);
                                return;
                            }
                        }
                        accessibilityNodeInfoCompat.A0C("android.widget.Button");
                    }
                }
            } catch (Exception e) {
                if (c41681s6 != null) {
                    C82753sd.A03(c41681s6, e);
                }
            }
        }
    }

    @Override // p000X.C4Ev
    public void A0k(List list) {
        C50372Jt c50372JtA00 = A00(this.A02);
        if (c50372JtA00 != null) {
            C1GB c1gb = AbstractC63612uM.A00(c50372JtA00.A01).A03;
            if (c1gb instanceof AbstractC63432tz) {
                AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
                RenderTreeNode renderTreeNode = c50372JtA00.A01;
                C41681s6 c41681s6 = ((AbstractC63602uL) renderTreeNode.A07).A04;
                try {
                    int iA0H = abstractC63432tz.A0H(C49902Hr.A08.A01(renderTreeNode.A08));
                    for (int i = 0; i < iA0H; i++) {
                        C18N.A1S(list, i);
                    }
                } catch (Exception e) {
                    if (c41681s6 != null) {
                        C82753sd.A03(c41681s6, e);
                    }
                }
            }
        }
    }

    @Override // p000X.C4Ev
    public boolean A0m(int i, int i2) {
        C50372Jt c50372JtA00;
        C89744Gn c89744Gn;
        View view = this.A02;
        C11780Vs c11780VsA0a = A0a(view);
        if (c11780VsA0a != null && c11780VsA0a.A01(1) != null && (c50372JtA00 = A00(view)) != null) {
            C1GB c1gb = AbstractC63612uM.A00(c50372JtA00.A01).A03;
            if (c1gb instanceof AbstractC63432tz) {
                AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
                RenderTreeNode renderTreeNode = c50372JtA00.A01;
                C41681s6 c41681s6 = ((AbstractC63602uL) renderTreeNode.A07).A04;
                if (c41681s6 != null) {
                    try {
                        Object obj = renderTreeNode.A08;
                        C49912Hs c49912Hs = C49902Hr.A08;
                        if (i < abstractC63432tz.A0H(c49912Hs.A01(obj)) && (abstractC63432tz instanceof C2IL)) {
                            ClickableSpan[] clickableSpanArr = ((C50102Io) c49912Hs.A01(c50372JtA00.A01.A08)).A08;
                            C24750yX.A0G(clickableSpanArr, 6);
                            if (view != null && i2 == 16) {
                                clickableSpanArr[i].onClick(view);
                                return true;
                            }
                        }
                    } catch (Exception e) {
                        C82753sd.A03(c41681s6, e);
                        return false;
                    }
                }
            } else {
                C42051so c42051so = this.A00;
                if (c42051so != null && (c89744Gn = c42051so.A0R) != null) {
                    C24750yX.A0G(view, 1);
                    AbstractC42311tU.A00();
                    Object objA00 = c89744Gn.A00(new C684039v());
                    if ((objA00 instanceof Boolean) && AnonymousClass001.A1U(objA00)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
