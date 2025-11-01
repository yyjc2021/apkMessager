package p000X;

import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;

/* renamed from: X.53G */
/* loaded from: classes4.dex */
public final class C53G extends HTF {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public ColorFilter A05;
    public PointF A06;
    public PointF A07;
    public Drawable A08;
    public Drawable A09;
    public Drawable A0A;
    public Drawable A0B;
    public Drawable A0C;
    public InterfaceC84623wX A0D;
    public InterfaceC84623wX A0E;
    public InterfaceC84623wX A0F;
    public InterfaceC162187iK A0G;
    public Integer A0H;
    public Integer A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C53G(C53F c53f) {
        super(c53f);
        C24750yX.A0G(c53f, 1);
        this.A0N = true;
        this.A0K = true;
        this.A0I = c53f.A0I;
        this.A03 = c53f.A03;
        this.A0B = c53f.A0B;
        this.A0E = c53f.A0E;
        this.A07 = c53f.A07;
        this.A0M = c53f.A0O;
        this.A04 = c53f.A04;
        this.A0C = c53f.A0C;
        this.A0F = c53f.A0F;
        this.A0H = c53f.A0H;
        this.A00 = c53f.A00;
        this.A0D = c53f.A0D;
        this.A06 = c53f.A06;
        this.A09 = c53f.A09;
        this.A0L = c53f.A0N;
        this.A05 = c53f.A05;
        this.A02 = c53f.A02;
        this.A0A = c53f.A0A;
        this.A0O = c53f.A0M;
        this.A0J = c53f.A0J;
        this.A0K = c53f.A0K;
        this.A01 = c53f.A01;
        this.A0G = c53f.A0G;
        this.A0N = c53f.A0L;
    }

    public final void A02(int i) {
        this.A0H = null;
        this.A00 = i;
        this.A09 = null;
    }

    public final void A03(int i) {
        this.A0I = Integer.valueOf(i);
        this.A03 = 0;
        this.A0B = null;
    }

    public final void A04(int i) {
        this.A03 = i;
        this.A0I = null;
        this.A0B = null;
    }

    public final void A05(Drawable drawable) {
        this.A0H = null;
        this.A00 = 0;
        this.A09 = drawable;
    }

    public final void A06(Drawable drawable) {
        this.A0A = drawable;
        this.A02 = 0;
    }

    public final void A07(Drawable drawable) {
        this.A0B = drawable;
        this.A0I = null;
        this.A03 = 0;
    }

    public final void A08(Drawable drawable, InterfaceC84623wX interfaceC84623wX) {
        this.A0B = drawable;
        this.A0E = interfaceC84623wX;
        this.A0I = null;
        this.A03 = 0;
    }

    public final void A09(InterfaceC84623wX interfaceC84623wX, int i) {
        this.A03 = i;
        this.A0E = interfaceC84623wX;
        this.A0I = null;
        this.A0B = null;
    }

    public C53G() {
        this.A0N = true;
        this.A0K = true;
    }
}
