package p000X;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import com.facebook.litho.BaseMountingView;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* renamed from: X.HnJ */
/* loaded from: classes8.dex */
public final class C37313HnJ extends HorizontalScrollView implements InterfaceC75713dV {
    public BaseMountingView A00;
    public C40133J1x A01;
    public C40286J8h A02;
    public C22518Amw A03;

    @Override // p000X.InterfaceC75713dV
    public void Bmw(List list) {
        list.add(this.A00);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.draw(canvas);
        C40286J8h c40286J8h = this.A02;
        if (c40286J8h != null) {
            c40286J8h.A00();
        }
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i) {
        super.fling(i);
        C40286J8h c40286J8h = this.A02;
        if (c40286J8h != null) {
            c40286J8h.A02 = true;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC36436HSr.A1A(this.A00, 0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, View.MeasureSpec.makeMeasureSpec(0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.A00.Bmq();
        C40133J1x c40133J1x = this.A01;
        if (c40133J1x != null) {
            C22518Amw c22518Amw = this.A03;
            if (c22518Amw != null) {
                ((Function3) c22518Amw.A00).invoke(this, Integer.valueOf(getScrollX()), Integer.valueOf(c40133J1x.A00));
            }
            c40133J1x.A00 = getScrollX();
        }
        C40286J8h c40286J8h = this.A02;
        if (c40286J8h != null) {
            if (!c40286J8h.A04 && !c40286J8h.A05) {
                c40286J8h.A04 = true;
                InterfaceC44629Kzn interfaceC44629Kzn = c40286J8h.A01;
                if (interfaceC44629Kzn != null) {
                    interfaceC44629Kzn.CS0(c40286J8h.A00, 0);
                }
            }
            c40286J8h.A03 = true;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA09 = AbstractC165627oS.A09(motionEvent, -18511607);
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C40286J8h c40286J8h = this.A02;
        if (c40286J8h != null) {
            c40286J8h.A01(motionEvent);
        }
        C0DX.A0B(-1727271642, iA09);
        return zOnTouchEvent;
    }
}
