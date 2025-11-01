package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.yoga.YogaNodeJNIBase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2Gm */
/* loaded from: classes2.dex */
public abstract class AbstractC49612Gm {
    public static final C2H3 A00(Context context, C49602Gl c49602Gl, C29G c29g, long j) {
        if (c29g != null) {
            C2H3 c2h3ADA = c29g.ADA(new C49632Go(context, c49602Gl.A0C, c49602Gl, null, 0), j);
            if (!(c2h3ADA instanceof C2H8)) {
                return c2h3ADA;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0142 A[Catch: all -> 0x01eb, TryCatch #0 {all -> 0x01eb, blocks: (B:139:0x0136, B:141:0x0142, B:142:0x0146, B:144:0x017e, B:145:0x0181), top: B:153:0x0136 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x017e A[Catch: all -> 0x01eb, TryCatch #0 {all -> 0x01eb, blocks: (B:139:0x0136, B:141:0x0142, B:142:0x0146, B:144:0x017e, B:145:0x0181), top: B:153:0x0136 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0181 A[Catch: all -> 0x01eb, TRY_LEAVE, TryCatch #0 {all -> 0x01eb, blocks: (B:139:0x0136, B:141:0x0142, B:142:0x0146, B:144:0x017e, B:145:0x0181), top: B:153:0x0136 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2H3 A01(C41681s6 c41681s6, C2HD c2hd, C49602Gl c49602Gl, int i, int i2) {
        C1GB c1gbA04;
        String strA0A;
        C41681s6 c41681s6A06;
        C20H c20hBL3;
        ThreadLocal threadLocal;
        C20H c20hBL32;
        C29G c29gA04;
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c2hd, 2);
        C2H2 c2h2 = c2hd.A02;
        C2H3 c2h3 = c2h2.A05;
        if (c2h3 != null) {
            C2H2 c2h22 = c2h3.A02;
            int i3 = c2h22.A01;
            int i4 = c2h22.A00;
            int width = c2h3.getWidth();
            int height = c2h3.getHeight();
            boolean zA00 = C2I9.A00(i3, i, width);
            boolean zA002 = C2I9.A00(i4, i2, height);
            if (zA00 && zA002) {
                C20H c20hBL33 = c49602Gl.A05;
                if (c20hBL33 == null) {
                    c20hBL33 = c49602Gl.BL3();
                }
                C472525w.A07(c2h3.A03(), c20hBL33);
            } else {
                C29G c29g = c2hd.A01;
                C24750yX.A0K(c29g, "null cannot be cast to non-null type com.facebook.litho.DeferredLithoNode");
                C2GY c2gy = (C2GY) c29g;
                C29G c29g2 = c2gy.A04;
                if (c29g2 != null) {
                    C466223j c466223j = c49602Gl.A0B;
                    C1GB c1gbA042 = c2gy.A04();
                    C2H3 c2h3A00 = c466223j.A03(c29g2);
                    if (c2h3A00 != null) {
                        c466223j.A05(c29g2);
                        C29G c29gA03 = c2h3A00.A03();
                        C2GQ c2gq = c29gA03.A0P;
                        if ((c2gq != null ? c2gq.A00 : c29gA03.A02()) == 2) {
                            C2H2 c2h23 = c2h3A00.A02;
                            int i5 = c2h23.A01;
                            int i6 = c2h23.A00;
                            int width2 = c2h3A00.getWidth();
                            int height2 = c2h3A00.getHeight();
                            boolean zA003 = C2I9.A00(i5, i, width2);
                            boolean zA004 = C2I9.A00(i6, i2, height2);
                            if (!zA003 || !zA004) {
                                if (!C1GB.isLayoutSpecWithSizeSpec(c1gbA042)) {
                                    Context context = c2h3A00.A00.A0C;
                                    C24750yX.A0C(context);
                                    C29G c29gA032 = c2h3A00.A03();
                                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                                    c2h3A00 = A00(context, c49602Gl, c29gA032, AbstractC49552Gg.A00(i, i2));
                                    if (c2h3A00 != null) {
                                    }
                                    c2h3 = c2h3A00;
                                }
                                c1gbA04 = c2gy.A04();
                                if (c2h3 != null || C1GB.isLayoutSpecWithSizeSpec(c1gbA04)) {
                                    if (!C1GB.isLayoutSpecWithSizeSpec(c1gbA04)) {
                                        strA0A = c2gy.A0A();
                                        c41681s6A06 = c2gy.A06();
                                    } else {
                                        if (c29g2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        strA0A = c29g2.A0A();
                                        c41681s6A06 = c29g2.A06();
                                    }
                                    C45111yW c45111yW = c41681s6A06.A07;
                                    c20hBL3 = c49602Gl.A05;
                                    if (c20hBL3 == null) {
                                        c20hBL3 = c49602Gl.BL3();
                                    }
                                    c2h3 = null;
                                    c20hBL3.A06(c1gbA04, c41681s6, null, true);
                                    threadLocal = c41681s6.A0F;
                                    C4D3 c4d3 = (C4D3) threadLocal.get();
                                    try {
                                        int i7 = c49602Gl.A0A;
                                        C466223j c466223j2 = c49602Gl.A0B;
                                        c20hBL32 = c49602Gl.A05;
                                        if (c20hBL32 == null) {
                                            c20hBL32 = c49602Gl.BL3();
                                        }
                                        int i8 = c49602Gl.A08;
                                        int i9 = c49602Gl.A09;
                                        boolean z = c49602Gl.A0E;
                                        C466623n c466623n = new C466623n(c466223j2, null, null, c20hBL32, c49602Gl.A0D, i7, i8, i9, z, true);
                                        threadLocal.set(c466623n);
                                        c29gA04 = C472525w.A04(c1gbA04, c41681s6, c466623n, c45111yW, strA0A, i, i2, true);
                                        if (c29gA04 != null) {
                                            c2h2.A0H = true;
                                        } else {
                                            C24750yX.A0K(c29g, "null cannot be cast to non-null type com.facebook.litho.DeferredLithoNode");
                                            c29gA04.A0D = c2gy;
                                            C24750yX.A0K(c29g, "null cannot be cast to non-null type com.facebook.litho.DeferredLithoNode");
                                            c29gA04.A0C(c49602Gl, c2gy.A02(), 0, 0, true);
                                            int i10 = c466623n.A06;
                                            C49602Gl c49602Gl2 = new C49602Gl(c41681s6, c49602Gl.A03, c466623n.A07, null, c466623n.A00, new C49592Gk(null), C18170lm.A00, i10, c466623n.A04, c466623n.A05, z);
                                            c49602Gl2.A02 = c2h2.A04;
                                            threadLocal.set(c49602Gl2);
                                            Context context2 = c41681s6.A0C;
                                            C24750yX.A0C(context2);
                                            C49502Gb c49502Gb2 = C49502Gb.$redex_init_class;
                                            c2h3A00 = A00(context2, c49602Gl2, c29gA04, AbstractC49552Gg.A00(i, i2));
                                            C53842aY.A00(c466623n, c4d3);
                                            C53842aY.A00(c49602Gl2, c4d3);
                                        }
                                    } finally {
                                        threadLocal.set(c4d3);
                                    }
                                } else {
                                    Context context3 = c2h3.A00.A0C;
                                    C24750yX.A0C(context3);
                                    C29G c29gA033 = c2h3.A03();
                                    C49502Gb c49502Gb3 = C49502Gb.$redex_init_class;
                                    c2h3A00 = A00(context3, c49602Gl, c29gA033, AbstractC49552Gg.A00(i, i2));
                                }
                                c2h3 = c2h3A00;
                            }
                            C20H c20hBL34 = c49602Gl.A05;
                            if (c20hBL34 == null) {
                                c20hBL34 = c49602Gl.BL3();
                            }
                            C472525w.A07(c2h3A00.A03(), c20hBL34);
                            c2h3 = c2h3A00;
                        } else {
                            C29G c29gA034 = c2h3A00.A03();
                            C2GQ c2gq2 = c29gA034.A0P;
                            int iA02 = c2gq2 != null ? c2gq2.A00 : c29gA034.A02();
                            C24750yX.A0K(c29g, "null cannot be cast to non-null type com.facebook.litho.DeferredLithoNode");
                            C2GQ c2gq3 = c2gy.A0P;
                            if (iA02 != (c2gq3 != null ? c2gq3.A00 : c2gy.A02())) {
                                c1gbA04 = c2gy.A04();
                                if (c2h3 != null) {
                                    if (!C1GB.isLayoutSpecWithSizeSpec(c1gbA04)) {
                                    }
                                    C45111yW c45111yW2 = c41681s6A06.A07;
                                    c20hBL3 = c49602Gl.A05;
                                    if (c20hBL3 == null) {
                                    }
                                    c2h3 = null;
                                    c20hBL3.A06(c1gbA04, c41681s6, null, true);
                                    threadLocal = c41681s6.A0F;
                                    C4D3 c4d32 = (C4D3) threadLocal.get();
                                    int i72 = c49602Gl.A0A;
                                    C466223j c466223j22 = c49602Gl.A0B;
                                    c20hBL32 = c49602Gl.A05;
                                    if (c20hBL32 == null) {
                                    }
                                    int i82 = c49602Gl.A08;
                                    int i92 = c49602Gl.A09;
                                    boolean z2 = c49602Gl.A0E;
                                    C466623n c466623n2 = new C466623n(c466223j22, null, null, c20hBL32, c49602Gl.A0D, i72, i82, i92, z2, true);
                                    threadLocal.set(c466623n2);
                                    c29gA04 = C472525w.A04(c1gbA04, c41681s6, c466623n2, c45111yW2, strA0A, i, i2, true);
                                    if (c29gA04 != null) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C2H3 c2h32 = c2h2.A05;
        if (c2h3 != null && c2h3 != c2h32) {
            c2h2.A05 = c2h3;
        }
        return c2h3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:543:0x05e6, code lost:
    
        if (r3 == false) goto L544;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C41681s6 c41681s6, C49602Gl c49602Gl, C2H3 c2h3, C2HA c2ha) {
        Map map;
        int i;
        int iB4A;
        int i2;
        Map map2;
        Map map3;
        AbstractC63602uL abstractC63602uL;
        InterfaceC49842Hl interfaceC49842HlA0N;
        Object obj;
        C24750yX.A0G(c2h3, 3);
        if (c49602Gl.BXu()) {
            return;
        }
        C2H2 c2h2 = c2h3.A02;
        if (c2h2.A0H) {
            return;
        }
        C29G c29gA03 = c2h3.A03();
        C1GB c1gbA04 = c29gA03.A04();
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        try {
            if (c2h3 instanceof C2HD) {
                if (zBc3) {
                    String strA0Z = AbstractC10760Rg.A0Z("resolveDeferredNode:", c1gbA04.getSimpleName());
                    C24750yX.A0G(strA0Z, 0);
                    C4Lt c4LtABL = ComponentsSystrace.A00.ABL(strA0Z);
                    c4LtABL.A9T(AbstractC10760Rg.A0V("EXACTLY ", c2h3.getWidth()), "widthSpec");
                    c4LtABL.A9T(AbstractC10760Rg.A0V("EXACTLY ", c2h3.getHeight()), "heightSpec");
                    c4LtABL.A9U("rootComponentId", c29gA03.A04().mId);
                    c4LtABL.flush();
                }
                List list = c29gA03.A0u;
                C41681s6 c41681s62 = list.size() == 1 ? c41681s6 : ((AnonymousClass260) list.get(1)).A05;
                int width = c2h3.getWidth();
                int i3 = AbstractC44311x6.A00;
                C2H3 c2h3A01 = A01(c41681s62, (C2HD) c2h3, c49602Gl, View.MeasureSpec.makeMeasureSpec(width, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(c2h3.getHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                if (c2h3A01 != null) {
                    C2JM c2jmA05 = C472525w.A05(c2h3A01.A03());
                    if (c2jmA05 != null) {
                        List arrayList = c2ha.A07;
                        if (arrayList == null) {
                            arrayList = new ArrayList(c2jmA05.A01.size());
                            c2ha.A07 = arrayList;
                        }
                        arrayList.addAll(c2jmA05.A01);
                        List list2 = c2h3A01.A02.A0D;
                        if (list2 != null) {
                            arrayList.addAll(list2);
                        }
                        C2GX c2gx = c2ha.A06;
                        if (c2gx == null) {
                            c2gx = new C2GX();
                            c2ha.A06 = c2gx;
                        }
                        c2gx.A01(c2jmA05.A00);
                        Iterator it = c2jmA05.A02.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                            Object key = entryA13.getKey();
                            AbstractC56240Ryp abstractC56240Ryp = (AbstractC56240Ryp) entryA13.getValue();
                            Map map4 = c2ha.A0W;
                            Object c2jq = map4.get(key);
                            if (c2jq == null) {
                                C2JQ c2jq2 = C2JP.A00;
                                c2jq = new C2JQ(6);
                                map4.put(key, c2jq);
                            }
                            C24750yX.A0G(abstractC56240Ryp, 0);
                            ((C2JQ) c2jq).A08(abstractC56240Ryp);
                        }
                    }
                    A02(c41681s6, c49602Gl, c2h3A01, c2ha);
                    return;
                }
                return;
            }
            List list3 = c2h3.A03;
            if (list3.size() > 0) {
                C41681s6 c41681s6A06 = c2h3.A03().A06();
                int size = list3.size();
                for (int i4 = 0; i4 < size; i4++) {
                    A02(c41681s6A06, c49602Gl, (C2H3) list3.get(i4), c2ha);
                }
            }
            C49642Gp c49642Gp = C49642Gp.A00;
            C41681s6 c41681s6A062 = c2h3.A03().A06();
            C1GB c1gbA042 = c2h3.A03().A04();
            int width2 = (c2h3.getWidth() - c2h3.B4C()) - c2h3.B4B();
            C49R c49r = c2h2.A0M;
            AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
            int iA00 = width2 - C27L.A00(c49r.getLayoutBorder(anonymousClass277));
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.LEFT;
            int iA002 = iA00 - C27L.A00(c49r.getLayoutBorder(anonymousClass2772));
            if (iA002 < 0) {
                iA002 = 0;
            }
            int height = (c2h3.getHeight() - c2h3.B4E()) - c2h3.B4A();
            AnonymousClass277 anonymousClass2773 = AnonymousClass277.TOP;
            int iA003 = height - C27L.A00(c49r.getLayoutBorder(anonymousClass2773));
            AnonymousClass277 anonymousClass2774 = AnonymousClass277.BOTTOM;
            int iA004 = iA003 - C27L.A00(c49r.getLayoutBorder(anonymousClass2774));
            if (iA004 < 0) {
                iA004 = 0;
            }
            if (C1GB.isMountSpec(c1gbA042) && (c1gbA042 instanceof AbstractC63432tz)) {
                if (c2h2.A02 == Long.MIN_VALUE || c2h2.A0I || !c2h2.A0F || iA002 != c2h3.A01() || iA004 != c2h3.A00()) {
                    z = true;
                    boolean zBc32 = ComponentsSystrace.A00.Bc3();
                    if (zBc32) {
                        C18P.A15(c1gbA042, "onBoundsDefined:");
                    }
                    if (c2h2.A0F || c2h2.A0G) {
                        AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gbA042;
                        interfaceC49842HlA0N = abstractC63432tz.A0N();
                        if (interfaceC49842HlA0N != null && (obj = c2h2.A0C) != null) {
                            abstractC63432tz.A0Y(interfaceC49842HlA0N, (InterfaceC49842Hl) obj);
                        }
                    } else {
                        interfaceC49842HlA0N = (InterfaceC49842Hl) c2h2.A0C;
                    }
                    try {
                        try {
                            ((AbstractC63432tz) c1gbA042).A0W(c41681s6A062, interfaceC49842HlA0N, new C49852Hm(c2h3.A03().A0B, c2h2, c2h3.A03().A0q));
                        } catch (Exception e) {
                            C82753sd.A01(c1gbA042, c41681s6A062, e);
                            c2h2.A0H = true;
                        }
                        if (zBc32) {
                            ComponentsSystrace.A00();
                        }
                        if (!C2HV.A03(c2h2.A0C, interfaceC49842HlA0N)) {
                            c2h2.A08 = null;
                            c2h2.A0C = interfaceC49842HlA0N;
                        }
                    } finally {
                        if (zBc32) {
                            ComponentsSystrace.A00();
                        }
                    }
                }
                if (!c2h2.A0I) {
                    int i5 = AbstractC44311x6.A00;
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iA002, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iA004, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    c2h2.A01 = iMakeMeasureSpec;
                    c2h2.A00 = iMakeMeasureSpec2;
                    c2h2.A02 = Float.floatToRawIntBits(iA004) | (Float.floatToRawIntBits(iA002) << 32);
                }
            } else if (C1GB.isPrimitive(c1gbA042)) {
                z = (iA002 == c2h3.A01() && iA004 == c2h3.A00()) ? false : true;
                if (c2h2.A0B == null || z) {
                    Object obj2 = ((YogaNodeJNIBase) c49r).mData;
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type android.util.Pair<*, *>");
                    Object obj3 = ((Pair) obj2).first;
                    C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.rendercore.LayoutContext<com.facebook.litho.LithoLayoutContext>");
                    int i6 = AbstractC44311x6.A00;
                    c49642Gp.A08(c2h3, (C49632Go) obj3, View.MeasureSpec.makeMeasureSpec(iA002, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(iA004, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                }
            } else if (c2h2.A02 == Long.MIN_VALUE || (c2h2.A0F && (c2h3.A01() != iA002 || c2h3.A00() != iA004))) {
                z = true;
                c2h2.A02 = Float.floatToRawIntBits(iA004) | (Float.floatToRawIntBits(iA002) << 32);
            }
            if (c2h2.A08 == null) {
                C29G c29gA032 = c2h3.A03();
                boolean z = c2h2.A0E;
                InterfaceC44806L6l interfaceC44806L6l = c2h2.A04;
                C1GB c1gbA043 = c29gA032.A04();
                List list4 = c29gA032.A0u;
                boolean z2 = false;
                if (c1gbA043 instanceof AbstractC63432tz) {
                    C45441zC[] c45441zCArrA0j = ((AbstractC63432tz) c1gbA043).A0j();
                    C24750yX.A0C(c45441zCArrA0j);
                    if (c45441zCArrA0j.length != 0) {
                        z2 = true;
                    }
                }
                SparseArray sparseArrayA00 = C2GS.A00(list4, z2);
                EnumC472725y mountType = c1gbA043.getMountType();
                AbstractC63602uL abstractC63602uLA02 = null;
                c2HcA04 = null;
                c2HcA04 = null;
                C2Hc c2HcA04 = null;
                if (mountType != EnumC472725y.NONE) {
                    String strA0A = c29gA032.A0A();
                    C41681s6 c41681s6A063 = c29gA032.A06();
                    long j = (interfaceC44806L6l == null || (abstractC63602uL = ((C49882Hp) interfaceC44806L6l).A06) == null) ? -1L : abstractC63602uL.A01;
                    C20G c20g = c41681s6A063.A03.A00;
                    if (c20g == null) {
                        throw AnonymousClass001.A0P("Cannot generate IDs with a null renderUnitIdGenerator");
                    }
                    long jA00 = c20g.A00(strA0A, 0);
                    HashMap map5 = new HashMap();
                    if (c29gA032.A0R == null && (map3 = c29gA032.A0i) != null) {
                        map5.putAll(map3);
                    }
                    if (c29gA032.A0R == null && mountType == EnumC472725y.VIEW && (map2 = c29gA032.A0j) != null) {
                        map5.putAll(map2);
                    }
                    int i7 = c29gA032.A03;
                    if (j != jA00) {
                        i2 = 0;
                    } else {
                        i2 = 2;
                        if (z) {
                            i2 = 1;
                        }
                    }
                    boolean z3 = c29gA032.A0n;
                    boolean zA0J = c29gA032.A0J();
                    boolean z4 = c29gA032.A0s;
                    c29gA032.A0A();
                    if (!c29gA032.A0J() && c29gA032.A0R == null && c29gA032.A0s) {
                        c2HcA04 = C2GS.A04(c1gbA043, c41681s6A063, c29gA032, c29gA032.A03);
                    }
                    abstractC63602uLA02 = C2GS.A02(sparseArrayA00, c1gbA043, c41681s6A063, c29gA032, c2HcA04, map5, i7, i2, jA00, z3, false, zA0J, z4);
                }
                c2h2.A08 = abstractC63602uLA02;
                if (abstractC63602uLA02 != null) {
                    Rect rect = new Rect();
                    boolean zIsPrimitive = C1GB.isPrimitive(abstractC63602uLA02.A03);
                    boolean z5 = ((AbstractC89014Dc) abstractC63602uLA02).A04 == C0RG.A01;
                    if (zIsPrimitive) {
                        if (!z5) {
                            if (c2h2.A0I) {
                                rect.left += c2h3.B4B() + C27L.A00(c49r.getLayoutBorder(anonymousClass2772));
                                rect.top += c2h3.B4E() + C27L.A00(c49r.getLayoutBorder(anonymousClass2773));
                                rect.right -= c2h3.B4C() + C27L.A00(c49r.getLayoutBorder(anonymousClass277));
                                i = rect.bottom;
                                iB4A = c2h3.B4A() + C27L.A00(c49r.getLayoutBorder(anonymousClass2774));
                            } else {
                                rect.left += c2h3.B4B();
                                rect.top += c2h3.B4E();
                                rect.right -= c2h3.B4C();
                                i = rect.bottom;
                                iB4A = c2h3.B4A();
                            }
                            rect.bottom = i - iB4A;
                        }
                    }
                    c2h2.A0L.set(rect);
                }
            }
            if (c2h2.A0A == null) {
                C29G c29gA033 = c2h3.A03();
                AbstractC63602uL abstractC63602uLA022 = null;
                if (c29gA033.A0l ? c29gA033.A0k : c29gA033.A0J()) {
                    C41681s6 c41681s6A064 = c29gA033.A06();
                    C49752Hb c49752HbA05 = C49752Hb.A05(c41681s6A064);
                    SparseArray sparseArrayA002 = C2GS.A00(c29gA033.A0u, false);
                    c49752HbA05.A00 = sparseArrayA002;
                    String strA0A2 = c29gA033.A0A();
                    C20G c20g2 = c41681s6A064.A03.A00;
                    if (c20g2 == null) {
                        throw AnonymousClass001.A0P("Cannot generate IDs with a null renderUnitIdGenerator");
                    }
                    long jA002 = c20g2.A00(strA0A2, 3);
                    if (!(c29gA033.A0l ? c29gA033.A0k : c29gA033.A0J()) || (map = c29gA033.A0j) == null) {
                        map = null;
                    }
                    int i8 = c29gA033.A03;
                    boolean z6 = c29gA033.A0p;
                    boolean z7 = c29gA033.A0m;
                    c29gA033.A0A();
                    abstractC63602uLA022 = C2GS.A02(sparseArrayA002, c49752HbA05, c41681s6A064, c29gA033, C2GS.A04(c49752HbA05, c41681s6A064, c29gA033, c29gA033.A03), map, i8, 0, jA002, z6, z7, false, true);
                }
                c2h2.A0A = abstractC63602uLA022;
            }
            if (c2h2.A06 == null || z) {
                C29G c29gA034 = c2h3.A03();
                int width3 = c2h3.getWidth();
                int height2 = c2h3.getHeight();
                InterfaceC44806L6l interfaceC44806L6l2 = c2h2.A04;
                Drawable drawable = c29gA034.A0B;
                c2h2.A06 = (drawable == null || c29gA034.A0s) ? null : C2GS.A01(drawable, interfaceC44806L6l2, c29gA034, width3, height2, 1);
            }
            if (c2h2.A09 == null || z) {
                C29G c29gA035 = c2h3.A03();
                int width4 = c2h3.getWidth();
                int height3 = c2h3.getHeight();
                InterfaceC44806L6l interfaceC44806L6l3 = c2h2.A04;
                Drawable drawable2 = c29gA035.A0C;
                c2h2.A09 = (drawable2 == null || c29gA035.A0s) ? null : C2GS.A01(drawable2, interfaceC44806L6l3, c29gA035, width4, height3, 2);
            }
            int[] iArr = c2h3.A03().A0w;
            int i9 = 0;
            while (true) {
                if (iArr[i9] == 0) {
                    i9++;
                    if (i9 >= 4) {
                        break;
                    }
                } else if ((C27L.A00(c49r.getLayoutBorder(anonymousClass2772)) != 0 || C27L.A00(c49r.getLayoutBorder(anonymousClass2773)) != 0 || C27L.A00(c49r.getLayoutBorder(anonymousClass277)) != 0 || C27L.A00(c49r.getLayoutBorder(anonymousClass2774)) != 0) && (c2h2.A07 == null || z)) {
                    C29G c29gA036 = c2h3.A03();
                    C29G c29gA037 = c2h3.A03();
                    C2H0 layoutDirection = c49r.getLayoutDirection();
                    if (layoutDirection == C2H0.INHERIT) {
                        throw AnonymousClass001.A0P("Direction cannot be resolved before layout calculation");
                    }
                    C24750yX.A0F(layoutDirection);
                    boolean z8 = layoutDirection == C2H0.RTL;
                    float[] fArr = c29gA037.A0v;
                    int[] iArr2 = c29gA037.A0w;
                    AnonymousClass277 anonymousClass2775 = anonymousClass2772;
                    AnonymousClass277 anonymousClass2776 = anonymousClass277;
                    if (z8) {
                        anonymousClass2775 = anonymousClass277;
                        anonymousClass2776 = anonymousClass2772;
                    }
                    C142166kv c142166kv = new C142166kv();
                    c142166kv.A08 = c29gA037.A09;
                    C1287764w c1287764w = C1287664v.A04;
                    c142166kv.A05 = c1287764w.A01(anonymousClass2775, iArr2);
                    c142166kv.A07 = c1287764w.A01(anonymousClass2773, iArr2);
                    c142166kv.A06 = c1287764w.A01(anonymousClass2776, iArr2);
                    c142166kv.A04 = c1287764w.A01(anonymousClass2774, iArr2);
                    c142166kv.A01 = C27L.A00(z8 ? c49r.getLayoutBorder(anonymousClass277) : c49r.getLayoutBorder(anonymousClass2772));
                    c142166kv.A03 = C27L.A00(c49r.getLayoutBorder(anonymousClass2773));
                    c142166kv.A02 = C27L.A00(z8 ? c49r.getLayoutBorder(anonymousClass2772) : c49r.getLayoutBorder(anonymousClass277));
                    c142166kv.A00 = C27L.A00(c49r.getLayoutBorder(anonymousClass2774));
                    C24750yX.A0G(fArr, 0);
                    float[] fArrCopyOf = Arrays.copyOf(fArr, 4);
                    C24750yX.A0C(fArrCopyOf);
                    c142166kv.A09 = fArrCopyOf;
                    c2h2.A07 = C2GS.A01(new C62P(c142166kv), c2h2.A04, c29gA036, c2h3.getWidth(), c2h3.getHeight(), 4);
                }
            }
            List<C64552wB> list5 = c2h3.A03().A0g;
            if (list5 == null || list5.isEmpty()) {
                return;
            }
            C64652wN c64652wN = c2ha.A05;
            if (c64652wN == null) {
                c64652wN = new C64652wN();
                c2ha.A05 = c64652wN;
            }
            C1GB c1gbA044 = c2h3.A03().A04();
            for (C64552wB c64552wB : list5) {
                InterfaceC49842Hl interfaceC49842Hl = c1gbA044 instanceof AbstractC63432tz ? (InterfaceC49842Hl) c2h2.A0C : null;
                String str = c64552wB.A02;
                InterfaceC75363cv interfaceC75363cv = c64552wB.A01;
                AnonymousClass260 anonymousClass260 = c64552wB.A00;
                String strA0P = AbstractC10760Rg.A0P(str, '_', interfaceC75363cv.hashCode());
                C0K4 c0k4 = c64652wN.A00;
                C64642wM c64642wM = (C64642wM) ((Map) c0k4.getValue()).get(strA0P);
                if (c64642wM == null) {
                    ((Map) c0k4.getValue()).put(strA0P, new C64642wM(interfaceC49842Hl, anonymousClass260, interfaceC75363cv, str));
                } else {
                    c64642wM.A03.add(anonymousClass260);
                }
            }
        } catch (Exception e2) {
            throw C82753sd.A00(c41681s6, e2);
        }
    }
}
