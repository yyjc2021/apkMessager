package p000X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.BaseMountingView;

/* renamed from: X.2xJ */
/* loaded from: classes2.dex */
public final class C65182xJ extends BaseMountingView implements LifecycleEventObserver {
    public C2HB A00;
    public C20H A01;
    public boolean A02;

    public final void A0y() {
        A0m();
        this.A00 = null;
        this.A01 = null;
        this.A02 = true;
        A0a();
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0z(C2HB c2hb, C20H c20h) {
        boolean z;
        AbstractC42311tU.A00();
        C2HB c2hb2 = this.A00;
        if (c2hb2 == c2hb) {
            if (this.A01 != c20h) {
                throw AnonymousClass001.A0L("Failed requirement.");
            }
            if (((BaseMountingView) this).A08) {
                ((BaseMountingView) this).A0J.A0E();
                return;
            }
            return;
        }
        if (c2hb2 != null) {
            z = c2hb2.A07 != c2hb.A07;
        }
        this.A02 = z;
        ((BaseMountingView) this).A09 = true;
        ((BaseMountingView) this).A0G.setEmpty();
        if (this.A00 != null && this.A02) {
            A0l();
        }
        this.A00 = c2hb;
        this.A01 = c20h;
        A0n();
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0025 A[PHI: r0
      0x0025: PHI (r0v21 boolean) = (r0v0 boolean), (r0v22 boolean) binds: [B:66:0x000d, B:64:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        int width = ((BaseMountingView) this).A01;
        boolean z2 = true;
        if (width == -1) {
            z = false;
            if (((BaseMountingView) this).A00 != -1) {
                z = true;
                if (width == -1) {
                    width = getWidth();
                }
            }
        }
        int height = ((BaseMountingView) this).A00;
        if (height == -1) {
            height = getHeight();
        }
        ((BaseMountingView) this).A01 = -1;
        ((BaseMountingView) this).A00 = -1;
        if (z && !((BaseMountingView) this).A09) {
            setMeasuredDimension(width, height);
            return;
        }
        if (this.A00 == null) {
            setMeasuredDimension(View.MeasureSpec.getMode(i) == 1073741824 ? View.MeasureSpec.getSize(i) : 0, View.MeasureSpec.getMode(i2) == 1073741824 ? View.MeasureSpec.getSize(i2) : 0);
            return;
        }
        C20H c20h = this.A01;
        if (c20h == null) {
            throw AnonymousClass001.A0L("TreeState not available.");
        }
        boolean z3 = c20h.A05.A00;
        if (this.A02 && z3) {
            z2 = false;
        }
        C2HB c2hb = this.A00;
        if (c2hb == null) {
            throw AnonymousClass001.A0L("LayoutState not available.");
        }
        C2I8 c2i8 = c2hb.A09;
        int i3 = c2i8.A03;
        int i4 = c2i8.A00;
        if (z2) {
            A0k();
            boolean z4 = this.A02;
            C2HB c2hbA0e = A0e();
            int iA08 = BaseMountingView.A08(this, c2hbA0e != null ? c2hbA0e.A01 : null, C2IU.A06, width, z4);
            if (iA08 != -1) {
                i3 = iA08;
            }
            boolean z5 = this.A02;
            C2HB c2hbA0e2 = A0e();
            int iA082 = BaseMountingView.A08(this, c2hbA0e2 != null ? c2hbA0e2.A00 : null, C2IU.A01, height, z5);
            if (iA082 != -1) {
                i4 = iA082;
            }
        }
        setMeasuredDimension(i3, i4);
        this.A02 = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        if (event == Lifecycle.Event.ON_DESTROY) {
            A0y();
        }
    }
}
