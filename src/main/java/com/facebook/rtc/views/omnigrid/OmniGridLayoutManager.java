package com.facebook.rtc.views.omnigrid;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.media.attachment.Kaleidoscope;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC066207a;
import p000X.AbstractC09700Me;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1928497y;
import p000X.AbstractC882949k;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BSh;
import p000X.C02M;
import p000X.C03R;
import p000X.C066307b;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0VB;
import p000X.C17700kr;
import p000X.C186318pn;
import p000X.C187428rm;
import p000X.C18960nH;
import p000X.C189628wW;
import p000X.C189998xD;
import p000X.C18O;
import p000X.C190058xK;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C46R;
import p000X.C51033Oir;
import p000X.C8H3;
import p000X.C8H4;
import p000X.C8H6;
import p000X.C8H8;
import p000X.C8H9;
import p000X.C8HB;
import p000X.C98B;
import p000X.C98Q;

/* loaded from: classes5.dex */
public final class OmniGridLayoutManager extends AbstractC882949k {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public MotionEvent A04;
    public C186318pn A05;
    public BSh A06;
    public C8H8 A07;
    public C8H8 A08;
    public ImmutableList A09;
    public Map A0A;
    public Map A0B;
    public C03R A0C;
    public boolean A0D;
    public final Context A0E;
    public final Set A0F;
    public final Function1 A0G;

    public OmniGridLayoutManager(Context context, Function1 function1) {
        this.A0E = context;
        this.A0G = function1;
        boolean z = false;
        A12(false);
        this.A05 = new C186318pn(new C8H4(null, new C8H3(20), new C8H3(20), new C8H3(20), new C8H3(20), new C8H3(10), new C8H3(10), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 32704, z, z, z, z), C8H6.A00);
        this.A0F = new CopyOnWriteArraySet();
        C17700kr c17700kr = C17700kr.A00;
        Integer num = C0RG.A00;
        GridSelfViewLocation gridSelfViewLocation = GridSelfViewLocation.TOP_RIGHT;
        this.A07 = new C8H8(null, gridSelfViewLocation, num, num, null, c17700kr, null, 0, 0, 0, false);
        this.A08 = new C8H8(null, gridSelfViewLocation, num, num, null, c17700kr, null, 0, 0, 0, false);
        this.A0A = new LinkedHashMap();
        this.A0B = new LinkedHashMap();
        this.A00 = -1;
        this.A01 = -1;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A09 = immutableListM410of;
    }

