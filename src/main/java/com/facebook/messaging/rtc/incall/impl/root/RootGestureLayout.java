package com.facebook.messaging.rtc.incall.impl.root;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import com.facebook.messaging.rtc.incall.impl.root.RootGestureLayout;
import com.facebook.widget.CustomFrameLayout;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p000X.AbstractC1932299r;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0B7;
import p000X.C0DX;
import p000X.C176058Ju;
import p000X.C176068Jv;
import p000X.C18N;
import p000X.C190598yG;
import p000X.C1916991l;
import p000X.C19p;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.HW0;
import p000X.InterfaceC22268Aio;
import p000X.InterfaceC90234Iy;

/* loaded from: classes5.dex */
public final class RootGestureLayout extends CustomFrameLayout {
    public boolean A00;
    public int A01;
    public final int A02;
    public final C273418w A03;
    public final GestureDetector A04;
    public final GestureDetector A05;
    public final C0B7 A06;
    public final FbUserSession A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootGestureLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        Context contextA0B = AbstractC93734aB.A0B(this);
        this.A03 = C27791Ba.A00(contextA0B, 67472);
        this.A02 = ViewConfiguration.get(contextA0B).getScaledPagingTouchSlop();
        C271918d c271918d = new C271918d(contextA0B, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A07 = fbUserSessionA06;
        this.A04 = new GestureDetector(contextA0B, new AbstractC1932299r(fbUserSessionA06, this) { // from class: X.8Gk
            public boolean A00;
            public final FbUserSession A01;
            public final /* synthetic */ RootGestureLayout A02;

            {
                C24750yX.A0G(fbUserSessionA06, 2);
                this.A02 = this;
                this.A01 = fbUserSessionA06;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                this.A00 = false;
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
            @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                int i;
                C24750yX.A0G(motionEvent2, 1);
                if (!this.A00 && motionEvent != null) {
                    float fA01 = AbstractC165607oQ.A01(motionEvent.getRawX(), motionEvent2.getRawX());
                    float fA012 = AbstractC165607oQ.A01(motionEvent.getRawY(), motionEvent2.getRawY());
                    if (fA012 > fA01) {
                        RootGestureLayout rootGestureLayout = this.A02;
                        if (fA012 > rootGestureLayout.A02) {
                            this.A00 = true;
                            i = 4;
                            if (motionEvent.getRawY() < motionEvent2.getRawY()) {
                                i = 3;
                            }
                        } else if (fA01 > fA012) {
                            rootGestureLayout = this.A02;
                            if (fA01 > rootGestureLayout.A02) {
                                this.A00 = true;
                                i = 1;
                                if (motionEvent.getRawX() < motionEvent2.getRawX()) {
                                    i = 2;
                                }
                            }
                        }
                        C78353kW c78353kW = C78343kV.A03;
                        c78353kW.A05("RootGestureLayout", "Detected drag direction: %s", AnonymousClass001.A1Z(i));
                        C190598yG c190598yG = (C190598yG) C273418w.A0D(rootGestureLayout.A03);
                        c78353kW.A05("RootGestureBroadcasterImpl", "Detected drag gesture, direction: %s", Integer.valueOf(i));
                        c190598yG.A01 = true;
                        Iterator itA0z = C18N.A0z(c190598yG.A04);
                        while (itA0z.hasNext()) {
                            c190598yG.A03.contains(((C1916991l) C18N.A0o(itA0z)).A02);
                        }
                        c190598yG.A01 = false;
                        C190598yG.A00(c190598yG);
                        C190598yG.A01(c190598yG);
                    }
                }
                return false;
            }
        });
        this.A05 = new GestureDetector(contextA0B, new GestureDetector.SimpleOnGestureListener() { // from class: X.8Gl
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                RootGestureLayout rootGestureLayout = this.A00;
                if (!((C190598yG) C273418w.A0D(rootGestureLayout.A03)).A04()) {
                    return false;
                }
                rootGestureLayout.playSoundEffect(0);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                RootGestureLayout rootGestureLayout = this.A00;
                if (!((C190598yG) C273418w.A0D(rootGestureLayout.A03)).A05()) {
                    return false;
                }
                rootGestureLayout.playSoundEffect(0);
                return true;
            }
        });
        this.A06 = new C0B7();
        this.A00 = true;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A06;
        return c0b7.A01 | c0b7.A00;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        if (this.A00) {
            return ((C190598yG) this.A03.A00.get()).A06(motionEvent) || (this.A00 && this.A04.onTouchEvent(motionEvent));
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        if (i4 > 0) {
            this.A01 = 0;
            return;
        }
        int iAbs = this.A01 + Math.abs(i4);
        this.A01 = iAbs;
        if (iAbs > this.A02) {
            this.A00 = true;
            requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        C24750yX.A0I(view, view2);
        this.A06.A01 = i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        C24750yX.A0G(view2, 1);
        if (!(view2 instanceof RecyclerView)) {
            return false;
        }
        this.A00 = false;
        this.A01 = 0;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        C24750yX.A0G(view, 0);
        this.A00 = true;
        this.A06.A01 = 0;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        View view;
        View view2;
        HW0 hw0;
        int iA05 = C0DX.A05(938919651);
        C24750yX.A0G(motionEvent, 0);
        C190598yG c190598yG = (C190598yG) C273418w.A0D(this.A03);
        c190598yG.A01 = true;
        Iterator itA0z = C18N.A0z(c190598yG.A04);
        while (true) {
            if (!itA0z.hasNext()) {
                z = false;
                break;
            }
            InterfaceC22268Aio interfaceC22268Aio = ((C1916991l) C18N.A0o(itA0z)).A02;
            AbstractC93754aD.A14(c190598yG.A02);
            if (!c190598yG.A03.contains(interfaceC22268Aio) && (interfaceC22268Aio instanceof C176068Jv)) {
                DrawerBehavior drawerBehavior = ((C176068Jv) interfaceC22268Aio).A00;
                WeakReference weakReference = drawerBehavior.A08;
                Object parent = null;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                    if (view != null) {
                        parent = view.getParent();
                    }
                } else {
                    view = null;
                }
                if ((parent instanceof CoordinatorLayout) && (view2 = (View) parent) != null) {
                    C176058Ju c176058Ju = drawerBehavior.A0N;
                    view2.getLocationInWindow(new int[2]);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setLocation(motionEvent.getX() - r11[0], motionEvent.getY() - r11[1]);
                    if (c176058Ju.A00(view, motionEventObtain) && (hw0 = drawerBehavior.A07) != null && hw0.A03 != 0) {
                        z = true;
                        break;
                    }
                }
            }
        }
        c190598yG.A01 = false;
        C190598yG.A00(c190598yG);
        C190598yG.A01(c190598yG);
        if (z) {
            i = -1193887970;
        } else {
            this.A05.onTouchEvent(motionEvent);
            this.A04.onTouchEvent(motionEvent);
            i = 1254500417;
        }
        C0DX.A0B(i, iA05);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootGestureLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Context contextA0B = AbstractC93734aB.A0B(this);
        this.A03 = C27791Ba.A00(contextA0B, 67472);
        this.A02 = ViewConfiguration.get(contextA0B).getScaledPagingTouchSlop();
        C271918d c271918d = new C271918d(contextA0B, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A07 = fbUserSessionA06;
        this.A04 = new GestureDetector(contextA0B, new AbstractC1932299r(fbUserSessionA06, this) { // from class: X.8Gk
            public boolean A00;
            public final FbUserSession A01;
            public final /* synthetic */ RootGestureLayout A02;

            {
                C24750yX.A0G(fbUserSessionA06, 2);
                this.A02 = this;
                this.A01 = fbUserSessionA06;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                this.A00 = false;
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
            @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                int i2;
                C24750yX.A0G(motionEvent2, 1);
                if (!this.A00 && motionEvent != null) {
                    float fA01 = AbstractC165607oQ.A01(motionEvent.getRawX(), motionEvent2.getRawX());
                    float fA012 = AbstractC165607oQ.A01(motionEvent.getRawY(), motionEvent2.getRawY());
                    if (fA012 > fA01) {
                        RootGestureLayout rootGestureLayout = this.A02;
                        if (fA012 > rootGestureLayout.A02) {
                            this.A00 = true;
                            i2 = 4;
                            if (motionEvent.getRawY() < motionEvent2.getRawY()) {
                                i2 = 3;
                            }
                        } else if (fA01 > fA012) {
                            rootGestureLayout = this.A02;
                            if (fA01 > rootGestureLayout.A02) {
                                this.A00 = true;
                                i2 = 1;
                                if (motionEvent.getRawX() < motionEvent2.getRawX()) {
                                    i2 = 2;
                                }
                            }
                        }
                        C78353kW c78353kW = C78343kV.A03;
                        c78353kW.A05("RootGestureLayout", "Detected drag direction: %s", AnonymousClass001.A1Z(i2));
                        C190598yG c190598yG = (C190598yG) C273418w.A0D(rootGestureLayout.A03);
                        c78353kW.A05("RootGestureBroadcasterImpl", "Detected drag gesture, direction: %s", Integer.valueOf(i2));
                        c190598yG.A01 = true;
                        Iterator itA0z = C18N.A0z(c190598yG.A04);
                        while (itA0z.hasNext()) {
                            c190598yG.A03.contains(((C1916991l) C18N.A0o(itA0z)).A02);
                        }
                        c190598yG.A01 = false;
                        C190598yG.A00(c190598yG);
                        C190598yG.A01(c190598yG);
                    }
                }
                return false;
            }
        });
        this.A05 = new GestureDetector(contextA0B, new GestureDetector.SimpleOnGestureListener() { // from class: X.8Gl
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                RootGestureLayout rootGestureLayout = this.A00;
                if (!((C190598yG) C273418w.A0D(rootGestureLayout.A03)).A04()) {
                    return false;
                }
                rootGestureLayout.playSoundEffect(0);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                RootGestureLayout rootGestureLayout = this.A00;
                if (!((C190598yG) C273418w.A0D(rootGestureLayout.A03)).A05()) {
                    return false;
                }
                rootGestureLayout.playSoundEffect(0);
                return true;
            }
        });
        this.A06 = new C0B7();
        this.A00 = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        Context context2 = getContext();
        C24750yX.A0C(context2);
        this.A03 = C27791Ba.A00(context2, 67472);
        this.A02 = ViewConfiguration.get(context2).getScaledPagingTouchSlop();
        C271918d c271918d = new C271918d(context2, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A07 = fbUserSessionA06;
        this.A04 = new GestureDetector(context2, new AbstractC1932299r(fbUserSessionA06, this) { // from class: X.8Gk
            public boolean A00;
            public final FbUserSession A01;
            public final /* synthetic */ RootGestureLayout A02;

            {
                C24750yX.A0G(fbUserSessionA06, 2);
                this.A02 = this;
                this.A01 = fbUserSessionA06;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                this.A00 = false;
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
            @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                int i2;
                C24750yX.A0G(motionEvent2, 1);
                if (!this.A00 && motionEvent != null) {
                    float fA01 = AbstractC165607oQ.A01(motionEvent.getRawX(), motionEvent2.getRawX());
                    float fA012 = AbstractC165607oQ.A01(motionEvent.getRawY(), motionEvent2.getRawY());
                    if (fA012 > fA01) {
                        RootGestureLayout rootGestureLayout = this.A02;
                        if (fA012 > rootGestureLayout.A02) {
                            this.A00 = true;
                            i2 = 4;
                            if (motionEvent.getRawY() < motionEvent2.getRawY()) {
                                i2 = 3;
                            }
                        } else if (fA01 > fA012) {
                            rootGestureLayout = this.A02;
                            if (fA01 > rootGestureLayout.A02) {
                                this.A00 = true;
                                i2 = 1;
                                if (motionEvent.getRawX() < motionEvent2.getRawX()) {
                                    i2 = 2;
                                }
                            }
                        }
                        C78353kW c78353kW = C78343kV.A03;
                        c78353kW.A05("RootGestureLayout", "Detected drag direction: %s", AnonymousClass001.A1Z(i2));
                        C190598yG c190598yG = (C190598yG) C273418w.A0D(rootGestureLayout.A03);
                        c78353kW.A05("RootGestureBroadcasterImpl", "Detected drag gesture, direction: %s", Integer.valueOf(i2));
                        c190598yG.A01 = true;
                        Iterator itA0z = C18N.A0z(c190598yG.A04);
                        while (itA0z.hasNext()) {
                            c190598yG.A03.contains(((C1916991l) C18N.A0o(itA0z)).A02);
                        }
                        c190598yG.A01 = false;
                        C190598yG.A00(c190598yG);
                        C190598yG.A01(c190598yG);
                    }
                }
                return false;
            }
        });
        this.A05 = new GestureDetector(context2, new GestureDetector.SimpleOnGestureListener() { // from class: X.8Gl
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                RootGestureLayout rootGestureLayout = this.A00;
                if (!((C190598yG) C273418w.A0D(rootGestureLayout.A03)).A04()) {
                    return false;
                }
                rootGestureLayout.playSoundEffect(0);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                RootGestureLayout rootGestureLayout = this.A00;
                if (!((C190598yG) C273418w.A0D(rootGestureLayout.A03)).A05()) {
                    return false;
                }
                rootGestureLayout.playSoundEffect(0);
                return true;
            }
        });
        this.A06 = new C0B7();
        this.A00 = true;
    }
}
