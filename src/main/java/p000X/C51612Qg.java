package p000X;

import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51612Qg {
    public int A00;
    public ComponentTree A01;
    public C20H A02;
    public C44331xB A03;
    public C4Ln A04;
    public InterfaceC874245b A05;
    public InterfaceC873444p A06;
    public boolean A07;
    public C112615Pp A0C;
    public final InterfaceC78153k7 A0E;
    public final AnonymousClass050 A0H;
    public final C3kA A0I;
    public final int A0D = C20F.A09.getAndIncrement();
    public C2RY A0B = null;
    public final AtomicInteger A0F = new AtomicInteger(0);
    public final boolean A0G = true;
    public int A0A = -1;
    public int A09 = -1;
    public boolean A08 = true;

    public C51612Qg(InterfaceC78153k7 interfaceC78153k7, AnonymousClass050 anonymousClass050, C3kA c3kA, C4Ln c4Ln, InterfaceC874245b interfaceC874245b, InterfaceC873444p interfaceC873444p) {
        this.A0E = interfaceC78153k7;
        this.A0H = anonymousClass050;
        this.A05 = interfaceC874245b;
        this.A0I = c3kA;
        this.A06 = interfaceC873444p;
        this.A04 = c4Ln;
    }

    private final ComponentTree A00(C41681s6 c41681s6) {
        C47K c47k;
        ComponentTree componentTreeA00 = this.A01;
        if (componentTreeA00 == null) {
            if (this.A0E != null) {
                this.A0C = new C112615Pp(this);
            }
            int i = AnonymousClass050.DEFAULT_BACKGROUND_THREAD_PRIORITY;
            C07550Bi c07550BiA00 = AnonymousClass051.A00(this.A0H);
            String strAww = A02().Aww();
            if (strAww != null) {
                c07550BiA00.A06 = strAww;
            }
            AbstractC77993jo abstractC77993joAfQ = A02().AfQ();
            if (abstractC77993joAfQ != null) {
                c07550BiA00.A02 = abstractC77993joAfQ;
            }
            AnonymousClass050 anonymousClass050A00 = c07550BiA00.A00();
            AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(A02().AfI(), c41681s6);
            anonymousClass209A01.A05 = this.A0C;
            anonymousClass209A01.A08 = anonymousClass050A00;
            anonymousClass209A01.A00 = this.A0D;
            anonymousClass209A01.A0A = this.A06;
            anonymousClass209A01.A07 = this.A02;
            C3kA c3kA = this.A0I;
            if (c3kA != null) {
                final C44291x3 c44291x3 = c3kA.A00;
                int i2 = C44291x3.A1E;
                c47k = new C47K() { // from class: X.3R4
                    @Override // p000X.C47K
                    public final void CTw(int i3, int i4, int i5, boolean z) {
                        int i6;
                        int i7;
                        int i8;
                        C51612Qg c51612Qg = this.A00;
                        synchronized (c51612Qg) {
                            i6 = c51612Qg.A00;
                        }
                        if (i6 != i5) {
                            synchronized (c51612Qg) {
                                c51612Qg.A00 = i5;
                            }
                            C44291x3 c44291x32 = c44291x3;
                            int i9 = C44291x3.A1E;
                            C44301x5 c44301x5 = c44291x32.A1C;
                            if (c44301x5 != null) {
                                int i10 = c44291x32.A0T.BCD() == 0 ? c44301x5.A00 : c44301x5.A01;
                                if (i10 != -1) {
                                    synchronized (c51612Qg) {
                                        i8 = c51612Qg.A00;
                                    }
                                    if (i8 <= i10) {
                                        return;
                                    }
                                }
                            }
                            synchronized (c44291x32) {
                                C44301x5 c44301x52 = c44291x32.A1C;
                                if (c44301x52 != null && !c44291x32.A0o) {
                                    List list = c44291x32.A0g;
                                    int size = list.size();
                                    int i11 = 0;
                                    for (int i12 = 0; i12 < size; i12++) {
                                        C51612Qg c51612Qg2 = (C51612Qg) list.get(i12);
                                        synchronized (c51612Qg2) {
                                            i7 = c51612Qg2.A00;
                                        }
                                        if (i7 > i11) {
                                            i11 = i7;
                                        }
                                    }
                                    if (i11 != c44301x52.A00) {
                                        int iMax = Math.max(c44291x32.A0T.A9O(View.MeasureSpec.getSize(c44291x32.A06), View.MeasureSpec.getSize(c44291x32.A05), i4, i11), 1);
                                        c44301x52.A00 = i11;
                                        c44291x32.A04 = iMax;
                                    }
                                }
                                if (AbstractC45071yS.A00) {
                                    c44291x32.hashCode();
                                }
                                RecyclerView recyclerView = c44291x32.A08;
                                Handler handler = c44291x32.A0M;
                                Runnable runnable = c44291x32.A0d;
                                handler.removeCallbacks(runnable);
                                if (recyclerView != null) {
                                    recyclerView.removeCallbacks(runnable);
                                    recyclerView.postOnAnimation(runnable);
                                } else {
                                    handler.post(runnable);
                                }
                            }
                        }
                    }
                };
            } else {
                c47k = null;
            }
            anonymousClass209A01.A04 = c47k;
            C2RY c2ry = this.A0B;
            if (c2ry == null) {
                c2ry = new C2RY();
                this.A0B = c2ry;
            }
            anonymousClass209A01.A06 = c2ry;
            InterfaceC874245b interfaceC874245b = this.A05;
            if (AnonymousClass050.customPoolScopesEnabled) {
                anonymousClass209A01.A09 = interfaceC874245b;
            }
            componentTreeA00 = anonymousClass209A01.A00();
            c2ry.A00 = componentTreeA00;
            C44331xB c44331xB = this.A03;
            if (c44331xB != null) {
                componentTreeA00.A0h = c44331xB;
            }
            this.A01 = componentTreeA00;
        }
        if (componentTreeA00 != null) {
            return componentTreeA00;
        }
        throw AnonymousClass001.A0O();
    }

    public synchronized ComponentTree A01() {
        return this.A01;
    }

    public synchronized C4Ln A02() {
        return this.A04;
    }

    public synchronized void A03() {
        ComponentTree componentTree;
        Boolean bool;
        Object objAiD = A02().AiD("acquire_state_handler");
        if ((!(objAiD instanceof Boolean) || (bool = (Boolean) objAiD) == null || bool.booleanValue()) && (componentTree = this.A01) != null) {
            this.A02 = componentTree.A0F();
        }
        A04();
    }

    public final synchronized void A04() {
        ComponentTree componentTree = this.A01;
        if (componentTree == null) {
            this.A07 = false;
        } else {
            C112615Pp c112615Pp = this.A0C;
            if (c112615Pp != null) {
                c112615Pp.Bki(C0RG.A0C);
            } else {
                componentTree.A0J();
                this.A01 = null;
                this.A07 = false;
            }
        }
    }

    @NeverInline
    public final synchronized void A05() {
        ComponentTree componentTree = this.A01;
        if (componentTree != null) {
            LithoView lithoView = componentTree.A07;
            if (lithoView == null || !lithoView.isAttachedToWindow()) {
                A04();
            } else {
                lithoView.addOnAttachStateChangeListener(new C3N5(this, 0));
            }
        }
    }

    public void A06(C41681s6 c41681s6, int i, int i2, C44301x5 c44301x5) {
        C2Q8 c2q8;
        synchronized (this) {
            if (!A02().Cq9()) {
                this.A0A = i;
                this.A09 = i2;
                ComponentTree componentTreeA00 = A00(c41681s6);
                C1GB c1gbAfI = A02().AfI();
                C4Ln c4LnA02 = A02();
                C45111yW c45111yW = null;
                if ((c4LnA02 instanceof C2Q8) && (c2q8 = (C2Q8) c4LnA02) != null) {
                    c45111yW = c2q8.A00;
                }
                ComponentTree.A04(c1gbAfI, componentTreeA00, c44301x5, c45111yW, i, i2, 0, -1, false);
                synchronized (this) {
                    if (componentTreeA00 == this.A01 && c1gbAfI == A02().AfI()) {
                        this.A07 = true;
                        if (c44301x5 != null) {
                            this.A00 = c44301x5.A00;
                        }
                    }
                }
            }
        }
    }

    public void A07(C41681s6 c41681s6, C47K c47k, int i, int i2) {
        C2Q8 c2q8;
        synchronized (this) {
            if (!A02().Cq9()) {
                this.A0A = i;
                this.A09 = i2;
                ComponentTree componentTreeA00 = A00(c41681s6);
                C1GB c1gbAfI = A02().AfI();
                C4Ln c4LnA02 = A02();
                C45111yW c45111yW = null;
                if ((c4LnA02 instanceof C2Q8) && (c2q8 = (C2Q8) c4LnA02) != null) {
                    c45111yW = c2q8.A00;
                }
                if (c47k != null) {
                    componentTreeA00.A0N(c47k);
                }
                ComponentTree.A04(c1gbAfI, componentTreeA00, null, c45111yW, i, i2, 1, -1, true);
                synchronized (this) {
                    if (this.A01 == componentTreeA00 && c1gbAfI == A02().AfI()) {
                        this.A07 = true;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A08() {
        boolean z;
        boolean z2;
        z = true;
        if (!A02().Cq9()) {
            ComponentTree componentTree = this.A01;
            if (componentTree != null) {
                int i = this.A0A;
                int i2 = this.A09;
                synchronized (componentTree) {
                    if (!ComponentTree.A0E(componentTree, componentTree.A06, i, i2)) {
                        z2 = ComponentTree.A0E(componentTree, componentTree.A05, i, i2);
                    }
                }
                if (!z2) {
                    z = false;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A09(int i, int i2) {
        boolean z;
        if (this.A07 && this.A0A == i) {
            z = true;
            if (this.A09 != i2) {
            }
        } else {
            z = false;
        }
        return z;
    }
}
