package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.common.draggableview.DraggableViewContainer;
import com.facebook.messaging.rtc.incall.impl.multiparticipant.MultiParticipantView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.rtc.views.omnigrid.GridItemSize;
import com.facebook.rtc.views.omnigrid.GridItemType;
import com.facebook.rtc.views.omnigrid.GridLayoutInputItem;
import com.facebook.rtc.views.omnigrid.OmniGridLayoutManager;
import com.facebook.rtc.views.omnigrid.OmniGridRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8wW */
/* loaded from: classes5.dex */
public class C189628wW extends FrameLayout implements InterfaceC21889Ac8 {
    public View.OnTouchListener A00;
    public View A01;
    public C186348pq A02;
    public C8HL A03;
    public AbstractC1928497y A04;
    public C194989Hn A05;
    public C98Q A06;
    public C189628wW A07;
    public C8HJ A08;
    public C8HE A09;
    public List A0A;
    public Map A0B;
    public boolean A0C;
    public C8HK A0D;
    public boolean A0E;
    public final RecyclerView A0F;
    public final DraggableViewContainer A0G;
    public final OmniGridLayoutManager A0H;
    public final C8HA A0I;

    public C189628wW(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e037c, (ViewGroup) this, true);
        OmniGridLayoutManager omniGridLayoutManager = new OmniGridLayoutManager(context, new C190138xS(this, 3));
        omniGridLayoutManager.A0F.add(new C8H9(this));
        this.A0H = omniGridLayoutManager;
        C8HA c8ha = new C8HA(omniGridLayoutManager);
        this.A0I = c8ha;
        this.A02 = C8HB.A01;
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0fc6);
        OmniGridRecyclerView omniGridRecyclerView = (OmniGridRecyclerView) viewFindViewById;
        omniGridRecyclerView.A1G(omniGridLayoutManager);
        omniGridRecyclerView.A1D(c8ha);
        omniGridRecyclerView.A1J(new C36749Hce(this, 6));
        omniGridRecyclerView.A00 = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.8HF
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                C189628wW c189628wW = this.A00;
                C8HL c8hl = c189628wW.A03;
                if (c8hl != null) {
                    MultiParticipantView multiParticipantView = c8hl.A00;
                    if (((C190598yG) C273418w.A0D(multiParticipantView.A0A)).A04()) {
                        multiParticipantView.playSoundEffect(0);
                    }
                }
                return c189628wW.A03 != null;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                C189628wW c189628wW = this.A00;
                C8HL c8hl = c189628wW.A03;
                if (c8hl != null) {
                    MultiParticipantView multiParticipantView = c8hl.A00;
                    if (((C190598yG) C273418w.A0D(multiParticipantView.A0A)).A05()) {
                        multiParticipantView.playSoundEffect(0);
                    }
                }
                return c189628wW.A03 != null;
            }
        });
        omniGridRecyclerView.A0Y = true;
        C24750yX.A0C(viewFindViewById);
        this.A0F = (RecyclerView) viewFindViewById;
        this.A0G = (DraggableViewContainer) findViewById(R.id._name_removed__res_0x7f0b08c2);
        this.A0A = C17700kr.A00;
    }

    public static final int A02(float f, float f2, int i) {
        float f3 = i;
        float f4 = f3 - f;
        return (int) (f2 >= 1.0f ? f3 + (f4 * (f2 - 1.0f)) : f3 - (f4 * (1.0f - f2)));
    }

    public static final GridLayoutInputItem A03(C190058xK c190058xK, Map map) {
        C24750yX.A0I(c190058xK, map);
        long j = c190058xK.A01;
        GridItemType gridItemType = c190058xK.A02;
        GridItemSize gridItemSize = (GridItemSize) map.get(Long.valueOf(j));
        if (gridItemSize == null) {
            gridItemSize = new GridItemSize(-1, -1);
        }
        return new GridLayoutInputItem(j, gridItemType, gridItemSize, C18O.A1W(c190058xK.A03, C0RG.A00), 0, null);
    }

    private final Long A04() {
        Object next;
        Iterator it = ((List) this.A02.A04).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C190058xK) next).A02 == GridItemType.SELF_VIEW) {
                break;
            }
        }
        C190058xK c190058xK = (C190058xK) next;
        if (c190058xK != null) {
            return Long.valueOf(c190058xK.A01);
        }
        return null;
    }

    public static final void A05(C189628wW c189628wW, int i) {
        int i2;
        AbstractC1928497y abstractC1928497y;
        int iIntValue;
        C02M.A05("OmniGridView.updateRoundedCornerForLayoutPosition", 290118795);
        try {
            C44C c44cA0m = c189628wW.A0F.A0m(i, false);
            if (!(c44cA0m instanceof AbstractC1928497y) || (abstractC1928497y = (AbstractC1928497y) c44cA0m) == null) {
                i2 = -442241196;
            } else {
                C8H8 c8h8 = c189628wW.A0H.A07;
                Integer num = c8h8.A08;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    C8HJ c8hj = c189628wW.A08;
                    if (c8hj == null) {
                        C24750yX.A0O("gridViewParameters");
                        throw C0RU.createAndThrow();
                    }
                    iIntValue = c8hj.A01;
                }
                Integer num2 = ((C189998xD) c8h8.A09.get(i)).A04;
                if (iIntValue <= 0 || num2 == C0RG.A0C) {
                    abstractC1928497y.A0B(C0RG.A00);
                } else {
                    Integer num3 = C0RG.A00;
                    Integer num4 = (num2 != num3 || ((Integer) c189628wW.A02.A02) == null) ? C0RG.A01 : num3;
                    Integer num5 = (Integer) c189628wW.A02.A02;
                    abstractC1928497y.A0C(num4, num3, iIntValue, num5 != null ? num5.intValue() : -1);
                }
                i2 = 268091002;
            }
            C02M.A00(i2);
        } catch (Throwable th) {
            C02M.A00(-328056445);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C189628wW c189628wW, boolean z) throws Throwable {
        int i;
        Iterator it;
        boolean z2;
        int i2;
        float fMin;
        float f;
        int i3;
        float f2;
        float f3;
        Object next;
        C02M.A05("OmniGridView.updateFloatingSelfView", -11129786);
        try {
            C02M.A05("OmniGridView.generateFloatingSelfViewState", 1418285120);
            try {
                it = ((List) c189628wW.A02.A04).iterator();
                z2 = false;
                i2 = 0;
            } catch (Throwable th) {
                th = th;
                i = -1200122097;
            }
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C190058xK) it.next()).A02 != GridItemType.SELF_VIEW) {
                    i2++;
                } else if (i2 != -1) {
                    C8H8 c8h8 = c189628wW.A0H.A07;
                    Integer num = c8h8.A06;
                    C186348pq c186348pq = c189628wW.A02;
                    C8HE c8he = (C8HE) c186348pq.A01;
                    if (((BTQ) c186348pq.A00) == null && c8he.A06 != C0RG.A00) {
                        if (num == C0RG.A0C) {
                            z2 = true;
                        } else if (num == C0RG.A01 && c8h8.A04 == 2) {
                            List list = c8h8.A09;
                            if (i2 < 0 || i2 >= list.size() || ((C189998xD) list.get(i2)).A02.A00(r4.A1q()) < 0.25d) {
                            }
                        }
                        C02M.A00(i);
                        throw th;
                    }
                }
            }
            Integer num2 = null;
            C194989Hn c194989Hn = null;
            if (z2) {
                C8HE c8he2 = (C8HE) c189628wW.A02.A01;
                C8H8 c8h82 = c189628wW.A0H.A07;
                int iOrdinal = c8h82.A05.ordinal();
                if (iOrdinal == 1) {
                    num2 = C0RG.A01;
                } else if (iOrdinal == 2) {
                    num2 = C0RG.A0C;
                } else if (iOrdinal == 3) {
                    num2 = C0RG.A0Y;
                } else if (iOrdinal != 0) {
                    throw C18N.A16();
                }
                Integer num3 = c8he2.A06;
                int width = c189628wW.getWidth();
                int height = c189628wW.getHeight();
                float f4 = c8he2.A01;
                int iIntValue = c8h82.A07.intValue();
                if (iIntValue == 1) {
                    fMin = Math.min(width, height) * f4;
                    f = fMin;
                } else {
                    if (iIntValue != 0) {
                        throw C18N.A16();
                    }
                    float f5 = c8he2.A00;
                    int width2 = c189628wW.getWidth();
                    int height2 = c189628wW.getHeight();
                    if (width2 >= height2) {
                        fMin = width2 * f4;
                        f = f5 * fMin;
                    } else {
                        f = f4 * height2;
                        fMin = f5 * f;
                    }
                }
                int iIntValue2 = num3.intValue();
                float f6 = 0.0f;
                if (iIntValue2 != 0) {
                    f6 = 1.0f;
                    if (iIntValue2 != 1) {
                        if (iIntValue2 != 2) {
                            if (iIntValue2 != 3) {
                                throw C18N.A16();
                            }
                            f6 = 1.5f;
                        }
                    } else if (c8h82.A0A || c8he2.A07) {
                        f6 = 0.536f;
                    }
                }
                int i4 = (int) (fMin * f6);
                int i5 = (int) (f * f6);
                AbstractC189798wn abstractC189798wn = c8he2.A03;
                Context contextA0B = AbstractC93734aB.A0B(c189628wW);
                int iA00 = abstractC189798wn.A00(contextA0B);
                int iA002 = c8he2.A05.A00(contextA0B);
                int iA003 = c8he2.A04.A00(contextA0B);
                int iA004 = c8he2.A02.A00(contextA0B);
                int iIntValue3 = ((C8HE) c189628wW.A02.A01).A06.intValue();
                if (iIntValue3 != 0) {
                    if (iIntValue3 == 1 || iIntValue3 == 2) {
                        C8HJ c8hj = c189628wW.A08;
                        if (c8hj != null) {
                            i3 = c8hj.A00;
                        }
                        C24750yX.A0O("gridViewParameters");
                        throw C0RU.createAndThrow();
                    }
                    if (iIntValue3 != 3) {
                        throw C18N.A16();
                    }
                    C8HJ c8hj2 = c189628wW.A08;
                    if (c8hj2 != null) {
                        i3 = c8hj2.A02;
                    }
                    C24750yX.A0O("gridViewParameters");
                    throw C0RU.createAndThrow();
                }
                i3 = 0;
                C194989Hn c194989Hn2 = new C194989Hn(num2, i4, i5, iA00, iA002, iA003, iA004, i3);
                C02M.A00(2129164369);
                c194989Hn = c194989Hn2;
            } else {
                C02M.A00(-1425384930);
            }
            if (!C24750yX.areEqual(c189628wW.A05, c194989Hn)) {
                DraggableViewContainer draggableViewContainer = c189628wW.A0G;
                draggableViewContainer.A0F = false;
                c189628wW.A05 = c194989Hn;
                if (c194989Hn != null) {
                    C02M.A05("OmniGridView.showFloatingSelfView", 368176494);
                    try {
                        C194989Hn c194989Hn3 = c189628wW.A05;
                        if (c194989Hn3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        View view = c189628wW.A01;
                        if (view == null) {
                            throw AnonymousClass001.A0P("selfView must be initialized before floating self view is shown");
                        }
                        C51033Oir c51033Oir = null;
                        if (!C24750yX.areEqual(view.getParent(), draggableViewContainer)) {
                            if (view.getParent() != null) {
                                Long lA04 = c189628wW.A04();
                                c51033Oir = null;
                                if (lA04 != null) {
                                    long jLongValue = lA04.longValue();
                                    OmniGridLayoutManager omniGridLayoutManager = c189628wW.A0H;
                                    Iterator it2 = omniGridLayoutManager.A08.A09.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            next = null;
                                            break;
                                        } else {
                                            next = it2.next();
                                            if (((C189998xD) next).A01 == jLongValue) {
                                                break;
                                            }
                                        }
                                    }
                                    C189998xD c189998xD = (C189998xD) next;
                                    if (c189998xD != null) {
                                        C51033Oir c51033Oir2 = c189998xD.A02;
                                        C24750yX.A0G(c51033Oir2, 0);
                                        C51033Oir c51033OirA1q = omniGridLayoutManager.A1q();
                                        int i6 = c51033Oir2.A01;
                                        int i7 = i6 - c51033OirA1q.A01;
                                        int i8 = c51033Oir2.A03;
                                        int i9 = i8 - c51033OirA1q.A03;
                                        c51033Oir = new C51033Oir(i7, i9, (c51033Oir2.A02 - i6) + i7, (c51033Oir2.A00 - i8) + i9);
                                        RecyclerView recyclerView = c189628wW.A0F;
                                        float scaleX = recyclerView.getScaleX();
                                        float scaleY = recyclerView.getScaleY();
                                        if (scaleX != 1.0f || scaleY != 1.0f) {
                                            float pivotX = recyclerView.getPivotX();
                                            float pivotY = recyclerView.getPivotY();
                                            c51033Oir = new C51033Oir(A02(pivotX, scaleX, c51033Oir.A01), A02(pivotY, scaleY, c51033Oir.A03), A02(pivotX, scaleX, c51033Oir.A02), A02(pivotY, scaleY, c51033Oir.A00));
                                        }
                                    }
                                }
                                ViewParent parent = view.getParent();
                                C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                ((ViewGroup) parent).removeView(view);
                            }
                            view.setElevation(30.0f);
                        }
                        AbstractC1928497y abstractC1928497y = c189628wW.A04;
                        if (abstractC1928497y == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Integer num4 = C0RG.A01;
                        Integer num5 = C0RG.A0C;
                        int i10 = c194989Hn3.A01;
                        Integer num6 = (Integer) c189628wW.A02.A02;
                        abstractC1928497y.A0C(num4, num5, i10, num6 != null ? num6.intValue() : -1);
                        DraggableViewContainer.A03(null, view, c51033Oir, draggableViewContainer, c194989Hn3.A07, c194989Hn3.A06, c194989Hn3.A02, c194989Hn3.A03, c194989Hn3.A05, c194989Hn3.A04, c194989Hn3.A00, z);
                        abstractC1928497y.A0A(num4);
                        C02M.A00(-1244325626);
                    } catch (Throwable th2) {
                        th = th2;
                        i = -1201791277;
                    }
                } else {
                    c189628wW.A07(z);
                }
            } else if (c194989Hn == null) {
                AbstractC1928497y abstractC1928497y2 = c189628wW.A04;
                if ((abstractC1928497y2 != null ? abstractC1928497y2.A00 : null) == C0RG.A0C) {
                    if (abstractC1928497y2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    abstractC1928497y2.A0A(C0RG.A00);
                }
            }
            C02M.A00(1089983346);
            BTQ btq = (BTQ) c189628wW.A02.A00;
            if (btq == null) {
                C189628wW c189628wW2 = c189628wW.A07;
                if (c189628wW2 != null) {
                    AbstractC165647oU.A0w(c189628wW2);
                    c189628wW.A07 = null;
                    return;
                }
                return;
            }
            C189628wW c189628wW3 = c189628wW.A07;
            if (c189628wW3 == null) {
                c189628wW3 = new C189628wW(AbstractC93734aB.A0B(c189628wW), null);
                Map map = c189628wW.A0B;
                if (map == null) {
                    throw AnonymousClass001.A0O();
                }
                c189628wW3.A0A(map);
                c189628wW.A07 = c189628wW3;
            }
            List list2 = (List) btq.A02;
            C186318pn c186318pn = (C186318pn) btq.A00;
            boolean z3 = ((C8H4) c186318pn.A00).A0C;
            OmniGridLayoutManager omniGridLayoutManager2 = c189628wW.A0H;
            C8H4 c8h4 = (C8H4) omniGridLayoutManager2.A05.A00;
            C8H4 c8h42 = new C8H4(null, null, null, null, null, c8h4.A03, c8h4.A08, null, null, 30415, z3, false, true, false);
            Function1 function1 = (Function1) c186318pn.A01;
            C24750yX.A0G(function1, 1);
            C186318pn c186318pn2 = new C186318pn(c8h42, function1);
            Map map2 = (Map) c189628wW.A02.A05;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(map2);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                AbstractC165637oT.A1R(Long.valueOf(AnonymousClass001.A07(entryA13.getKey())), linkedHashMapA10, entryA13, (Set) AbstractC165607oQ.A14(btq.A01));
            }
            Integer num7 = C0RG.A00;
            C8H3 c8h3 = C8HD.A00;
            C186348pq c186348pq2 = new C186348pq(c186318pn2, new C8HE(c8h3, c8h3, c8h3, c8h3, num7, 1.0f, 0.25f, false), (Integer) null, list2, linkedHashMapA10, 48);
            C8HE c8he3 = (C8HE) c189628wW.A02.A01;
            if (C24750yX.areEqual(c189628wW3.A02, c186348pq2) && C24750yX.areEqual(c8he3, c189628wW.A09)) {
                return;
            }
            c189628wW.A09 = c8he3;
            c189628wW.A07(false);
            float f7 = c8he3.A01;
            float f8 = c8he3.A00;
            int width3 = c189628wW.getWidth();
            int height3 = c189628wW.getHeight();
            if (width3 >= height3) {
                f2 = width3 * f7;
                f3 = f8 * f2;
            } else {
                float f9 = f7 * height3;
                f2 = f8 * f9;
                f3 = f9;
            }
            C186318pn c186318pn3 = (C186318pn) c186348pq2.A03;
            C24750yX.A0G(c186318pn3, 0);
            omniGridLayoutManager2.A05 = c186318pn3;
            omniGridLayoutManager2.A0i();
            DraggableViewContainer draggableViewContainer2 = c189628wW.A0G;
            int i11 = (int) f2;
            int i12 = (int) f3;
            AbstractC189798wn abstractC189798wn2 = c8he3.A03;
            Context contextA0B2 = AbstractC93734aB.A0B(c189628wW);
            DraggableViewContainer.A03(null, c189628wW3, null, draggableViewContainer2, null, i11, i12, abstractC189798wn2.A00(contextA0B2), c8he3.A05.A00(contextA0B2), c8he3.A04.A00(contextA0B2), c8he3.A02.A00(contextA0B2), false);
            if (c189628wW3.getForeground() != null) {
                c189628wW3.setForeground(null);
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            if (c189628wW.A08 == null) {
                C24750yX.A0O("gridViewParameters");
                throw C0RU.createAndThrow();
            }
            gradientDrawable.setCornerRadius(r0.A00);
            c189628wW3.setBackground(gradientDrawable);
            c189628wW3.setClipToOutline(true);
            draggableViewContainer2.A0F = true;
            draggableViewContainer2.setElevation(30.0f);
            c189628wW3.A09(c186348pq2, true);
        } catch (Throwable th3) {
            C02M.A00(1631603666);
            throw th3;
        }
    }

    private final void A07(boolean z) {
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        C02M.A05("OmniGridView.hideFloatingSelfView", -1385067191);
        try {
            AbstractC1928497y abstractC1928497y = this.A04;
            if (abstractC1928497y == null) {
                i = -274077905;
            } else {
                View view = this.A01;
                if (view == null) {
                    throw AnonymousClass001.A0O();
                }
                View view2 = abstractC1928497y.A0I;
                C24750yX.A0B(view2);
                if (!C24750yX.areEqual(view.getParent(), view2)) {
                    view.setElevation(30.0f);
                    abstractC1928497y.A0B(C0RG.A0C);
                    RecyclerView recyclerView = this.A0F;
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    recyclerView.getLocationInWindow(iArr2);
                    int i2 = iArr[0] - iArr2[0];
                    int i3 = iArr[1] - iArr2[1];
                    C51033Oir c51033Oir = new C51033Oir(i2, i3, view.getWidth() + i2, view.getHeight() + i3);
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        viewGroup2.removeView(view);
                    }
                    if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                        viewGroup.addView(view);
                    }
                    Long lA04 = A04();
                    if (lA04 != null && z) {
                        OmniGridLayoutManager omniGridLayoutManager = this.A0H;
                        (omniGridLayoutManager.A0D ? omniGridLayoutManager.A0B : omniGridLayoutManager.A0A).put(lA04, C18N.A17(c51033Oir, C8HB.A00));
                        omniGridLayoutManager.A0i();
                        ((AbstractC882949k) omniGridLayoutManager).A0F = true;
                    }
                }
                abstractC1928497y.A0A(C0RG.A00);
                i = 1302275379;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1865935441);
            throw th;
        }
    }

    public void A08() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0108, code lost:
    
        if (r0 == null) goto L163;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00d0 A[Catch: all -> 0x01a8, TRY_LEAVE, TryCatch #2 {all -> 0x01a8, blocks: (B:109:0x000b, B:111:0x000f, B:113:0x0017, B:115:0x001c, B:116:0x001e, B:118:0x0031, B:126:0x0058, B:158:0x00f7, B:199:0x01a7, B:127:0x005e, B:128:0x006c, B:130:0x0072, B:131:0x0084, B:133:0x0094, B:137:0x00a8, B:139:0x00ac, B:149:0x00c6, B:151:0x00d0, B:154:0x00d6, B:159:0x00fc, B:161:0x0106, B:167:0x0118, B:169:0x011e, B:171:0x0124, B:173:0x0136, B:175:0x013e, B:177:0x0142, B:178:0x014c, B:179:0x0151, B:181:0x015e, B:188:0x0172, B:190:0x0182, B:195:0x0197, B:184:0x0168, B:186:0x016f, B:165:0x0113, B:163:0x010a, B:140:0x00b0, B:142:0x00b4, B:144:0x00b8, B:146:0x00c1, B:198:0x01a1), top: B:207:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0113 A[Catch: all -> 0x01a8, PHI: r0
      0x0113: PHI (r0v7 X.8HK) = (r0v6 X.8HK), (r0v33 X.8HK) binds: [B:150:0x00ce, B:162:0x0108] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x01a8, blocks: (B:109:0x000b, B:111:0x000f, B:113:0x0017, B:115:0x001c, B:116:0x001e, B:118:0x0031, B:126:0x0058, B:158:0x00f7, B:199:0x01a7, B:127:0x005e, B:128:0x006c, B:130:0x0072, B:131:0x0084, B:133:0x0094, B:137:0x00a8, B:139:0x00ac, B:149:0x00c6, B:151:0x00d0, B:154:0x00d6, B:159:0x00fc, B:161:0x0106, B:167:0x0118, B:169:0x011e, B:171:0x0124, B:173:0x0136, B:175:0x013e, B:177:0x0142, B:178:0x014c, B:179:0x0151, B:181:0x015e, B:188:0x0172, B:190:0x0182, B:195:0x0197, B:184:0x0168, B:186:0x016f, B:165:0x0113, B:163:0x010a, B:140:0x00b0, B:142:0x00b4, B:144:0x00b8, B:146:0x00c1, B:198:0x01a1), top: B:207:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0142 A[Catch: all -> 0x01a8, TryCatch #2 {all -> 0x01a8, blocks: (B:109:0x000b, B:111:0x000f, B:113:0x0017, B:115:0x001c, B:116:0x001e, B:118:0x0031, B:126:0x0058, B:158:0x00f7, B:199:0x01a7, B:127:0x005e, B:128:0x006c, B:130:0x0072, B:131:0x0084, B:133:0x0094, B:137:0x00a8, B:139:0x00ac, B:149:0x00c6, B:151:0x00d0, B:154:0x00d6, B:159:0x00fc, B:161:0x0106, B:167:0x0118, B:169:0x011e, B:171:0x0124, B:173:0x0136, B:175:0x013e, B:177:0x0142, B:178:0x014c, B:179:0x0151, B:181:0x015e, B:188:0x0172, B:190:0x0182, B:195:0x0197, B:184:0x0168, B:186:0x016f, B:165:0x0113, B:163:0x010a, B:140:0x00b0, B:142:0x00b4, B:144:0x00b8, B:146:0x00c1, B:198:0x01a1), top: B:207:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0168 A[Catch: all -> 0x01a8, TryCatch #2 {all -> 0x01a8, blocks: (B:109:0x000b, B:111:0x000f, B:113:0x0017, B:115:0x001c, B:116:0x001e, B:118:0x0031, B:126:0x0058, B:158:0x00f7, B:199:0x01a7, B:127:0x005e, B:128:0x006c, B:130:0x0072, B:131:0x0084, B:133:0x0094, B:137:0x00a8, B:139:0x00ac, B:149:0x00c6, B:151:0x00d0, B:154:0x00d6, B:159:0x00fc, B:161:0x0106, B:167:0x0118, B:169:0x011e, B:171:0x0124, B:173:0x0136, B:175:0x013e, B:177:0x0142, B:178:0x014c, B:179:0x0151, B:181:0x015e, B:188:0x0172, B:190:0x0182, B:195:0x0197, B:184:0x0168, B:186:0x016f, B:165:0x0113, B:163:0x010a, B:140:0x00b0, B:142:0x00b4, B:144:0x00b8, B:146:0x00c1, B:198:0x01a1), top: B:207:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x016f A[Catch: all -> 0x01a8, TryCatch #2 {all -> 0x01a8, blocks: (B:109:0x000b, B:111:0x000f, B:113:0x0017, B:115:0x001c, B:116:0x001e, B:118:0x0031, B:126:0x0058, B:158:0x00f7, B:199:0x01a7, B:127:0x005e, B:128:0x006c, B:130:0x0072, B:131:0x0084, B:133:0x0094, B:137:0x00a8, B:139:0x00ac, B:149:0x00c6, B:151:0x00d0, B:154:0x00d6, B:159:0x00fc, B:161:0x0106, B:167:0x0118, B:169:0x011e, B:171:0x0124, B:173:0x0136, B:175:0x013e, B:177:0x0142, B:178:0x014c, B:179:0x0151, B:181:0x015e, B:188:0x0172, B:190:0x0182, B:195:0x0197, B:184:0x0168, B:186:0x016f, B:165:0x0113, B:163:0x010a, B:140:0x00b0, B:142:0x00b4, B:144:0x00b8, B:146:0x00c1, B:198:0x01a1), top: B:207:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09(C186348pq c186348pq, boolean z) throws Throwable {
        boolean z2;
        String str;
        final List list;
        OmniGridLayoutManager omniGridLayoutManager;
        C186318pn c186318pn;
        boolean z3;
        C190058xK c190058xKA00;
        GridItemSize gridItemSize;
        int i;
        C02M.A05("OmniGridView.bind", 7908714);
        try {
            if (this.A0D == null) {
                throw AnonymousClass001.A0P("Set item definition by calling setItemDefinitions() before calling bind");
            }
            C186348pq c186348pq2 = this.A02;
            if (!C24750yX.areEqual(c186348pq2, c186348pq)) {
                RecyclerView recyclerView = this.A0F;
                C8HK c8hk = null;
                recyclerView.A1D(z ? this.A0I : null);
                this.A02 = c186348pq;
                if (!C24750yX.areEqual((Integer) c186348pq2.A02, (Integer) c186348pq.A02)) {
                    C02M.A05("OmniGridView.updateRoundedCornerForVisibleItems", 676133817);
                    try {
                        Iterator<E> it = this.A0H.A09.iterator();
                        while (it.hasNext()) {
                            A05(this, C18P.A08(it));
                        }
                        C02M.A00(131166339);
                    } catch (Throwable th) {
                        th = th;
                        i = 19687451;
                        C02M.A00(i);
                        throw th;
                    }
                }
                List list2 = (List) this.A02.A04;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayListA1R.add(A03((C190058xK) it2.next(), (Map) c186348pq.A05));
                }
                boolean z4 = !C24750yX.areEqual(this.A0A, arrayListA1R);
                this.A0A = arrayListA1R;
                if (this.A0C) {
                    C190058xK c190058xKA002 = C8HB.A00(this.A02);
                    if (!C24750yX.areEqual(c190058xKA002, C8HB.A00(c186348pq2))) {
                        str = "gridSelfItemDefinition";
                        if (c190058xKA002 != null) {
                            C98Q c98q = this.A06;
                            if (c98q != null) {
                                c98q.A01(this, c190058xKA002, this);
                                z2 = true;
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        if (this.A06 != null) {
                            AbstractC1928497y abstractC1928497y = this.A04;
                            if (abstractC1928497y != null) {
                                C98B c98b = (C98B) abstractC1928497y;
                                C24750yX.A0G(c98b, 0);
                                if (c98b.A00 != null) {
                                    c98b.A00 = null;
                                }
                            }
                            z2 = true;
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    list = (List) c186348pq.A04;
                    if (list.isEmpty()) {
                        C8HK c8hk2 = this.A0D;
                        str = "gridAdapter";
                        if (c8hk2 != null) {
                            C02M.A05("GridAdapter.bind", -396348166);
                            try {
                                final List list3 = c8hk2.A00;
                                C2QH c2qhA00 = C2QF.A00(new C45T(list3, list) { // from class: X.8xO
                                    public final List A00;
                                    public final List A01;

                                    {
                                        C24750yX.A0G(list3, 1);
                                        this.A01 = list3;
                                        this.A00 = list;
                                    }

                                    @Override // p000X.C45T
                                    public int A02() {
                                        return this.A00.size();
                                    }

                                    @Override // p000X.C45T
                                    public int A03() {
                                        return this.A01.size();
                                    }

                                    @Override // p000X.C45T
                                    public boolean A04(int i2, int i3) {
                                        List list4 = this.A01;
                                        return ((C190058xK) list4.get(i2)).A02 == GridItemType.SELF_VIEW || C24750yX.areEqual(list4.get(i2), this.A00.get(i3));
                                    }

                                    @Override // p000X.C45T
                                    public boolean A05(int i2, int i3) {
                                        return ((C190058xK) this.A01.get(i2)).A01 == ((C190058xK) this.A00.get(i3)).A01;
                                    }
                                }, true);
                                list3.clear();
                                list3.addAll(list);
                                c2qhA00.A02(c8hk2);
                                C02M.A00(52170694);
                                if (recyclerView.A0H == null) {
                                    c8hk = this.A0D;
                                }
                                if (z2 && (c190058xKA00 = C8HB.A00(c186348pq)) != null && c190058xKA00.A03 != C0RG.A00 && ((gridItemSize = (GridItemSize) ((Map) c186348pq.A05).get(Long.valueOf(c190058xKA00.A01))) == null || gridItemSize.equals(AbstractC204769ne.A00))) {
                                    if (!this.A0E) {
                                        AbstractC78323kT.A02("omnigrid_missing_self_video_size", C17700kr.A00, null);
                                        this.A0E = true;
                                    }
                                    C18960nH.A0F("OmniGridView", "Self video is on with no video size. This could lead to over-cropping locally.");
                                }
                                omniGridLayoutManager = this.A0H;
                                c186318pn = (C186318pn) this.A02.A03;
                                C24750yX.A0G(c186318pn, 0);
                                if (z4 && c186318pn.equals(omniGridLayoutManager.A05)) {
                                    z3 = false;
                                } else {
                                    omniGridLayoutManager.A05 = c186318pn;
                                    omniGridLayoutManager.A0i();
                                    if (z) {
                                        ((AbstractC882949k) omniGridLayoutManager).A0F = true;
                                    }
                                    z3 = true;
                                }
                                boolean z5 = C24750yX.areEqual((C8HE) c186348pq2.A01, (C8HE) this.A02.A01) || !C24750yX.areEqual((BTQ) c186348pq2.A00, (BTQ) this.A02.A00);
                                if (!z3 && z5) {
                                    A06(this, z);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i = -61605972;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    recyclerView.A19(c8hk);
                    if (z2) {
                        if (!this.A0E) {
                        }
                        C18960nH.A0F("OmniGridView", "Self video is on with no video size. This could lead to over-cropping locally.");
                    }
                    omniGridLayoutManager = this.A0H;
                    c186318pn = (C186318pn) this.A02.A03;
                    C24750yX.A0G(c186318pn, 0);
                    if (z4) {
                        omniGridLayoutManager.A05 = c186318pn;
                        omniGridLayoutManager.A0i();
                        if (z) {
                        }
                        z3 = true;
                        if (C24750yX.areEqual((C8HE) c186348pq2.A01, (C8HE) this.A02.A01)) {
                            if (!z3) {
                                A06(this, z);
                            }
                        }
                    }
                }
                z2 = false;
                list = (List) c186348pq.A04;
                if (list.isEmpty()) {
                }
            }
            C02M.A00(979072141);
        } catch (Throwable th3) {
            C02M.A00(594426047);
            throw th3;
        }
    }

    public final void A0A(Map map) {
        Object next;
        C02M.A05("OmniGridView.setItemDefinitions", 211195229);
        try {
            if (this.A0D != null) {
                throw AnonymousClass001.A0P("Do not call setItemDefinitions more than once!");
            }
            Iterator itA0u = C18O.A0u(map);
            do {
                next = null;
                if (!itA0u.hasNext()) {
                    break;
                } else {
                    next = itA0u.next();
                }
            } while (!(((AbstractC200869fz) next) instanceof C98Q));
            AbstractC200869fz abstractC200869fz = (AbstractC200869fz) next;
            if (abstractC200869fz == null) {
                throw AnonymousClass001.A0P("Self Item definition is required but not found!");
            }
            Resources resourcesA08 = AbstractC165607oQ.A08(this);
            C186348pq c186348pq = C8HB.A01;
            this.A08 = new C8HJ(resourcesA08.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b), resourcesA08.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a), resourcesA08.getDimensionPixelSize(C01882._name_removed__res_0x7f190009));
            this.A0B = map;
            this.A06 = (C98Q) abstractC200869fz;
            C8HK c8hk = new C8HK(map);
            this.A0D = c8hk;
            c8hk.A0D(true);
            this.A0F.A19(c8hk);
            C02M.A00(1544903124);
        } catch (Throwable th) {
            C02M.A00(-1421047832);
            throw th;
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Object next;
        super.onConfigurationChanged(configuration);
        OmniGridLayoutManager omniGridLayoutManager = this.A0H;
        C51033Oir c51033OirA1q = omniGridLayoutManager.A1q();
        Iterator it = AbstractC12100Xa.A11(omniGridLayoutManager.A07.A09).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((C189998xD) ((C0BU) next).A01).A02.A00(c51033OirA1q) < 1.0f);
        C0BU c0bu = (C0BU) next;
        if (c0bu != null) {
            int i = c0bu.A00;
            if (Integer.valueOf(i) != null) {
                C51033Oir c51033Oir = ((C189998xD) omniGridLayoutManager.A07.A09.get(i)).A02;
                omniGridLayoutManager.A06 = new BSh(i, c51033Oir.A01 - omniGridLayoutManager.A00, c51033Oir.A03 - omniGridLayoutManager.A01, 3);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        View.OnTouchListener onTouchListener = this.A00;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(this, motionEvent);
        }
        return false;
    }
}