    private final void A00(C43591vq c43591vq) {
        int i;
        C02M.A05("OmniGridLayoutManager.updateVisibleItems", 1857655630);
        try {
            C51033Oir c51033OirA1q = A1q();
            ImmutableList.Builder builder = new ImmutableList.Builder();
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int iA0V = A0V();
            for (int i2 = 0; i2 < iA0V; i2++) {
                View viewA0g = A0g(i2);
                if (viewA0g != null) {
                    linkedHashMap.put(Integer.valueOf(AbstractC882949k.A04(viewA0g)), Integer.valueOf(i2));
                }
            }
            int i3 = 0;
            for (C189998xD c189998xD : this.A07.A09) {
                int i4 = i3 + 1;
                Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i3));
                if (c189998xD.A02.A00(c51033OirA1q) > 0.0f || c189998xD.A05) {
                    if (num == null) {
                        arrayList.add(Integer.valueOf(i3));
                    }
                    builder.add((Object) Integer.valueOf(i3));
                } else if (num != null) {
                    View viewA0g2 = A0g(num.intValue());
                    A0p(viewA0g2);
                    if (viewA0g2 != null) {
                        c43591vq.A09(viewA0g2);
                    }
                }
                i3 = i4;
            }
            C066307b c066307bA09 = AbstractC066207a.A09(0, A0V());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                View viewA0g3 = A0g(((AbstractC09700Me) it).A00());
                if (viewA0g3 != null) {
                    arrayList2.add(viewA0g3);
                }
            }
            ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayList2);
            int size = arrayListA0g.size() - 1;
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    break;
                }
                if (((C189998xD) this.A07.A09.get(AbstractC882949k.A04((View) arrayListA0g.get(i5)))).A00 > ((C189998xD) this.A07.A09.get(AbstractC882949k.A04((View) arrayListA0g.get(i5 + 1)))).A00) {
                    Iterator it2 = arrayListA0g.iterator();
                    while (it2.hasNext()) {
                        int iA05 = super.A05.A05((View) it2.next());
                        if (iA05 >= 0) {
                            super.A05.A08(iA05);
                        }
                    }
                    if (arrayListA0g.size() > 1) {
                        C0VB.A02(arrayListA0g, new C187428rm(this, 13));
                    }
                    Iterator it3 = arrayListA0g.iterator();
                    while (it3.hasNext()) {
                        AbstractC882949k.A08((View) it3.next(), this, -1);
                    }
                } else {
                    i5++;
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                int iIntValue = ((Number) it4.next()).intValue();
                View viewA00 = C43591vq.A00(c43591vq, iIntValue);
                C24750yX.A0C(viewA00);
                int i6 = ((C189998xD) this.A07.A09.get(iIntValue)).A00;
                int iA0V2 = A0V();
                int iA0V3 = 0;
                while (true) {
                    if (iA0V3 >= iA0V2) {
                        iA0V3 = A0V();
                        break;
                    }
                    View viewA0g4 = A0g(iA0V3);
                    if (viewA0g4 != null) {
                        if (((C189998xD) this.A07.A09.get(AbstractC882949k.A04(viewA0g4))).A00 >= i6) {
                            break;
                        }
                    }
                    iA0V3++;
                }
                A0q(viewA00, iA0V3);
            }
            int iA0V4 = A0V();
            for (int i7 = 0; i7 < iA0V4; i7++) {
                View viewA0g5 = A0g(i7);
                if (viewA0g5 != null) {
                    int iA04 = AbstractC882949k.A04(viewA0g5);
                    int iA042 = AbstractC882949k.A04(viewA0g5);
                    boolean z = ((C189998xD) this.A07.A09.get(iA04)).A05;
                    C02M.A05("OmniGridLayoutManager.layoutView", -623856188);
                    try {
                        C51033Oir c51033Oir = ((C189998xD) this.A07.A09.get(iA042)).A02;
                        int i8 = 0;
                        if (z) {
                            i = 0;
                        } else {
                            i = -c51033OirA1q.A01;
                            i8 = -c51033OirA1q.A03;
                        }
                        int i9 = c51033Oir.A01;
                        int i10 = i9 + i;
                        int i11 = c51033Oir.A03;
                        int i12 = i11 + i8;
                        if (!viewA0g5.isLayoutRequested() && c51033Oir.A02 - i9 == viewA0g5.getWidth() && c51033Oir.A00 - i11 == viewA0g5.getHeight()) {
                            if (viewA0g5.getLeft() != i10) {
                                Iterator it5 = this.A0F.iterator();
                                while (it5.hasNext()) {
                                    ((C8H9) it5.next()).A00(iA042);
                                }
                                viewA0g5.offsetLeftAndRight(i10 - viewA0g5.getLeft());
                            }
                            if (viewA0g5.getTop() != i12) {
                                Iterator it6 = this.A0F.iterator();
                                while (it6.hasNext()) {
                                    ((C8H9) it6.next()).A00(iA042);
                                }
                                viewA0g5.offsetTopAndBottom(i12 - viewA0g5.getTop());
                            }
                        } else {
                            Set set = this.A0F;
                            Iterator it7 = set.iterator();
                            while (it7.hasNext()) {
                                it7.next();
                            }
                            int i13 = c51033Oir.A02;
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - i9, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            int i14 = c51033Oir.A00;
                            viewA0g5.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i14 - i11, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                            Iterator it8 = set.iterator();
                            while (it8.hasNext()) {
                                ((C8H9) it8.next()).A00(iA042);
                            }
                            AbstractC882949k.A06(viewA0g5, i10, i12, i13 + i, i14 + i8);
                        }
                        C02M.A00(-1162334964);
                    } catch (Throwable th) {
                        C02M.A00(-2004132400);
                        throw th;
                    }
                }
            }
            this.A09 = builder.build();
            Iterator it9 = this.A0F.iterator();
            while (it9.hasNext()) {
                it9.next();
            }
            C02M.A00(-1285855510);
        } catch (Throwable th2) {
            C02M.A00(-414916334);
            throw th2;
        }
    }

    private final boolean A05() {
        MotionEvent motionEvent = this.A04;
        Rect rect = this.A07.A00;
        return motionEvent == null || rect == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private final boolean A0B(int i, int i2, int i3) {
        if (i >= this.A07.A09.size()) {
            C18960nH.A0F("OmniGridLayoutManager", AbstractC10760Rg.A0V("Cannot scroll to ", i));
            return false;
        }
        C51033Oir c51033Oir = ((C189998xD) this.A07.A09.get(i)).A02;
        int i4 = c51033Oir.A01 - i2;
        int i5 = -A0Y();
        int iMax = Math.max(-A0Y(), (this.A07.A03 - super.A03) + A0Z());
        if (i4 < i5) {
            i4 = i5;
        } else if (i4 > iMax) {
            i4 = iMax;
        }
        if (i4 != this.A00) {
            this.A00 = i4;
        }
        int i6 = c51033Oir.A03 - i3;
        int i7 = -A0a();
        int iMax2 = Math.max(-A0a(), (this.A07.A02 - super.A00) + A0X());
        if (i6 < i7) {
            i6 = i7;
        } else if (i6 > iMax2) {
            i6 = iMax2;
        }
        if (i6 == this.A01) {
            return true;
        }
        this.A01 = i6;
        return true;
    }

    @Override // p000X.AbstractC882949k
    public void A18(RecyclerView recyclerView) {
        Iterator it = this.A0F.iterator();
        while (it.hasNext()) {
            C189628wW c189628wW = ((C8H9) it.next()).A00;
            c189628wW.A0C = true;
            C190058xK c190058xKA00 = C8HB.A00(c189628wW.A02);
            if (c190058xKA00 != null) {
                C98Q c98q = c189628wW.A06;
                if (c98q == null) {
                    C24750yX.A0O("gridSelfItemDefinition");
                    throw C0RU.createAndThrow();
                }
                c98q.A01(c189628wW, c190058xKA00, c189628wW);
            }
        }
    }

    @Override // p000X.AbstractC882949k
    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        C24750yX.A0G(c43591vq, 1);
        C02M.A05("OmniGridLayoutManager.scrollHorizontallyBy", 1591770204);
        try {
            if (A05()) {
                int i2 = this.A00 + i;
                int i3 = -A0Y();
                int iMax = Math.max(-A0Y(), (this.A07.A03 - super.A03) + A0Z());
                if (i2 < i3) {
                    i2 = i3;
                } else if (i2 > iMax) {
                    i2 = iMax;
                }
                int i4 = this.A00;
                int i5 = i2 - i4;
                if (i5 != 0) {
                    if (i2 != i4) {
                        this.A00 = i2;
                    }
                    A00(c43591vq);
                    C02M.A00(437231449);
                    return i5;
                }
            }
            C02M.A00(200977065);
            return 0;
        } catch (Throwable th) {
            C02M.A00(-2095536464);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        C24750yX.A0G(c43591vq, 1);
        C02M.A05("OmniGridLayoutManager.scrollVerticallyBy", 184863535);
        try {
            if (A05()) {
                int i2 = this.A01 + i;
                int i3 = -A0a();
                int iMax = Math.max(-A0a(), (this.A07.A02 - super.A00) + A0X());
                if (i2 < i3) {
                    i2 = i3;
                } else if (i2 > iMax) {
                    i2 = iMax;
                }
                int i4 = this.A01;
                int i5 = i2 - i4;
                if (i5 != 0) {
                    if (i2 != i4) {
                        this.A01 = i2;
                    }
                    A00(c43591vq);
                    C02M.A00(-130360530);
                    return i5;
                }
            }
            C02M.A00(1718081848);
            return 0;
        } catch (Throwable th) {
            C02M.A00(-348967628);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public C46R A1M() {
        return new C46R(-2, -2);
    }

    @Override // p000X.AbstractC882949k
    public void A1T(int i) {
        if (A0B(i, 0, 0)) {
            A0i();
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1Y(AccessibilityEvent accessibilityEvent) {
        C24750yX.A0G(accessibilityEvent, 0);
        super.A1Y(accessibilityEvent);
        if (this.A09.size() > 0) {
            accessibilityEvent.setFromIndex(AnonymousClass001.A01(AbstractC12100Xa.A0U(this.A09)));
            accessibilityEvent.setToIndex(AnonymousClass001.A01(AbstractC12100Xa.A0W(this.A09)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x028c A[Catch: all -> 0x035a, TRY_LEAVE, TryCatch #1 {all -> 0x035a, blocks: (B:4:0x0020, B:5:0x0039, B:7:0x003f, B:8:0x004b, B:10:0x007e, B:12:0x008e, B:14:0x0094, B:15:0x00ad, B:16:0x00b1, B:18:0x00b7, B:20:0x00bb, B:28:0x00d4, B:29:0x00e7, B:31:0x00ed, B:33:0x00f9, B:35:0x0101, B:38:0x010a, B:40:0x010d, B:48:0x014e, B:49:0x0166, B:50:0x0179, B:45:0x0117, B:46:0x0130, B:47:0x0138, B:51:0x0193, B:53:0x019a, B:55:0x01a0, B:57:0x01ae, B:58:0x01b2, B:60:0x01b6, B:61:0x01ba, B:62:0x0207, B:63:0x020c, B:64:0x0211, B:66:0x0217, B:68:0x021d, B:70:0x022c, B:71:0x0230, B:73:0x0234, B:74:0x0238, B:75:0x0282, B:76:0x0287, B:27:0x00ca, B:23:0x00c0, B:77:0x028c), top: B:126:0x0020, outer: #0 }] */
    @Override // p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        C8H8 c8h8;
        Integer num;
        C189998xD c189998xD;
        int i;
        long j;
        C51033Oir c51033Oir;
        C24750yX.A0G(c43591vq, 0);
        C24750yX.A0G(c43651vw, 1);
        C02M.A05("OmniGridLayoutManager.onLayoutChildren", 1226678599);
        try {
            this.A0D = true;
            C02M.A05("OmniGridLayoutManager.recomputeLayout", -779338742);
            try {
                C066307b c066307bA09 = AbstractC066207a.A09(0, c43651vw.A00());
                Function1 function1 = this.A0G;
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(c066307bA09, 10));
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    arrayList.add(function1.invoke(it.next()));
                }
                GridLayoutInput gridLayoutInput = new GridLayoutInput(arrayList, ((C8H4) this.A05.A00).A00(this.A0E), super.A03, super.A00);
                this.A08 = this.A07;
                this.A0B = this.A0A;
                this.A0A = new LinkedHashMap();
                C03R c03r = new C03R(this.A05, gridLayoutInput);
                if (!c03r.equals(this.A0C)) {
                    this.A0C = c03r;
                    List list = gridLayoutInput.items;
                    int i2 = gridLayoutInput.width;
                    int i3 = gridLayoutInput.height;
                    if (gridLayoutInput.config.skipsDefaultGridLayout) {
                        c8h8 = (C8H8) ((Function1) this.A05.A01).invoke(gridLayoutInput);
                        this.A07 = c8h8;
                    } else {
                        if (list.isEmpty()) {
                            C17700kr c17700kr = C17700kr.A00;
                            Integer num2 = C0RG.A00;
                            c8h8 = new C8H8(null, GridSelfViewLocation.TOP_RIGHT, num2, num2, null, c17700kr, null, i2, i3, 0, false);
                        } else {
                            GridLayoutConfigForLayoutInput gridLayoutConfigForLayoutInput = gridLayoutInput.config;
                            boolean z = gridLayoutConfigForLayoutInput.appliesPaddingToFullscreenLayout;
                            Integer num3 = (!z || (gridLayoutConfigForLayoutInput.verticalSpacing == 0 && gridLayoutConfigForLayoutInput.horizontalSpacing == 0)) ? 0 : null;
                            C51033Oir c51033Oir2 = z ? new C51033Oir(gridLayoutConfigForLayoutInput.leftPadding, gridLayoutConfigForLayoutInput.topPadding, gridLayoutInput.width - gridLayoutConfigForLayoutInput.rightPadding, gridLayoutInput.height - gridLayoutConfigForLayoutInput.bottomPadding) : new C51033Oir(0, 0, gridLayoutInput.width, gridLayoutInput.height);
                            if (list.size() == 1) {
                                GridLayoutInputItem gridLayoutInputItem = (GridLayoutInputItem) AbstractC12100Xa.A0U(list);
                                if (gridLayoutInput.config.aspectFillFullscreenSingleItem) {
                                    C24750yX.A0G(gridLayoutInputItem, 0);
                                    boolean zA1U = C18O.A1U(i3, i2);
                                    GridItemSize gridItemSize = gridLayoutInputItem.videoSize;
                                    int i4 = gridItemSize.height;
                                    int i5 = gridItemSize.width;
                                    if (!((i4 >= i5) ^ zA1U) || gridLayoutInputItem.isVideoOff) {
                                        j = gridLayoutInputItem.f3823id;
                                        c51033Oir = new C51033Oir(0, 0, i2, i3);
                                    } else if (zA1U) {
                                        float f = i4 * ((i2 * 1.0f) / i5);
                                        float f2 = (i3 / 2) - (f / 2.0f);
                                        j = gridLayoutInputItem.f3823id;
                                        c51033Oir = new C51033Oir(0, (int) f2, i2, (int) (f + f2));
                                    } else {
                                        float f3 = i5 * ((i3 * 1.0f) / i4);
                                        float f4 = (i2 / 2) - (f3 / 2.0f);
                                        j = gridLayoutInputItem.f3823id;
                                        c51033Oir = new C51033Oir((int) f4, 0, (int) (f3 + f4), i3);
                                    }
                                    Integer num4 = C0RG.A0u;
                                    num = C0RG.A00;
                                    i = 0;
                                    c189998xD = new C189998xD(c51033Oir, num4, num, 0, j, false);
                                } else {
                                    long j2 = gridLayoutInputItem.f3823id;
                                    Integer num5 = C0RG.A0u;
                                    num = C0RG.A00;
                                    i = 0;
                                    c189998xD = new C189998xD(c51033Oir2, num5, num, 0, j2, false);
                                }
                                List listSingletonList = Collections.singletonList(c189998xD);
                                C24750yX.A0C(listSingletonList);
                                c8h8 = new C8H8(null, GridSelfViewLocation.TOP_RIGHT, num, num, num3, listSingletonList, null, i2, i3, i, false);
                            } else if (list.size() == 2 && gridLayoutInput.config.forcesHorizontalLayoutForTwoPersonLayout) {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                boolean z2 = ((GridLayoutInputItem) AbstractC12100Xa.A0U(list)).isSelf;
                                GridLayoutInputItem gridLayoutInputItem2 = (GridLayoutInputItem) (z2 ? AbstractC12100Xa.A0U(list) : AbstractC12100Xa.A0W(list));
                                Object objA0W = z2 ? AbstractC12100Xa.A0W(list) : AbstractC12100Xa.A0U(list);
                                long j3 = gridLayoutInputItem2.f3823id;
                                int i6 = i2 / 2;
                                C51033Oir c51033Oir3 = new C51033Oir(0, 0, i6, i3);
                                Integer num6 = C0RG.A0u;
                                Integer num7 = C0RG.A00;
                                arrayListA0t.add(new C189998xD(c51033Oir3, num6, num7, 0, j3, false));
                                arrayListA0t.add(new C189998xD(new C51033Oir(i6, 0, i2, i3), num6, num7, 0, ((GridLayoutInputItem) objA0W).f3823id, false));
                                c8h8 = new C8H8(null, GridSelfViewLocation.TOP_RIGHT, num7, num7, num3, arrayListA0t, null, i2, i3, 0, false);
                            } else if (list.size() == 2 && !gridLayoutInput.config.disablesFloatingSelfView) {
                                ArrayList arrayList2 = new ArrayList();
                                boolean z3 = ((GridLayoutInputItem) AbstractC12100Xa.A0U(list)).isSelf;
                                GridLayoutInputItem gridLayoutInputItem3 = (GridLayoutInputItem) (z3 ? AbstractC12100Xa.A0U(list) : AbstractC12100Xa.A0W(list));
                                long j4 = ((GridLayoutInputItem) (z3 ? AbstractC12100Xa.A0W(list) : AbstractC12100Xa.A0U(list))).f3823id;
                                Integer num8 = C0RG.A0u;
                                Integer num9 = C0RG.A00;
                                arrayList2.add(new C189998xD(c51033Oir2, num8, num9, 0, j4, false));
                                arrayList2.add(!z3 ? 1 : 0, new C189998xD(new C51033Oir(i2, 0, i2, 0), num8, num9, 0, gridLayoutInputItem3.f3823id, false));
                                c8h8 = new C8H8(null, gridLayoutConfigForLayoutInput.selfViewLocation, C0RG.A0C, num9, num3, arrayList2, null, i2, i3, 0, false);
                            }
                        }
                        this.A07 = c8h8;
                    }
                }
                C02M.A00(2046265774);
                int i7 = this.A00;
                this.A02 = i7;
                this.A03 = this.A01;
                BSh bSh = this.A06;
                this.A06 = null;
                if (bSh != null) {
                    A0B(bSh.A00, bSh.A01, bSh.A02);
                } else {
                    if (i7 == -1) {
                        i7 = -A0Y();
                    } else {
                        int i8 = -A0Y();
                        int iMax = Math.max(-A0Y(), (this.A07.A03 - super.A03) + A0Z());
                        if (i7 < i8) {
                            i7 = i8;
                        } else if (i7 > iMax) {
                            i7 = iMax;
                        }
                    }
                    if (i7 != this.A00) {
                        this.A00 = i7;
                    }
                    int i9 = this.A01;
                    if (i9 == -1) {
                        i9 = -A0a();
                    } else {
                        int i10 = -A0a();
                        int iMax2 = Math.max(-A0a(), (this.A07.A02 - super.A00) + A0X());
                        if (i9 < i10) {
                            i9 = i10;
                        } else if (i9 > iMax2) {
                            i9 = iMax2;
                        }
                    }
                    if (i9 != this.A01) {
                        this.A01 = i9;
                    }
                }
                Set set = this.A0F;
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                A0w(c43591vq);
                A00(c43591vq);
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    C189628wW c189628wW = ((C8H9) it3.next()).A00;
                    boolean z4 = false;
                    if (c43651vw.A0B) {
                        z4 = true;
                    }
                    C189628wW.A06(c189628wW, z4);
                    c189628wW.A08();
                }
                this.A0D = false;
                C02M.A00(-671974183);
            } catch (Throwable th) {
                C02M.A00(576743863);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(786969270);
            throw th2;
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1d(C43591vq c43591vq, RecyclerView recyclerView) {
        C24750yX.A0G(c43591vq, 1);
        A0h();
        Iterator it = this.A0F.iterator();
        while (it.hasNext()) {
            C189628wW c189628wW = ((C8H9) it.next()).A00;
            c189628wW.A0C = false;
            if (C8HB.A00(c189628wW.A02) != null) {
                if (c189628wW.A06 == null) {
                    C24750yX.A0O("gridSelfItemDefinition");
                    throw C0RU.createAndThrow();
                }
                AbstractC1928497y abstractC1928497y = c189628wW.A04;
                if (abstractC1928497y != null) {
                    C98B c98b = (C98B) abstractC1928497y;
                    C24750yX.A0G(c98b, 0);
                    if (c98b.A00 != null) {
                        c98b.A00 = null;
                    }
                }
            }
        }
        A0x(c43591vq);
        c43591vq.A04.clear();
        C43591vq.A02(c43591vq);
    }

    @Override // p000X.AbstractC882949k
    public void A1e(C43651vw c43651vw) {
        C24750yX.A0G(c43651vw, 0);
        C02M.A05("OmniGridLayoutManager.onLayoutCompleted", -442689273);
        try {
            Iterator it = this.A0F.iterator();
            while (it.hasNext()) {
                it.next();
            }
            C02M.A00(1775906727);
        } catch (Throwable th) {
            C02M.A00(-653964021);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public boolean A1n() {
        return this.A07.A04 == 1 && A05();
    }

    @Override // p000X.AbstractC882949k
    public boolean A1o() {
        return this.A07.A04 == 2 && A05();
    }

    public final C51033Oir A1q() {
        int iA0Y = this.A00 + A0Y();
        int iA0a = this.A01 + A0a();
        return new C51033Oir(iA0Y, iA0a, ((super.A03 + iA0Y) - A0Y()) - A0Z(), ((super.A00 + iA0a) - A0a()) - A0X());
    }
}
