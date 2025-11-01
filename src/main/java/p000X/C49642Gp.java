package p000X;

import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.2Gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49642Gp {
    public static final C49642Gp A00 = new C49642Gp();
    public static final C49652Gq A01 = C49652Gq.A02;

    public static final C2H3 A00(C2H3 c2h3, C29G c29g, C49R c49r) {
        C2H2 c2h2 = c2h3.A02;
        Rect rect = new Rect(c2h2.A0L);
        float f = c2h2.A0K;
        float f2 = c2h2.A0J;
        int i = c2h2.A01;
        int i2 = c2h2.A00;
        long j = c2h2.A02;
        Object obj = c2h2.A0C;
        AbstractC63602uL abstractC63602uL = c2h2.A08;
        AbstractC63602uL abstractC63602uL2 = c2h2.A0A;
        AbstractC63602uL abstractC63602uL3 = c2h2.A06;
        AbstractC63602uL abstractC63602uL4 = c2h2.A09;
        AbstractC63602uL abstractC63602uL5 = c2h2.A07;
        return c29g.A07(new C2H2(rect, c2h2.A03, c2h2.A04, abstractC63602uL, abstractC63602uL2, abstractC63602uL3, abstractC63602uL4, abstractC63602uL5, c2h2.A0B, c49r, obj, c2h2.A0D, f, f2, i, i2, j, true, true));
    }

    private final C2H3 A01(C2H3 c2h3, C49632Go c49632Go, C49R c49r, boolean z) {
        C29G c29gA03 = c2h3.A03();
        C2H3 c2h3A00 = A00(c2h3, c29gA03, c49r);
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) c49r;
        yogaNodeJNIBase.mData = new Pair(c49632Go, c2h3A00);
        A05(c2h3A00, c29gA03, c49632Go);
        List list = c2h3.A03;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C2H3 c2h32 = (C2H3) list.get(i);
            List list2 = yogaNodeJNIBase.mChildren;
            if (list2 == null) {
                throw AnonymousClass001.A0P("YogaNode does not have children");
            }
            C49R c49r2 = (C49R) list2.get(i);
            C24750yX.A0C(c49r2);
            c2h3A00.A03.add(A01(c2h32, c49632Go, c49r2, z));
        }
        return c2h3A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2H3 A02(C29G c29g, C49642Gp c49642Gp, C49632Go c49632Go, C49R c49r) {
        boolean z;
        C49712Gx c49712Gx;
        C49R c49rCloneWithoutChildren;
        C2H3 c2h3A07;
        C2H3 c2h3;
        InterfaceC44806L6l interfaceC44806L6l;
        C1GB c1gbA04;
        C1GB c1gb;
        boolean zBc3;
        C2G2 c2g2;
        boolean zBc32 = ComponentsSystrace.A00.Bc3();
        C49602Gl c49602Gl = (C49602Gl) c49632Go.A05;
        if (c49602Gl == null) {
            throw AnonymousClass001.A0P("RenderContext cannot be null when building YogaTree.");
        }
        Set set = c49602Gl.A0D;
        boolean zContains = set.contains(c29g.A0A());
        InterfaceC49842Hl interfaceC49842HlA0N = null;
        if (zContains) {
            z = true;
            break;
        }
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (AbstractC18140lj.A0d((String) it.next(), c29g.A0A(), false)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        C49592Gk c49592Gk = (C49592Gk) c49632Go.A06.getValue();
        C49662Gr c49662Gr = (C49662Gr) c49592Gk.A00(c29g);
        if (c49662Gr == null || z) {
            C49662Gr c49662Gr2 = (C49662Gr) c49592Gk.A00(Long.valueOf(c29g.A02));
            if (c49662Gr2 != null) {
                InterfaceC44614KzY interfaceC44614KzYA02 = c49662Gr2.A02();
                C24750yX.A0K(interfaceC44614KzYA02, "null cannot be cast to non-null type com.facebook.litho.LithoLayoutResult");
                C2H3 c2h32 = (C2H3) interfaceC44614KzYA02;
                C24750yX.A0G(c2h32, 0);
                c49rCloneWithoutChildren = c2h32.A02.A0M.cloneWithoutChildren();
                c2h3A07 = A00(c2h32, c29g, c49rCloneWithoutChildren);
                A06(c2h3A07, c49r);
            } else {
                boolean z2 = c29g instanceof C2GY;
                if (z2) {
                    C4FT c4ft = AbstractC49672Gs.A00;
                    C24750yX.A0G(c4ft, 0);
                    c49712Gx = new C53702aK(new C49702Gw(c4ft));
                } else if (c29g instanceof C2G4) {
                    c49712Gx = new C49712Gx() { // from class: X.2aL
                        {
                            C4FT c4ft2 = AbstractC49672Gs.A00;
                            C24750yX.A0G(c4ft2, 0);
                            new C49702Gw(c4ft2);
                        }

                        @Override // p000X.C49712Gx
                        public void A00(float f) {
                        }

                        @Override // p000X.C49712Gx
                        public void A01(float f) {
                        }

                        @Override // p000X.C49712Gx
                        public void A02(float f) {
                        }

                        @Override // p000X.C49712Gx
                        public void A03(float f) {
                        }

                        @Override // p000X.C49712Gx
                        public void A04(int i) {
                        }

                        @Override // p000X.C49712Gx
                        public void A05(int i) {
                        }

                        @Override // p000X.C49712Gx
                        public void A06(C28u c28u) {
                        }

                        @Override // p000X.C49712Gx
                        public void A08(AnonymousClass277 anonymousClass277, int i) {
                        }

                        @Override // p000X.C49712Gx
                        public void A09(AnonymousClass277 anonymousClass277, int i) {
                        }

                        @Override // p000X.C49712Gx
                        public void A0A(C2GD c2gd) {
                        }

                        @Override // p000X.C49712Gx, p000X.C4JP
                        public void CgP(AnonymousClass277 anonymousClass277, int i) {
                        }
                    };
                    YogaNative.jni_YGNodeStyleSetDisplayJNI(((YogaNodeJNIBase) c49712Gx.A03).mNativePointer, EnumC53722aM.A00.mIntValue);
                } else {
                    C4FT c4ft2 = AbstractC49672Gs.A00;
                    C24750yX.A0G(c4ft2, 0);
                    c49712Gx = new C49712Gx(new C49702Gw(c4ft2));
                }
                if (z2) {
                    C2GY c2gy = (C2GY) c29g;
                    C53702aK c53702aK = (C53702aK) c49712Gx;
                    A07(c2gy, c53702aK);
                    c2gy.A02 = c53702aK.A01;
                    c2gy.A01 = c53702aK.A00;
                    c2gy.A03 = c53702aK.A02;
                } else if (!(c29g instanceof C2G4)) {
                    A07(c29g, c49712Gx);
                }
                c49rCloneWithoutChildren = c49712Gx.A03;
                if (c29g.A04() instanceof AbstractC63432tz) {
                    C1GB c1gbA042 = c29g.A04();
                    C24750yX.A0K(c1gbA042, "null cannot be cast to non-null type com.facebook.litho.SpecGeneratedComponent");
                    interfaceC49842HlA0N = ((AbstractC63432tz) c1gbA042).A0N();
                }
                c2h3A07 = c29g.A07(new C2H2(new Rect(), null, null, null, null, null, null, null, null, c49rCloneWithoutChildren, interfaceC49842HlA0N, null, c49712Gx.A01, c49712Gx.A00, -1, -1, Long.MIN_VALUE, false, false));
            }
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) c49rCloneWithoutChildren;
            yogaNodeJNIBase.mData = new Pair(c49632Go, c2h3A07);
            if (!c49602Gl.A06) {
                Boolean boolValueOf = null;
                if (c49r != null) {
                    Object obj = ((YogaNodeJNIBase) c49r).mData;
                    C24750yX.A0K(obj, "null cannot be cast to non-null type android.util.Pair<*, *>");
                    Object obj2 = ((Pair) obj).second;
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.litho.LithoLayoutResult");
                    c2h3 = (C2H3) obj2;
                } else {
                    c2h3 = null;
                }
                Object obj3 = yogaNodeJNIBase.mData;
                C24750yX.A0K(obj3, "null cannot be cast to non-null type android.util.Pair<*, *>");
                Object obj4 = ((Pair) obj3).second;
                C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.litho.LithoLayoutResult");
                C2H2 c2h2 = ((C2H3) obj4).A02;
                if (c2h3 != null) {
                    InterfaceC44806L6l interfaceC44806L6l2 = c2h3.A02.A04;
                    if (interfaceC44806L6l2 != null) {
                        C29G c29gA03 = c2h3.A03();
                        int size = c29gA03.A0h.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            }
                            if (c29gA03.A0h.get(i) != c29g) {
                                i++;
                            } else if (i != -1) {
                                List list = ((C49882Hp) interfaceC44806L6l2).A0G;
                                if (i < list.size()) {
                                    interfaceC44806L6l = (InterfaceC44806L6l) list.get(i);
                                }
                            }
                        }
                    }
                } else if (!C1GB.isLayoutSpecWithSizeSpec(c29g.A03()) || (interfaceC44806L6l = c49602Gl.A02) == null) {
                    interfaceC44806L6l = c49602Gl.A03;
                } else {
                    c49602Gl.A02 = null;
                    c1gbA04 = c29g.A04();
                    C49882Hp c49882Hp = (C49882Hp) interfaceC44806L6l;
                    c1gb = c49882Hp.A0E;
                    if (c1gbA04 != c1gb || C24750yX.areEqual(c1gbA04.getClass(), c1gb.getClass()) || (c2h3 != null && C1GB.isLayoutSpecWithSizeSpec(c1gbA04))) {
                        c2h2.A04 = interfaceC44806L6l;
                        zBc3 = ComponentsSystrace.A00.Bc3();
                        if (zBc3) {
                            C18P.A15(c29g.A03(), "shouldRemeasure:");
                        }
                        c2g2 = c29g.A0R;
                        boolean zAreEqual = false;
                        if (c2g2 == null) {
                            C4FA c4fa = c2g2.A00;
                            C2G2 c2g22 = c49882Hp.A0A;
                            if (c2g22 != null) {
                                C4FA c4fa2 = c2g22.A00;
                                if (!zContains && c4fa.BX5(c4fa2)) {
                                    zAreEqual = true;
                                }
                                boolValueOf = Boolean.valueOf(zAreEqual);
                            }
                            zAreEqual = C24750yX.areEqual(boolValueOf, true);
                        } else if (!zContains) {
                            C1GB c1gbA043 = c29g.A04();
                            C41681s6 c41681s6A06 = c29g.A06();
                            if (!C1GB.isPrimitive(c1gbA043)) {
                                try {
                                    if (!c1gbA043.shouldComponentUpdate(c49882Hp.A0F.A05, c1gb, c41681s6A06, c1gbA043)) {
                                        zAreEqual = true;
                                    }
                                } catch (Exception e) {
                                    C82753sd.A01(c1gbA043, c41681s6A06, e);
                                }
                            }
                        }
                        if (c1gbA04.canMeasure() && C1GB.isMountSpec(c1gbA04) && !zAreEqual) {
                            YogaNative.jni_YGNodeMarkDirtyJNI(((YogaNodeJNIBase) c2h2.A0M).mNativePointer);
                        }
                        c2h2.A0E = zAreEqual;
                        if (c29g.A0R == null) {
                            c2h2.A0C = c49882Hp.A0C;
                        } else if (zAreEqual) {
                            AnonymousClass260 anonymousClass260 = (AnonymousClass260) c29g.A0u.get(0);
                            AnonymousClass260 anonymousClass2602 = c49882Hp.A0F;
                            if (c1gbA04 instanceof AbstractC63432tz) {
                                AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gbA04;
                                abstractC63432tz.A0Y((InterfaceC49842Hl) c2h2.A0C, (InterfaceC49842Hl) c49882Hp.A0C);
                                abstractC63432tz.A0Z(anonymousClass260.A06, anonymousClass2602.A06);
                            }
                        }
                        if (zBc3) {
                            ComponentsSystrace.A00();
                        }
                    }
                }
                if (interfaceC44806L6l != null) {
                    c1gbA04 = c29g.A04();
                    C49882Hp c49882Hp2 = (C49882Hp) interfaceC44806L6l;
                    c1gb = c49882Hp2.A0E;
                    if (c1gbA04 != c1gb) {
                        c2h2.A04 = interfaceC44806L6l;
                        zBc3 = ComponentsSystrace.A00.Bc3();
                        if (zBc3) {
                        }
                        c2g2 = c29g.A0R;
                        boolean zAreEqual2 = false;
                        if (c2g2 == null) {
                        }
                        if (c1gbA04.canMeasure()) {
                            YogaNative.jni_YGNodeMarkDirtyJNI(((YogaNodeJNIBase) c2h2.A0M).mNativePointer);
                        }
                        c2h2.A0E = zAreEqual2;
                        if (c29g.A0R == null) {
                        }
                        if (zBc3) {
                        }
                    }
                }
            }
            A05(c2h3A07, c29g, c49632Go);
            int size2 = c29g.A0h.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C2H3 c2h3A02 = A02((C29G) c29g.A0h.get(i2), c49642Gp, c49632Go, c49rCloneWithoutChildren);
                C24750yX.A0G(c2h3A02, 0);
                C49R c49r2 = c2h3A02.A02.A0M;
                List list2 = yogaNodeJNIBase.mChildren;
                int size3 = list2 == null ? 0 : list2.size();
                if (c49r2 instanceof YogaNodeJNIBase) {
                    YogaNodeJNIBase yogaNodeJNIBase2 = (YogaNodeJNIBase) c49r2;
                    if (yogaNodeJNIBase2.mOwner != null) {
                        throw AnonymousClass001.A0P("Child already has a parent, it must be removed first.");
                    }
                    List arrayList = yogaNodeJNIBase.mChildren;
                    if (arrayList == null) {
                        arrayList = new ArrayList(4);
                        yogaNodeJNIBase.mChildren = arrayList;
                    }
                    arrayList.add(size3, yogaNodeJNIBase2);
                    yogaNodeJNIBase2.mOwner = yogaNodeJNIBase;
                    YogaNative.jni_YGNodeInsertChildJNI(yogaNodeJNIBase.mNativePointer, yogaNodeJNIBase2.mNativePointer, size3);
                }
                c2h3A07.A03.add(c2h3A02);
            }
        } else {
            InterfaceC44614KzY interfaceC44614KzYA022 = c49662Gr.A02();
            if (zBc32) {
                C18P.A15(c29g.A03(), "buildYogaTreeFromCache:");
            }
            C24750yX.A0K(interfaceC44614KzYA022, "null cannot be cast to non-null type com.facebook.litho.LithoLayoutResult");
            C2H3 c2h33 = (C2H3) interfaceC44614KzYA022;
            C24750yX.A0G(c2h33, 0);
            c2h3A07 = c49642Gp.A01(c2h33, c49632Go, ((YogaNodeJNIBase) c2h33.A02.A0M).cloneWithChildren(), zBc32);
            A06(c2h3A07, c49r);
            if (zBc32) {
                ComponentsSystrace.A00();
            }
        }
        return c2h3A07;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2HX A03(C2H3 c2h3, C49632Go c49632Go, int i, int i2) {
        int width;
        int height;
        List list;
        InterfaceC44614KzY interfaceC44614KzYAD9;
        Object obj;
        Object obj2;
        InterfaceC44806L6l interfaceC44806L6l;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        C29G c29gA03 = c2h3.A03();
        C1GB c1gbA04 = c29gA03.A04();
        C41681s6 c41681s6A06 = c29gA03.A06();
        C2H2 c2h2 = c2h3.A02;
        if (!c2h2.A0E || (interfaceC44806L6l = c2h2.A04) == null) {
            if (zBc3) {
                C18P.A15(c1gbA04, "onMeasure:");
            }
            try {
                C2G2 c2g2 = c29gA03.A0R;
                if (c2g2 != null) {
                    c2h2.A0M.getLayoutDirection();
                    C2HG c2hg = new C2HG(c41681s6A06);
                    c49632Go.A02 = c2h2.A0C;
                    c49632Go.A01 = c2hg;
                    interfaceC44614KzYAD9 = c2g2.AD9(c49632Go, i, i2);
                    width = interfaceC44614KzYAD9.getWidth();
                    height = interfaceC44614KzYAD9.getHeight();
                    Object objAvo = interfaceC44614KzYAD9.Avo();
                    list = c2hg.A00;
                    obj = objAvo;
                } else {
                    C44301x5 c44301x5 = new C44301x5();
                    c44301x5.A01 = Integer.MIN_VALUE;
                    c44301x5.A00 = Integer.MIN_VALUE;
                    C24750yX.A0K(c1gbA04, "null cannot be cast to non-null type com.facebook.litho.SpecGeneratedComponent");
                    AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gbA04;
                    InterfaceC49842Hl interfaceC49842HlA0N = abstractC63432tz.A0N();
                    abstractC63432tz.A0r(c41681s6A06, interfaceC49842HlA0N, c44301x5, new C49852Hm(c2h3.A03().A0B, c2h2, c2h3.A03().A0q), i, i2);
                    width = c44301x5.A01;
                    height = c44301x5.A00;
                    list = null;
                    interfaceC44614KzYAD9 = null;
                    obj = interfaceC49842HlA0N;
                }
                if (C2HV.A03(c2h2.A0C, obj)) {
                    obj2 = c2h2.A0C;
                } else {
                    c2h2.A08 = null;
                    obj2 = obj;
                }
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
            } catch (Throwable th) {
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
                throw th;
            }
        } else {
            C49882Hp c49882Hp = (C49882Hp) interfaceC44806L6l;
            if (c49882Hp.A03 == i && c49882Hp.A00 == i2 && (!(c1gbA04 instanceof AbstractC63432tz) || !((AbstractC63432tz) c1gbA04).A0h())) {
                C49882Hp c49882Hp2 = (C49882Hp) interfaceC44806L6l;
                width = c49882Hp2.A02;
                height = c49882Hp2.A01;
                obj2 = c49882Hp2.A0C;
                interfaceC44614KzYAD9 = c49882Hp2.A09;
                c2h2.A0G = true;
                list = c49882Hp2.A0D;
            }
        }
        c2h2.A0B = interfaceC44614KzYAD9;
        c2h2.A0C = obj2;
        c2h2.A0D = list;
        return new C2HX(width, height, obj2);
    }

    public static final void A04(Rect rect, C4JP c4jp) {
        int i = rect.left;
        if (i > 0) {
            c4jp.CgP(AnonymousClass277.LEFT, i);
        }
        int i2 = rect.top;
        if (i2 > 0) {
            c4jp.CgP(AnonymousClass277.TOP, i2);
        }
        int i3 = rect.right;
        if (i3 > 0) {
            c4jp.CgP(AnonymousClass277.RIGHT, i3);
        }
        int i4 = rect.bottom;
        if (i4 > 0) {
            c4jp.CgP(AnonymousClass277.BOTTOM, i4);
        }
    }

    public static final void A05(C2H3 c2h3, C29G c29g, C49632Go c49632Go) {
        C49592Gk c49592Gk = (C49592Gk) c49632Go.A06.getValue();
        C49662Gr c49662Gr = new C49662Gr(c2h3, -1, -1);
        c49592Gk.A01(c29g, c49662Gr);
        c49592Gk.A01(Long.valueOf(c29g.A02), c49662Gr);
    }

    public static final void A06(C2H3 c2h3, C49R c49r) {
        if (c49r == null) {
            C2H2 c2h2 = c2h3.A02;
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) c2h2.A0M;
            if (Float.compare(c2h2.A0K, YogaNodeJNIBase.valueFromLong(YogaNative.jni_YGNodeStyleGetWidthJNI(yogaNodeJNIBase.mNativePointer)).A00) != 0) {
                YogaNative.jni_YGNodeStyleSetWidthAutoJNI(yogaNodeJNIBase.mNativePointer);
            }
            if (Float.compare(c2h2.A0J, YogaNodeJNIBase.valueFromLong(YogaNative.jni_YGNodeStyleGetHeightJNI(yogaNodeJNIBase.mNativePointer)).A00) != 0) {
                YogaNative.jni_YGNodeStyleSetHeightAutoJNI(yogaNodeJNIBase.mNativePointer);
            }
            C49652Gq c49652Gq = A01;
            if (!C24750yX.areEqual(YogaNodeJNIBase.valueFromLong(YogaNative.jni_YGNodeStyleGetMinWidthJNI(yogaNodeJNIBase.mNativePointer)), c49652Gq)) {
                YogaNative.jni_YGNodeStyleSetMinWidthJNI(yogaNodeJNIBase.mNativePointer, Float.NaN);
            }
            if (C24750yX.areEqual(YogaNodeJNIBase.valueFromLong(YogaNative.jni_YGNodeStyleGetMinHeightJNI(yogaNodeJNIBase.mNativePointer)), c49652Gq)) {
                return;
            }
            YogaNative.jni_YGNodeStyleSetMinHeightJNI(yogaNodeJNIBase.mNativePointer, Float.NaN);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v164, types: [X.2GD] */
    /* JADX WARN: Type inference failed for: r0v175, types: [X.28u] */
    /* JADX WARN: Type inference failed for: r0v178, types: [X.2GQ] */
    public static final void A07(C29G c29g, C49712Gx c49712Gx) {
        AnonymousClass277 anonymousClass277;
        AnonymousClass277 anonymousClass2772;
        List<AnonymousClass277> list;
        C27O c27o;
        C27O c27o2;
        C27O c27o3;
        C27O c27o4;
        C27O c27o5;
        C27O c27o6;
        Object obj;
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) c49712Gx.A03;
        YogaNative.jni_YGNodeStyleSetDirectionJNI(yogaNodeJNIBase.mNativePointer, AbstractC49732Gz.A01(c29g.A02()).mIntValue);
        C29M c29m = c29g.A0U;
        if (c29m != null) {
            YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(yogaNodeJNIBase.mNativePointer, c29m.mIntValue);
        }
        EnumC49622Gn enumC49622Gn = c29g.A0W;
        if (enumC49622Gn != null) {
            YogaNative.jni_YGNodeStyleSetJustifyContentJNI(yogaNodeJNIBase.mNativePointer, enumC49622Gn.mIntValue);
        }
        C28u c28u = c29g.A0S;
        if (c28u != null) {
            YogaNative.jni_YGNodeStyleSetAlignContentJNI(yogaNodeJNIBase.mNativePointer, c28u.mIntValue);
        }
        C28u c28u2 = c29g.A0T;
        if (c28u2 != null) {
            YogaNative.jni_YGNodeStyleSetAlignItemsJNI(yogaNodeJNIBase.mNativePointer, c28u2.mIntValue);
        }
        EnumC25949CKv enumC25949CKv = c29g.A0Y;
        if (enumC25949CKv != null) {
            YogaNative.jni_YGNodeStyleSetFlexWrapJNI(yogaNodeJNIBase.mNativePointer, enumC25949CKv.mIntValue);
        }
        Integer num = c29g.A0Z;
        EnumC681138n enumC681138n = c29g.A0V;
        if (num != null && enumC681138n != null) {
            YogaNative.jni_YGNodeStyleSetGapJNI(yogaNodeJNIBase.mNativePointer, enumC681138n.mIntValue, num.intValue());
        }
        InterfaceC90834Lu interfaceC90834Lu = c29g.A0X;
        if (interfaceC90834Lu != null) {
            yogaNodeJNIBase.mMeasureFunction = interfaceC90834Lu;
            YogaNative.jni_YGNodeSetHasMeasureFuncJNI(yogaNodeJNIBase.mNativePointer, true);
        }
        boolean z = false;
        for (AnonymousClass260 anonymousClass260 : c29g.A0u) {
            C1GB c1gb = anonymousClass260.A04;
            C2GY c2gy = c29g.A0D;
            if (c2gy == null || !C1GB.isLayoutSpecWithSizeSpec(c1gb)) {
                AnonymousClass205 anonymousClass205 = anonymousClass260.A01;
                if (anonymousClass205 != null) {
                    Context context = c29g.A06().A0C;
                    C24750yX.A0C(context);
                    int i = anonymousClass205.A00;
                    int i2 = anonymousClass205.A01;
                    if (i != 0 || i2 != 0) {
                        TypedArray typedArrayObtainStyledAttributes = null;
                        try {
                            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC179338bs.A00, i, i2);
                            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                            for (int i3 = 0; i3 < indexCount; i3++) {
                                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                                if (index == 7) {
                                    int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(index, -1);
                                    if (layoutDimension >= 0) {
                                        c49712Gx.A05(layoutDimension);
                                    }
                                } else if (index == 8) {
                                    int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(index, -1);
                                    if (layoutDimension2 >= 0) {
                                        c49712Gx.A04(layoutDimension2);
                                    }
                                } else if (index == 16) {
                                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                    if (!(c49712Gx instanceof C53712aL)) {
                                        float f = dimensionPixelSize;
                                        c49712Gx.A00 = f;
                                        YogaNative.jni_YGNodeStyleSetMinHeightJNI(yogaNodeJNIBase.mNativePointer, f);
                                    }
                                } else if (index == 15) {
                                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                    if (!(c49712Gx instanceof C53712aL)) {
                                        float f2 = dimensionPixelSize2;
                                        c49712Gx.A01 = f2;
                                        YogaNative.jni_YGNodeStyleSetMinWidthJNI(yogaNodeJNIBase.mNativePointer, f2);
                                    }
                                } else {
                                    if (index == 2) {
                                        anonymousClass2772 = AnonymousClass277.LEFT;
                                    } else if (index == 3) {
                                        anonymousClass2772 = AnonymousClass277.TOP;
                                    } else if (index == 4) {
                                        anonymousClass2772 = AnonymousClass277.RIGHT;
                                    } else if (index == 5) {
                                        anonymousClass2772 = AnonymousClass277.BOTTOM;
                                    } else if (index == 19) {
                                        anonymousClass2772 = AnonymousClass277.START;
                                    } else if (index == 20) {
                                        anonymousClass2772 = AnonymousClass277.END;
                                    } else if (index == 1) {
                                        anonymousClass2772 = AnonymousClass277.ALL;
                                    } else {
                                        if (index == 10) {
                                            anonymousClass277 = AnonymousClass277.LEFT;
                                        } else if (index == 11) {
                                            anonymousClass277 = AnonymousClass277.TOP;
                                        } else if (index == 12) {
                                            anonymousClass277 = AnonymousClass277.RIGHT;
                                        } else if (index == 13) {
                                            anonymousClass277 = AnonymousClass277.BOTTOM;
                                        } else if (index == 21) {
                                            anonymousClass277 = AnonymousClass277.START;
                                        } else if (index == 22) {
                                            anonymousClass277 = AnonymousClass277.END;
                                        } else if (index == 9) {
                                            anonymousClass277 = AnonymousClass277.ALL;
                                        }
                                        c49712Gx.A08(anonymousClass277, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0));
                                    }
                                    c49712Gx.CgP(anonymousClass2772, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0));
                                }
                            }
                            typedArrayObtainStyledAttributes.recycle();
                        } catch (Throwable th) {
                            if (typedArrayObtainStyledAttributes != null) {
                                typedArrayObtainStyledAttributes.recycle();
                            }
                            throw th;
                        }
                    }
                    Rect rect = anonymousClass205.A03;
                    if (rect != null) {
                        A04(rect, c49712Gx);
                    }
                    C27M c27m = anonymousClass205.A06;
                    if (c27m == null) {
                        continue;
                    } else {
                        if ((c27m.A0I & 1) != 0) {
                            c49712Gx.A05(c27m.A0J);
                        }
                        if ((c27m.A0I & 2) != 0) {
                            c49712Gx.A03(c27m.A0A);
                        }
                        if ((c27m.A0I & 4) != 0) {
                            int i4 = c27m.A0H;
                            if (!(c49712Gx instanceof C53712aL)) {
                                float f3 = i4;
                                c49712Gx.A01 = f3;
                                YogaNative.jni_YGNodeStyleSetMinWidthJNI(yogaNodeJNIBase.mNativePointer, f3);
                            }
                        }
                        if ((c27m.A0I & 8) != 0) {
                            float f4 = c27m.A09;
                            if (!(c49712Gx instanceof C53712aL)) {
                                c49712Gx.A01 = f4;
                                YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(yogaNodeJNIBase.mNativePointer, f4);
                            }
                        }
                        if ((c27m.A0I & 16) != 0) {
                            int i5 = c27m.A0F;
                            if (!(c49712Gx instanceof C53712aL)) {
                                float f5 = i5;
                                c49712Gx.A01 = f5;
                                YogaNative.jni_YGNodeStyleSetMaxWidthJNI(yogaNodeJNIBase.mNativePointer, f5);
                            }
                        }
                        if ((c27m.A0I & 32) != 0) {
                            float f6 = c27m.A07;
                            if (!(c49712Gx instanceof C53712aL)) {
                                c49712Gx.A01 = f6;
                                YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(yogaNodeJNIBase.mNativePointer, f6);
                            }
                        }
                        if ((c27m.A0I & 64) != 0) {
                            c49712Gx.A04(c27m.A0D);
                        }
                        if ((c27m.A0I & 128) != 0) {
                            c49712Gx.A02(c27m.A05);
                        }
                        if ((c27m.A0I & 256) != 0) {
                            int i6 = c27m.A0G;
                            if (!(c49712Gx instanceof C53712aL)) {
                                float f7 = i6;
                                c49712Gx.A00 = f7;
                                YogaNative.jni_YGNodeStyleSetMinHeightJNI(yogaNodeJNIBase.mNativePointer, f7);
                            }
                        }
                        if ((c27m.A0I & 512) != 0) {
                            float f8 = c27m.A08;
                            if (!(c49712Gx instanceof C53712aL)) {
                                c49712Gx.A00 = f8;
                                YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(yogaNodeJNIBase.mNativePointer, f8);
                            }
                        }
                        if ((c27m.A0I & 1024) != 0) {
                            int i7 = c27m.A0E;
                            if (!(c49712Gx instanceof C53712aL)) {
                                float f9 = i7;
                                c49712Gx.A00 = f9;
                                YogaNative.jni_YGNodeStyleSetMaxHeightJNI(yogaNodeJNIBase.mNativePointer, f9);
                            }
                        }
                        if ((c27m.A0I & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                            float f10 = c27m.A06;
                            if (!(c49712Gx instanceof C53712aL)) {
                                c49712Gx.A00 = f10;
                                YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(yogaNodeJNIBase.mNativePointer, f10);
                            }
                        }
                        if ((c27m.A0I & 4096) != 0) {
                            obj = c27m.A0Q;
                            if (obj == 0) {
                                C06D.A02(obj);
                                throw C0RU.createAndThrow();
                            }
                            int i8 = obj.A00;
                            if (!(c49712Gx instanceof C53712aL)) {
                                YogaNative.jni_YGNodeStyleSetDirectionJNI(yogaNodeJNIBase.mNativePointer, AbstractC49732Gz.A01(i8).mIntValue);
                            }
                        }
                        if ((c27m.A0I & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                            obj = c27m.A0R;
                            if (obj == 0) {
                                C06D.A02(obj);
                                throw C0RU.createAndThrow();
                            }
                            c49712Gx.A06(obj);
                        }
                        if ((c27m.A0I & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                            float f11 = c27m.A01;
                            if (!(c49712Gx instanceof C53712aL)) {
                                YogaNative.jni_YGNodeStyleSetFlexJNI(yogaNodeJNIBase.mNativePointer, f11);
                            }
                        }
                        if ((c27m.A0I & Constants.LOAD_RESULT_PGO) != 0) {
                            c49712Gx.A00(c27m.A03);
                        }
                        if ((c27m.A0I & 65536) != 0) {
                            c49712Gx.A01(c27m.A04);
                        }
                        if ((c27m.A0I & 131072) != 0) {
                            int i9 = c27m.A0B;
                            if (!(c49712Gx instanceof C53712aL)) {
                                YogaNative.jni_YGNodeStyleSetFlexBasisJNI(yogaNodeJNIBase.mNativePointer, i9);
                            }
                        }
                        if ((c27m.A0I & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                            float f12 = c27m.A02;
                            if (!(c49712Gx instanceof C53712aL)) {
                                YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(yogaNodeJNIBase.mNativePointer, f12);
                            }
                        }
                        if ((c27m.A0I & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
                            float f13 = c27m.A00;
                            if (!(c49712Gx instanceof C53712aL)) {
                                YogaNative.jni_YGNodeStyleSetAspectRatioJNI(yogaNodeJNIBase.mNativePointer, f13);
                            }
                        }
                        if ((c27m.A0I & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
                            obj = c27m.A0T;
                            if (obj == 0) {
                                C06D.A02(obj);
                                throw C0RU.createAndThrow();
                            }
                            c49712Gx.A0A(obj);
                        }
                        if ((c27m.A0I & 2097152) != 0 && (c27o6 = c27m.A0P) != null) {
                            int i10 = C27O.A03;
                            for (int i11 = 0; i11 < i10; i11++) {
                                float fA00 = c27o6.A00(i11);
                                if (!AbstractC478528r.A00(fA00)) {
                                    AnonymousClass277 anonymousClass277A00 = AnonymousClass277.A00(i11);
                                    C24750yX.A0C(anonymousClass277A00);
                                    c49712Gx.A09(anonymousClass277A00, (int) fA00);
                                }
                            }
                        }
                        if ((c27m.A0I & 4194304) != 0 && (c27o5 = c27m.A0O) != null) {
                            int i12 = C27O.A03;
                            for (int i13 = 0; i13 < i12; i13++) {
                                float fA002 = c27o5.A00(i13);
                                if (!AbstractC478528r.A00(fA002)) {
                                    AnonymousClass277 anonymousClass277A002 = AnonymousClass277.A00(i13);
                                    C24750yX.A0C(anonymousClass277A002);
                                    if (!(c49712Gx instanceof C53712aL)) {
                                        YogaNative.jni_YGNodeStyleSetPositionPercentJNI(yogaNodeJNIBase.mNativePointer, anonymousClass277A002.mIntValue, fA002);
                                    }
                                }
                            }
                        }
                        if ((c27m.A0I & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0 && (c27o4 = c27m.A0N) != null) {
                            int i14 = C27O.A03;
                            for (int i15 = 0; i15 < i14; i15++) {
                                float fA003 = c27o4.A00(i15);
                                if (!AbstractC478528r.A00(fA003)) {
                                    AnonymousClass277 anonymousClass277A003 = AnonymousClass277.A00(i15);
                                    C24750yX.A0C(anonymousClass277A003);
                                    c49712Gx.CgP(anonymousClass277A003, (int) fA003);
                                }
                            }
                        }
                        if ((c27m.A0I & EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING) != 0 && (c27o3 = c27m.A0M) != null) {
                            int i16 = C27O.A03;
                            for (int i17 = 0; i17 < i16; i17++) {
                                float fA004 = c27o3.A00(i17);
                                if (!AbstractC478528r.A00(fA004)) {
                                    AnonymousClass277 anonymousClass277A004 = AnonymousClass277.A00(i17);
                                    C24750yX.A0C(anonymousClass277A004);
                                    c49712Gx.A07(anonymousClass277A004, fA004);
                                }
                            }
                        }
                        if ((c27m.A0I & 33554432) != 0 && (c27o2 = c27m.A0L) != null) {
                            int i18 = C27O.A03;
                            for (int i19 = 0; i19 < i18; i19++) {
                                float fA005 = c27o2.A00(i19);
                                if (!AbstractC478528r.A00(fA005)) {
                                    AnonymousClass277 anonymousClass277A005 = AnonymousClass277.A00(i19);
                                    C24750yX.A0C(anonymousClass277A005);
                                    c49712Gx.A08(anonymousClass277A005, (int) fA005);
                                }
                            }
                        }
                        if ((c27m.A0I & 67108864) != 0 && (c27o = c27m.A0K) != null) {
                            int i20 = C27O.A03;
                            for (int i21 = 0; i21 < i20; i21++) {
                                float fA006 = c27o.A00(i21);
                                if (!AbstractC478528r.A00(fA006)) {
                                    AnonymousClass277 anonymousClass277A006 = AnonymousClass277.A00(i21);
                                    C24750yX.A0C(anonymousClass277A006);
                                    if (!(c49712Gx instanceof C53712aL)) {
                                        YogaNative.jni_YGNodeStyleSetMarginPercentJNI(yogaNodeJNIBase.mNativePointer, anonymousClass277A006.mIntValue, fA006);
                                    }
                                }
                            }
                        }
                        if ((c27m.A0I & 134217728) != 0 && (list = c27m.A0W) != null) {
                            for (AnonymousClass277 anonymousClass2773 : list) {
                                if (!(c49712Gx instanceof C53712aL)) {
                                    C24750yX.A0G(anonymousClass2773, 0);
                                    YogaNative.jni_YGNodeStyleSetMarginAutoJNI(yogaNodeJNIBase.mNativePointer, anonymousClass2773.mIntValue);
                                }
                            }
                        }
                        if ((c27m.A0I & 268435456) != 0) {
                            boolean z2 = c27m.A0X;
                            if (!(c49712Gx instanceof C53712aL)) {
                                YogaNative.jni_YGNodeSetIsReferenceBaselineJNI(yogaNodeJNIBase.mNativePointer, z2);
                            }
                        }
                        if (c27m.A0Y && !(c49712Gx instanceof C53712aL)) {
                            yogaNodeJNIBase.mBaselineFunction = new Object() { // from class: X.3KZ
                            };
                            YogaNative.jni_YGNodeSetHasBaselineFuncJNI(yogaNodeJNIBase.mNativePointer, true);
                        }
                        EnumC681138n enumC681138n2 = c27m.A0S;
                        if (enumC681138n2 != null) {
                            int i22 = c27m.A0C;
                            if (!(c49712Gx instanceof C53712aL)) {
                                YogaNative.jni_YGNodeStyleSetGapJNI(yogaNodeJNIBase.mNativePointer, enumC681138n2.mIntValue, i22);
                            }
                        }
                        if (c27m.A0V != null) {
                            YogaNative.jni_YGNodeStyleSetWidthAutoJNI(yogaNodeJNIBase.mNativePointer);
                        }
                        if (c27m.A0U != null) {
                            YogaNative.jni_YGNodeStyleSetHeightAutoJNI(yogaNodeJNIBase.mNativePointer);
                        }
                    }
                } else {
                    continue;
                }
            } else if (!z) {
                C42051so c42051so = c2gy.A0M;
                if (c42051so != null) {
                    if (c29g.A0r || c29g.A0M != null) {
                        c42051so.A01(C29G.A00(c29g));
                    } else {
                        c29g.A0M = c42051so;
                    }
                }
                long j = c29g.A06;
                if ((j & 128) == 0 || c29g.A03 == 0) {
                    int i23 = ((C29G) c2gy).A03;
                    j |= 128;
                    c29g.A06 = j;
                    c29g.A03 = i23;
                }
                c29g.A0n = c2gy.A0n;
                if ((c2gy.A06 & 8589934592L) != 0) {
                    boolean z3 = c2gy.A0m;
                    j |= 8589934592L;
                    c29g.A06 = j;
                    c29g.A0m = z3;
                }
                if ((c2gy.A06 & 262144) != 0) {
                    Drawable drawable = c2gy.A0B;
                    j |= 262144;
                    c29g.A06 = j;
                    c29g.A0B = drawable;
                    c29g.A0A = c2gy.A0A;
                }
                if ((c2gy.A06 & 524288) != 0) {
                    Drawable drawable2 = c2gy.A0C;
                    j |= 524288;
                    c29g.A06 = j;
                    c29g.A0C = drawable2;
                }
                if (c2gy.A0o) {
                    c29g.A0o = true;
                }
                if ((c2gy.A06 & 1048576) != 0) {
                    C89744Gn c89744Gn = c2gy.A0L;
                    c29g.A06 = j | 1048576;
                    c29g.A0L = C29K.A01(c29g.A0L, c89744Gn);
                }
                if ((c2gy.A06 & 2097152) != 0) {
                    C89744Gn c89744Gn2 = c2gy.A0G;
                    c29g.A06 |= 2097152;
                    c29g.A0G = C29K.A01(c29g.A0G, c89744Gn2);
                }
                if ((c2gy.A06 & 4194304) != 0) {
                    C89744Gn c89744Gn3 = c2gy.A0H;
                    c29g.A06 |= 4194304;
                    c29g.A0H = C29K.A01(c29g.A0H, c89744Gn3);
                }
                if ((c2gy.A06 & 8388608) != 0) {
                    C89744Gn c89744Gn4 = c2gy.A0I;
                    c29g.A06 |= 8388608;
                    c29g.A0I = C29K.A01(c29g.A0I, c89744Gn4);
                }
                if ((c2gy.A06 & 16777216) != 0) {
                    C89744Gn c89744Gn5 = c2gy.A0J;
                    c29g.A06 |= 16777216;
                    c29g.A0J = C29K.A01(c29g.A0J, c89744Gn5);
                }
                if ((c2gy.A06 & 2147483648L) != 0) {
                    C89744Gn c89744Gn6 = c2gy.A0K;
                    c29g.A06 |= 2147483648L;
                    c29g.A0K = C29K.A01(c29g.A0K, c89744Gn6);
                }
                String str = c2gy.A0a;
                if (str != null) {
                    c29g.A0a = str;
                }
                int[] iArr = c2gy.A02;
                if (iArr != null) {
                    c29g.A0B(c2gy.A09, c2gy.A0v, iArr, c2gy.A0w);
                }
                if ((c2gy.A06 & 134217728) != 0) {
                    String str2 = c2gy.A0b;
                    String str3 = c2gy.A0c;
                    if (str2 != null && str2.length() != 0) {
                        c29g.A06 |= 134217728;
                        c29g.A0b = str2;
                        c29g.A0c = str3;
                    }
                }
                if ((c2gy.A06 & 4294967296L) != 0) {
                    EnumC51922Rv enumC51922Rv = c2gy.A0N;
                    c29g.A06 |= 4294967296L;
                    c29g.A0N = enumC51922Rv;
                }
                float f14 = ((C29G) c2gy).A00;
                if (f14 != 0.0f) {
                    c29g.A00 = f14;
                }
                float f15 = ((C29G) c2gy).A01;
                if (f15 != 0.0f) {
                    c29g.A01 = f15;
                }
                if ((c2gy.A06 & 536870912) != 0) {
                    StateListAnimator stateListAnimator = c2gy.A07;
                    c29g.A06 |= 536870912;
                    c29g.A07 = stateListAnimator;
                    c29g.A0o = true;
                }
                if ((c2gy.A06 & 1073741824) != 0) {
                    int i24 = ((C29G) c2gy).A05;
                    c29g.A06 |= 1073741824;
                    c29g.A05 = i24;
                    c29g.A0o = true;
                }
                int i25 = ((C29G) c2gy).A04;
                if (i25 != -1) {
                    Paint paint = c2gy.A08;
                    c29g.A04 = i25;
                    c29g.A08 = paint;
                }
                C27O c27o7 = c2gy.A01;
                boolean[] zArr = c2gy.A03;
                c29g.A0E = c27o7;
                c29g.A0t = zArr;
                c29g.A0k = C29G.A0y.A03(c29g);
                Rect rect2 = c29g.A0A;
                if (rect2 != null) {
                    A04(rect2, c49712Gx);
                }
                z = true;
            }
        }
        if ((c29g.A06 & 268435456) != 0) {
            int[] iArr2 = c29g.A0x;
            int i26 = 0;
            loop9: while (true) {
                AnonymousClass277 anonymousClass2774 = AnonymousClass277.LEFT;
                while (true) {
                    float f16 = iArr2[i26];
                    if (!(c49712Gx instanceof C53712aL)) {
                        if (c49712Gx instanceof C53702aK) {
                            C53702aK c53702aK = (C53702aK) c49712Gx;
                            int[] iArr3 = c53702aK.A01;
                            if (iArr3 == null) {
                                iArr3 = new int[4];
                                c53702aK.A01 = iArr3;
                            }
                            C1287664v.A04.A02(anonymousClass2774, iArr3, (int) f16);
                        } else {
                            YogaNative.jni_YGNodeStyleSetBorderJNI(yogaNodeJNIBase.mNativePointer, anonymousClass2774.mIntValue, f16);
                        }
                    }
                    i26++;
                    if (i26 >= 4) {
                        break loop9;
                    }
                    if (i26 < 0) {
                        throw AbstractC10760Rg.A03("Given index out of range of acceptable edges: ", i26);
                    }
                    if (i26 != 0) {
                        anonymousClass2774 = i26 != 1 ? i26 != 2 ? AnonymousClass277.BOTTOM : AnonymousClass277.RIGHT : AnonymousClass277.TOP;
                    }
                }
            }
        }
        C27O c27o8 = c29g.A0E;
        if (c27o8 != null) {
            int i27 = C27O.A03;
            for (int i28 = 0; i28 < i27; i28++) {
                float fA007 = c27o8.A00(i28);
                if (!AbstractC478528r.A00(fA007)) {
                    AnonymousClass277 anonymousClass277A007 = AnonymousClass277.A00(i28);
                    C24750yX.A0C(anonymousClass277A007);
                    boolean[] zArr2 = c29g.A0t;
                    if (zArr2 == null || Boolean.valueOf(zArr2[anonymousClass277A007.mIntValue]) == null) {
                        c49712Gx.CgP(anonymousClass277A007, (int) fA007);
                    } else {
                        c49712Gx.A07(anonymousClass277A007, fA007);
                    }
                }
            }
        }
        c29g.A0q = c49712Gx.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1 A[Catch: Exception -> 0x0175, TRY_LEAVE, TryCatch #1 {Exception -> 0x0175, blocks: (B:9:0x0065, B:11:0x0069, B:13:0x0084, B:15:0x0092, B:17:0x0096, B:20:0x00a3, B:47:0x0174, B:22:0x00b1, B:28:0x00d6, B:38:0x011f, B:40:0x0123, B:44:0x012d, B:46:0x0171, B:18:0x0099, B:32:0x00df, B:33:0x00eb, B:35:0x00f9, B:37:0x011d, B:45:0x016c, B:43:0x0128, B:23:0x00b6, B:25:0x00bc, B:26:0x00ce), top: B:66:0x0065, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bc A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:23:0x00b6, B:25:0x00bc, B:26:0x00ce), top: B:65:0x00b6, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:23:0x00b6, B:25:0x00bc, B:26:0x00ce), top: B:65:0x00b6, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d6 A[Catch: Exception -> 0x0175, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0175, blocks: (B:9:0x0065, B:11:0x0069, B:13:0x0084, B:15:0x0092, B:17:0x0096, B:20:0x00a3, B:47:0x0174, B:22:0x00b1, B:28:0x00d6, B:38:0x011f, B:40:0x0123, B:44:0x012d, B:46:0x0171, B:18:0x0099, B:32:0x00df, B:33:0x00eb, B:35:0x00f9, B:37:0x011d, B:45:0x016c, B:43:0x0128, B:23:0x00b6, B:25:0x00bc, B:26:0x00ce), top: B:66:0x0065, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2HX A08(C2H3 c2h3, C49632Go c49632Go, int i, int i2) {
        C2HX c2hx;
        C41681s6 c41681s6;
        C24750yX.A0G(c49632Go, 0);
        C24750yX.A0G(c2h3, 1);
        Object obj = c49632Go.A05;
        if (obj == null) {
            throw AnonymousClass001.A0L("render context should not be null");
        }
        C49602Gl c49602Gl = (C49602Gl) obj;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        C2H2 c2h2 = c2h3.A02;
        c2h2.A0I = true;
        if (c49602Gl.BXu()) {
            c2hx = new C2HX();
        } else {
            C1GB c1gbA04 = c2h3.A03().A04();
            if (zBc3) {
                String strA0Z = AbstractC10760Rg.A0Z("measure:", c1gbA04.getSimpleName());
                C24750yX.A0G(strA0Z, 0);
                C4Lt c4LtABL = ComponentsSystrace.A00.ABL(strA0Z);
                String string = View.MeasureSpec.toString(i);
                C24750yX.A0C(string);
                c4LtABL.A9T(string, "widthSpec");
                String string2 = View.MeasureSpec.toString(i2);
                C24750yX.A0C(string2);
                c4LtABL.A9T(string2, "heightSpec");
                c4LtABL.A9U("componentId", c1gbA04.mId);
                c4LtABL.flush();
            }
            try {
                if (c2h3 instanceof C2HD) {
                    C2HD c2hd = (C2HD) c2h3;
                    boolean zBc32 = ComponentsSystrace.A00.Bc3();
                    C29G c29g = c2hd.A01;
                    C24750yX.A0K(c29g, "null cannot be cast to non-null type com.facebook.litho.DeferredLithoNode");
                    C2GY c2gy = (C2GY) c29g;
                    C1GB c1gbA042 = c2gy.A04();
                    if (c49602Gl.A06) {
                        throw C18O.A0W(c1gbA042.getSimpleName(), ": To measure a component outside of a layout calculation use Component#measureMightNotCacheInternalNode.");
                    }
                    C24750yX.A0K(c29g, "null cannot be cast to non-null type com.facebook.litho.DeferredLithoNode");
                    List list = c2gy.A0u;
                    int size = list.size();
                    C24750yX.A0K(c29g, "null cannot be cast to non-null type com.facebook.litho.DeferredLithoNode");
                    try {
                        if (size == 1) {
                            c41681s6 = c2gy.A00;
                            if (c41681s6 == null) {
                                c41681s6 = c49602Gl.A01;
                            }
                            if (zBc32) {
                                C18P.A15(c1gbA042, "resolveDeferredNode:");
                            }
                            C2H3 c2h3A01 = AbstractC49612Gm.A01(c41681s6, c2hd, c49602Gl, i, i2);
                            c2hx = c2h3A01 == null ? new C2HX(c2h3A01.getWidth(), c2h3A01.getHeight(), c2h3A01.A02.A0C) : new C2HX(0, 0, null);
                            if (zBc32) {
                                ComponentsSystrace.A00();
                            }
                        } else {
                            c41681s6 = ((AnonymousClass260) list.get(1)).A05;
                        }
                        C2H3 c2h3A012 = AbstractC49612Gm.A01(c41681s6, c2hd, c49602Gl, i, i2);
                        if (c2h3A012 == null) {
                        }
                        if (zBc32) {
                        }
                    } catch (Throwable th) {
                        if (!zBc32) {
                            throw th;
                        }
                        ComponentsSystrace.A00();
                        throw th;
                    }
                    if (c41681s6 == null) {
                        throw C18O.A0W(c1gbA042.getSimpleName(), ": Null component context during measure");
                    }
                    if (zBc32) {
                    }
                } else if (AbstractC466123i.A00(c2h3.A03().A06())) {
                    C03G c03g = new C03G();
                    c2h2.A03 = C81873r0.A03.A00(new C81893r2(c2h3, c49632Go, c03g, i, i2), new C61792r9(c1gbA04, 4), c49602Gl.A0A);
                    Object obj2 = c03g.element;
                    if (obj2 == null) {
                        throw C18N.A0j();
                    }
                    c2hx = (C2HX) obj2;
                } else {
                    c2hx = A03(c2h3, c49632Go, i, i2);
                }
                int i3 = c2hx.A01;
                if (i3 < 0 || c2hx.A00 < 0) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("MeasureOutput not set, Component is: ");
                    sbA0k.append(c1gbA04);
                    sbA0k.append(" WidthSpec: ");
                    sbA0k.append(AbstractC44311x6.A00(i));
                    sbA0k.append(" HeightSpec: ");
                    sbA0k.append(AbstractC44311x6.A00(i2));
                    sbA0k.append(" Measured width : ");
                    sbA0k.append(i3);
                    sbA0k.append(" Measured Height: ");
                    sbA0k.append(c2hx.A00);
                    throw AnonymousClass001.A0P(sbA0k.toString());
                }
            } catch (Exception e) {
                C82753sd.A03(c2h3.A03().A06(), e);
            }
        }
        c2h2.A01 = i;
        c2h2.A00 = i2;
        if (c2h2.A0F && (c2h3.A01() != c2hx.A01 || c2h3.A00() != c2hx.A00)) {
            c2h2.A06 = null;
            c2h2.A09 = null;
            c2h2.A07 = null;
        }
        int i4 = c2hx.A01;
        c2h2.A02 = Float.floatToRawIntBits(c2hx.A00) | (Float.floatToRawIntBits(i4) << 32);
        if (zBc3) {
            ComponentsSystrace.A00();
        }
        c2h2.A0H = c2hx.A02;
        return c2hx;
    }
}
