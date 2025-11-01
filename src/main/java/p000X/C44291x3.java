package p000X;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.widget.recyclerview.BetterLinearLayoutManager;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.1x3 */
/* loaded from: classes2.dex */
public final class C44291x3 implements C4A9, C4IK, InterfaceC90524Kj {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public RecyclerView A08;
    public C89744Gn A09;
    public C44301x5 A0A;
    public C168737ul A0B;
    public C52222Tb A0C;
    public String A0D;
    public boolean A0F;
    public boolean A0G;
    public int A0H;
    public int A0I;
    public Integer A0J;
    public boolean A0K;
    public final float A0L;
    public final C4K7 A0P;
    public final C41681s6 A0Q;
    public final AbstractC52182Sx A0R;
    public final AnonymousClass476 A0T;
    public final C44351xD A0V;
    public final C44241wy A0W;
    public final InterfaceC44401xI A0X;
    public final C44391xH A0Y;
    public final C1xM A0Z;
    public final Runnable A0b;
    public final List A0h;
    public final boolean A0m;
    public final boolean A0n;
    public final boolean A0o;
    public final boolean A0p;
    public final boolean A0q;
    public final boolean A0r;
    public final boolean A0s;
    public final boolean A0t;
    public final boolean[] A0u;
    public final boolean[] A0v;
    public final int A0w;
    public final int A0x;
    public final int A0y;
    public final InterfaceC78153k7 A0z;
    public final AnonymousClass050 A10;
    public final InterfaceC78173k9 A11;
    public final C3kA A12;
    public final C44281x2 A13;
    public final C44Y A15;
    public final InterfaceC874245b A16;
    public final Runnable A17;
    public final boolean A1A;
    public final boolean A1B;
    public volatile C44301x5 A1C;
    public volatile boolean A1D;
    public static final C1x4 A1H = new C1x4();
    public static final C44301x5 A1I = new C44301x5();
    public static final Rect A1F = new Rect();
    public static final Rect A1G = new Rect();
    public static final int A1E = AbstractC44311x6.A00;
    public final List A0g = new ArrayList();
    public final List A0i = new ArrayList();
    public final Handler A0M = new Handler(Looper.getMainLooper());
    public final AtomicBoolean A0j = new AtomicBoolean(false);
    public final AtomicBoolean A19 = new AtomicBoolean(false);
    public final AtomicLong A0l = new AtomicLong(-1);
    public final Deque A0e = new ArrayDeque();
    public final AtomicBoolean A0k = new AtomicBoolean(false);
    public final AtomicBoolean A18 = new AtomicBoolean(false);
    public final Deque A0f = new ArrayDeque();
    public final Runnable A0d = new Runnable() { // from class: X.1x7
        public static final String __redex_internal_original_name = "RecyclerBinder$remeasureRunnable$1";

        public C1x7() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C44291x3 c44291x3 = this.A00;
            int i = C44291x3.A1E;
            C89744Gn c89744Gn = c44291x3.A09;
            if (c89744Gn != null) {
                c89744Gn.A00(new C3DV());
            }
        }
    };
    public Deque A0E = new ArrayDeque();
    public final Object A0a = new Object();
    public final Runnable A0c = new Runnable() { // from class: X.1x8
        public static final String __redex_internal_original_name = "RecyclerBinder$releaseTreeRunnable$1";

        public C1x8() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C44291x3 c44291x3 = this.A00;
            synchronized (c44291x3.A0a) {
                c44291x3.A0G = false;
                if (c44291x3.A0E.isEmpty()) {
                    return;
                }
                Iterator it = c44291x3.A0E.iterator();
                C24750yX.A0C(it);
                c44291x3.A0E = new ArrayDeque();
                while (it.hasNext()) {
                    C51612Qg c51612Qg = (C51612Qg) it.next();
                    ComponentTree componentTreeA01 = c51612Qg.A01();
                    if (C1x4.A03(c51612Qg) && componentTreeA01 != null && componentTreeA01.A07 == null) {
                        c51612Qg.A03();
                    }
                }
            }
        }
    };
    public final C4HW A0U = new C4HW() { // from class: X.1x9
        public C1x9() {
        }

        @Override // p000X.C4HW
        public final void Chv(int i) {
            C44291x3.A0J(this.A00);
        }
    };
    public final ViewTreeObserver.OnPreDrawListener A0O = new ViewTreeObserver.OnPreDrawListener() { // from class: X.1xA
        public ViewTreeObserverOnPreDrawListenerC44321xA() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            C44291x3.A0J(this.A00);
            return true;
        }
    };
    public final View.OnAttachStateChangeListener A0N = new C3N5(this, 1);
    public final C44331xB A14 = new C44331xB(this);
    public final C48Z A0S = new C48Z() { // from class: X.1xC
        public C44341xC() {
        }

        @Override // p000X.C48Z
        public void A01(long j) {
            C44291x3.A0M(this.A00, 0);
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:105:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C44291x3(C44121wm c44121wm) {
        boolean z;
        boolean z2;
        boolean z3;
        int i = A1E;
        this.A06 = i;
        this.A05 = i;
        this.A01 = -1;
        this.A02 = -1;
        this.A04 = -1;
        this.A0I = Integer.MAX_VALUE;
        this.A0H = Integer.MIN_VALUE;
        this.A0D = "";
        this.A0u = new boolean[1];
        this.A0v = new boolean[1];
        this.A15 = new C62362s6(this, 1);
        C41681s6 c41681s6 = c44121wm.A00;
        this.A0Q = c41681s6;
        this.A0z = c44121wm.A02;
        C44241wy c44241wy = c44121wm.A05;
        if (c44241wy == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0W = c44241wy;
        C44281x2 c44281x2 = c44121wm.A04;
        if (c44281x2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A13 = c44281x2;
        AnonymousClass050 anonymousClass050 = c44241wy.A04;
        if (anonymousClass050 == null) {
            if (c41681s6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            anonymousClass050 = c41681s6.A03.A01;
        }
        int i2 = AnonymousClass050.DEFAULT_BACKGROUND_THREAD_PRIORITY;
        C07550Bi c07550BiA00 = AnonymousClass051.A00(anonymousClass050);
        if (c41681s6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c41681s6.A03.A01.A0O) {
            z = anonymousClass050.A0O;
        }
        c07550BiA00.A0F = z;
        AnonymousClass050 anonymousClass050A00 = c07550BiA00.A00();
        this.A10 = anonymousClass050A00;
        Boolean bool = c44241wy.A08;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : anonymousClass050A00.A0Y;
        boolean z4 = c44241wy.A0B;
        if (!z4) {
            z2 = zBooleanValue;
        }
        this.A0m = z2;
        this.A0V = new C44351xD(this);
        List list = c44121wm.A07;
        this.A0h = list == null ? new ArrayList() : list;
        this.A0P = new C4K7() { // from class: X.1xE
            public C44361xE() {
                int i3 = C44291x3.A1E;
                A0D(this.A00.A0V.A00.A0m);
            }

            @Override // p000X.C4K7
            public /* bridge */ /* synthetic */ void A0F(C44C c44c) {
                LithoView lithoView;
                AbstractC90304Jh abstractC90304Jh = (AbstractC90304Jh) c44c;
                C24750yX.A0G(abstractC90304Jh, 0);
                boolean zBc3 = ComponentsSystrace.A00.Bc3();
                if (zBc3) {
                    ComponentsSystrace.A01("RecyclerBinder.InternalAdapter#onViewRecycledInternal");
                }
                C51852Rm c51852Rm = (C51852Rm) abstractC90304Jh;
                boolean z5 = c51852Rm.A01;
                if (z5) {
                    View view = c51852Rm.A0I;
                    if (view == null) {
                        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.litho.LithoView");
                        throw C0RU.createAndThrow();
                    }
                    lithoView = (LithoView) view;
                } else {
                    lithoView = null;
                }
                if (lithoView != null) {
                    int i3 = C44291x3.A1E;
                    lithoView.A0m();
                    lithoView.A13(null);
                    lithoView.A02 = null;
                } else if ((abstractC90304Jh instanceof C51852Rm) && !z5) {
                    if (c51852Rm.A00 != null) {
                        C24750yX.A0B(abstractC90304Jh.A0I);
                    }
                    c51852Rm.A00 = null;
                }
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:95:0x0021  */
            @Override // p000X.C4K7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i3) {
                boolean z5;
                final LithoView lithoView;
                int size;
                int size2;
                int i4;
                int i5;
                final AbstractC90304Jh abstractC90304Jh = (AbstractC90304Jh) c44c;
                C24750yX.A0G(abstractC90304Jh, 0);
                final C44291x3 c44291x3 = this.A00;
                int i6 = C44291x3.A1E;
                AbstractC52182Sx abstractC52182Sx = c44291x3.A0R;
                if (AbstractC45221yi.A00(abstractC52182Sx)) {
                    z5 = c44291x3.A0D.length() != 0;
                }
                int size3 = i3;
                if (c44291x3.A0p) {
                    size3 = i3 % c44291x3.A0g.size();
                }
                C51612Qg c51612Qg = (C51612Qg) c44291x3.A0g.get(size3);
                C4Ln c4LnA02 = c51612Qg.A02();
                if (!c4LnA02.Cq6()) {
                    if (abstractC90304Jh instanceof C51852Rm) {
                        C51852Rm c51852Rm = (C51852Rm) abstractC90304Jh;
                        if (c51852Rm.A01) {
                            return;
                        }
                        C3CP c3cpBNv = c4LnA02.BNv();
                        C24750yX.A0K(c3cpBNv, "null cannot be cast to non-null type com.facebook.litho.viewcompat.ViewBinder<android.view.View>");
                        c51852Rm.A00 = c3cpBNv;
                        View view = abstractC90304Jh.A0I;
                        C24750yX.A0B(view);
                        c3cpBNv.A01(view);
                        return;
                    }
                    return;
                }
                C51852Rm c51852Rm2 = (C51852Rm) abstractC90304Jh;
                if (c51852Rm2.A01) {
                    View view2 = c51852Rm2.A0I;
                    if (view2 == null) {
                        C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.litho.LithoView");
                        throw C0RU.createAndThrow();
                    }
                    lithoView = (LithoView) view2;
                } else {
                    lithoView = null;
                }
                int iA02 = C44291x3.A02(c44291x3.A0A, c51612Qg, c44291x3, c44291x3.A06);
                int iA01 = C44291x3.A01(c44291x3.A0A, c51612Qg, c44291x3, c44291x3.A05);
                if (!c51612Qg.A09(iA02, iA01)) {
                    if (AnonymousClass050.computeRangeOnSyncLayout && (i4 = c44291x3.A01) != -1 && (i5 = c44291x3.A02) != -1) {
                        int i7 = i5 - i4;
                        if (i3 > i5) {
                            C44291x3.A0P(c44291x3, InterfaceC44401xI.A02, i3, i7 + i3);
                        } else if (i3 < i4) {
                            C44291x3.A0P(c44291x3, InterfaceC44401xI.A01, i3 - i7, i3);
                        }
                    }
                    C44301x5 c44301x5 = new C44301x5();
                    C41681s6 c41681s62 = c44291x3.A0Q;
                    if (c41681s62 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c51612Qg.A06(c41681s62, iA02, iA01, c44301x5);
                }
                boolean z6 = c44291x3.A0T.BCD() == 1;
                if (View.MeasureSpec.getMode(iA02) == 1073741824) {
                    size = View.MeasureSpec.getSize(iA02);
                } else {
                    size = -2;
                    if (z6) {
                        size = -1;
                    }
                }
                if (View.MeasureSpec.getMode(iA01) == 1073741824) {
                    size2 = View.MeasureSpec.getSize(iA01);
                } else {
                    size2 = -1;
                    if (z6) {
                        size2 = -2;
                    }
                }
                C2Rn c2Rn = new C2Rn(size, size2, iA02, iA01, c4LnA02.BXt());
                if (lithoView != null) {
                    lithoView.setLayoutParams(c2Rn);
                    lithoView.A13(c51612Qg.A01());
                }
                if (c51612Qg.A02().B9Z() != null && c51612Qg.A0F.get() == 0 && lithoView != null) {
                    lithoView.A03 = new InterfaceC75733dX() { // from class: X.7xe
                        @Override // p000X.InterfaceC75733dX
                        public final void CLO() {
                            C44291x3 c44291x32 = c44291x3;
                            int i8 = C44291x3.A1E;
                            if (c44291x32.A08 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            int iA04 = RecyclerView.A04(abstractC90304Jh.A0I);
                            if (iA04 != -1) {
                                final long jUptimeMillis = SystemClock.uptimeMillis();
                                C51612Qg c51612Qg2 = (C51612Qg) c44291x32.A0g.get(iA04);
                                final C89744Gn c89744GnB9Z = c51612Qg2.A02().B9Z();
                                if (c89744GnB9Z != null) {
                                    AtomicInteger atomicInteger = c51612Qg2.A0F;
                                    if (atomicInteger.get() == 0) {
                                        RecyclerView recyclerView = c44291x32.A08;
                                        if (recyclerView == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        final Integer num = C0RG.A00;
                                        recyclerView.postOnAnimation(new Runnable(c89744GnB9Z, num, jUptimeMillis) { // from class: X.7yO
                                            public static final String __redex_internal_original_name = "RecyclerBinder$RenderCompleteRunnable";
                                            public final long A00;
                                            public final C89744Gn A01;
                                            public final Integer A02;

                                            {
                                                C24750yX.A0G(num, 2);
                                                this.A01 = c89744GnB9Z;
                                                this.A02 = num;
                                                this.A00 = jUptimeMillis;
                                            }

                                            @Override // java.lang.Runnable
                                            public void run() {
                                                int i9 = C44291x3.A1E;
                                                C89744Gn c89744Gn = this.A01;
                                                Integer num2 = this.A02;
                                                long j = this.A00;
                                                AbstractC42311tU.A00();
                                                C171697zp c171697zp = new C171697zp();
                                                c171697zp.A01 = num2;
                                                c171697zp.A00 = j;
                                                c89744Gn.A00(c171697zp);
                                            }
                                        });
                                        atomicInteger.set(2);
                                    }
                                }
                                lithoView.A03 = null;
                            }
                        }
                    };
                }
                if (z5) {
                    if (lithoView != null) {
                        lithoView.A14(abstractC52182Sx, c44291x3.A0D, c44291x3.A0u, c44291x3.A0v, AnonymousClass001.A1P(i3, getItemCount()), z6);
                    }
                } else if (lithoView != null) {
                    lithoView.A02 = null;
                }
                synchronized (c51612Qg) {
                }
                if (c44291x3.A0s) {
                    ComponentTree componentTreeA01 = c51612Qg.A01();
                    if (componentTreeA01 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Rect rect = C44291x3.A1G;
                    LithoView lithoView2 = componentTreeA01.A07;
                    if (lithoView2 != null) {
                        lithoView2.A0p(rect, false);
                    }
                }
            }

            @Override // p000X.C4K7
            public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i3) {
                View lithoView;
                C24750yX.A0G(viewGroup, 0);
                C44291x3 c44291x3 = this.A00;
                InterfaceC51822Ri interfaceC51822Ri = (InterfaceC51822Ri) c44291x3.A0Y.A01.get(i3);
                if (interfaceC51822Ri == null) {
                    C44291x3 c44291x32 = c44291x3.A0V.A00;
                    InterfaceC78163k8 interfaceC78163k8 = c44291x32.A0W.A06;
                    if (interfaceC78163k8 == null) {
                        lithoView = new LithoView(c44291x32.A0Q, (AttributeSet) null);
                    } else {
                        if (c44291x32.A0Q == null) {
                            throw AnonymousClass001.A0O();
                        }
                        lithoView = interfaceC78163k8.AKr();
                    }
                    return new C51852Rm(lithoView, true);
                }
                C41681s6 c41681s62 = c44291x3.A0Q;
                if (c41681s62 == null) {
                    throw AnonymousClass001.A0O();
                }
                try {
                    return new C51852Rm(interfaceC51822Ri.AMD(C41681s6.A00(c41681s62)), false);
                } catch (IllegalArgumentException e) {
                    Class<?> cls = interfaceC51822Ri.getClass();
                    C24750yX.A0G(cls, 0);
                    Class<?> enclosingClass = cls.getEnclosingClass();
                    throw new IllegalArgumentException(AbstractC10760Rg.A0Z("createView() may not return null from :", enclosingClass == null ? cls.getCanonicalName() : enclosingClass.getCanonicalName()), e);
                }
            }

            @Override // p000X.C4K7
            public int getItemCount() {
                C44291x3 c44291x3 = this.A00;
                int i3 = C44291x3.A1E;
                int size = c44291x3.A0g.size();
                if (!c44291x3.A0p || size <= 0) {
                    return size;
                }
                return Integer.MAX_VALUE;
            }

            @Override // p000X.C4K7
            public long getItemId(int i3) {
                C44291x3 c44291x3 = this.A00;
                int i4 = C44291x3.A1E;
                if (c44291x3.A0m) {
                    return ((C51612Qg) c44291x3.A0V.A00.A0g.get(i3)).A0D;
                }
                return -1L;
            }

            @Override // p000X.C4K7
            public int getItemViewType(int i3) {
                C44291x3 c44291x3 = this.A00;
                List list2 = c44291x3.A0g;
                if (c44291x3.A0p) {
                    i3 %= list2.size();
                }
                C4Ln c4LnA02 = ((C51612Qg) list2.get(i3)).A02();
                if (c4LnA02.Cq6()) {
                    return 0;
                }
                return c4LnA02.BO2();
            }
        };
        this.A0b = new Runnable() { // from class: X.1xG
            public static final String __redex_internal_original_name = "RecyclerBinder$1";

            public RunnableC44381xG() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0P.A07();
            }
        };
        this.A0L = c44241wy.A00;
        AnonymousClass476 anonymousClass476 = c44121wm.A03;
        if (anonymousClass476 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0T = anonymousClass476;
        this.A11 = c44241wy.A05;
        this.A1B = c44241wy.A0C;
        this.A0s = c44241wy.A0D;
        this.A0w = c44241wy.A01;
        this.A0x = c44241wy.A02;
        this.A0Y = new C44391xH();
        this.A0p = z4;
        if (anonymousClass476.BCD() == 0) {
            z3 = c44241wy.A07 == EnumC44251wz.A02;
        }
        this.A1A = z3;
        this.A12 = !z3 ? null : new C3kA(this);
        this.A0r = c44241wy.A0E;
        this.A0q = c44241wy.A07 != EnumC44251wz.A04;
        AbstractC882949k abstractC882949kAvr = anonymousClass476.Avr();
        boolean z5 = abstractC882949kAvr instanceof LinearLayoutManager ? ((LinearLayoutManager) abstractC882949kAvr).mStackFromEnd : false;
        this.A0t = z5;
        this.A0X = z5 ? InterfaceC44401xI.A01 : InterfaceC44401xI.A02;
        int i3 = this.A01;
        int i4 = this.A02;
        AnonymousClass476 anonymousClass4762 = c44121wm.A03;
        if (anonymousClass4762 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0Z = new C1xM(anonymousClass4762, i3, i4);
        this.A17 = new Runnable() { // from class: X.1xP
            public static final String __redex_internal_original_name = "RecyclerBinder$3";

            public RunnableC44461xP() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C44291x3 c44291x3 = this.A00;
                int i5 = C44291x3.A1E;
                RecyclerView recyclerView = c44291x3.A08;
                if (recyclerView == null || !recyclerView.A1P()) {
                    C1xM c1xM = c44291x3.A0Z;
                    if (c1xM.A04()) {
                        c1xM.A00(1);
                    }
                } else if (recyclerView.A0Z && recyclerView.getVisibility() != 8) {
                    int i6 = c44291x3.A07;
                    if (i6 < 3) {
                        c44291x3.A07 = i6 + 1;
                        recyclerView.postOnAnimation(this);
                        return;
                    }
                    c44291x3.A07 = 0;
                    C1xM c1xM2 = c44291x3.A0Z;
                    if (c1xM2.A04()) {
                        c1xM2.A00(1);
                        return;
                    }
                    return;
                }
                c44291x3.A07 = 0;
            }
        };
        Integer num = c44241wy.A09;
        if (num != null) {
            this.A04 = num.intValue();
            this.A0o = true;
        } else {
            this.A0o = false;
        }
        this.A0n = c44241wy.A0A;
        this.A0R = c44121wm.A01;
        this.A0y = c44241wy.A03;
        this.A16 = c44121wm.A06;
    }

    @NeverInline
    public static final int A00(RecyclerView recyclerView, C44291x3 c44291x3, int i) {
        View childAt = recyclerView.getChildAt(0);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (childAt == null || abstractC882949k == null) {
            return i;
        }
        int size = c44291x3.A0g.size();
        int iA04 = AbstractC882949k.A04(childAt);
        return iA04 + (((i - (iA04 % size)) + size) % size);
    }

    public static final int A01(C44301x5 c44301x5, C51612Qg c51612Qg, C44291x3 c44291x3, int i) {
        boolean z = c44291x3.A1A;
        boolean zA0R = c44291x3.A0R();
        if (z) {
            if (zA0R) {
                double dB4T = c51612Qg.A02().B4T();
                if (0.0d <= dB4T && dB4T <= 100.0d) {
                    if (c44301x5 == null) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                }
            }
            return 0;
        }
        if (!zA0R) {
            return c44291x3.A0T.AeU(c51612Qg.A02(), i);
        }
        double dB4T2 = c51612Qg.A02().B4T();
        if (0.0d > dB4T2 || dB4T2 > 100.0d) {
            return c44291x3.A0T.AeU(c51612Qg.A02(), View.MeasureSpec.makeMeasureSpec(c44301x5 != null ? c44301x5.A00 : 0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        }
        if (c44301x5 == null) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        return View.MeasureSpec.makeMeasureSpec(C27L.A00((c44301x5.A00 * c51612Qg.A02().B4T()) / 100.0f), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
    }

    public static final int A02(C44301x5 c44301x5, C51612Qg c51612Qg, C44291x3 c44291x3, int i) {
        if (!c44291x3.A0R()) {
            return c44291x3.A0T.AeY(c51612Qg.A02(), i);
        }
        if (c44301x5 == null) {
            throw C18N.A0k();
        }
        double dB4Y = c51612Qg.A02().B4Y();
        if (0.0d <= dB4Y && dB4Y <= 100.0d) {
            return View.MeasureSpec.makeMeasureSpec(C27L.A00((c44301x5.A01 * c51612Qg.A02().B4Y()) / 100.0f), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        }
        return c44291x3.A0T.AeY(c51612Qg.A02(), View.MeasureSpec.makeMeasureSpec(c44301x5.A01, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.1x3) */
    public static final synchronized int A03(C44291x3 c44291x3, Object obj) {
        synchronized (c44291x3) {
            List list = c44291x3.A0g;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (obj.equals(((C51612Qg) list.get(i)).A02().AiD("id"))) {
                    return i;
                }
            }
            return -1;
        }
    }

    private final C44301x5 A04(int i, int i2, boolean z) {
        int size;
        int size2;
        C44301x5 c44301x5 = new C44301x5();
        int iBCD = this.A0T.BCD();
        boolean z2 = (iBCD == 1 ? View.MeasureSpec.getMode(i) : View.MeasureSpec.getMode(i2)) != 1073741824 && z;
        C44301x5 c44301x52 = this.A1C;
        int size3 = 0;
        if (iBCD == 1) {
            size2 = View.MeasureSpec.getSize(i2);
            if (z2) {
                if (c44301x52 != null) {
                    size3 = c44301x52.A01;
                }
                c44301x5.A01 = size3;
                c44301x5.A00 = size2;
                return c44301x5;
            }
            size = View.MeasureSpec.getSize(i);
        } else {
            size = View.MeasureSpec.getSize(i);
            if (!z2) {
                size3 = View.MeasureSpec.getSize(i2);
            } else if (c44301x52 != null) {
                size3 = c44301x52.A00;
            }
            size2 = size3;
        }
        size3 = size;
        c44301x5.A01 = size3;
        c44301x5.A00 = size2;
        return c44301x5;
    }

    public static final C51612Qg A05(C44291x3 c44291x3, C4Ln c4Ln) {
        C4Ln c4LnA00 = c4Ln;
        InterfaceC78173k9 interfaceC78173k9 = c44291x3.A11;
        InterfaceC873444p interfaceC873444pAKm = interfaceC78173k9 != null ? interfaceC78173k9.AKm(c4Ln) : null;
        C44281x2 c44281x2 = c44291x3.A13;
        C3kA c3kA = c44291x3.A12;
        AnonymousClass050 anonymousClass050 = c44291x3.A10;
        InterfaceC78153k7 interfaceC78153k7 = c44291x3.A0z;
        C24750yX.A0G(anonymousClass050, 3);
        if (c4Ln == null) {
            c4LnA00 = C2Q6.A02.A00();
        }
        InterfaceC874245b interfaceC874245b = c44281x2.A00.A06;
        if (c4LnA00 == null) {
            throw AnonymousClass001.A0L("A RenderInfo must be specified to create ComponentTreeHolder");
        }
        C51612Qg c51612Qg = new C51612Qg(interfaceC78153k7, anonymousClass050, c3kA, c4LnA00, interfaceC874245b, interfaceC873444pAKm);
        InterfaceC874245b interfaceC874245b2 = c44291x3.A16;
        synchronized (c51612Qg) {
            C24750yX.A0G(interfaceC874245b2, 0);
            c51612Qg.A05 = interfaceC874245b2;
        }
        return c51612Qg;
    }

    @NeverInline
    public static String A06(View view, C1x4 c1x4) {
        return view != null ? C1x4.A01(view.getParent(), c1x4, new ArrayList()) : "EMPTY";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A07(RecyclerView recyclerView, C44291x3 c44291x3) {
        if (!(recyclerView instanceof InterfaceC88654Bg)) {
            ViewTreeObserver viewTreeObserver = recyclerView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(c44291x3.A0O);
                return;
            }
            return;
        }
        InterfaceC88654Bg interfaceC88654Bg = (InterfaceC88654Bg) recyclerView;
        interfaceC88654Bg.DH4(c44291x3.A0U);
        Iterator it = c44291x3.A0h.iterator();
        while (it.hasNext()) {
            interfaceC88654Bg.DH4((C4HW) it.next());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08(C44301x5 c44301x5, int i, int i2) {
        int iAUL;
        int i3;
        List list;
        int iA00;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01("fillListViewport");
        }
        if (!this.A0r) {
            iAUL = this.A0T.AUL();
            i3 = 0;
            if (iAUL != -1) {
            }
            list = this.A0g;
            A09(c44301x5, list, i3, i, i2);
            if ((this.A1C != null || this.A04 == -1) && !this.A0o) {
                if (list.isEmpty()) {
                    list = this.A0i;
                    if (!list.isEmpty()) {
                        iA00 = C1x4.A00(list, this.A0t);
                        if (iA00 >= 0) {
                        }
                    }
                } else {
                    iA00 = C1x4.A00(list, this.A0t);
                    if (this.A01 < list.size()) {
                        if (iA00 >= 0) {
                            A0Q(this, list, i, i2, iA00);
                        }
                    }
                }
            }
            if (zBc3) {
                return;
            }
            ComponentsSystrace.A00();
            return;
        }
        iAUL = 0;
        i3 = iAUL;
        list = this.A0g;
        A09(c44301x5, list, i3, i, i2);
        if (this.A1C != null) {
            if (list.isEmpty()) {
            }
        } else if (list.isEmpty()) {
        }
        if (zBc3) {
        }
    }

    private final void A09(C44301x5 c44301x5, List list, int i, int i2, int i3) {
        C24750yX.A0G(list, 0);
        AnonymousClass476 anonymousClass476 = this.A0T;
        InterfaceC44513Kxv interfaceC44513KxvAMF = anonymousClass476.AMF(i2, i3);
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01("computeLayoutsToFillListViewport");
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        C44301x5 c44301x52 = new C44301x5();
        for (int i4 = i; interfaceC44513KxvAMF.DLN() && i4 < list.size(); i4++) {
            Object obj = list.get(i4);
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C51612Qg c51612Qg = (C51612Qg) obj;
            C4Ln c4LnA02 = c51612Qg.A02();
            if (c4LnA02.Cq9()) {
                break;
            }
            C41681s6 c41681s6 = this.A0Q;
            if (c41681s6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c51612Qg.A06(c41681s6, anonymousClass476.AeY(c4LnA02, iMakeMeasureSpec), anonymousClass476.AeU(c4LnA02, iMakeMeasureSpec2), c44301x52);
            interfaceC44513KxvAMF.A4w(c4LnA02, c44301x52.A01, c44301x52.A00);
        }
        if (c44301x5 != null) {
            int iAop = interfaceC44513KxvAMF.Aop();
            if (anonymousClass476.BCD() == 1) {
                c44301x5.A01 = i2;
                c44301x5.A00 = Math.min(iAop, i3);
            } else {
                c44301x5.A01 = Math.min(iAop, i2);
                c44301x5.A00 = i3;
            }
        }
        if (zBc3) {
            ComponentsSystrace.A00();
        }
        list.size();
        if (AbstractC45071yS.A00) {
            hashCode();
        }
    }

    private final void A0A(C51612Qg c51612Qg) {
        ComponentTree componentTreeA01;
        int iA02 = A02(this.A0A, c51612Qg, this, this.A06);
        int iA01 = A01(this.A0A, c51612Qg, this, this.A05);
        if (!c51612Qg.A09(iA02, iA01)) {
            C41681s6 c41681s6 = this.A0Q;
            if (c41681s6 == null) {
                throw AnonymousClass001.A0O();
            }
            c51612Qg.A07(c41681s6, null, iA02, iA01);
            return;
        }
        if (!c51612Qg.A08() || (componentTreeA01 = c51612Qg.A01()) == null || componentTreeA01.A0h == null) {
            return;
        }
        componentTreeA01.A0h = null;
    }

    public static final void A0B(C51612Qg c51612Qg, C44291x3 c44291x3) {
        if (AbstractC42311tU.A01()) {
            ComponentTree componentTreeA01 = c51612Qg.A01();
            if (C1x4.A03(c51612Qg) && componentTreeA01 != null && componentTreeA01.A07 == null) {
                c51612Qg.A03();
                return;
            }
            return;
        }
        synchronized (c44291x3.A0a) {
            c44291x3.A0E.addLast(c51612Qg);
            if (!c44291x3.A0G) {
                c44291x3.A0M.post(c44291x3.A0c);
                c44291x3.A0G = true;
            }
        }
    }

    private final void A0C(C51612Qg c51612Qg, C4Ln c4Ln) {
        C4Ln c4LnA02 = c51612Qg.A02();
        synchronized (c51612Qg) {
            c51612Qg.A07 = false;
            c51612Qg.A04 = c4Ln;
        }
        InterfaceC78173k9 interfaceC78173k9 = this.A11;
        if (interfaceC78173k9 == null || !interfaceC78173k9.D98(c4LnA02, c4Ln)) {
            return;
        }
        InterfaceC873444p interfaceC873444pAKm = interfaceC78173k9.AKm(c4Ln);
        synchronized (c51612Qg) {
            c51612Qg.A06 = interfaceC873444pAKm;
            ComponentTree componentTree = c51612Qg.A01;
            if (componentTree != null) {
                componentTree.A0R(interfaceC873444pAKm);
            }
        }
    }

    private final void A0D(C168737ul c168737ul) {
        Iterator it = c168737ul.A03.iterator();
        while (it.hasNext()) {
            C7N5 c7n5 = (C7N5) it.next();
            if (c7n5 instanceof C140446hf) {
                A0A(((C140446hf) c7n5).A01);
            }
        }
    }

    public static final void A0E(C140446hf c140446hf, C44291x3 c44291x3) {
        A0F(c140446hf, c44291x3);
        C51612Qg c51612Qg = c140446hf.A01;
        C44331xB c44331xB = c44291x3.A14;
        synchronized (c51612Qg) {
            ComponentTree componentTree = c51612Qg.A01;
            if (componentTree != null) {
                componentTree.A0h = c44331xB;
            } else {
                c51612Qg.A03 = c44331xB;
            }
        }
        if (c44291x3.A0R()) {
            if (AnonymousClass050.enableComputeLayoutAsyncAfterInsertion || c44291x3.A00 == 1) {
                c44291x3.A0A(c51612Qg);
            }
        }
    }

    public static final void A0F(C7N5 c7n5, C44291x3 c44291x3) {
        C168737ul c168737ul = c44291x3.A0B;
        if (c168737ul == null) {
            c168737ul = new C168737ul(c44291x3.A00);
            c44291x3.A0B = c168737ul;
        }
        c168737ul.A03.add(c7n5);
    }

    public static final void A0G(C2RW c2rw, C44291x3 c44291x3) {
        C44301x5 c44301x5;
        int i;
        int i2;
        C51612Qg next = c2rw.next();
        if (c44291x3.A0g.isEmpty() || next == null || c44291x3.A04 != -1) {
            return;
        }
        synchronized (c44291x3) {
            c44301x5 = c44291x3.A0A;
            i = c44291x3.A06;
            i2 = c44291x3.A05;
        }
        int iA02 = A02(c44301x5, next, c44291x3, i);
        int iA01 = A01(c44301x5, next, c44291x3, i2);
        if (next.A09(iA02, iA01)) {
            return;
        }
        C2RX c2rx = new C47K() { // from class: X.2RX
            public final /* synthetic */ C51612Qg A00;
            public final /* synthetic */ C2RW A01;
            public final /* synthetic */ C44291x3 A02;

            public C2RX(C51612Qg next2, C2RW c2rw2, C44291x3 c44291x32) {
                c44291x3 = c44291x32;
                c2rw = c2rw2;
                c51612Qg = next2;
            }

            @Override // p000X.C47K
            public void CTw(int i3, int i4, int i5, boolean z) {
                C44291x3.A0G(c2rw, c44291x3);
                C51612Qg c51612Qg = c51612Qg;
                synchronized (c51612Qg) {
                    ComponentTree componentTree = c51612Qg.A01;
                    if (componentTree != null) {
                        componentTree.A0O(this);
                    }
                }
            }
        };
        C41681s6 c41681s6 = c44291x32.A0Q;
        if (c41681s6 == null) {
            throw AnonymousClass001.A0O();
        }
        next2.A07(c41681s6, c2rx, iA02, iA01);
    }

    public static final void A0H(C44291x3 c44291x3) {
        if (c44291x3.A0p && !c44291x3.A0g.isEmpty()) {
            throw AnonymousClass001.A0q("Circular lists do not support insert operation");
        }
    }

    public static final void A0I(C44291x3 c44291x3) {
        if (AnonymousClass050.isEndToEndTestRun) {
            long id = Thread.currentThread().getId();
            long andSet = c44291x3.A0l.getAndSet(id);
            if (id == andSet || andSet == -1) {
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Multiple threads applying change sets at once! (");
            sbA0k.append(andSet);
            sbA0k.append(" and ");
            sbA0k.append(id);
            throw AnonymousClass001.A0P(C18P.A0o(sbA0k));
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.2Qj.<init>(java.util.Deque, boolean):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public static final void A0J(p000X.C44291x3 r9) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C44291x3.A0J(X.1x3):void");
    }

    public static final void A0K(C44291x3 c44291x3) {
        RecyclerView recyclerView = c44291x3.A08;
        if (recyclerView != null && c44291x3.A0Z.A04()) {
            Runnable runnable = c44291x3.A17;
            recyclerView.removeCallbacks(runnable);
            recyclerView.postOnAnimation(runnable);
        }
        A0P(c44291x3, c44291x3.A0X, c44291x3.A01, c44291x3.A02);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0L(C44291x3 c44291x3) {
        List list;
        int iA00;
        if (c44291x3.A0j.get()) {
            if (c44291x3.A19.get() || c44291x3.A0r) {
                C44301x5 c44301x5 = c44291x3.A0A;
                if (c44301x5 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c44301x5.A01 == 0 || c44301x5.A00 == 0) {
                    if (AbstractC45071yS.A00) {
                        c44291x3.hashCode();
                    }
                    RecyclerView recyclerView = c44291x3.A08;
                    Handler handler = c44291x3.A0M;
                    Runnable runnable = c44291x3.A0d;
                    handler.removeCallbacks(runnable);
                    if (recyclerView != null) {
                        recyclerView.removeCallbacks(runnable);
                        recyclerView.postOnAnimation(runnable);
                    } else {
                        handler.post(runnable);
                    }
                    if (!c44291x3.A0r) {
                        return;
                    }
                } else {
                    C44301x5 c44301x5A04 = c44291x3.A04(c44291x3.A06, c44291x3.A05, true);
                    C44301x5 c44301x52 = new C44301x5();
                    c44291x3.A08(c44301x52, c44301x5A04.A01, c44301x5A04.A00);
                    if (c44301x52.A01 != c44301x5.A01 || c44301x52.A00 != c44301x5.A00) {
                    }
                    if (!c44291x3.A0r) {
                    }
                }
            }
            if ((c44291x3.A1C == null || c44291x3.A04 == -1) && !c44291x3.A0o && (iA00 = C1x4.A00((list = c44291x3.A0g), c44291x3.A0t)) >= 0) {
                C44301x5 c44301x53 = c44291x3.A0A;
                if (c44301x53 == null) {
                    throw AnonymousClass001.A0O();
                }
                C24750yX.A0G(list, 2);
                A0Q(c44291x3, list, c44301x53.A01, c44301x53.A00, iA00);
            }
            A0K(c44291x3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0M(final C44291x3 c44291x3, final int i) {
        boolean z;
        C168737ul c168737ul;
        boolean z2;
        boolean z3;
        boolean z4;
        String strA1C;
        AbstractC42311tU.A00();
        try {
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01("applyReadyBatches");
            }
            AtomicBoolean atomicBoolean = c44291x3.A0k;
            if (atomicBoolean.get() && c44291x3.A0j.get() && !c44291x3.A18.get()) {
                RecyclerView recyclerView = c44291x3.A08;
                if (recyclerView == null || recyclerView.A04 <= 0) {
                    while (true) {
                        while (true) {
                            synchronized (c44291x3) {
                                try {
                                    Deque deque = c44291x3.A0e;
                                    if (deque.isEmpty()) {
                                        atomicBoolean.set(false);
                                        c168737ul = null;
                                    } else {
                                        c168737ul = (C168737ul) deque.peekFirst();
                                        if (c168737ul != null && c168737ul.A02 != 0) {
                                            ArrayList arrayList = c168737ul.A03;
                                            int size = arrayList.size();
                                            for (int i2 = 0; i2 < size; i2++) {
                                                Object obj = arrayList.get(i2);
                                                C24750yX.A0C(obj);
                                                C7N5 c7n5 = (C7N5) obj;
                                                if (!(c7n5 instanceof C140446hf) || ((C140446hf) c7n5).A01.A08()) {
                                                }
                                            }
                                        }
                                        deque.pollFirst();
                                        z2 = false;
                                    }
                                    z2 = true;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (!z2) {
                                if (c168737ul == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                synchronized (c44291x3) {
                                    ArrayList arrayList2 = c168737ul.A03;
                                    int size2 = arrayList2.size();
                                    for (int i3 = 0; i3 < size2; i3++) {
                                        Object obj2 = arrayList2.get(i3);
                                        C24750yX.A0C(obj2);
                                        C7N5 c7n52 = (C7N5) obj2;
                                        if (c7n52 instanceof C140446hf) {
                                            C140446hf c140446hf = (C140446hf) c7n52;
                                            C51612Qg c51612Qg = c140446hf.A01;
                                            synchronized (c51612Qg) {
                                                try {
                                                    z3 = c51612Qg.A08;
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            if (z3) {
                                                continue;
                                            } else {
                                                if (AbstractC45071yS.A00) {
                                                    c44291x3.hashCode();
                                                }
                                                C4Ln c4LnA02 = c51612Qg.A02();
                                                c44291x3.A0Y.A00(c4LnA02);
                                                List list = c44291x3.A0g;
                                                int size3 = list.size();
                                                int i4 = c140446hf.A00;
                                                if (i4 < 0 || i4 > size3) {
                                                    C1x4.A02(c4LnA02, "applyAsyncInsert", size3, i4, true);
                                                }
                                                list.add(i4, c51612Qg);
                                                synchronized (c51612Qg) {
                                                    try {
                                                        c51612Qg.A08 = true;
                                                    } finally {
                                                    }
                                                }
                                                c44291x3.A0P.A01.A02(i4, 1);
                                                C1xM c1xM = c44291x3.A0Z;
                                                boolean zA05 = c1xM.A05(i4, c44291x3.A04);
                                                A0O(c44291x3, i4, zA05);
                                                c1xM.A03(zA05);
                                            }
                                        } else if (c7n52 instanceof C140456hg) {
                                            c44291x3.A0a(((C140456hg) c7n52).A01, ((C140456hg) c7n52).A00);
                                        } else if (c7n52 instanceof C140476hi) {
                                            c44291x3.A0c(((C140476hi) c7n52).A01, ((C140476hi) c7n52).A00);
                                        } else if (c7n52 instanceof C140486hj) {
                                            c44291x3.A0S(((C140486hj) c7n52).A00);
                                        } else if (c7n52 instanceof C140466hh) {
                                            c44291x3.A0V(((C140466hh) c7n52).A01, ((C140466hh) c7n52).A00);
                                        } else if (c7n52 instanceof C33X) {
                                            c44291x3.A0T(((C33X) c7n52).A00, ((C33X) c7n52).A01);
                                        }
                                    }
                                }
                                InterfaceC90624Kt interfaceC90624Kt = c168737ul.A00;
                                if (interfaceC90624Kt != null) {
                                    interfaceC90624Kt.BzE();
                                }
                                c44291x3.A0f.addLast(c168737ul.A00);
                                A0J(c44291x3);
                                z = z || c168737ul.A01;
                            } else if (z) {
                                AbstractC52182Sx abstractC52182Sx = c44291x3.A0R;
                                if (abstractC52182Sx != null && AbstractC45221yi.A00(abstractC52182Sx)) {
                                    c44291x3.A0D = abstractC52182Sx.A00;
                                }
                                A0L(c44291x3);
                            }
                        }
                    }
                } else {
                    if (i > 100) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Too many retries -- RecyclerView is stuck in layout. Batch size: ");
                        sbA0k.append(c44291x3.A0e.size());
                        sbA0k.append(", isSubAdapter: ");
                        sbA0k.append(false);
                        String string = sbA0k.toString();
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append(", isAttachedToWindow: ");
                        sbA0k2.append(recyclerView.A0Z);
                        sbA0k2.append(", isAnimating: ");
                        C4FK c4fk = recyclerView.A0J;
                        if (c4fk != null) {
                            z4 = c4fk.A0B();
                        }
                        sbA0k2.append(z4);
                        sbA0k2.append(", state: ");
                        try {
                            Field declaredField = RecyclerView.class.getDeclaredField("mState");
                            declaredField.setAccessible(true);
                            strA1C = declaredField.get(recyclerView).toString();
                        } catch (Exception e) {
                            strA1C = AbstractC10760Rg.A1C("Exception getting state: ", e);
                        }
                        sbA0k2.append(strA1C);
                        throw C82753sd.A00(c44291x3.A0Q, AnonymousClass001.A0T(AbstractC10760Rg.A0Z(string, AnonymousClass001.A0Z(recyclerView, ", mountedView: ", sbA0k2))));
                    }
                    C123435rV.A00().A01(new C48Z() { // from class: X.6he
                        @Override // p000X.C48Z
                        public void A01(long j) {
                            C44291x3.A0M(this.A01, i + 1);
                        }
                    });
                }
            }
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A00();
            }
        } catch (Throwable th3) {
            C18P.A0u();
            throw th3;
        }
    }

    public static final void A0N(C44291x3 c44291x3, int i) {
        if (c44291x3.A0p) {
            List list = c44291x3.A0g;
            if (!list.isEmpty() && list.size() != i) {
                throw AnonymousClass001.A0q("Circular lists do not support insert operation");
            }
        }
    }

    public static final void A0O(C44291x3 c44291x3, int i, boolean z) {
        int i2;
        int i3 = c44291x3.A0x;
        if (i3 == 1) {
            if (!z) {
                return;
            } else {
                i = c44291x3.A02;
            }
        } else if (i3 != 2 || i != (i2 = c44291x3.A02) || c44291x3.A01 != i2) {
            return;
        }
        RecyclerView recyclerView = c44291x3.A08;
        if (recyclerView == null) {
            c44291x3.A01 = i;
            return;
        }
        if (c44291x3.A0p) {
            i = A00(recyclerView, c44291x3, i);
        }
        RecyclerView recyclerView2 = c44291x3.A08;
        if (recyclerView2 != null) {
            recyclerView2.A0w(i);
        }
    }

    public static final void A0P(final C44291x3 c44291x3, InterfaceC44401xI interfaceC44401xI, int i, int i2) {
        int i3;
        int i4;
        final C0CN c0cn = new C0CN();
        final C0CN c0cn2 = new C0CN();
        final C0CN c0cn3 = new C0CN();
        final C0BN c0bn = new C0BN();
        synchronized (c44291x3) {
            if (!c44291x3.A0R() || (i3 = c44291x3.A04) == -1) {
                return;
            }
            if (i == -1 || i2 == -1) {
                i = 0;
                i2 = 0;
            }
            int iMax = Math.max(i3, i2 - i);
            c0cn3.element = c44291x3.A0g.size();
            if (c44291x3.A0p) {
                c0cn.element = 0;
                i4 = c0cn3.element;
            } else {
                int i5 = (int) (iMax * c44291x3.A0L);
                c0cn.element = i - i5;
                i4 = i + iMax + i5;
            }
            c0cn2.element = i4;
            int i6 = c0cn.element;
            if (i6 < c44291x3.A0I || i4 > c44291x3.A0H) {
                c0bn.element = true;
                c44291x3.A0I = i6;
                c44291x3.A0H = i4;
            } else {
                c0bn.element = false;
            }
            interfaceC44401xI.DFt(c44291x3.A0y == 1 ? new C46L() { // from class: X.3RK
                @Override // p000X.C46L
                public final boolean Cj3(int i7) {
                    boolean z;
                    int iA01;
                    C44291x3 c44291x32 = this.A00;
                    int i8 = c0cn.element;
                    int i9 = c0cn2.element;
                    int i10 = c0cn3.element;
                    boolean z2 = c0bn.element;
                    int i11 = C44291x3.A1E;
                    synchronized (c44291x32) {
                        List list = c44291x32.A0g;
                        int iA02 = 0;
                        if (i10 != list.size()) {
                            return false;
                        }
                        C51612Qg c51612Qg = (C51612Qg) list.get(i7);
                        if (c51612Qg.A02().Cq9()) {
                            return true;
                        }
                        if ((i7 >= i8 || c51612Qg.A02().BbU()) && i7 <= i9) {
                            z = true;
                            iA02 = C44291x3.A02(c44291x32.A0A, c51612Qg, c44291x32, c44291x32.A06);
                            iA01 = C44291x3.A01(c44291x32.A0A, c51612Qg, c44291x32, c44291x32.A05);
                        } else {
                            z = false;
                            iA01 = 0;
                        }
                        if (!z) {
                            if (!z2 || !C1x4.A03(c51612Qg)) {
                                return true;
                            }
                            C44291x3.A0B(c51612Qg, c44291x32);
                            return true;
                        }
                        if (c51612Qg.A09(iA02, iA01)) {
                            return true;
                        }
                        C41681s6 c41681s6 = c44291x32.A0Q;
                        if (c41681s6 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c51612Qg.A07(c41681s6, null, iA02, iA01);
                        return true;
                    }
                }
            } : new C46L() { // from class: X.2Re
                public final /* synthetic */ C0CN A01;
                public final /* synthetic */ C0CN A02;
                public final /* synthetic */ C0CN A03;

                public C51792Re(final C0CN c0cn4, final C0CN c0cn22, final C0CN c0cn32) {
                    c0cn = c0cn4;
                    c0cn = c0cn22;
                    c0cn = c0cn32;
                }

                @Override // p000X.C46L
                public final boolean Cj3(int i7) {
                    C44291x3 c44291x32 = this.A00;
                    int i8 = c0cn.element;
                    int i9 = c0cn.element;
                    int i10 = c0cn.element;
                    int i11 = C44291x3.A1E;
                    synchronized (c44291x32) {
                        List list = c44291x32.A0g;
                        if (i10 != list.size()) {
                            return false;
                        }
                        C51612Qg c51612Qg = (C51612Qg) list.get(i7);
                        if (!c51612Qg.A02().Cq9()) {
                            int iA02 = C44291x3.A02(c44291x32.A0A, c51612Qg, c44291x32, c44291x32.A06);
                            int iA01 = C44291x3.A01(c44291x32.A0A, c51612Qg, c44291x32, c44291x32.A05);
                            if ((i7 < i8 && !c51612Qg.A02().BbU()) || i7 > i9) {
                                C44291x3.A0B(c51612Qg, c44291x32);
                                return true;
                            }
                            if (!c51612Qg.A09(iA02, iA01)) {
                                C41681s6 c41681s6 = c44291x32.A0Q;
                                if (c41681s6 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                c51612Qg.A07(c41681s6, null, iA02, iA01);
                                return true;
                            }
                        }
                        return true;
                    }
                }
            }, c0cn32.element);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0129 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0Q(C44291x3 c44291x3, List list, int i, int i2, int i3) {
        String strAww;
        C92124Sk c92124Sk;
        Map mapA02;
        if (c44291x3.A0o) {
            return;
        }
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        AbstractC52182Sx abstractC52182Sx = c44291x3.A0R;
        boolean zA00 = AbstractC45221yi.A00(abstractC52182Sx);
        List list2 = c44291x3.A0g;
        C24750yX.A0G(list2, 0);
        C2RW c2rw = new C2RW(list, i3, list2.size() - 1, c44291x3.A0t);
        if (zBc3) {
            ComponentsSystrace.A01("maybeScheduleAsyncLayoutsDuringInitRange");
        }
        if (!list2.isEmpty()) {
            A0G(c2rw, c44291x3);
        }
        if (zBc3) {
            ComponentsSystrace.A00();
        }
        Object obj = list.get(i3);
        if (obj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C51612Qg c51612Qg = (C51612Qg) obj;
        int iA02 = A02(c44291x3.A0A, c51612Qg, c44291x3, c44291x3.A06);
        int iA01 = A01(c44291x3.A0A, c51612Qg, c44291x3, c44291x3.A05);
        if (zA00 && abstractC52182Sx != null) {
            abstractC52182Sx.A01("_firstlayout", "_start", c44291x3.A0D);
        }
        if (zBc3) {
            ComponentsSystrace.A01("firstLayout");
        }
        C41681s6 c41681s6 = c44291x3.A0Q;
        if (c41681s6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        AbstractC77993jo abstractC77993joAfQ = anonymousClass050.A03;
        try {
            if (abstractC77993joAfQ == null) {
                abstractC77993joAfQ = c51612Qg.A02().AfQ();
                strAww = c51612Qg.A02().Aww();
                if (abstractC77993joAfQ == null) {
                    c92124Sk = null;
                }
                C44301x5 c44301x5 = new C44301x5();
                c51612Qg.A06(c41681s6, iA02, iA01, c44301x5);
                int iMax = Math.max(c44291x3.A0T.A9O(c44301x5.A01, c44301x5.A00, i, i2), 1);
                c44291x3.A1C = c44301x5;
                c44291x3.A04 = iMax;
                if (zA00 || abstractC52182Sx == null) {
                    return;
                } else {
                    return;
                }
            }
            strAww = anonymousClass050.A09;
            C44301x5 c44301x52 = new C44301x5();
            c51612Qg.A06(c41681s6, iA02, iA01, c44301x52);
            int iMax2 = Math.max(c44291x3.A0T.A9O(c44301x52.A01, c44301x52.A00, i, i2), 1);
            c44291x3.A1C = c44301x52;
            c44291x3.A04 = iMax2;
            if (zA00) {
                return;
            } else {
                return;
            }
        } finally {
            if (c92124Sk != null && abstractC77993joAfQ != null) {
                ((LightweightQuickPerformanceLogger) abstractC77993joAfQ.A00.get()).markerEnd(c92124Sk.A01, c92124Sk.A00, (short) 2, -1L, TimeUnit.MILLISECONDS);
            }
            if (zBc3) {
                ComponentsSystrace.A00();
            }
            if (zA00 && abstractC52182Sx != null) {
                abstractC52182Sx.A01("_firstlayout", "_end", c44291x3.A0D);
            }
        }
        C92124Sk c92124SkA01 = abstractC77993joAfQ.A01();
        C45111yW c45111yW = c41681s6.A07;
        c92124Sk = null;
        if (c92124SkA01 != null) {
            if (strAww == null || AbstractC18130li.A0Q(strAww)) {
                C18N.A0U(abstractC77993joAfQ.A00).markerEnd(c92124SkA01.A01, c92124SkA01.A00, (short) 4);
            } else {
                c92124SkA01.A02.markerAnnotate(c92124SkA01.A01, c92124SkA01.A00, "log_tag", strAww);
                if (c45111yW != null && (mapA02 = abstractC77993joAfQ.A02(new C3GM(c45111yW))) != null) {
                    Iterator itA12 = AnonymousClass001.A12(mapA02);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        String strA0i = AnonymousClass001.A0i(entryA13);
                        C24750yX.A0G(strA0j, 0);
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c92124SkA01.A02;
                        int i4 = c92124SkA01.A01;
                        int i5 = c92124SkA01.A00;
                        if (strA0i == null) {
                            strA0i = StrictModeDI.empty;
                        }
                        lightweightQuickPerformanceLogger.markerAnnotate(i4, i5, strA0j, strA0i);
                    }
                }
                c92124Sk = c92124SkA01;
            }
        }
    }

    private final boolean A0R() {
        return this.A0j.get() && !this.A19.get();
    }

    public final void A0S(int i) {
        AbstractC42311tU.A00();
        if (this.A0p) {
            A0N(this, 1);
        }
        if (AbstractC45071yS.A00) {
            hashCode();
        }
        final C03G c03g = new C03G();
        synchronized (this) {
            List list = this.A0g;
            int size = list.size();
            if (i < 0 || i >= size) {
                C1x4.A02(null, "removeItemAt", size, i, false);
            }
            c03g.element = list.remove(i);
        }
        this.A0P.A09(i);
        C1xM c1xM = this.A0Z;
        boolean z = true;
        if (!c1xM.A04() && i > c1xM.A01) {
            z = false;
        }
        c1xM.A03(z);
        Object obj = c03g.element;
        if (obj == null || AnonymousClass050.disableReleaseComponentTreeInRecyclerBinder) {
            return;
        }
        if (AnonymousClass050.enableFixForDisappearTransitionInRecyclerBinder) {
            ((C51612Qg) obj).A05();
        } else {
            this.A0M.post(new Runnable() { // from class: X.5Pq
                public static final String __redex_internal_original_name = "RecyclerBinder$removeItemAt$2";

                @Override // java.lang.Runnable
                public final void run() {
                    ((C51612Qg) c03g.element).A04();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0T(int i, int i2) {
        Object objRemove;
        boolean z;
        boolean z2;
        AbstractC42311tU.A00();
        if (AbstractC45071yS.A00) {
            hashCode();
        }
        synchronized (this) {
            List list = this.A0g;
            int size = list.size();
            if (i < 0 || i >= size) {
                C1x4.A02(null, "moveItemFrom", size, i, false);
            }
            objRemove = list.remove(i);
            int size2 = list.size();
            if (i2 < 0 || i2 > size2) {
                C1x4.A02(null, "moveItemTo", size2, i2, true);
            }
            list.add(i2, objRemove);
            int i3 = this.A04;
            if (i3 != -1) {
                float f = i2;
                float f2 = this.A01;
                float f3 = i3 * this.A0L;
                if (f >= f2 - f3) {
                    z = f <= ((float) this.A02) + f3;
                }
            }
        }
        C51612Qg c51612Qg = (C51612Qg) objRemove;
        synchronized (c51612Qg) {
            z2 = c51612Qg.A07;
        }
        if (z2 && !z) {
            c51612Qg.A03();
        }
        this.A0P.A01.A01(i, i2);
        C1xM c1xM = this.A0Z;
        int i4 = (this.A02 - this.A01) + 1;
        boolean z3 = true;
        if (!c1xM.A04() && i4 != -1) {
            int i5 = c1xM.A00;
            if (i2 >= i5) {
                boolean z4 = i2 <= (i5 + i4) - 1;
                if (i >= i5) {
                    boolean z5 = i <= (i5 + i4) - 1;
                    if (!z4 && !z5) {
                        z3 = false;
                    }
                }
            }
        }
        c1xM.A03(z3);
    }

    public final void A0U(int i, int i2) {
        A0I(this);
        if (AbstractC45071yS.A00) {
            hashCode();
        }
        C33X c33x = new C33X();
        c33x.A00 = i;
        c33x.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (this) {
            this.A1D = true;
            List list = this.A0i;
            list.add(i2, list.remove(i));
            A0F(c33x, this);
        }
    }

    public final void A0V(int i, int i2) {
        AbstractC42311tU.A00();
        if (this.A0p) {
            A0N(this, i2);
        }
        if (AbstractC45071yS.A00) {
            hashCode();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            for (int i3 = 0; i3 < i2; i3++) {
                List list = this.A0g;
                int size = list.size();
                if (i < 0 || i >= size) {
                    C1x4.A02(null, "removeRangeAt", size, i, false);
                }
                arrayList.add((C51612Qg) list.remove(i));
            }
        }
        this.A0P.A01.A03(i, i2);
        C1xM c1xM = this.A0Z;
        boolean z = true;
        if (!c1xM.A04() && i > c1xM.A01) {
            z = false;
        }
        c1xM.A03(z);
        if (AnonymousClass050.disableReleaseComponentTreeInRecyclerBinder) {
            return;
        }
        if (!AnonymousClass050.enableFixForDisappearTransitionInRecyclerBinder) {
            this.A0M.post(new RunnableC118575iA(arrayList));
            return;
        }
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            C51612Qg c51612Qg = (C51612Qg) arrayList.get(i4);
            if (c51612Qg != null) {
                c51612Qg.A05();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00fb  */
    @Override // p000X.C4A9
    /* renamed from: A0W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bka(final RecyclerView recyclerView) {
        C24750yX.A0G(recyclerView, 0);
        AbstractC42311tU.A00();
        RecyclerView recyclerView2 = this.A08;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                DGg(recyclerView2);
            }
            if (this.A1D) {
                A0M(this, 0);
            }
            boolean z = this.A0p;
            if (z && (!this.A0K || this.A01 < 0)) {
                List list = this.A0g;
                this.A01 = (Math.max(0, this.A01) + 1073741823) - (list.isEmpty() ? 0 : 1073741823 % list.size());
            }
            this.A08 = recyclerView;
            this.A0K = true;
            AnonymousClass476 anonymousClass476 = this.A0T;
            final AbstractC882949k abstractC882949kAvr = anonymousClass476.Avr();
            abstractC882949kAvr.A12(this.A1B);
            recyclerView.A0x(this.A0w);
            recyclerView.getPaddingLeft();
            recyclerView.A1G(abstractC882949kAvr);
            recyclerView.A19(this.A0P);
            C1xM c1xM = this.A0Z;
            recyclerView.A1J(c1xM.A06);
            if (abstractC882949kAvr instanceof BetterLinearLayoutManager) {
                ((BetterLinearLayoutManager) abstractC882949kAvr).A06.set(new Rect(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom()));
            }
            if (recyclerView instanceof InterfaceC88654Bg) {
                InterfaceC88654Bg interfaceC88654Bg = (InterfaceC88654Bg) recyclerView;
                interfaceC88654Bg.Cmb(this.A0U);
                Iterator it = this.A0h.iterator();
                while (it.hasNext()) {
                    interfaceC88654Bg.Cmb((C4HW) it.next());
                }
            } else if (recyclerView.getViewTreeObserver() != null) {
                recyclerView.getViewTreeObserver().addOnPreDrawListener(this.A0O);
                recyclerView.addOnAttachStateChangeListener(this.A0N);
            }
            anonymousClass476.D3y(this);
            c1xM.A01(this.A15);
            final int i = this.A01;
            if (i == -1 || i < 0) {
                if (z) {
                    recyclerView.A0w(i);
                    C43751w7 c43751w7 = new C43751w7(recyclerView) { // from class: X.2yt
                        @Override // p000X.C43751w7, p000X.C0U5
                        public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                            List list2;
                            boolean zA0U = C24750yX.A0U(view, accessibilityNodeInfoCompat);
                            super.A0Z(view, accessibilityNodeInfoCompat);
                            C44291x3 c44291x3 = this;
                            synchronized (c44291x3) {
                                list2 = c44291x3.A0g;
                            }
                            int size = list2.size();
                            AbstractC882949k abstractC882949k = abstractC882949kAvr;
                            int i2 = abstractC882949k.A1o() ? size : 1;
                            if (!abstractC882949k.A1n()) {
                                size = 1;
                            }
                            accessibilityNodeInfoCompat.A02.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i2, size, zA0U, zA0U ? 1 : 0));
                        }
                    };
                    recyclerView.A0P = c43751w7;
                    C0AH.A0B(recyclerView, c43751w7);
                }
            } else if (!z) {
                Integer num = this.A0J;
                if (num != null) {
                    A0b(num, i, this.A03);
                } else if (anonymousClass476 instanceof C5XZ) {
                    final int i2 = this.A03;
                    recyclerView.post(new Runnable(i, i2) { // from class: X.3Yq
                        public static final String __redex_internal_original_name = "RecyclerBinder$mount$1";
                        public int A00;
                        public int A01;

                        {
                            this.A00 = i;
                            this.A01 = i2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            C44291x3 c44291x3 = this.A02;
                            int i3 = C44291x3.A1E;
                            c44291x3.A0T.CuE(this.A00, this.A01);
                        }
                    });
                } else {
                    anonymousClass476.CuE(i, this.A03);
                }
            }
            RecyclerView recyclerView3 = this.A08;
            if (z) {
                Log.w("RecyclerBinder", "Sticky header is not supported for circular RecyclerViews");
                return;
            }
            if (recyclerView3 == null || !(recyclerView3.getParent() instanceof C45251ym)) {
                return;
            }
            ViewParent parent = recyclerView3.getParent();
            if (parent == null) {
                C24750yX.A0K(parent, "null cannot be cast to non-null type com.facebook.litho.widget.SectionsRecyclerView");
                throw C0RU.createAndThrow();
            }
            C45251ym c45251ym = (C45251ym) parent;
            if (c45251ym != null) {
                C52222Tb c52222Tb = new C52222Tb(this);
                this.A0C = c52222Tb;
                c52222Tb.A09(c45251ym);
            }
        }
    }

    @Override // p000X.C4A9
    /* renamed from: A0X */
    public void DGg(RecyclerView recyclerView) {
        int iA0e;
        int iA0a;
        int i = 0;
        C24750yX.A0G(recyclerView, 0);
        AbstractC42311tU.A00();
        AnonymousClass476 anonymousClass476 = this.A0T;
        if (anonymousClass476 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC882949k abstractC882949kAvr = anonymousClass476.Avr();
        View viewA17 = abstractC882949kAvr.A17(this.A01);
        if (viewA17 != null) {
            AbstractC882949k abstractC882949kAvr2 = anonymousClass476.Avr();
            boolean z = abstractC882949kAvr2 instanceof LinearLayoutManager ? ((LinearLayoutManager) abstractC882949kAvr2).A07 : false;
            if (anonymousClass476.BCD() == 0) {
                if (z) {
                    iA0e = recyclerView.getWidth() - abstractC882949kAvr.A0Z();
                    iA0a = abstractC882949kAvr.A0d(viewA17);
                } else {
                    iA0e = abstractC882949kAvr.A0c(viewA17);
                    iA0a = abstractC882949kAvr.A0Y();
                }
            } else if (z) {
                iA0e = recyclerView.getHeight() - abstractC882949kAvr.A0X();
                iA0a = abstractC882949kAvr.A0b(viewA17);
            } else {
                iA0e = abstractC882949kAvr.A0e(viewA17);
                iA0a = abstractC882949kAvr.A0a();
            }
            i = iA0e - iA0a;
        }
        this.A03 = i;
        C1xM c1xM = this.A0Z;
        recyclerView.A1K(c1xM.A06);
        A07(recyclerView, this);
        A0J(this);
        recyclerView.A19(null);
        recyclerView.A1G(null);
        c1xM.A02(this.A15);
        if (this.A08 == recyclerView) {
            this.A08 = null;
            C52222Tb c52222Tb = this.A0C;
            if (c52222Tb != null) {
                c52222Tb.A08();
            }
            anonymousClass476.D3y(null);
        }
    }

    public final void A0Y(InterfaceC90624Kt interfaceC90624Kt, boolean z) {
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01("notifyChangeSetComplete");
        }
        try {
            if (AbstractC45071yS.A00) {
                hashCode();
            }
            AbstractC42311tU.A00();
            if (this.A1D) {
                throw AnonymousClass001.A0T("Trying to do a sync notifyChangeSetComplete when using asynchronous mutations!");
            }
            interfaceC90624Kt.BzE();
            this.A0f.addLast(interfaceC90624Kt);
            A0J(this);
            if (z) {
                AbstractC52182Sx abstractC52182Sx = this.A0R;
                if (abstractC52182Sx != null && AbstractC45221yi.A00(abstractC52182Sx)) {
                    this.A0D = abstractC52182Sx.A00;
                }
                A0L(this);
            }
        } finally {
            if (zBc3) {
                ComponentsSystrace.A00();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x001c, code lost:
    
        if (r3 != null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0Z(C4Ln c4Ln, int i) {
        AbstractC42311tU.A00();
        if (this.A0p) {
            A0H(this);
        }
        if (AbstractC45071yS.A00) {
            hashCode();
            if (c4Ln != null) {
                c4Ln.getName();
                C51612Qg c51612QgA05 = A05(this, c4Ln);
                synchronized (this) {
                    if (this.A1D) {
                        throw AnonymousClass001.A0T("Trying to do a sync insert when using asynchronous mutations!");
                    }
                    this.A0g.add(i, c51612QgA05);
                    this.A0Y.A00(c4Ln);
                }
                this.A0P.A01.A02(i, 1);
                C1xM c1xM = this.A0Z;
                boolean zA05 = c1xM.A05(i, this.A04);
                A0O(this, i, zA05);
                c1xM.A03(zA05);
                return;
            }
            throw C18N.A0j();
        }
    }

    public final void A0a(C4Ln c4Ln, int i) {
        boolean zCq9;
        AbstractC42311tU.A00();
        if (AbstractC45071yS.A00) {
            hashCode();
            if (c4Ln != null) {
                c4Ln.getName();
            }
        }
        synchronized (this) {
            List list = this.A0g;
            int size = list.size();
            if (i < 0 || i >= size) {
                C1x4.A02(c4Ln, "updateItemAt", size, i, false);
            }
            C51612Qg c51612Qg = (C51612Qg) list.get(i);
            zCq9 = c51612Qg.A02().Cq9();
            if (c4Ln == null) {
                throw C18N.A0j();
            }
            this.A0Y.A00(c4Ln);
            A0C(c51612Qg, c4Ln);
        }
        if (zCq9 || c4Ln.Cq9()) {
            this.A0P.A08(i);
        }
        C1xM c1xM = this.A0Z;
        boolean z = true;
        if (!c1xM.A04()) {
            C066307b c066307b = new C066307b(c1xM.A00, c1xM.A01);
            int i2 = i + 1;
            while (true) {
                if (i >= i2) {
                    z = false;
                    break;
                }
                int i3 = c066307b.A00;
                if (i <= c066307b.A01 && i3 <= i) {
                    break;
                } else {
                    i++;
                }
            }
        }
        c1xM.A03(z);
    }

    public final void A0b(Integer num, int i, int i2) {
        AbstractC882949k abstractC882949k;
        RecyclerView recyclerView = this.A08;
        if (recyclerView == null) {
            this.A01 = i;
            this.A03 = i2;
            this.A0J = num;
            return;
        }
        if (this.A0p) {
            i = A00(recyclerView, this, i);
        }
        C41681s6 c41681s6 = this.A0Q;
        if (c41681s6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C4O8 c4o8A00 = AbstractC51972Sa.A00(C41681s6.A00(c41681s6), num, i2);
        ((C4O7) c4o8A00).A00 = i;
        RecyclerView recyclerView2 = this.A08;
        if (recyclerView2 == null || (abstractC882949k = recyclerView2.A0K) == null) {
            return;
        }
        abstractC882949k.A11(c4o8A00);
    }

    public final void A0c(List list, int i) {
        C24750yX.A0G(list, 1);
        AbstractC42311tU.A00();
        if (AbstractC45071yS.A00) {
            int size = list.size();
            String[] strArr = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                C4Ln c4Ln = (C4Ln) list.get(i2);
                strArr[i2] = c4Ln != null ? c4Ln.getName() : null;
            }
            hashCode();
            list.size();
            C24750yX.A0C(Arrays.toString(strArr));
        }
        synchronized (this) {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C4Ln c4Ln2 = (C4Ln) list.get(i3);
                int i4 = i + i3;
                List list2 = this.A0g;
                int size3 = list2.size();
                if (i4 < 0 || i4 >= size3) {
                    C1x4.A02(c4Ln2, "updateRangeAt", size3, i4, false);
                }
                C51612Qg c51612Qg = (C51612Qg) list2.get(i4);
                if (c4Ln2 == null) {
                    throw C18N.A0j();
                }
                if (c4Ln2.Cq9() || c51612Qg.A02().Cq9()) {
                    this.A0P.A08(i + i3);
                }
                this.A0Y.A00(c4Ln2);
                A0C(c51612Qg, c4Ln2);
            }
        }
        C1xM c1xM = this.A0Z;
        int size4 = list.size();
        boolean z = true;
        if (!c1xM.A04()) {
            C066307b c066307b = new C066307b(c1xM.A00, c1xM.A01);
            int i5 = size4 + i;
            while (true) {
                if (i >= i5) {
                    z = false;
                    break;
                }
                int i6 = c066307b.A00;
                if (i <= c066307b.A01 && i6 <= i) {
                    break;
                } else {
                    i++;
                }
            }
        }
        c1xM.A03(z);
    }

    @Override // p000X.C4A9
    public void AO1() {
        ArrayList arrayListA0v;
        if (this.A0z == null) {
            if (!AbstractC42311tU.A01()) {
                synchronized (this) {
                    arrayListA0v = AnonymousClass001.A0v(this.A0g);
                }
                this.A0M.post(new RunnableC118575iA(arrayListA0v));
                return;
            }
            List list = this.A0g;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C51612Qg c51612Qg = (C51612Qg) list.get(i);
                if (c51612Qg != null) {
                    c51612Qg.A04();
                }
            }
        }
    }

    @Override // p000X.AnonymousClass461
    public int AUJ() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass461
    public int AUL() {
        return this.A0T.AUL();
    }

    @Override // p000X.AnonymousClass461
    public int AUO() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass461
    public int AUP() {
        return this.A0T.AUP();
    }

    @Override // p000X.C4A9
    public synchronized int AeX(int i) {
        return A02(this.A0A, (C51612Qg) this.A0g.get(i), this, this.A06);
    }

    @Override // p000X.C4IK
    public ComponentTree AfO(int i) {
        C51612Qg c51612Qg;
        C44301x5 c44301x5;
        int i2;
        int i3;
        if (AnonymousClass050.enableFixForStickyHeader) {
            c51612Qg = (C51612Qg) this.A0g.get(i);
        } else {
            synchronized (this) {
                AbstractC42311tU.A00();
                c51612Qg = (C51612Qg) this.A0g.get(i);
            }
        }
        synchronized (this) {
            c44301x5 = this.A0A;
            i2 = this.A06;
            i3 = this.A05;
        }
        int iA02 = A02(c44301x5, c51612Qg, this, i2);
        int iA01 = A01(c44301x5, c51612Qg, this, i3);
        if (!c51612Qg.A09(iA02, iA01)) {
            C41681s6 c41681s6 = this.A0Q;
            if (c41681s6 == null) {
                throw AnonymousClass001.A0O();
            }
            c51612Qg.A06(c41681s6, iA02, iA01, null);
        }
        return c51612Qg.A01();
    }

    @Override // p000X.InterfaceC90524Kj
    public synchronized C4Ln B9b(int i) {
        AbstractC42311tU.A00();
        return ((C51612Qg) this.A0g.get(i)).A02();
    }

    @Override // p000X.C4A9
    public boolean BWB() {
        return this.A0q;
    }

    @Override // p000X.C4A9
    public boolean BZ4() {
        return this.A0r;
    }

    @Override // p000X.C4IK
    public boolean BbV(int i) {
        return BcU(i) && ((C51612Qg) this.A0g.get(i)).A02().BbU();
    }

    @Override // p000X.C4IK
    public boolean BcU(int i) {
        return i >= 0 && i < this.A0g.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x00de A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x00e5 A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x00f4 A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x011b A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x012d A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0138 A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x013d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0147 A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0156 A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0166 A[Catch: all -> 0x02aa, TryCatch #1 {, blocks: (B:246:0x008c, B:248:0x0094, B:250:0x009c, B:252:0x00a0, B:255:0x00a6, B:257:0x00b0, B:262:0x00cd, B:263:0x00d1, B:265:0x00de, B:267:0x00e5, B:268:0x00e8, B:270:0x00f4, B:271:0x00fa, B:273:0x00fd, B:274:0x00fe, B:372:0x02a9, B:278:0x0105, B:280:0x0113, B:282:0x0117, B:285:0x0126, B:287:0x012d, B:284:0x011b, B:259:0x00bb, B:261:0x00c5, B:288:0x0130, B:290:0x0138, B:303:0x0171, B:317:0x019e, B:319:0x01a2, B:320:0x01ad, B:322:0x01b1, B:323:0x01c5, B:325:0x01d9, B:327:0x01dd, B:329:0x01e5, B:330:0x01e8, B:338:0x0207, B:340:0x020b, B:342:0x0213, B:343:0x021a, B:344:0x0224, B:346:0x022c, B:347:0x023c, B:349:0x0242, B:351:0x024a, B:352:0x024e, B:353:0x0256, B:355:0x025c, B:356:0x0268, B:371:0x02a5, B:331:0x01ea, B:332:0x01f0, B:334:0x01f6, B:336:0x01fe, B:337:0x0203, B:363:0x028e, B:365:0x0292, B:366:0x0295, B:368:0x029a, B:357:0x0276, B:358:0x0280, B:361:0x0285, B:308:0x017d, B:310:0x0181, B:311:0x018d, B:313:0x0191, B:316:0x0196, B:293:0x013f, B:295:0x0147, B:302:0x0166, B:298:0x0156, B:300:0x015e), top: B:398:0x008c, outer: #2 }] */
    @Override // p000X.C4A9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bjr(C89744Gn c89744Gn, C44301x5 c44301x5, int i, int i2) {
        List list;
        int iA00;
        int i3;
        int i4;
        int size;
        boolean zBc3;
        int size2;
        int i5;
        RecyclerView recyclerView;
        C89744Gn c89744Gn2 = c89744Gn;
        boolean z = c89744Gn != null;
        int iBCD = this.A0T.BCD();
        C1x4 c1x4 = A1H;
        RecyclerView recyclerView2 = this.A08;
        if (iBCD != 0) {
            if (iBCD != 1) {
                throw AnonymousClass001.A0q("The orientation defined by LayoutInfo should be either OrientationHelper.HORIZONTAL or OrientationHelper.VERTICAL");
            }
            if (View.MeasureSpec.getMode(i2) == 0) {
                throw C18O.A0W("Height mode has to be EXACTLY OR AT MOST for a vertical scrolling RecyclerView. The view hierarchy is: ", A06(recyclerView2, c1x4));
            }
            if (!z && View.MeasureSpec.getMode(i) == 0) {
                throw C18O.A0W("Can't use Unspecified width on a vertical scrolling Recycler if dynamic measurement is not allowed. The view hierarchy is: ", A06(recyclerView2, c1x4));
            }
        } else {
            if (View.MeasureSpec.getMode(i) == 0) {
                throw C18O.A0W("Width mode has to be EXACTLY OR AT MOST for an horizontal scrolling RecyclerView. The view hierarchy is: ", A06(recyclerView2, c1x4));
            }
            if (!z && View.MeasureSpec.getMode(i2) == 0) {
                throw C18O.A0W("Can't use Unspecified height on an horizontal scrolling Recycler if dynamic measurement is not allowed.The view hierarchy is: ", A06(recyclerView2, c1x4));
            }
        }
        boolean z2 = (iBCD == 1 ? View.MeasureSpec.getMode(i) : View.MeasureSpec.getMode(i2)) != 1073741824 && z;
        boolean z3 = this.A0o;
        if (z3 && z2) {
            throw AnonymousClass001.A0T("Cannot use manual estimated viewport count when the RecyclerBinder needs an item to determine its size!");
        }
        AtomicBoolean atomicBoolean = this.A18;
        atomicBoolean.set(true);
        try {
            synchronized (this) {
                if (this.A06 == A1E || this.A19.get() || this.A0r) {
                    this.A06 = i;
                    this.A05 = i2;
                    if ((this.A1C == null || this.A04 == -1) && !z3) {
                        list = this.A0g;
                        if (list.isEmpty()) {
                            list = this.A0i;
                            if (!list.isEmpty()) {
                                iA00 = C1x4.A00(list, this.A0t);
                                if (iA00 >= 0) {
                                }
                            }
                        } else {
                            iA00 = C1x4.A00(list, this.A0t);
                            if (this.A01 < list.size()) {
                                if (iA00 >= 0) {
                                    A0Q(this, list, View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2), iA00);
                                }
                            }
                        }
                    }
                    C44301x5 c44301x5A04 = A04(i, i2, z);
                    if (iBCD == 1) {
                        if (z2 && this.A1C == null) {
                            this.A09 = c89744Gn2;
                            this.A19.set(!this.A0r);
                        } else {
                            if (!this.A0r) {
                                c89744Gn2 = null;
                            }
                            this.A09 = c89744Gn2;
                        }
                    } else if (z2 && this.A1C == null) {
                        this.A09 = c89744Gn2;
                        this.A19.set(!this.A0r);
                    } else {
                        boolean z4 = this.A1A;
                        if (!z4 && !this.A0r) {
                            c89744Gn2 = null;
                        }
                        this.A09 = c89744Gn2;
                        this.A19.set(z4);
                    }
                    if (this.A0r) {
                        C44301x5 c44301x52 = new C44301x5();
                        A08(c44301x52, c44301x5A04.A01, c44301x5A04.A00);
                        i3 = c44301x52.A01;
                        c44301x5.A01 = i3;
                        i4 = c44301x52.A00;
                        c44301x5.A00 = i4;
                    } else {
                        i3 = c44301x5A04.A01;
                        c44301x5.A01 = i3;
                        i4 = c44301x5A04.A00;
                        c44301x5.A00 = i4;
                    }
                    C44301x5 c44301x53 = new C44301x5();
                    c44301x53.A01 = i3;
                    c44301x53.A00 = i4;
                    this.A0A = c44301x53;
                    this.A0j.set(true);
                    if (this.A0n && !this.A0F) {
                        this.A00 = 1;
                        if (AbstractC42311tU.A01()) {
                            A0M(this, 0);
                        } else {
                            C44301x5 c44301x54 = this.A0A;
                            if (c44301x54 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            if (this.A0g.isEmpty()) {
                                Deque deque = this.A0e;
                                if (!deque.isEmpty()) {
                                    ArrayList arrayList = ((C168737ul) deque.getFirst()).A03;
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        if (next instanceof C140446hf) {
                                            arrayListA0t.add(next);
                                        }
                                    }
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                                    Iterator it2 = arrayListA0t.iterator();
                                    while (it2.hasNext()) {
                                        arrayListA1R.add(((C140446hf) it2.next()).A01);
                                    }
                                    A09(null, arrayListA1R, 0, c44301x54.A01, c44301x54.A00);
                                }
                            } else {
                                A08(null, c44301x54.A01, c44301x54.A00);
                            }
                            C123435rV.A00().A01(this.A0S);
                        }
                        this.A0F = true;
                    }
                    for (C168737ul c168737ul : this.A0e) {
                        if (c168737ul == null) {
                            C24750yX.A08();
                            throw C0RU.createAndThrow();
                        }
                        A0D(c168737ul);
                    }
                    C168737ul c168737ul2 = this.A0B;
                    if (c168737ul2 != null) {
                        A0D(c168737ul2);
                    }
                    if (this.A04 != -1) {
                        A0P(this, this.A0X, this.A01, this.A02);
                    }
                } else {
                    C44301x5 c44301x55 = this.A0A;
                    if (iBCD == 1) {
                        if (c44301x55 != null && C2I9.A00(this.A06, i, c44301x55.A01)) {
                            c44301x5.A01 = c44301x55.A01;
                            size = View.MeasureSpec.getSize(i2);
                            c44301x5.A00 = size;
                        }
                        this.A0j.set(false);
                        zBc3 = ComponentsSystrace.A00.Bc3();
                        if (zBc3) {
                            ComponentsSystrace.A01("invalidateLayoutData");
                        }
                        if (!z3) {
                            this.A04 = -1;
                        }
                        this.A1C = null;
                        List list2 = this.A0g;
                        size2 = list2.size();
                        for (i5 = 0; i5 < size2; i5++) {
                            C51612Qg c51612Qg = (C51612Qg) list2.get(i5);
                            synchronized (c51612Qg) {
                                try {
                                    c51612Qg.A07 = false;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper()) || ((recyclerView = this.A08) != null && recyclerView.A04 > 0)) {
                            Handler handler = this.A0M;
                            Runnable runnable = this.A0b;
                            handler.removeCallbacks(runnable);
                            handler.post(runnable);
                        } else {
                            this.A0P.A07();
                        }
                        if (zBc3) {
                            ComponentsSystrace.A00();
                        }
                        this.A06 = i;
                        this.A05 = i2;
                        if (this.A1C == null) {
                            list = this.A0g;
                            if (list.isEmpty()) {
                            }
                        } else {
                            list = this.A0g;
                            if (list.isEmpty()) {
                            }
                        }
                    } else {
                        if (c44301x55 != null && C2I9.A00(this.A05, i2, c44301x55.A00)) {
                            c44301x5.A01 = View.MeasureSpec.getSize(i);
                            size = c44301x55.A00;
                            c44301x5.A00 = size;
                        }
                        this.A0j.set(false);
                        zBc3 = ComponentsSystrace.A00.Bc3();
                        if (zBc3) {
                        }
                        if (!z3) {
                        }
                        this.A1C = null;
                        List list22 = this.A0g;
                        size2 = list22.size();
                        while (i5 < size2) {
                        }
                        if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                            Handler handler2 = this.A0M;
                            Runnable runnable2 = this.A0b;
                            handler2.removeCallbacks(runnable2);
                            handler2.post(runnable2);
                            if (zBc3) {
                            }
                            this.A06 = i;
                            this.A05 = i2;
                            if (this.A1C == null) {
                            }
                        }
                    }
                }
            }
            atomicBoolean.set(false);
            if (this.A1D) {
                if (AbstractC42311tU.A01()) {
                    A0M(this, 0);
                } else {
                    C123435rV.A00().A01(this.A0S);
                }
            }
        } catch (Throwable th2) {
            atomicBoolean.set(false);
            if (!this.A1D) {
                throw th2;
            }
            if (AbstractC42311tU.A01()) {
                A0M(this, 0);
                throw th2;
            }
            C123435rV.A00().A01(this.A0S);
            throw th2;
        }
    }

    @Override // p000X.C4A9
    public synchronized void D4j(int i, int i2) {
        boolean zA00;
        int i3 = this.A06;
        int i4 = A1E;
        if (i3 != i4) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            C44301x5 c44301x5 = this.A0A;
            if (c44301x5 != null) {
                int iBCD = this.A0T.BCD();
                int i5 = this.A06;
                if (i5 != i4) {
                    if (iBCD == 0) {
                        zA00 = C2I9.A00(this.A05, iMakeMeasureSpec2, c44301x5.A00);
                    } else if (iBCD == 1) {
                        zA00 = C2I9.A00(i5, iMakeMeasureSpec, c44301x5.A01);
                    }
                    if (!zA00) {
                    }
                }
            }
        }
        Bjr(this.A09, A1I, View.MeasureSpec.makeMeasureSpec(i, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(i2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
    }

    @Override // p000X.AnonymousClass461
    public int getItemCount() {
        return this.A0P.getItemCount();
    }
}
