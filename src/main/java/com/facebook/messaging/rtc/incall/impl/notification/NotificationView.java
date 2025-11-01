package com.facebook.messaging.rtc.incall.impl.notification;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.notification.NotificationView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.A7f;
import p000X.AS9;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC175878It;
import p000X.AbstractC1932299r;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC49542Gf;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C176198Kj;
import p000X.C18N;
import p000X.C18P;
import p000X.C190738yU;
import p000X.C1918992g;
import p000X.C1919592s;
import p000X.C194939Hi;
import p000X.C197069Pz;
import p000X.C1C4;
import p000X.C1YE;
import p000X.C209299xJ;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C41681s6;
import p000X.C8J1;
import p000X.C9Ih;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22323Ajk;

/* loaded from: classes5.dex */
public final class NotificationView extends CustomFrameLayout implements InterfaceC22323Ajk {
    public float A00;
    public GestureDetector A01;
    public C41681s6 A02;
    public LithoView A03;
    public C176198Kj A04;
    public boolean A05;
    public boolean A06;
    public final Rect A07;
    public final FbUserSession A08;
    public final C273418w A09;
    public final int[] A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationView(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        this.A08 = AbstractC175878It.A01(this, "NotificationView");
        this.A09 = C273318u.A01(AbstractC93734aB.A0B(this), 66204);
        this.A0A = new int[]{0, 0};
        this.A07 = new Rect();
        A00();
    }

