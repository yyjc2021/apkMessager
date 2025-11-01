package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.litho.BaseMountingView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.2Nr */
/* loaded from: classes2.dex */
public final class C51062Nr {
    public static final C51072Ns A08 = new C51072Ns();
    public static final Map A09 = new HashMap();
    public boolean A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final C2H3 A06;
    public final C29G A07;

    public C51062Nr(C2H3 c2h3, C29G c29g, int i, int i2, int i3, int i4, int i5) {
        this.A06 = c2h3;
        this.A07 = c29g;
        this.A01 = i;
        this.A02 = i2;
        this.A04 = i3;
        this.A03 = i4;
        this.A05 = i5;
    }

    public final Rect A00() {
        if (this.A01 == 0 && this.A00) {
            C2H3 c2h3 = this.A06;
            return new Rect(0, 0, c2h3.getWidth(), c2h3.getHeight());
        }
        int i = this.A02 + this.A03;
        int i2 = this.A04 + this.A05;
        C2H3 c2h32 = this.A06;
        return new Rect(i, i2, c2h32.getWidth() + i, c2h32.getHeight() + i2);
    }

    public final View A01() {
        BaseMountingView baseMountingViewA02;
        C42131sw c42131sw;
        C1GB c1gb;
        Object obj = null;
        if (AnonymousClass001.A1O(this.A01) && (baseMountingViewA02 = A02()) != null && (c42131sw = baseMountingViewA02.A0J) != null) {
            int iA01 = c42131sw.A05.A01();
            int i = 0;
            while (true) {
                if (i < iA01) {
                    C50372Jt c50372JtA0A = c42131sw.A0A(i);
                    if (c50372JtA0A != null && (c1gb = AbstractC63612uM.A00(c50372JtA0A.A01).A03) != null && c1gb == this.A07.A04()) {
                        obj = c50372JtA0A.A04;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    public final BaseMountingView A02() {
        C20F c20f = this.A06.A00.A0D;
        return (BaseMountingView) (c20f == null ? null : c20f.A02.B19());
    }

    public final C1GB A03() {
        C29G c29g = this.A07;
        return ((AnonymousClass260) c29g.A0u.get(this.A01)).A04;
    }

    public final List A04() {
        C51062Nr c51062NrA02;
        C2H3 c2h3 = this.A06;
        if (!(c2h3 instanceof C2H8)) {
            int i = this.A01;
            if (i != 0) {
                int i2 = i - 1;
                if (i2 >= 0) {
                    c51062NrA02 = A08.A02(c2h3, i2, this.A02, this.A04, this.A03, this.A05);
                    return AbstractC16250gj.A1F(c51062NrA02);
                }
            } else {
                if (!(c2h3 instanceof C2HD)) {
                    return C51072Ns.A01(c2h3, this.A02 + this.A03, this.A04 + this.A05);
                }
                C2H3 c2h32 = c2h3.A02.A05;
                if (c2h32 != null) {
                    if (c2h32.A03().A0u.size() != 1) {
                        int size = c2h32.A03().A0u.size() - 2;
                        if (size < 0) {
                            size = 0;
                        }
                        c51062NrA02 = A08.A02(c2h32, size, c2h3.BPA(0), c2h3.BPY(0), this.A02 + this.A03, this.A04 + this.A05);
                        return AbstractC16250gj.A1F(c51062NrA02);
                    }
                    if (c2h32.A03.size() != 0) {
                        return C51072Ns.A01(c2h32, this.A02 + this.A03, this.A04 + this.A05);
                    }
                }
            }
        }
        return C17700kr.A00;
    }
}
