package com.facebook.widget.recyclerview;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.resources.p103ui.FbRecyclerView;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import p000X.AbstractC272018e;
import p000X.AbstractC872343z;
import p000X.AbstractC882949k;
import p000X.AbstractC88824Cd;
import p000X.AbstractC89334Eq;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C07260Aa;
import p000X.C0SN;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C43571vo;
import p000X.C43771wA;
import p000X.C43781wB;
import p000X.C43851wI;
import p000X.C44831y2;
import p000X.C47S;
import p000X.C4D2;
import p000X.C4HW;
import p000X.C4K7;
import p000X.InterfaceC76013eM;
import p000X.InterfaceC876045x;
import p000X.InterfaceC88654Bg;
import p000X.InterfaceC88774Bv;
import p000X.InterfaceC88834Ce;
import p000X.InterfaceC90234Iy;
import p000X.JN8;

@Deprecated(message = "")
/* loaded from: classes2.dex */
public class BetterRecyclerView extends FbRecyclerView implements InterfaceC88654Bg {
    public static final C43571vo A0M = new C43571vo();
    public int A00;
    public int A01;
    public JN8 A02;
    public InterfaceC88774Bv A03;
    public InterfaceC76013eM A04;
    public boolean A05;
    public boolean A06;
    public C44831y2 A07;
    public List A08;
    public final GestureDetector A09;
    public final GestureDetector A0A;
    public final InterfaceC88834Ce A0B;
    public final InterfaceC88834Ce A0C;
    public final C273418w A0D;
    public final C43771wA A0E;
    public final CopyOnWriteArrayList A0F;
    public final Handler A0G;
    public final FbUserSession A0H;
    public final C43851wI A0I;
    public final C43781wB A0J;
    public final AbstractC88824Cd A0K;
    public final AbstractC88824Cd A0L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetterRecyclerView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        Handler handlerA09 = AnonymousClass001.A09();
        this.A0G = handlerA09;
        this.A0E = new C43771wA();
        Context context2 = getContext();
        C24750yX.A0C(context2);
        C271918d c271918d = new C271918d(context2, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A0H = fbUserSessionA06;
        this.A0J = new AbstractC872343z(fbUserSessionA06, this) { // from class: X.1wB
            public final FbUserSession A00;
            public final /* synthetic */ BetterRecyclerView A01;

            public C43781wB(FbUserSession fbUserSessionA062, BetterRecyclerView this) {
                C24750yX.A0G(fbUserSessionA062, 2);
                this.A01 = this;
                this.A00 = fbUserSessionA062;
            }

            @Override // p000X.AbstractC872343z
            public void A02() {
                BetterRecyclerView.A01(this.A01);
            }

            @Override // p000X.AbstractC872343z
            public void A04(int i, int i2) {
                BetterRecyclerView.A01(this.A01);
            }

            @Override // p000X.AbstractC872343z
            public void A05(int i, int i2) {
                BetterRecyclerView.A01(this.A01);
            }
        };
        this.A0F = new CopyOnWriteArrayList();
        this.A09 = new GestureDetector(context2, new GestureDetector.SimpleOnGestureListener() { // from class: X.1wC
            public C43791wC() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                int iA04;
                InterfaceC76013eM interfaceC76013eM;
                C24750yX.A0G(motionEvent, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                View viewA0j = betterRecyclerView.A0j(motionEvent.getX(), motionEvent.getY());
                C43571vo c43571vo = BetterRecyclerView.A0M;
                if (viewA0j == null || betterRecyclerView.A04 == null || (iA04 = RecyclerView.A04(viewA0j)) == -1 || (interfaceC76013eM = betterRecyclerView.A04) == null) {
                    return true;
                }
                C4K7 c4k7 = ((RecyclerView) betterRecyclerView).A0H;
                if (c4k7 != null && c4k7.A00) {
                    viewA0j.getLayoutParams();
                }
                interfaceC76013eM.CAM(viewA0j, iA04);
                return true;
            }
        }, handlerA09);
        this.A0A = new GestureDetector(context2, new GestureDetector.SimpleOnGestureListener() { // from class: X.1wD
            public C43801wD() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                JN8 jn8;
                C24750yX.A0G(motionEvent, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                View viewA0j = betterRecyclerView.A0j(motionEvent.getX(), motionEvent.getY());
                if (viewA0j != null) {
                    C43571vo c43571vo = BetterRecyclerView.A0M;
                    if (betterRecyclerView.A02 == null || RecyclerView.A04(viewA0j) == -1 || (jn8 = betterRecyclerView.A02) == null) {
                        return;
                    }
                    C4K7 c4k7 = ((RecyclerView) betterRecyclerView).A0H;
                    if (c4k7 != null && c4k7.A00) {
                        viewA0j.getLayoutParams();
                    }
                    CircularArtPickerView circularArtPickerView = jn8.A00;
                    boolean z = false;
                    circularArtPickerView.A0P = false;
                    if (viewA0j.isSelected()) {
                        InterfaceC44600KzK interfaceC44600KzK = circularArtPickerView.A0K;
                        Preconditions.checkNotNull(interfaceC44600KzK);
                        circularArtPickerView.A0Q = interfaceC44600KzK.CDW();
                        z = true;
                    }
                    if (Boolean.valueOf(z) == null || !z) {
                        return;
                    }
                    AbstractC41812Jo5.A02(betterRecyclerView, C0RG.A0u);
                }
            }
        }, handlerA09);
        this.A0B = new InterfaceC88834Ce() { // from class: X.1wE
            public C43811wE() {
            }

            @Override // p000X.InterfaceC88834Ce
            public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
                C24750yX.A0G(motionEvent, 1);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                betterRecyclerView.A09.onTouchEvent(motionEvent);
                return false;
            }

            @Override // p000X.InterfaceC88834Ce
            public void CPg(boolean z) {
            }

            @Override // p000X.InterfaceC88834Ce
            public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
            }
        };
        this.A0C = new InterfaceC88834Ce() { // from class: X.1wF
            public C43821wF() {
            }

            @Override // p000X.InterfaceC88834Ce
            public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
                C24750yX.A0G(motionEvent, 1);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                betterRecyclerView.A0A.onTouchEvent(motionEvent);
                return false;
            }

            @Override // p000X.InterfaceC88834Ce
            public void CPg(boolean z) {
            }

            @Override // p000X.InterfaceC88834Ce
            public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
            }
        };
        this.A0L = new AbstractC88824Cd() { // from class: X.1wG
            @Override // p000X.AbstractC88824Cd
            public void A07() {
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    throw AnonymousClass001.A0T("The adapter must be notified of changes on the UI thread.");
                }
            }
        };
        this.A0K = new AbstractC88824Cd() { // from class: X.1wH
            public C43841wH() {
            }

            @Override // p000X.AbstractC88824Cd
            public void A07() {
                C43571vo c43571vo = BetterRecyclerView.A0M;
            }
        };
        this.A0I = new AbstractC89334Eq() { // from class: X.1wI
            public C43851wI() {
            }

            @Override // p000X.AbstractC89334Eq
            public void A06(RecyclerView recyclerView, int i) {
                C24750yX.A0G(recyclerView, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                if (i != betterRecyclerView.A01) {
                    betterRecyclerView.A01 = i;
                    Iterator it = betterRecyclerView.A0F.iterator();
                    if (it == null) {
                        C24750yX.A0K(it, "null cannot be cast to non-null type java.util.Iterator<androidx.recyclerview.widget.RecyclerView.OnScrollListener>");
                        throw C0RU.createAndThrow();
                    }
                    while (it.hasNext()) {
                        AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) it.next();
                        if (abstractC89334Eq != null) {
                            abstractC89334Eq.A06(recyclerView, i);
                        }
                    }
                }
            }
        };
        this.A0D = C273518x.A00(16463);
        A00();
    }

    private final void A00() {
        this.A00 = super.getVisibility();
        setDescendantFocusability(131072);
        A1J(this.A0I);
    }

    public static final void A01(BetterRecyclerView betterRecyclerView) {
        super.setVisibility(betterRecyclerView.A00);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A0v(int i) {
        C02M.A05("BetterRecyclerView.offsetChildrenVertical", 1953632976);
        try {
            super.A0v(i);
            C02M.A00(848550861);
        } catch (Throwable th) {
            C02M.A00(-2056748962);
            throw th;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A19(C4K7 c4k7) {
        C4K7 c4k72 = super.A0H;
        if (c4k72 != null) {
            c4k72.DGo(this.A0J);
            c4k72.DGo(this.A0L);
            c4k72.DGo(this.A0K);
        }
        super.A19(c4k7);
        if (c4k7 != null) {
            c4k7.Cm8(this.A0L);
            c4k7.Cm8(this.A0J);
            c4k7.Cm8(this.A0K);
        }
        Context context = getContext();
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        super.setVisibility(this.A00);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A1G(AbstractC882949k abstractC882949k) {
        if (abstractC882949k != null) {
            abstractC882949k.A12(false);
        }
        super.A1G(abstractC882949k);
    }

    public final void A1R() {
        C44831y2 c44831y2 = this.A07;
        if (c44831y2 == null) {
            Context context = getContext();
            C24750yX.A0C(context);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            c44831y2 = new AbstractC89334Eq(C1BN.A06(interfaceC90234Iy), this) { // from class: X.1y2
                public final FbUserSession A00;
                public final /* synthetic */ BetterRecyclerView A01;

                public C44831y2(FbUserSession fbUserSession2, BetterRecyclerView this) {
                    C24750yX.A0G(fbUserSession2, 2);
                    this.A01 = this;
                    this.A00 = fbUserSession2;
                }

                @Override // p000X.AbstractC89334Eq
                public void A06(RecyclerView recyclerView, int i) {
                    BetterRecyclerView betterRecyclerView = this.A01;
                    C43571vo c43571vo = BetterRecyclerView.A0M;
                    C27951Br c27951Br = (C27951Br) betterRecyclerView.A0D.A00.get();
                    if (i == 0) {
                        c27951Br.A01(betterRecyclerView);
                    } else {
                        c27951Br.A02(betterRecyclerView, C0RG.A0j);
                    }
                }
            };
            this.A07 = c44831y2;
        }
        this.A0F.add(c44831y2);
    }

    public final void A1S(InterfaceC876045x interfaceC876045x) {
        C0SN c0sn = this.A0E.A00;
        synchronized (c0sn) {
            c0sn.add(interfaceC876045x);
        }
    }

    @Override // p000X.InterfaceC88654Bg
    public void Cmb(C4HW c4hw) {
        C24750yX.A0G(c4hw, 0);
        List arrayList = this.A08;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A08 = arrayList;
        }
        arrayList.add(c4hw);
    }

    @Override // p000X.InterfaceC88654Bg
    public void DH4(C4HW c4hw) {
        C24750yX.A0G(c4hw, 0);
        List list = this.A08;
        if (list != null) {
            list.remove(c4hw);
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        int iA1r;
        if (i < 0 && super.A0K != null && getChildCount() > 0) {
            boolean z = getChildAt(0).getTop() >= (this.A0U ? 0 : getPaddingTop());
            Object obj = super.A0K;
            if (obj instanceof C4D2) {
                iA1r = ((C4D2) obj).AUK();
            } else if (obj instanceof LinearLayoutManager) {
                iA1r = ((LinearLayoutManager) obj).A1r();
            }
            return iA1r > 0 || !z;
        }
        return super.canScrollVertically(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        List list = this.A08;
        if (list != null) {
            List listA01 = C07260Aa.A01(list);
            List list2 = this.A08;
            if (list2 != null) {
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    ((C4HW) listA01.get(i)).Chv(getChildCount());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        Object obj = super.A0H;
        if (obj instanceof C47S) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.common.dispose.Disposable");
            if (((C47S) obj).BWW()) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        C02M.A05("BetterRecyclerView.draw", -1552026474);
        try {
            try {
                super.draw(canvas);
                this.A0E.A00();
                C02M.A00(1952474166);
            } catch (NullPointerException e) {
                int childCount = getChildCount();
                ArrayList arrayListA0u = AnonymousClass001.A0u(childCount);
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    C24750yX.A0C(childAt);
                    arrayListA0u.add(childAt);
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Expected:");
                sbA0k.append(childCount);
                throw C18N.A0r(AnonymousClass001.A0Z(arrayListA0u, " Children:", sbA0k), e);
            }
        } catch (Throwable th) {
            C02M.A00(678047310);
            throw th;
        }
    }

    @Override // android.view.View
    public int getVisibility() {
        return this.A00;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC88774Bv interfaceC88774Bv = this.A03;
        if (interfaceC88774Bv != null) {
            interfaceC88774Bv.BrV(this);
        }
        super.onLayout(z, i, i2, i3, i4);
        InterfaceC88774Bv interfaceC88774Bv2 = this.A03;
        if (interfaceC88774Bv2 != null) {
            interfaceC88774Bv2.Bof(this);
        }
        if (z) {
            C43571vo.A00(this, A0M);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        InterfaceC88774Bv interfaceC88774Bv = this.A03;
        if (interfaceC88774Bv != null) {
            interfaceC88774Bv.CDp();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.A00 = i;
        Context context = getContext();
        C24750yX.A0C(context);
        C1BN.A0D(context);
        super.setVisibility(this.A00);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetterRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        Handler handler = new Handler(Looper.getMainLooper());
        this.A0G = handler;
        this.A0E = new C43771wA();
        Context context2 = getContext();
        C24750yX.A0C(context2);
        C271918d c271918d = new C271918d(context2, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A0H = fbUserSessionA06;
        this.A0J = new AbstractC872343z(fbUserSessionA06, this) { // from class: X.1wB
            public final FbUserSession A00;
            public final /* synthetic */ BetterRecyclerView A01;

            public C43781wB(FbUserSession fbUserSessionA062, BetterRecyclerView this) {
                C24750yX.A0G(fbUserSessionA062, 2);
                this.A01 = this;
                this.A00 = fbUserSessionA062;
            }

            @Override // p000X.AbstractC872343z
            public void A02() {
                BetterRecyclerView.A01(this.A01);
            }

            @Override // p000X.AbstractC872343z
            public void A04(int i, int i2) {
                BetterRecyclerView.A01(this.A01);
            }

            @Override // p000X.AbstractC872343z
            public void A05(int i, int i2) {
                BetterRecyclerView.A01(this.A01);
            }
        };
        this.A0F = new CopyOnWriteArrayList();
        this.A09 = new GestureDetector(context2, new GestureDetector.SimpleOnGestureListener() { // from class: X.1wC
            public C43791wC() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                int iA04;
                InterfaceC76013eM interfaceC76013eM;
                C24750yX.A0G(motionEvent, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                View viewA0j = betterRecyclerView.A0j(motionEvent.getX(), motionEvent.getY());
                C43571vo c43571vo = BetterRecyclerView.A0M;
                if (viewA0j == null || betterRecyclerView.A04 == null || (iA04 = RecyclerView.A04(viewA0j)) == -1 || (interfaceC76013eM = betterRecyclerView.A04) == null) {
                    return true;
                }
                C4K7 c4k7 = ((RecyclerView) betterRecyclerView).A0H;
                if (c4k7 != null && c4k7.A00) {
                    viewA0j.getLayoutParams();
                }
                interfaceC76013eM.CAM(viewA0j, iA04);
                return true;
            }
        }, handler);
        this.A0A = new GestureDetector(context2, new GestureDetector.SimpleOnGestureListener() { // from class: X.1wD
            public C43801wD() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                JN8 jn8;
                C24750yX.A0G(motionEvent, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                View viewA0j = betterRecyclerView.A0j(motionEvent.getX(), motionEvent.getY());
                if (viewA0j != null) {
                    C43571vo c43571vo = BetterRecyclerView.A0M;
                    if (betterRecyclerView.A02 == null || RecyclerView.A04(viewA0j) == -1 || (jn8 = betterRecyclerView.A02) == null) {
                        return;
                    }
                    C4K7 c4k7 = ((RecyclerView) betterRecyclerView).A0H;
                    if (c4k7 != null && c4k7.A00) {
                        viewA0j.getLayoutParams();
                    }
                    CircularArtPickerView circularArtPickerView = jn8.A00;
                    boolean z = false;
                    circularArtPickerView.A0P = false;
                    if (viewA0j.isSelected()) {
                        InterfaceC44600KzK interfaceC44600KzK = circularArtPickerView.A0K;
                        Preconditions.checkNotNull(interfaceC44600KzK);
                        circularArtPickerView.A0Q = interfaceC44600KzK.CDW();
                        z = true;
                    }
                    if (Boolean.valueOf(z) == null || !z) {
                        return;
                    }
                    AbstractC41812Jo5.A02(betterRecyclerView, C0RG.A0u);
                }
            }
        }, handler);
        this.A0B = new InterfaceC88834Ce() { // from class: X.1wE
            public C43811wE() {
            }

            @Override // p000X.InterfaceC88834Ce
            public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
                C24750yX.A0G(motionEvent, 1);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                betterRecyclerView.A09.onTouchEvent(motionEvent);
                return false;
            }

            @Override // p000X.InterfaceC88834Ce
            public void CPg(boolean z) {
            }

            @Override // p000X.InterfaceC88834Ce
            public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
            }
        };
        this.A0C = new InterfaceC88834Ce() { // from class: X.1wF
            public C43821wF() {
            }

            @Override // p000X.InterfaceC88834Ce
            public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
                C24750yX.A0G(motionEvent, 1);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                betterRecyclerView.A0A.onTouchEvent(motionEvent);
                return false;
            }

            @Override // p000X.InterfaceC88834Ce
            public void CPg(boolean z) {
            }

            @Override // p000X.InterfaceC88834Ce
            public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
            }
        };
        this.A0L = new AbstractC88824Cd() { // from class: X.1wG
            @Override // p000X.AbstractC88824Cd
            public void A07() {
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    throw AnonymousClass001.A0T("The adapter must be notified of changes on the UI thread.");
                }
            }
        };
        this.A0K = new AbstractC88824Cd() { // from class: X.1wH
            public C43841wH() {
            }

            @Override // p000X.AbstractC88824Cd
            public void A07() {
                C43571vo c43571vo = BetterRecyclerView.A0M;
            }
        };
        this.A0I = new AbstractC89334Eq() { // from class: X.1wI
            public C43851wI() {
            }

            @Override // p000X.AbstractC89334Eq
            public void A06(RecyclerView recyclerView, int i) {
                C24750yX.A0G(recyclerView, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                if (i != betterRecyclerView.A01) {
                    betterRecyclerView.A01 = i;
                    Iterator it = betterRecyclerView.A0F.iterator();
                    if (it == null) {
                        C24750yX.A0K(it, "null cannot be cast to non-null type java.util.Iterator<androidx.recyclerview.widget.RecyclerView.OnScrollListener>");
                        throw C0RU.createAndThrow();
                    }
                    while (it.hasNext()) {
                        AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) it.next();
                        if (abstractC89334Eq != null) {
                            abstractC89334Eq.A06(recyclerView, i);
                        }
                    }
                }
            }
        };
        this.A0D = C273518x.A00(16463);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetterRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Handler handlerA09 = AnonymousClass001.A09();
        this.A0G = handlerA09;
        this.A0E = new C43771wA();
        Context context2 = getContext();
        C24750yX.A0C(context2);
        C271918d c271918d = new C271918d(context2, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A0H = fbUserSessionA06;
        this.A0J = new AbstractC872343z(fbUserSessionA06, this) { // from class: X.1wB
            public final FbUserSession A00;
            public final /* synthetic */ BetterRecyclerView A01;

            public C43781wB(FbUserSession fbUserSessionA062, BetterRecyclerView this) {
                C24750yX.A0G(fbUserSessionA062, 2);
                this.A01 = this;
                this.A00 = fbUserSessionA062;
            }

            @Override // p000X.AbstractC872343z
            public void A02() {
                BetterRecyclerView.A01(this.A01);
            }

            @Override // p000X.AbstractC872343z
            public void A04(int i2, int i22) {
                BetterRecyclerView.A01(this.A01);
            }

            @Override // p000X.AbstractC872343z
            public void A05(int i2, int i22) {
                BetterRecyclerView.A01(this.A01);
            }
        };
        this.A0F = new CopyOnWriteArrayList();
        this.A09 = new GestureDetector(context2, new GestureDetector.SimpleOnGestureListener() { // from class: X.1wC
            public C43791wC() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                int iA04;
                InterfaceC76013eM interfaceC76013eM;
                C24750yX.A0G(motionEvent, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                View viewA0j = betterRecyclerView.A0j(motionEvent.getX(), motionEvent.getY());
                C43571vo c43571vo = BetterRecyclerView.A0M;
                if (viewA0j == null || betterRecyclerView.A04 == null || (iA04 = RecyclerView.A04(viewA0j)) == -1 || (interfaceC76013eM = betterRecyclerView.A04) == null) {
                    return true;
                }
                C4K7 c4k7 = ((RecyclerView) betterRecyclerView).A0H;
                if (c4k7 != null && c4k7.A00) {
                    viewA0j.getLayoutParams();
                }
                interfaceC76013eM.CAM(viewA0j, iA04);
                return true;
            }
        }, handlerA09);
        this.A0A = new GestureDetector(context2, new GestureDetector.SimpleOnGestureListener() { // from class: X.1wD
            public C43801wD() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                JN8 jn8;
                C24750yX.A0G(motionEvent, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                View viewA0j = betterRecyclerView.A0j(motionEvent.getX(), motionEvent.getY());
                if (viewA0j != null) {
                    C43571vo c43571vo = BetterRecyclerView.A0M;
                    if (betterRecyclerView.A02 == null || RecyclerView.A04(viewA0j) == -1 || (jn8 = betterRecyclerView.A02) == null) {
                        return;
                    }
                    C4K7 c4k7 = ((RecyclerView) betterRecyclerView).A0H;
                    if (c4k7 != null && c4k7.A00) {
                        viewA0j.getLayoutParams();
                    }
                    CircularArtPickerView circularArtPickerView = jn8.A00;
                    boolean z = false;
                    circularArtPickerView.A0P = false;
                    if (viewA0j.isSelected()) {
                        InterfaceC44600KzK interfaceC44600KzK = circularArtPickerView.A0K;
                        Preconditions.checkNotNull(interfaceC44600KzK);
                        circularArtPickerView.A0Q = interfaceC44600KzK.CDW();
                        z = true;
                    }
                    if (Boolean.valueOf(z) == null || !z) {
                        return;
                    }
                    AbstractC41812Jo5.A02(betterRecyclerView, C0RG.A0u);
                }
            }
        }, handlerA09);
        this.A0B = new InterfaceC88834Ce() { // from class: X.1wE
            public C43811wE() {
            }

            @Override // p000X.InterfaceC88834Ce
            public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
                C24750yX.A0G(motionEvent, 1);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                betterRecyclerView.A09.onTouchEvent(motionEvent);
                return false;
            }

            @Override // p000X.InterfaceC88834Ce
            public void CPg(boolean z) {
            }

            @Override // p000X.InterfaceC88834Ce
            public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
            }
        };
        this.A0C = new InterfaceC88834Ce() { // from class: X.1wF
            public C43821wF() {
            }

            @Override // p000X.InterfaceC88834Ce
            public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
                C24750yX.A0G(motionEvent, 1);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                betterRecyclerView.A0A.onTouchEvent(motionEvent);
                return false;
            }

            @Override // p000X.InterfaceC88834Ce
            public void CPg(boolean z) {
            }

            @Override // p000X.InterfaceC88834Ce
            public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
            }
        };
        this.A0L = new AbstractC88824Cd() { // from class: X.1wG
            @Override // p000X.AbstractC88824Cd
            public void A07() {
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    throw AnonymousClass001.A0T("The adapter must be notified of changes on the UI thread.");
                }
            }
        };
        this.A0K = new AbstractC88824Cd() { // from class: X.1wH
            public C43841wH() {
            }

            @Override // p000X.AbstractC88824Cd
            public void A07() {
                C43571vo c43571vo = BetterRecyclerView.A0M;
            }
        };
        this.A0I = new AbstractC89334Eq() { // from class: X.1wI
            public C43851wI() {
            }

            @Override // p000X.AbstractC89334Eq
            public void A06(RecyclerView recyclerView, int i2) {
                C24750yX.A0G(recyclerView, 0);
                BetterRecyclerView betterRecyclerView = this.A00;
                C43571vo c43571vo = BetterRecyclerView.A0M;
                if (i2 != betterRecyclerView.A01) {
                    betterRecyclerView.A01 = i2;
                    Iterator it = betterRecyclerView.A0F.iterator();
                    if (it == null) {
                        C24750yX.A0K(it, "null cannot be cast to non-null type java.util.Iterator<androidx.recyclerview.widget.RecyclerView.OnScrollListener>");
                        throw C0RU.createAndThrow();
                    }
                    while (it.hasNext()) {
                        AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) it.next();
                        if (abstractC89334Eq != null) {
                            abstractC89334Eq.A06(recyclerView, i2);
                        }
                    }
                }
            }
        };
        this.A0D = C273518x.A00(16463);
        A00();
    }
}