    private final void A00() throws Resources.NotFoundException {
        AbstractC272018e.A05(67253);
        String strA01 = C8J1.A01(this);
        FbUserSession fbUserSession = this.A08;
        Context context = getContext();
        this.A04 = new C176198Kj(context, fbUserSession, strA01);
        this.A02 = new C41681s6(context);
        final float dimension = context.getResources().getDimension(C01882._name_removed__res_0x7f190071);
        this.A00 = dimension;
        this.A01 = new GestureDetector(context, new AbstractC1932299r(this, dimension) { // from class: X.8KC
            public final float A00;
            public final NotificationView A01;

            {
                this.A01 = this;
                this.A00 = dimension;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                NotificationView notificationView = this.A01;
                if (f2 > 0.0f) {
                    NotificationView.A01(notificationView);
                    return true;
                }
                notificationView.A0U(100L);
                return true;
            }

            @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                C24750yX.A0G(motionEvent2, 1);
                if (motionEvent == null) {
                    return false;
                }
                float rawY = motionEvent.getRawY() - motionEvent2.getRawY();
                NotificationView notificationView = this.A01;
                notificationView.setTranslationY(Math.max(0.0f, Math.min(this.A00, -rawY)));
                if (notificationView.A00 == 0.0f) {
                    return true;
                }
                notificationView.setAlpha(1.0f - (notificationView.getTranslationY() / notificationView.A00));
                return true;
            }
        });
    }

    public static final void A01(NotificationView notificationView) {
        C176198Kj c176198Kj = notificationView.A04;
        if (c176198Kj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C1919592s c1919592s = c176198Kj.A01;
        if (c1919592s != null) {
            C1918992g c1918992g = c1919592s.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A05("messaging.rtc.incall.notification.feature.NotificationFeatureInterfaceSpec", "onDismiss");
            try {
                if (C1918992g.A0F(c1918992g)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.rtc.incall.notification.feature.voiceactivity.VoiceActivityImplementation", "onDismiss");
                    try {
                        try {
                            AbstractC165637oT.A0n().A04(AbstractC165627oS.A0l(c1918992g.A0E.A01).A01, "MUTE_DETECTION_NOTIFICATION_DISMISSED_BY_USER", "CALL_UI");
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        C176198Kj c176198Kj2 = notificationView.A04;
        if (c176198Kj2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c176198Kj2.A0d();
    }

    public final void A0U(long j) {
        animate().setDuration(j).alpha(1.0f).translationY(0.0f).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00df A[PHI: r6
      0x00df: PHI (r6v3 com.facebook.litho.LithoView) = (r6v2 com.facebook.litho.LithoView), (r6v5 com.facebook.litho.LithoView) binds: [B:30:0x00ca, B:32:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0138  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        boolean zIsEmpty;
        C190738yU c190738yU = (C190738yU) interfaceC21880Abz;
        C24750yX.A0G(c190738yU, 0);
        C194939Hi c194939Hi = c190738yU.A00;
        if (c194939Hi == null) {
            LithoView lithoView = this.A03;
            if (lithoView != null) {
                lithoView.setVisibility(8);
                return;
            }
            return;
        }
        C9Ih c9IhA05 = C197069Pz.A05(this.A02);
        FbUserSession fbUserSession = this.A08;
        C197069Pz c197069Pz = c9IhA05.A01;
        c197069Pz.A06 = fbUserSession;
        BitSet bitSet = c9IhA05.A02;
        bitSet.set(1);
        c197069Pz.A0C = c194939Hi.A0B;
        bitSet.set(2);
        c197069Pz.A0B = c194939Hi.A0A;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A09);
        if (migColorSchemeA0o == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c9IhA05.A01.A09 = migColorSchemeA0o;
        c9IhA05.A02.set(0);
        List list = c194939Hi.A0C;
        ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builderBuilderWithExpectedSize.add((Object) C18N.A0a(AnonymousClass001.A0h(it)));
        }
        ImmutableList immutableListA01 = C1C4.A01(builderBuilderWithExpectedSize);
        C197069Pz c197069Pz2 = c9IhA05.A01;
        c197069Pz2.A0A = immutableListA01;
        c197069Pz2.A02 = c194939Hi.A03;
        c197069Pz2.A07 = c194939Hi.A05;
        C209299xJ c209299xJ = c194939Hi.A07;
        c197069Pz2.A0D = c209299xJ != null ? c209299xJ.A01 : null;
        C176198Kj c176198Kj = this.A04;
        if (c176198Kj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c197069Pz2.A04 = new A7f(c209299xJ != null ? c209299xJ.A00 : null, c176198Kj);
        C209299xJ c209299xJ2 = c194939Hi.A08;
        c197069Pz2.A0E = c209299xJ2 != null ? c209299xJ2.A01 : null;
        c197069Pz2.A05 = new A7f(c209299xJ2 != null ? c209299xJ2.A00 : null, c176198Kj);
        c197069Pz2.A03 = new A7f(c194939Hi.A04, c176198Kj);
        c197069Pz2.A00 = c194939Hi.A00;
        c197069Pz2.A01 = c194939Hi.A01;
        c197069Pz2.A08 = c194939Hi.A06;
        c197069Pz2.A0F = c194939Hi.A0D;
        C24750yX.A0C(getContext());
        switch (c194939Hi.A09.ordinal()) {
            case 4:
            case 5:
                zIsEmpty = list.isEmpty();
                if (!zIsEmpty) {
                    c9IhA05.A2H(true);
                    AbstractC49542Gf.A03(this);
                    break;
                }
                break;
            case 6:
            case 15:
            case 55:
            case 68:
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                zIsEmpty = AbstractC165617oR.A0N(AbstractC29061Hl.A02(AbstractC175878It.A01(this, "NotificationView"), 66071)).A0C;
                if (!zIsEmpty) {
                }
                break;
        }
        LithoView lithoView2 = this.A03;
        if (lithoView2 == null) {
            A0T(C01932._name_removed__res_0x7f1e03b5);
            lithoView2 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0f92);
            this.A03 = lithoView2;
            if (lithoView2 != null) {
                ComponentTree componentTree = lithoView2.A00;
                if (componentTree == null) {
                    C41681s6 c41681s6 = this.A02;
                    AbstractC88894Cm.A03(c9IhA05.A02, c9IhA05.A03);
                    c9IhA05.A0D();
                    AbstractC165627oS.A1J(ComponentTree.A01(c9IhA05.A01, c41681s6), lithoView2, false);
                } else {
                    AbstractC88894Cm.A03(c9IhA05.A02, c9IhA05.A03);
                    c9IhA05.A0D();
                    componentTree.A0L(c9IhA05.A01);
                }
            }
        }
        LithoView lithoView3 = this.A03;
        if (lithoView3 != null) {
            lithoView3.setVisibility(0);
        }
        this.A06 = c190738yU.A01;
        postDelayed(new AS9(this, c194939Hi), 100L);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(1792205576);
        super.onAttachedToWindow();
        C176198Kj c176198Kj = this.A04;
        if (c176198Kj != null) {
            c176198Kj.A0Z(this);
            C0DX.A0C(1607299493, iA06);
        } else {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(931073712, iA06);
            throw illegalStateExceptionA0O;
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1540986263);
        C176198Kj c176198Kj = this.A04;
        if (c176198Kj == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(2038987535, iA06);
            throw illegalStateExceptionA0O;
        }
        c176198Kj.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(506921080, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        LithoView lithoView;
        C24750yX.A0G(motionEvent, 0);
        if (!this.A06) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        ViewParent parent = getParent();
        if (parent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                parent.requestDisallowInterceptTouchEvent(true);
            } else if (actionMasked == 1 || actionMasked == 3) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 && (lithoView = this.A03) != null) {
            int[] iArr = this.A0A;
            lithoView.getLocationOnScreen(iArr);
            Rect rect = this.A07;
            int i = iArr[0];
            rect.set(i, iArr[1], lithoView.getWidth() + i, iArr[1] + lithoView.getHeight());
            if (rect.contains(Math.round(motionEvent.getRawX()), Math.round(motionEvent.getRawY()))) {
                C176198Kj c176198Kj = this.A04;
                if (c176198Kj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c176198Kj.A03 = false;
                Future future = c176198Kj.A02;
                if (future != null) {
                    future.cancel(false);
                }
                this.A05 = true;
            }
        }
        GestureDetector gestureDetector = this.A01;
        if (gestureDetector != null) {
            z = gestureDetector.onTouchEvent(motionEvent);
        }
        if (actionMasked2 == 1 || actionMasked2 == 3) {
            if (this.A05 && !z) {
                if (getTranslationY() >= this.A00 / 4.0f) {
                    A01(this);
                } else {
                    A0U(100L);
                }
            }
            if (this.A05) {
                C176198Kj c176198Kj2 = this.A04;
                if (c176198Kj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C194939Hi c194939Hi = c176198Kj2.A00;
                if (c194939Hi != null) {
                    C176198Kj.A00(c176198Kj2, c194939Hi);
                }
                this.A05 = false;
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A08 = AbstractC175878It.A01(this, "NotificationView");
        Context context2 = getContext();
        C24750yX.A0C(context2);
        this.A09 = C273318u.A01(context2, 66204);
        this.A0A = new int[]{0, 0};
        this.A07 = new Rect();
        A00();
    }
}
