package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.orca.R;

/* renamed from: X.S3i, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56364S3i extends ViewGroup implements U9K {
    public int A00;
    public Matrix A01;
    public View A02;
    public View A03;
    public ViewGroup A04;
    public ViewTreeObserver.OnPreDrawListener A05;

    public static void A00(View view, View view2) {
        T9E.A02.A06(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    @Override // p000X.U9K
    public void Cro(View view, ViewGroup viewGroup) {
        this.A04 = viewGroup;
        this.A02 = view;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iA06 = C0DX.A06(-1420776922);
        super.onAttachedToWindow();
        View view = this.A03;
        view.setTag(R.id._name_removed__res_0x7f0b095c, this);
        view.getViewTreeObserver().addOnPreDrawListener(this.A05);
        T9E.A02.A05(view, 4);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
        C0DX.A0C(502936551, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iA06 = C0DX.A06(-1482193170);
        View view = this.A03;
        view.getViewTreeObserver().removeOnPreDrawListener(this.A05);
        T9E.A02.A05(view, 0);
        view.setTag(R.id._name_removed__res_0x7f0b095c, null);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(632931725, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT < 29) {
            throw AnonymousClass001.A0P("This method doesn't work on Pie!");
        }
        THs.A01(canvas);
        canvas.setMatrix(this.A01);
        View view = this.A03;
        AbstractC57338Slc abstractC57338Slc = T9E.A02;
        abstractC57338Slc.A05(view, 0);
        view.invalidate();
        abstractC57338Slc.A05(view, 4);
        drawChild(canvas, view, getDrawingTime());
        THs.A00(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View, p000X.U9K
    public void setVisibility(int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.setVisibility(i);
        View view = this.A03;
        if (view.getTag(R.id._name_removed__res_0x7f0b095c) == this) {
            T9E.A02.A05(view, i == 0 ? 4 : 0);
        }
    }
}
