package p000X;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.rendercore.RenderTreeNode;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.2Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49862Hn {
    public static final C49862Hn A00 = new C49862Hn();

    @NeverInline
    public static final C68653Ch A00(C1GB c1gb, C68653Ch c68653Ch, List list) {
        C68653Ch c68653Ch2 = new C68653Ch();
        c68653Ch2.A02 = c68653Ch;
        c68653Ch2.A01 = c1gb;
        c68653Ch2.A03 = list;
        c68653Ch2.A00 = 3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c68653Ch2;
    }

    public static final C68653Ch A01(C68653Ch c68653Ch, C29G c29g) {
        if (!AbstractC28731Ga.A00) {
            return null;
        }
        List list = c29g.A0u;
        ArrayList arrayListA0r = C18O.A0r(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0r.add(((AnonymousClass260) it.next()).A04);
        }
        return A00(c29g.A04(), c68653Ch, arrayListA0r);
    }

    public static final C2HB A02(C49602Gl c49602Gl, C2HA c2ha, C2G5 c2g5, C20H c20h, C49592Gk c49592Gk, int i, int i2) {
        int iMax;
        int iMax2;
        RenderTreeNode renderTreeNode;
        C49862Hn c49862Hn = A00;
        if (!c49602Gl.BXu()) {
            List list = c2ha.A0P;
            if (!list.isEmpty()) {
                throw AnonymousClass001.A0P(AbstractC18280lx.A0m(AbstractC10760Rg.A0Z("\n      Attempting to collect results on an already populated ReductionState.\n      | Root: ", c2ha.A0L)));
            }
            C41681s6 c41681s6 = c2ha.A0I;
            boolean zBc3 = ComponentsSystrace.A00.Bc3();
            int i3 = c2ha.A0E;
            int i4 = c2ha.A09;
            InterfaceC44614KzY interfaceC44614KzY = c2ha.A0K;
            if (interfaceC44614KzY != null) {
                iMax = interfaceC44614KzY.getWidth();
                iMax2 = interfaceC44614KzY.getHeight();
            } else {
                iMax = 0;
                iMax2 = 0;
            }
            int mode = View.MeasureSpec.getMode(i3);
            if (mode == Integer.MIN_VALUE) {
                iMax = Math.max(0, Math.min(iMax, View.MeasureSpec.getSize(i3)));
            } else if (mode != 0) {
                iMax = mode != 1073741824 ? c2ha.A01 : View.MeasureSpec.getSize(i3);
            }
            c2ha.A01 = iMax;
            int mode2 = View.MeasureSpec.getMode(i4);
            if (mode2 == Integer.MIN_VALUE) {
                iMax2 = Math.max(0, Math.min(iMax2, View.MeasureSpec.getSize(i4)));
            } else if (mode2 != 0) {
                iMax2 = mode2 != 1073741824 ? c2ha.A00 : View.MeasureSpec.getSize(i4);
            }
            c2ha.A00 = iMax2;
            if (interfaceC44614KzY != null) {
                if (c41681s6.A03.A01.A0S) {
                    c68653ChA01 = interfaceC44614KzY instanceof C2H3 ? A01(null, ((C2H3) interfaceC44614KzY).A03()) : null;
                    c49862Hn.A06(c68653ChA01, c2ha, interfaceC44614KzY);
                    renderTreeNode = (RenderTreeNode) list.get(0);
                } else {
                    renderTreeNode = null;
                }
                if (zBc3) {
                    ComponentsSystrace.A01("collectResults");
                }
                try {
                    c49862Hn.A05(c41681s6, c68653ChA01, null, c49602Gl, c2ha, interfaceC44614KzY, renderTreeNode, 0, 0);
                    if (zBc3) {
                        ComponentsSystrace.A00();
                        ComponentsSystrace.A01("sortMountableOutputs");
                    }
                    ArrayList arrayList = c2ha.A0N;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    try {
                        Comparator comparator = C2I6.A01;
                        C24750yX.A0D(comparator);
                        C0VB.A02(arrayList, comparator);
                        ArrayList arrayList3 = c2ha.A0M;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        try {
                            Comparator comparator2 = C2I6.A00;
                            C24750yX.A0D(comparator2);
                            C0VB.A02(arrayList3, comparator2);
                            if (zBc3) {
                                ComponentsSystrace.A00();
                            }
                        } catch (IllegalArgumentException e) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(e.getMessage());
                            sbA0k.append("\n");
                            int size = arrayList4.size();
                            sbA0k.append(AbstractC10760Rg.A0V("Error while sorting ReductionState bottoms. Size: ", size));
                            sbA0k.append("\n");
                            Rect rect = new Rect();
                            for (int i5 = 0; i5 < size; i5++) {
                                ((RenderTreeNode) list.get(i5)).A02(rect);
                                sbA0k.append(AbstractC10760Rg.A0C(i5, rect.bottom, "   Index ", " bottom: "));
                                sbA0k.append("\n");
                            }
                            throw AnonymousClass001.A0P(sbA0k.toString());
                        }
                    } catch (IllegalArgumentException e2) {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append(e2.getMessage());
                        sbA0k2.append("\n");
                        int size2 = arrayList2.size();
                        sbA0k2.append(AbstractC10760Rg.A0V("Error while sorting ReductionState tops. Size: ", size2));
                        sbA0k2.append("\n");
                        Rect rect2 = new Rect();
                        for (int i6 = 0; i6 < size2; i6++) {
                            ((RenderTreeNode) list.get(i6)).A02(rect2);
                            sbA0k2.append(AbstractC10760Rg.A0C(i6, rect2.top, "   Index ", " top: "));
                            sbA0k2.append("\n");
                        }
                        throw AnonymousClass001.A0P(sbA0k2.toString());
                    }
                } catch (Exception e3) {
                    throw C82753sd.A00(c41681s6, e3);
                }
            }
        }
        List list2 = c2ha.A0P;
        if (list2.isEmpty()) {
            c49862Hn.A06(null, c2ha, null);
        }
        boolean z = c49602Gl.A0E;
        Map map = c49592Gk.A00;
        long j = c2ha.A0F;
        InterfaceC44614KzY interfaceC44614KzY2 = c2ha.A0K;
        int i7 = c2ha.A0A;
        int i8 = c2ha.A0B;
        List list3 = c2ha.A0R;
        List list4 = c2ha.A0Q;
        List list5 = c2ha.A0O;
        Map map2 = c2ha.A0T;
        Map map3 = c2ha.A0S;
        Map map4 = c2ha.A0X;
        ArrayList arrayList5 = c2ha.A0N;
        ArrayList arrayList6 = c2ha.A0M;
        Map map5 = c2ha.A0V;
        Set set = c2ha.A0Z;
        Map map6 = c2ha.A0U;
        AnonymousClass033 anonymousClass033 = c2ha.A0G;
        AnonymousClass033 anonymousClass0332 = c2ha.A0H;
        int i9 = c2ha.A01;
        int i10 = c2ha.A00;
        InterfaceC44806L6l interfaceC44806L6l = c2ha.A02;
        C2GT c2gt = c2ha.A04;
        return new C2HB(new C2I8(anonymousClass033, anonymousClass0332, interfaceC44806L6l, c2ha.A03, c2gt, c2ha.A05, c2ha.A06, interfaceC44614KzY2, list2, list3, list4, list5, arrayList5, arrayList6, c2ha.A07, map2, map3, map4, map5, map6, c2ha.A0W, set, i7, i8, i9, i10, j, c2ha.A08), c2g5, c20h, map, i, i2, z);
    }

    public static final RenderTreeNode A03(Rect rect, Rect rect2, Rect rect3, C68653Ch c68653Ch, AbstractC63602uL abstractC63602uL, C2HA c2ha, RenderTreeNode renderTreeNode, Object obj, boolean z) {
        int i;
        int i2 = 0;
        if (renderTreeNode != null) {
            i = renderTreeNode.A00;
            i2 = renderTreeNode.A01;
        } else {
            i = 0;
        }
        int i3 = rect.left - i;
        int i4 = rect.top - i2;
        Rect rect4 = new Rect(i3, i4, rect.width() + i3, rect.height() + i4);
        C49902Hr c49902Hr = new C49902Hr(rect3, c68653Ch, obj, rect4.width(), rect4.height(), c2ha.A0A, c2ha.A0B, z);
        C41681s6 c41681s6 = c2ha.A0I;
        InterfaceC88454Ae interfaceC88454Ae = AbstractC49922Ht.A00;
        C45111yW c45111yW = c41681s6.A07;
        Object objAjN = c45111yW == null ? interfaceC88454Ae.AjN() : c45111yW.A00(interfaceC88454Ae);
        C24750yX.A0C(objAjN);
        InterfaceC874245b interfaceC874245b = (InterfaceC874245b) objAjN;
        C24750yX.A0G(interfaceC874245b, 5);
        return new RenderTreeNode(rect4, rect2, interfaceC874245b, renderTreeNode, abstractC63602uL, c49902Hr, renderTreeNode != null ? renderTreeNode.A00() : 0);
    }

    private final RenderTreeNode A04(Rect rect, Rect rect2, C68653Ch c68653Ch, AbstractC63602uL abstractC63602uL, C2HA c2ha, RenderTreeNode renderTreeNode, int i, boolean z) {
        RenderTreeNode renderTreeNodeA03 = A03(rect, null, rect2, c68653Ch != null ? c68653Ch.A00(i) : null, abstractC63602uL, c2ha, renderTreeNode, null, true);
        A07((AbstractC63602uL) renderTreeNodeA03.A07, c2ha, z ? null : c2ha.A04, renderTreeNodeA03, renderTreeNode, i);
        return renderTreeNodeA03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018b  */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.facebook.rendercore.RenderTreeNode] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r52v0, types: [X.2Hn] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A05(C41681s6 c41681s6, C68653Ch c68653Ch, InterfaceC44806L6l interfaceC44806L6l, C49602Gl c49602Gl, C2HA c2ha, InterfaceC44614KzY interfaceC44614KzY, RenderTreeNode renderTreeNode, int i, int i2) {
        AbstractC63602uL abstractC63602uLA02;
        RenderTreeNode renderTreeNode2;
        boolean z;
        long jA0M;
        C57162hE c57162hE;
        String str;
        AbstractC63602uL abstractC63602uL;
        AbstractC63602uL abstractC63602uL2;
        AbstractC63602uL abstractC63602uL3;
        Map map;
        RenderTreeNode renderTreeNode3 = renderTreeNode;
        C41681s6 c41681s62 = c41681s6;
        if (c49602Gl.BXu() || !(interfaceC44614KzY instanceof C2H3)) {
            return;
        }
        C2H3 c2h3 = (C2H3) interfaceC44614KzY;
        C2H2 c2h2 = c2h3.A02;
        if (c2h2.A0H) {
            return;
        }
        C29G c29gA03 = c2h3.A03();
        C68653Ch c68653ChA01 = A01(c68653Ch, c29gA03);
        try {
            if (interfaceC44614KzY instanceof C2HD) {
                List list = c29gA03.A0u;
                if (list.size() != 1) {
                    c41681s62 = ((AnonymousClass260) list.get(1)).A05;
                }
                C2H3 c2h32 = c2h2.A05;
                if (c2h32 != null) {
                    if (list.size() > 1) {
                        int size = list.size();
                        for (int i3 = 1; i3 < size; i3++) {
                            AnonymousClass260 anonymousClass260 = (AnonymousClass260) list.get(i3);
                            if (anonymousClass260.A04 instanceof AbstractC63432tz) {
                                c2ha.A0O.add(anonymousClass260);
                            }
                        }
                    }
                    A05(c41681s62, c68653ChA01, interfaceC44806L6l, c49602Gl, c2ha, c2h32, renderTreeNode3, i + interfaceC44614KzY.BPA(0), i2 + interfaceC44614KzY.BPY(0));
                    return;
                }
                return;
            }
            List list2 = c29gA03.A0u;
            AnonymousClass260 anonymousClass2602 = (AnonymousClass260) list2.get(0);
            C41681s6 c41681s63 = anonymousClass2602.A05;
            C1GB c1gb = anonymousClass2602.A04;
            c41681s63.A0O();
            C49882Hp c49882Hp = new C49882Hp(c1gb, anonymousClass2602);
            if (interfaceC44806L6l != null) {
                ((C49882Hp) interfaceC44806L6l).A0G.add(c49882Hp);
            } else {
                c2ha.A02 = c49882Hp;
            }
            if (renderTreeNode == null) {
                C29G c29gA032 = c2h3.A03();
                C41681s6 c41681s6A06 = c29gA032.A06();
                C49752Hb c49752HbA05 = C49752Hb.A05(c41681s6A06);
                SparseArray sparseArrayA00 = C2GS.A00(c29gA032.A0u, false);
                c49752HbA05.A00 = sparseArrayA00;
                if (c29gA032.A0s || (map = c29gA032.A0j) == null) {
                    map = null;
                }
                int i4 = c29gA032.A03;
                boolean z2 = c29gA032.A0p;
                boolean z3 = c29gA032.A0m;
                c29gA032.A0A();
                abstractC63602uLA02 = C2GS.A02(sparseArrayA00, c49752HbA05, c41681s6A06, c29gA032, C2GS.A04(c49752HbA05, c41681s6A06, c29gA032, c29gA032.A03), map, i4, 2, 0L, z2, z3, false, true);
            } else {
                abstractC63602uLA02 = c2h2.A0A;
            }
            boolean z4 = abstractC63602uLA02 != null;
            C2GT c2gt = c2ha.A04;
            C49892Hq c49892Hq = c2ha.A03;
            if (c29gA03.A0O == null) {
                C2GS.A03(c29gA03);
            }
            C2GT c2gt2 = c29gA03.A0O;
            c2ha.A04 = c2gt2;
            c2ha.A03 = c2gt2 != null ? new C49892Hq() : null;
            AbstractC56240Ryp abstractC56240Ryp = c2h2.A03;
            if (abstractC56240Ryp != null) {
                Object[] objArr = abstractC56240Ryp.A03;
                long[] jArr = abstractC56240Ryp.A02;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr[i5];
                        if ((j & ((j ^ (-1)) << 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - (((i5 - length) ^ (-1)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j & 255) < 128) {
                                    Object obj = objArr[(i5 << 3) + i7];
                                    Map map2 = c2ha.A0W;
                                    Object obj2 = map2.get(obj);
                                    Object obj3 = obj2;
                                    if (obj2 == null) {
                                        C2JQ c2jq = C2JP.A00;
                                        C2JQ c2jq2 = new C2JQ(6);
                                        map2.put(obj, c2jq2);
                                        obj3 = c2jq2;
                                    }
                                    ((C2JQ) obj3).A0C(c41681s63.A0O());
                                }
                                j >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            } else if (i5 == length) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
            }
            Rect rect = new Rect(i, i2, interfaceC44614KzY.getWidth() + i, interfaceC44614KzY.getHeight() + i2);
            int iB4B = interfaceC44614KzY.B4B();
            Rect rect2 = (iB4B == 0 && interfaceC44614KzY.B4E() == 0 && interfaceC44614KzY.B4C() == 0 && interfaceC44614KzY.B4A() == 0) ? null : new Rect(iB4B, interfaceC44614KzY.B4E(), interfaceC44614KzY.B4C(), interfaceC44614KzY.B4A());
            if (abstractC63602uLA02 != null) {
                Rect rect3 = rect2;
                if (c29gA03.A0s) {
                    rect3 = null;
                    Object obj4 = c2ha.A0K;
                    if (obj4 instanceof C2HD) {
                        obj4 = ((C2H3) obj4).A02.A05;
                    }
                    if (!c2h3.equals(obj4)) {
                        throw AnonymousClass001.A0L("We shouldn't insert a host as a parent of a View");
                    }
                }
                RenderTreeNode renderTreeNodeA03 = A03(rect, rect3, c2h3.A02(), c68653ChA01 != null ? c68653ChA01.A00(3) : null, abstractC63602uLA02, c2ha, renderTreeNode3, null, true);
                c49882Hp.A08 = abstractC63602uLA02;
                A07(abstractC63602uLA02, c2ha, c2ha.A04, renderTreeNodeA03, renderTreeNode3, 3);
                List list3 = c2ha.A0P;
                int size2 = list3.size() - 1;
                A08(c2ha);
                renderTreeNode3 = list3.get(size2);
            }
            boolean z5 = c41681s63.A03.A01.A0T;
            if (!z5 && (abstractC63602uL3 = c2h2.A06) != null) {
                AbstractC89014Dc abstractC89014Dc = A00.A04(rect, c2h3.A02(), c68653ChA01, abstractC63602uL3, c2ha, renderTreeNode3, 1, z4).A07;
                C24750yX.A0K(abstractC89014Dc, "null cannot be cast to non-null type com.facebook.litho.LithoRenderUnit");
                c49882Hp.A04 = (AbstractC63602uL) abstractC89014Dc;
            }
            Rect rect4 = c29gA03.A0s ? rect2 : null;
            Rect rectA02 = c2h3.A02();
            RenderTreeNode renderTreeNode4 = renderTreeNode3;
            RenderTreeNode renderTreeNodeA032 = null;
            renderTreeNodeA032 = null;
            renderTreeNodeA032 = null;
            if (!C1GB.isLayoutSpec(c29gA03.A04()) && !c2h2.A0H && (abstractC63602uL2 = c2h2.A08) != null) {
                Object objAvo = interfaceC44614KzY.Avo();
                C68653Ch c68653ChA00 = c68653ChA01 != null ? c68653ChA01.A00(0) : null;
                int i8 = rect.left;
                Rect rect5 = c2h2.A0L;
                renderTreeNodeA032 = A03(new Rect(i8 + rect5.left, rect.top + rect5.top, rect.right + rect5.right, rect.bottom + rect5.bottom), rect4, rectA02, c68653ChA00, abstractC63602uL2, c2ha, renderTreeNode4, objAvo, c29gA03.A04() instanceof AbstractC63432tz ? ((AbstractC63432tz) c29gA03.A04()).A0f() : false);
                AbstractC89014Dc abstractC89014Dc2 = renderTreeNodeA032.A07;
                C24750yX.A0K(abstractC89014Dc2, "null cannot be cast to non-null type com.facebook.litho.LithoRenderUnit");
                AbstractC63602uL abstractC63602uL4 = (AbstractC63602uL) abstractC89014Dc2;
                A00.A07(abstractC63602uL4, c2ha, !z4 ? c2ha.A04 : null, renderTreeNodeA032, renderTreeNode4, 0);
                c49882Hp.A06 = abstractC63602uL4;
            }
            c49882Hp.A03 = c2h2.A01;
            c49882Hp.A00 = c2h2.A00;
            c49882Hp.A02 = c2h3.A01();
            c49882Hp.A01 = c2h3.A00();
            c49882Hp.A0C = interfaceC44614KzY.Avo();
            c49882Hp.A0D = c2h2.A0D;
            c49882Hp.A0A = c2h3.A03().A0R;
            c49882Hp.A09 = c2h2.A0B;
            List list4 = c2h2.A0D;
            if (list4 != null) {
                List listA0r = c2ha.A07;
                if (listA0r == null) {
                    listA0r = C18O.A0r(list4);
                    c2ha.A07 = listA0r;
                }
                listA0r.addAll(list4);
            }
            List list5 = c2h3.A03;
            int size3 = list5.size();
            for (int i9 = 0; i9 < size3; i9++) {
                A05(c41681s63, c68653ChA01, c49882Hp, c49602Gl, c2ha, (C2H3) list5.get(i9), renderTreeNode4, i + interfaceC44614KzY.BPA(i9), i2 + interfaceC44614KzY.BPY(i9));
            }
            AbstractC63602uL abstractC63602uL5 = c2h2.A07;
            if (abstractC63602uL5 != null) {
                AbstractC89014Dc abstractC89014Dc3 = A00.A04(rect, c2h3.A02(), c68653ChA01, abstractC63602uL5, c2ha, renderTreeNode4, 4, z4).A07;
                C24750yX.A0K(abstractC89014Dc3, "null cannot be cast to non-null type com.facebook.litho.LithoRenderUnit");
                c49882Hp.A05 = (AbstractC63602uL) abstractC89014Dc3;
            }
            if (!z5 && (abstractC63602uL = c2h2.A09) != null) {
                AbstractC89014Dc abstractC89014Dc4 = A00.A04(rect, c2h3.A02(), c68653ChA01, abstractC63602uL, c2ha, renderTreeNode4, 2, z4).A07;
                C24750yX.A0K(abstractC89014Dc4, "null cannot be cast to non-null type com.facebook.litho.LithoRenderUnit");
                c49882Hp.A07 = (AbstractC63602uL) abstractC89014Dc4;
            }
            C89744Gn c89744Gn = c29gA03.A0L;
            if (c89744Gn != null || c29gA03.A0G != null || c29gA03.A0J != null || c29gA03.A0H != null || c29gA03.A0I != null || c29gA03.A0K != null) {
                if (renderTreeNodeA032 == null) {
                    renderTreeNode2 = null;
                    if (z4) {
                        renderTreeNode2 = renderTreeNode4;
                    }
                } else {
                    renderTreeNode2 = renderTreeNodeA032;
                }
                C2I3 c2i3 = c89744Gn != null ? new C2I3(c89744Gn) : null;
                C89744Gn c89744Gn2 = c29gA03.A0G;
                C2I3 c2i32 = c89744Gn2 != null ? new C2I3(c89744Gn2) : null;
                C89744Gn c89744Gn3 = c29gA03.A0J;
                C2I3 c2i33 = c89744Gn3 != null ? new C2I3(c89744Gn3) : null;
                C89744Gn c89744Gn4 = c29gA03.A0H;
                C2I3 c2i34 = c89744Gn4 != null ? new C2I3(c89744Gn4) : null;
                C89744Gn c89744Gn5 = c29gA03.A0I;
                C2I3 c2i35 = c89744Gn5 != null ? new C2I3(c89744Gn5) : null;
                C89744Gn c89744Gn6 = c29gA03.A0K;
                C2I3 c2i36 = c89744Gn6 != null ? new C2I3(c89744Gn6) : null;
                C1GB c1gbA04 = c29gA03.A04();
                String strA0A = c29gA03.A0A();
                String simpleName = c1gbA04.getSimpleName();
                Rect rect6 = new Rect(rect);
                if (renderTreeNode2 != null) {
                    z = true;
                    jA0M = renderTreeNode2.A07.A0M();
                } else {
                    z = false;
                    jA0M = 0;
                }
                float f = c29gA03.A01;
                float f2 = c29gA03.A00;
                if (simpleName == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C2I5 c2i5 = new C2I5(rect6, c2i3, c2i35, c2i32, c2i33, c2i34, c2i36, strA0A, simpleName, f2, f, jA0M, z);
                c2ha.A0R.add(c2i5);
                c49882Hp.A0B = c2i5;
            }
            List list6 = c2ha.A0Q;
            if (list6 != null && (str = c29gA03.A0a) != null && str.length() != 0) {
                Object obj5 = renderTreeNodeA032 != null ? renderTreeNodeA032.A07 : null;
                AbstractC63602uL abstractC63602uL6 = obj5 instanceof AbstractC63602uL ? (AbstractC63602uL) obj5 : null;
                C69823Hn c69823Hn = new C69823Hn();
                String str2 = c29gA03.A0a;
                if (str2 == null) {
                    throw AnonymousClass001.A0O();
                }
                c69823Hn.A01 = str2;
                c69823Hn.A02.set(rect.left, rect.top, rect.right, rect.bottom);
                if (abstractC63602uL6 != null) {
                    c69823Hn.A00 = abstractC63602uL6.A01;
                }
                list6.add(c69823Hn);
            }
            if (renderTreeNodeA032 != null) {
                rect = new Rect();
                renderTreeNodeA032.A02(rect);
            }
            int size4 = list2.size();
            for (int i10 = 0; i10 < size4; i10++) {
                C1GB c1gb2 = ((AnonymousClass260) list2.get(i10)).A04;
                String strA0O = ((AnonymousClass260) list2.get(i10)).A05.A0O();
                C41681s6 c41681s64 = ((AnonymousClass260) list2.get(i10)).A05;
                if (c1gb2 instanceof AbstractC63432tz) {
                    c2ha.A0O.add(c41681s64.A0I());
                }
                Rect rect7 = new Rect(rect);
                c2ha.A0T.put(strA0O, rect7);
                if (c1gb2.hasHandle() && (c57162hE = c1gb2.mHandle) != null) {
                    c2ha.A0S.put(c57162hE, rect7);
                }
            }
            A08(c2ha);
            c2ha.A04 = c2gt;
            c2ha.A03 = c49892Hq;
        } catch (Exception e) {
            throw C82753sd.A00(c41681s62, e);
        }
    }

    private final void A06(C68653Ch c68653Ch, C2HA c2ha, InterfaceC44614KzY interfaceC44614KzY) {
        int width;
        int height;
        String key;
        if (interfaceC44614KzY != null) {
            width = interfaceC44614KzY.getWidth();
            height = interfaceC44614KzY.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        C68653Ch c68653ChA00 = c68653Ch != null ? c68653Ch.A00(3) : null;
        C41681s6 c41681s6 = c2ha.A0I;
        C49752Hb c49752HbA05 = C49752Hb.A05(c41681s6);
        if (c49752HbA05.mHasManualKey) {
            key = AbstractC10760Rg.A0N(c49752HbA05.getKey(), '$');
        } else {
            key = c49752HbA05.getKey();
            C24750yX.A0C(key);
        }
        C41681s6 c41681s6A01 = C41681s6.A01(c49752HbA05, c41681s6, key);
        C24750yX.A0G(c41681s6A01, 3);
        C49782Hf c49782Hf = new C49782Hf(null, c49752HbA05, c41681s6A01, null, 0, 0, 2, 0L);
        Rect rect = new Rect(0, 0, width, height);
        C49902Hr c49902Hr = new C49902Hr(null, c68653ChA00, null, width, height, c2ha.A0A, c2ha.A0B, true);
        InterfaceC88454Ae interfaceC88454Ae = AbstractC49922Ht.A00;
        C45111yW c45111yW = c41681s6.A07;
        Object objAjN = c45111yW == null ? interfaceC88454Ae.AjN() : c45111yW.A00(interfaceC88454Ae);
        C24750yX.A0C(objAjN);
        InterfaceC874245b interfaceC874245b = (InterfaceC874245b) objAjN;
        C24750yX.A0G(interfaceC874245b, 5);
        A07(c49782Hf, c2ha, null, new RenderTreeNode(rect, null, interfaceC874245b, null, c49782Hf, c49902Hr, 0), null, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A07(AbstractC63602uL abstractC63602uL, C2HA c2ha, C2GT c2gt, RenderTreeNode renderTreeNode, RenderTreeNode renderTreeNode2, int i) {
        boolean z;
        boolean z2;
        int i2;
        AbstractC63602uL abstractC63602uL2;
        SparseArray sparseArray;
        if (renderTreeNode2 != null) {
            ((List) renderTreeNode2.A09.getValue()).add(renderTreeNode);
        }
        C1GB c1gb = abstractC63602uL.A03;
        boolean z3 = c1gb instanceof AbstractC63432tz;
        if (z3 && ((AbstractC63432tz) c1gb).A0e() && abstractC63602uL.A0O() && renderTreeNode2 != null) {
            C1GB c1gb2 = ((AbstractC63602uL) renderTreeNode2.A07).A03;
            C24750yX.A0K(c1gb2, "null cannot be cast to non-null type com.facebook.litho.HostComponent");
            ((C49752Hb) c1gb2).A01 = true;
        }
        List list = c2ha.A0P;
        int size = list.size();
        Rect rect = new Rect();
        renderTreeNode.A02(rect);
        boolean z4 = abstractC63602uL.A07(new C2Fv(C49952Hz.class)) != null;
        if (z3) {
            z = ((AbstractC63432tz) c1gb).A0x();
        }
        AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
        long jA0M = abstractC89014Dc.A0M();
        if (!z) {
            z2 = z4;
        }
        abstractC89014Dc.A08();
        C2I0 c2i0 = new C2I0(rect, renderTreeNode2 != null ? (C2I0) c2ha.A0V.get(Long.valueOf(renderTreeNode2.A07.A0M())) : null, size, jA0M, z2);
        if (z || z4) {
            c2ha.A08 = true;
        }
        list.add(renderTreeNode);
        Long lValueOf = Long.valueOf(jA0M);
        c2ha.A0V.put(lValueOf, c2i0);
        c2ha.A0N.add(c2i0);
        c2ha.A0M.add(c2i0);
        if ((z3 && ((AbstractC63432tz) c1gb).A0b()) || abstractC89014Dc.A0J()) {
            c2ha.A0Z.add(lValueOf);
        }
        if ((abstractC89014Dc instanceof AbstractC63602uL) && (sparseArray = (abstractC63602uL2 = (AbstractC63602uL) abstractC89014Dc).A02) != null) {
            c2ha.A0U.put(Long.valueOf(abstractC63602uL2.A01), new C50152It(sparseArray, abstractC63602uL2.A03, abstractC63602uL2.A04));
        }
        if (renderTreeNode2 == null && ((i2 = c2ha.A0C) != 0 || c2ha.A0D != 0)) {
            int i3 = c2ha.A0D;
            rect = new Rect(i2, i3, i2 + rect.width(), rect.height() + i3);
        }
        long j = abstractC63602uL.A01;
        C2I1 c2i1 = new C2I1(rect, abstractC63602uL.A05, c2gt, i, j);
        c2ha.A0G.A0D(jA0M, c2i1);
        c2ha.A0H.A0D(j, Integer.valueOf(size));
        C49892Hq c49892Hq = c2ha.A03;
        if (c49892Hq != null) {
            c49892Hq.A03(i, c2i1);
        }
    }

    public static final void A08(C2HA c2ha) {
        C2GT c2gt;
        C49892Hq c49892Hq = c2ha.A03;
        if (c49892Hq == null || c49892Hq.A00 == 0 || (c2gt = c2ha.A04) == null) {
            return;
        }
        if (c2gt.A00 == 3) {
            Set set = c2ha.A0Y;
            if (!set.contains(c2gt)) {
                Map map = c2ha.A0X;
                if (map.put(c2gt, c49892Hq) != null) {
                    map.remove(c2gt);
                    set.add(c2gt);
                }
            }
        } else if (c2ha.A0X.put(c2gt, c49892Hq) != null) {
            Integer num = C0RG.A0C;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("The transitionId '");
            sbA0k.append(c2gt);
            sbA0k.append("' is defined multiple times in the same layout. TransitionIDs must be unique.\n                  Tree:\n                  ");
            sbA0k.append(StrictModeDI.empty);
            C2Nt.A01(num, "LayoutState:DuplicateTransitionIds", AbstractC18280lx.A0m(AnonymousClass001.A0e(AbstractC36434HSp.A00(59), sbA0k)));
        }
        c2ha.A03 = null;
        c2ha.A04 = null;
    }
}
