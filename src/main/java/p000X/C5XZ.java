package p000X;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.facebook.media.attachment.Kaleidoscope;
import redex.C$StoreFenceHelper;

/* renamed from: X.5XZ */
/* loaded from: classes4.dex */
public class C5XZ implements AnonymousClass476 {
    public final StaggeredGridLayoutManager A00;

    public C5XZ(int i, int i2, int i3, boolean z) {
        C51557OvP c51557OvP = new C51557OvP(i, i2);
        c51557OvP.A00 = AbstractC93734aB.A1C(null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c51557OvP;
        c51557OvP.A1r(z);
        c51557OvP.A1j(null);
        if (i3 != ((StaggeredGridLayoutManager) c51557OvP).A01) {
            if (i3 != 0 && i3 != 2) {
                throw AnonymousClass001.A0L("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
            }
            ((StaggeredGridLayoutManager) c51557OvP).A01 = i3;
            c51557OvP.A0i();
        }
    }

    @Override // p000X.AnonymousClass476
    public int A9O(int i, int i2, int i3, int i4) {
        double d;
        double d2;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        int i5 = staggeredGridLayoutManager.A06;
        if (staggeredGridLayoutManager.A02 == 0) {
            d = i3;
            d2 = i;
        } else {
            d = i4;
            d2 = i2;
        }
        return ((int) Math.ceil(d / d2)) * i5;
    }

    @Override // p000X.AnonymousClass476
    public InterfaceC44513Kxv AMF(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        int i3 = staggeredGridLayoutManager.A02;
        int i4 = staggeredGridLayoutManager.A06;
        C3RI c3ri = new C3RI();
        c3ri.A03 = i;
        c3ri.A00 = i2;
        c3ri.A01 = i3;
        c3ri.A02 = i4;
        c3ri.A04 = new int[i4];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3ri;
    }

    @Override // p000X.AnonymousClass461
    public int AUJ() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        C24750yX.A0G(staggeredGridLayoutManager, 0);
        int[] iArrA1t = staggeredGridLayoutManager.A1t();
        int length = iArrA1t.length;
        if (length == 0) {
            return Integer.MAX_VALUE;
        }
        int i = iArrA1t[0];
        int i2 = length - 1;
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                int i4 = iArrA1t[i3];
                if (i > i4) {
                    i = i4;
                }
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i;
    }

    @Override // p000X.AnonymousClass461
    public int AUL() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        C24750yX.A0G(staggeredGridLayoutManager, 0);
        int[] iArrA1u = staggeredGridLayoutManager.A1u(null);
        int length = iArrA1u.length;
        if (length == 0) {
            return Integer.MAX_VALUE;
        }
        int i = iArrA1u[0];
        int i2 = length - 1;
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                int i4 = iArrA1u[i3];
                if (i > i4) {
                    i = i4;
                }
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i;
    }

    @Override // p000X.AnonymousClass461
    public int AUO() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        C24750yX.A0G(staggeredGridLayoutManager, 0);
        int[] iArrA1v = staggeredGridLayoutManager.A1v(null);
        int length = iArrA1v.length;
        if (length == 0) {
            return Integer.MIN_VALUE;
        }
        int i = iArrA1v[0];
        int i2 = length - 1;
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                int i4 = iArrA1v[i3];
                if (i < i4) {
                    i = i4;
                }
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i;
    }

    @Override // p000X.AnonymousClass461
    public int AUP() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        C24750yX.A0G(staggeredGridLayoutManager, 0);
        int[] iArrA1w = staggeredGridLayoutManager.A1w(null);
        int length = iArrA1w.length;
        if (length == 0) {
            return Integer.MIN_VALUE;
        }
        int i = iArrA1w[0];
        int i2 = length - 1;
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                int i4 = iArrA1w[i3];
                if (i < i4) {
                    i = i4;
                }
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i;
    }

    @Override // p000X.AnonymousClass476
    public int AeU(C4Ln c4Ln, int i) {
        int size;
        C24750yX.A0G(c4Ln, 1);
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        if (staggeredGridLayoutManager.A02 != 0) {
            return View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        Number number = (Number) c4Ln.AiD("OVERRIDE_SIZE");
        if (number != null) {
            size = number.intValue();
        } else {
            size = (c4Ln.BXt() ? staggeredGridLayoutManager.A06 : 1) * (View.MeasureSpec.getSize(i) / staggeredGridLayoutManager.A06);
        }
        return View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
    }

    @Override // p000X.AnonymousClass476
    public int AeY(C4Ln c4Ln, int i) {
        int size;
        C24750yX.A0G(c4Ln, 1);
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        if (staggeredGridLayoutManager.A02 == 0) {
            return View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        Number number = (Number) c4Ln.AiD("OVERRIDE_SIZE");
        if (number != null) {
            size = number.intValue();
        } else {
            size = (c4Ln.BXt() ? staggeredGridLayoutManager.A06 : 1) * (View.MeasureSpec.getSize(i) / staggeredGridLayoutManager.A06);
        }
        return View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
    }

    @Override // p000X.AnonymousClass476
    public AbstractC882949k Avr() {
        return this.A00;
    }

    @Override // p000X.AnonymousClass476
    public int BCD() {
        return this.A00.A02;
    }

    @Override // p000X.AnonymousClass476
    public void CuE(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.A00;
        StaggeredGridLayoutManager.SavedState savedState = staggeredGridLayoutManager.A0A;
        if (savedState != null) {
            savedState.A09 = null;
            savedState.A02 = 0;
            savedState.A00 = -1;
            savedState.A03 = -1;
        }
        staggeredGridLayoutManager.A03 = i;
        staggeredGridLayoutManager.A04 = i2;
        staggeredGridLayoutManager.A0i();
    }

    @Override // p000X.AnonymousClass476
    public void D3y(InterfaceC90524Kj interfaceC90524Kj) {
    }

    @Override // p000X.AnonymousClass461
    public int getItemCount() {
        return this.A00.A0W();
    }
}
