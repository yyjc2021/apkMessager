package p000X;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;

/* renamed from: X.5Lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111585Lb extends AbstractC36450HTk implements AnonymousClass495 {
    public static final Handler A0R = new Handler(Looper.getMainLooper());
    public static final C111595Lc A0S = C111595Lc.A00();
    public int A00;
    public long A01;
    public C2D2 A02;
    public C4AG A03;
    public C111725Lp A04;
    public C1075753k A05;
    public C5LY A06;
    public Object A07;
    public Object A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public int A0E;
    public int A0F;
    public Runnable A0G;
    public final C111675Lk A0H;
    public final InterfaceC164987n6 A0I;
    public final C5LU A0J;
    public final InterfaceC90054Ia A0K;
    public final Runnable A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;

    public C111585Lb(InterfaceC164987n6 interfaceC164987n6, C1077354a c1077354a, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A0M = z;
        this.A09 = str;
        this.A0Q = z2;
        this.A0P = z3;
        this.A0O = z4;
        this.A0N = z5;
        C5LU c5lu = new C5LU();
        this.A0J = c5lu;
        c5lu.A05 = c1077354a;
        C5LU.A00(c5lu);
        this.A0I = interfaceC164987n6;
        this.A0L = new Runnable() { // from class: X.5Lh
            public static final String __redex_internal_original_name = "FrescoDrawable2Impl$releaseRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C5LY c5ly;
                C111585Lb c111585Lb = this.A00;
                c111585Lb.A0B();
                C111585Lb.A0S.A02(c111585Lb);
                if (c111585Lb.A0M || (c5ly = c111585Lb.A06) == null) {
                    return;
                }
                c5ly.A04(c111585Lb);
            }
        };
        Matrix matrix = C111655Li.A03;
        C111665Lj c111665Lj = C111665Lj.A00;
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C24750yX.A0D(interfaceC84623wX);
        this.A0H = new C111675Lk(c111665Lj, interfaceC84623wX);
        this.A0K = new C4M2() { // from class: X.5Ll
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
            @Override // p000X.C4M2, p000X.InterfaceC876145y
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void Cbt(String str2, String str3, boolean z6) {
                String strA00;
                String strA002;
                String str4;
                int i;
                int i2;
                boolean zEquals;
                C24750yX.A0G(str3, 1);
                C111585Lb c111585Lb = this.A00;
                switch (str3.hashCode()) {
                    case -1917159454:
                        i = 832;
                        strA00 = C18M.A00(i);
                        zEquals = str3.equals(strA00);
                        i2 = 7;
                        if (!zEquals) {
                            i2 = 1;
                            break;
                        }
                        break;
                    case -1914072202:
                        if (str3.equals("BitmapMemoryCacheGetProducer")) {
                            i2 = 5;
                            break;
                        }
                        break;
                    case -1683996557:
                        i = 780;
                        strA00 = C18M.A00(i);
                        zEquals = str3.equals(strA00);
                        i2 = 7;
                        if (!zEquals) {
                        }
                        break;
                    case -1579985851:
                        i = 779;
                        strA00 = C18M.A00(i);
                        zEquals = str3.equals(strA00);
                        i2 = 7;
                        if (!zEquals) {
                        }
                        break;
                    case -1307634203:
                        zEquals = str3.equals("EncodedMemoryCacheProducer");
                        i2 = 4;
                        if (!zEquals) {
                        }
                        break;
                    case -1224383234:
                        zEquals = str3.equals("NetworkFetchProducer");
                        i2 = 2;
                        if (!zEquals) {
                        }
                        break;
                    case 473552259:
                        strA00 = AbstractC36434HSp.A00(254);
                        zEquals = str3.equals(strA00);
                        i2 = 7;
                        if (!zEquals) {
                        }
                        break;
                    case 656304759:
                        strA002 = "DiskCacheProducer";
                        zEquals = str3.equals(strA002);
                        i2 = 3;
                        if (!zEquals) {
                        }
                        break;
                    case 957714404:
                        str4 = "BitmapMemoryCacheProducer";
                        if (str3.equals(str4)) {
                        }
                        break;
                    case 1019542023:
                        i = 777;
                        strA00 = C18M.A00(i);
                        zEquals = str3.equals(strA00);
                        i2 = 7;
                        if (!zEquals) {
                        }
                        break;
                    case 1023071510:
                        str4 = "PostprocessedBitmapMemoryCacheProducer";
                        if (str3.equals(str4)) {
                        }
                        break;
                    case 1721672898:
                        strA00 = "DataFetchProducer";
                        zEquals = str3.equals(strA00);
                        i2 = 7;
                        if (!zEquals) {
                        }
                        break;
                    case 1793127518:
                        strA00 = "LocalContentUriThumbnailFetchProducer";
                        zEquals = str3.equals(strA00);
                        i2 = 7;
                        if (!zEquals) {
                        }
                        break;
                    case 2109593398:
                        strA002 = C18M.A00(825);
                        zEquals = str3.equals(strA002);
                        i2 = 3;
                        if (!zEquals) {
                        }
                        break;
                    case 2113652014:
                        strA00 = "LocalContentUriFetchProducer";
                        zEquals = str3.equals(strA00);
                        i2 = 7;
                        if (!zEquals) {
                        }
                        break;
                }
                c111585Lb.A00 = i2;
            }
        };
        this.A00 = 1;
        this.A0F = -1;
        this.A0E = -1;
    }

    @Override // p000X.AbstractC36450HTk
    public int A07() {
        C4LQ c4lq;
        C2D2 c2d2 = this.A02;
        if (c2d2 == null || !C2D2.A06(c2d2) || (c4lq = (C4LQ) c2d2.A09()) == null) {
            return -1;
        }
        return c4lq.getHeight();
    }

    public void A0B() {
        if (this.A0A) {
            A0R.removeCallbacks(this.A0L);
            this.A0A = false;
        }
    }

    public final void A0C(Drawable drawable, C2D2 c2d2) {
        A0S.A01(this);
        A0B();
        C111675Lk c111675Lk = this.A0H;
        if (drawable != c111675Lk) {
            c111675Lk.A03(C111665Lj.A00);
        }
        C2D2.A04(this.A02);
        this.A02 = C2D2.A02(c2d2);
        A03(drawable, 1);
    }

    @Override // p000X.C7n7
    public void AHc() {
    }

    @Override // p000X.C7n7
    public Drawable AXc() {
        Drawable drawableA02 = A02(1);
        C111675Lk c111675Lk = this.A0H;
        return drawableA02 == c111675Lk ? ((C111655Li) c111675Lk).A00 : drawableA02;
    }

    @Override // p000X.C7n7
    public Object AdS() {
        return this.A07;
    }

    @Override // p000X.C7n7
    public Object Ang() {
        return this.A08;
    }

    @Override // p000X.C7n7
    public synchronized long AsQ() {
        return this.A01;
    }

    @Override // p000X.C7n7
    public InterfaceC164987n6 AsU() {
        return this.A0I;
    }

    @Override // p000X.C7n7
    public C1075753k AsX() {
        return this.A05;
    }

    @Override // p000X.C7n7
    public Runnable B99() {
        return this.A0G;
    }

    @Override // p000X.C7n7
    public boolean BXZ() {
        return this.A0B;
    }

    @Override // p000X.AnonymousClass495
    public void BtJ(C4AG c4ag) {
    }

    @Override // p000X.AnonymousClass495
    public void C4U(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        C1075753k c1075753k = this.A05;
        C5LY c5ly = this.A06;
        if (c4ag != this.A03 || c1075753k == null || c5ly == null) {
            this.A0I.C8h(this);
        } else {
            c5ly.A03(c4ag, c1075753k, this);
        }
    }

    @Override // p000X.AnonymousClass495
    public void CHJ(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        C1075753k c1075753k = this.A05;
        C5LY c5ly = this.A06;
        if (c4ag != this.A03 || c1075753k == null || c5ly == null) {
            this.A0I.C8k(this);
            return;
        }
        if (c4ag.BRo()) {
            C2D2 c2d2 = (C2D2) c4ag.BAr();
            try {
                if (C2D2.A06(c2d2)) {
                    C5LY.A01(c2d2, c4ag, c1075753k, c5ly, this, false);
                } else {
                    c5ly.A03(c4ag, c1075753k, this);
                }
            } finally {
                C2D2.A04(c2d2);
            }
        }
    }

    @Override // p000X.AnonymousClass495
    public void CN0(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        C1075753k c1075753k = this.A05;
        C5LY c5ly = this.A06;
        if (c4ag != this.A03 || c1075753k == null || c5ly == null || c4ag.BXc()) {
            return;
        }
        A09(c4ag.B7m());
    }

    @Override // p000X.C7n7
    public void Cyw(Object obj) {
        this.A08 = obj;
    }

    @Override // p000X.C7n7
    public void Cz1() {
        this.A0B = false;
    }

    @Override // p000X.C7n7
    public void D0F(int i, int i2) {
        this.A0F = i;
        this.A0E = i2;
    }

    @Override // p000X.C7n7
    public void D3u(Runnable runnable) {
        this.A0G = runnable;
    }

    @Override // p000X.AbstractC36450HTk, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        C5LY c5ly;
        A0S.A01(this);
        A0B();
        if (this.A0M && this.A0B && (c5ly = this.A06) != null) {
            c5ly.A04(this);
        }
        this.A01 = 0L;
        super.close();
        HTj.A00(this);
        invalidateSelf();
        this.A0H.A03(C111665Lj.A00);
        C2D2.A04(this.A02);
        this.A02 = null;
        this.A06 = null;
        C4AG c4ag = this.A03;
        if (c4ag != null) {
            c4ag.AGF();
        }
        this.A03 = null;
        this.A0B = false;
        this.A05 = null;
        this.A00 = 1;
        this.A08 = null;
        this.A0C = false;
        this.A0D = false;
        this.A04 = null;
        this.A0J.A02(this.A0Q, this.A0P, this.A0O, this.A0N);
    }

    @Override // p000X.HTi, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = this.A0E;
        return i == -1 ? super.getIntrinsicHeight() : i;
    }

    @Override // p000X.HTi, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = this.A0F;
        return i == -1 ? super.getIntrinsicWidth() : i;
    }

    @Override // p000X.InterfaceC162107iC
    public void release() {
        close();
    }
}
