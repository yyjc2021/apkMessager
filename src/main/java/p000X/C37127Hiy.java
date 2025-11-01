package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hiy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37127Hiy extends Drawable implements C7n7, Drawable.Callback {
    public static final /* synthetic */ C0K8[] A0W = {new C0R7(C37127Hiy.class, "dataSource", "getDataSource()Lcom/facebook/datasource/DataSource;", 0), new C0R7(C37127Hiy.class, "closeable", "getCloseable()Ljava/io/Closeable;", 0)};
    public long A00;
    public Rect A01;
    public C1075753k A02;
    public C41970Jsh A03;
    public C41970Jsh A04;
    public C41970Jsh A05;
    public Object A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public int A0A;
    public int A0B;
    public ColorFilter A0C;
    public InterfaceC44419KwN A0D;
    public Object A0E;
    public Runnable A0F;
    public boolean A0G;
    public final C43247KbZ A0H;
    public final InterfaceC164987n6 A0I;
    public final C5LU A0J;
    public final C37812Hxu A0K;
    public final C41970Jsh A0L;
    public final C41970Jsh A0M;
    public final C41970Jsh A0N;
    public final RunnableC43196Kae A0O;
    public final Function0 A0P;
    public final Function0 A0Q;
    public final Function1 A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;

    public C37127Hiy(InterfaceC164987n6 interfaceC164987n6, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A0I = interfaceC164987n6;
        this.A0V = z;
        this.A0U = z2;
        this.A0T = z3;
        this.A0S = z4;
        this.A0J = new C5LU();
        this.A0K = new C37812Hxu();
        C41652JlB c41652JlB = C41652JlB.A02;
        RunnableC43196Kae runnableC43196Kae = new RunnableC43196Kae();
        runnableC43196Kae.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0O = runnableC43196Kae;
        this.A0B = -1;
        this.A0A = -1;
        HV6 hv6 = new HV6(this, 25);
        this.A0R = hv6;
        C43247KbZ c43247KbZ = new C43247KbZ();
        c43247KbZ.A00 = null;
        c43247KbZ.A01 = hv6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = c43247KbZ;
        C50366OOc c50366OOc = new C50366OOc(this, 30);
        this.A0P = c50366OOc;
        C50366OOc c50366OOc2 = new C50366OOc(this, 31);
        this.A0Q = c50366OOc2;
        this.A0N = new C41970Jsh(c50366OOc, c50366OOc2);
        this.A0L = new C41970Jsh(this.A0P, this.A0Q);
        this.A0M = new C41970Jsh(this.A0P, this.A0Q);
    }

    private final void A00(Rect rect) {
        if (rect != null) {
            A01(rect, this.A0N);
            A01(rect, this.A0L);
            C41970Jsh c41970Jsh = this.A05;
            if (c41970Jsh != null) {
                A01(rect, c41970Jsh);
            }
            A01(rect, this.A0M);
            C41970Jsh c41970Jsh2 = this.A04;
            if (c41970Jsh2 != null) {
                A01(rect, c41970Jsh2);
            }
            C41970Jsh c41970Jsh3 = this.A03;
            if (c41970Jsh3 != null) {
                A01(rect, c41970Jsh3);
            }
            this.A0G = true;
        }
    }

    public static void A01(Rect rect, C41970Jsh c41970Jsh) {
        AbstractC40272J7r abstractC40272J7r = c41970Jsh.A05;
        C53V c53v = c41970Jsh.A04;
        JZA jza = c41970Jsh.A03;
        C41970Jsh.A01(c41970Jsh.A01, rect, c41970Jsh, c41970Jsh.A0B.A02, jza, c53v, abstractC40272J7r);
    }

    public final void A02() {
        C1075753k c1075753k = this.A02;
        if (c1075753k != null) {
            this.A0J.COp(AbstractC41552JjU.A00(null, null, this), c1075753k, this.A00);
        }
        this.A0I.C8w(this);
        Handler handler = C41652JlB.A00;
        RunnableC43196Kae runnableC43196Kae = this.A0O;
        handler.removeCallbacks(runnableC43196Kae);
        C41652JlB.A01.A01(runnableC43196Kae);
        this.A00 = 0L;
        C43247KbZ c43247KbZ = this.A0H;
        C0K8[] c0k8Arr = A0W;
        c43247KbZ.D61(null, c0k8Arr[1]);
        this.A0K.D61(null, c0k8Arr[0]);
        this.A02 = null;
        this.A06 = null;
        this.A0B = -1;
        this.A0A = -1;
        this.A08 = false;
        this.A09 = false;
        this.A0N.A03(true);
        this.A0L.A03(true);
        C41970Jsh c41970Jsh = this.A05;
        if (c41970Jsh != null) {
            c41970Jsh.A03(true);
        }
        this.A0M.A03(true);
        C41970Jsh c41970Jsh2 = this.A04;
        if (c41970Jsh2 != null) {
            c41970Jsh2.A03(true);
        }
        C41970Jsh c41970Jsh3 = this.A03;
        if (c41970Jsh3 != null) {
            c41970Jsh3.A03(true);
        }
        this.A0G = false;
        this.A0J.A02(this.A0V, this.A0U, this.A0T, this.A0S);
    }

    @Override // p000X.C7n7
    public void AHc() {
        C41970Jsh c41970Jsh = this.A0L;
        AbstractC40272J7r abstractC40272J7r = c41970Jsh.A05;
        C53V c53v = c41970Jsh.A04;
        JZA jza = c41970Jsh.A03;
        C40714JPh c40714JPh = c41970Jsh.A0B.A02;
        C41970Jsh.A01(c41970Jsh.A01, c41970Jsh.A02, c41970Jsh, c40714JPh, jza, c53v, abstractC40272J7r);
    }

    @Override // p000X.C7n7
    public Drawable AXc() {
        AbstractC40272J7r abstractC40272J7r = this.A0L.A05;
        if (abstractC40272J7r instanceof C37952I1w) {
            return ((C37952I1w) abstractC40272J7r).A02;
        }
        return null;
    }

    @Override // p000X.C7n7
    public Object AdS() {
        return this.A06;
    }

    @Override // p000X.C7n7
    public Object Ang() {
        return this.A0E;
    }

    @Override // p000X.C7n7
    public long AsQ() {
        return this.A00;
    }

    @Override // p000X.C7n7
    public InterfaceC164987n6 AsU() {
        return this.A0I;
    }

    @Override // p000X.C7n7
    public C1075753k AsX() {
        return this.A02;
    }

    @Override // p000X.C7n7
    public Runnable B99() {
        return this.A0F;
    }

    @Override // p000X.C7n7
    public boolean BRS() {
        return this.A0L.A05 != null;
    }

    @Override // p000X.C7n7
    public boolean BXZ() {
        return this.A07;
    }

    @Override // p000X.C7n7
    public void Cyw(Object obj) {
        this.A0E = obj;
    }

    @Override // p000X.C7n7
    public void Cz1() {
        this.A07 = false;
    }

    @Override // p000X.C7n7
    public void D0F(int i, int i2) {
        this.A0B = i;
        this.A0A = i2;
    }

    @Override // p000X.C7n7
    public void D1a() {
    }

    @Override // p000X.C7n7
    public void D2R(Drawable drawable) {
        C41970Jsh c41970Jsh = this.A0M;
        C37952I1w c37952I1w = new C37952I1w(drawable, false);
        C40714JPh c40714JPh = c41970Jsh.A0B.A02;
        C41970Jsh.A01(c41970Jsh.A01, c41970Jsh.A02, c41970Jsh, c40714JPh, null, null, c37952I1w);
    }

    @Override // p000X.C7n7
    public void D3u(Runnable runnable) {
        this.A0F = runnable;
    }

    @Override // p000X.C7n7
    public void D6g(InterfaceC44419KwN interfaceC44419KwN) {
        this.A0D = interfaceC44419KwN;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Function1 function1;
        Function1 function12;
        Function1 function13;
        C24750yX.A0G(canvas, 0);
        if (!this.A0G) {
            A00(getBounds());
        }
        C41970Jsh c41970Jsh = this.A03;
        if (c41970Jsh != null && (function13 = c41970Jsh.A06) != null) {
            function13.invoke(canvas);
        }
        Function1 function14 = this.A0N.A06;
        if (function14 != null) {
            function14.invoke(canvas);
        }
        Function1 function15 = this.A0L.A06;
        if (function15 != null) {
            function15.invoke(canvas);
        }
        C41970Jsh c41970Jsh2 = this.A05;
        if (c41970Jsh2 != null && (function12 = c41970Jsh2.A06) != null) {
            function12.invoke(canvas);
        }
        Function1 function16 = this.A0M.A06;
        if (function16 != null) {
            function16.invoke(canvas);
        }
        C41970Jsh c41970Jsh3 = this.A04;
        if (c41970Jsh3 == null || (function1 = c41970Jsh3.A06) == null) {
            return;
        }
        function1.invoke(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = this.A0A;
        return i == -1 ? super.getIntrinsicHeight() : i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = this.A0B;
        return i == -1 ? super.getIntrinsicWidth() : i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        A00(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        AbstractC36440HSv.A0s(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A0N.A02(i);
        this.A0L.A02(i);
        C41970Jsh c41970Jsh = this.A05;
        if (c41970Jsh != null) {
            c41970Jsh.A02(i);
        }
        this.A0M.A02(i);
        C41970Jsh c41970Jsh2 = this.A04;
        if (c41970Jsh2 != null) {
            c41970Jsh2.A02(i);
        }
        C41970Jsh c41970Jsh3 = this.A03;
        if (c41970Jsh3 != null) {
            c41970Jsh3.A02(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A0C = colorFilter;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        InterfaceC44419KwN interfaceC44419KwN = this.A0D;
        if (interfaceC44419KwN != null) {
            interfaceC44419KwN.CeN(z);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        AbstractC36440HSv.A0r(this, runnable);
    }

    public C37127Hiy() {
        this(new K7X(), false, false, false, false);
    }
}
