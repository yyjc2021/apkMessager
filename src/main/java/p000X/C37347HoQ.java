package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.widget.AppCompatSpinner$SavedState;

/* renamed from: X.HoQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37347HoQ extends Spinner {
    public static final int[] A08 = {R.attr.spinnerMode};
    public int A00;
    public Context A01;
    public Rect A02;
    public SpinnerAdapter A03;
    public AnonymousClass524 A04;
    public L01 A05;
    public AbstractViewOnTouchListenerC42257K0o A06;
    public boolean A07;

    public int A00(Drawable drawable, SpinnerAdapter spinnerAdapter) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iA0F = AbstractC36435HSq.A0F(iMax, 15 - (iMin - iMax), 0); iA0F < iMin; iA0F++) {
            int itemViewType = spinnerAdapter.getItemViewType(iA0F);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iA0F, view, this);
            if (view.getLayoutParams() == null) {
                AbstractC22355AkG.A15(view, -2);
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.A02;
        drawable.getPadding(rect);
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AnonymousClass524 anonymousClass524 = this.A04;
        if (anonymousClass524 != null) {
            anonymousClass524.A00();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        L01 l01 = this.A05;
        return l01 != null ? l01.Arp() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        L01 l01 = this.A05;
        return l01 != null ? l01.BN4() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.A05 != null ? this.A00 : super.getDropDownWidth();
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        L01 l01 = this.A05;
        return l01 != null ? l01.Aao() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.A01;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        L01 l01 = this.A05;
        return l01 != null ? l01.Arl() : super.getPrompt();
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-876323291);
        super.onDetachedFromWindow();
        L01 l01 = this.A05;
        if (l01 != null && l01.BbF()) {
            l01.dismiss();
        }
        C0DX.A0C(152169190, iA06);
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.A05 == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), A00(getBackground(), getAdapter())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        AppCompatSpinner$SavedState appCompatSpinner$SavedState = (AppCompatSpinner$SavedState) parcelable;
        super.onRestoreInstanceState(appCompatSpinner$SavedState.getSuperState());
        if (!appCompatSpinner$SavedState.A00 || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC36744HcY(this, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Parcelable onSaveInstanceState() {
        boolean z;
        AppCompatSpinner$SavedState appCompatSpinner$SavedState = new AppCompatSpinner$SavedState(super.onSaveInstanceState());
        L01 l01 = this.A05;
        if (l01 != null) {
            z = l01.BbF();
        }
        appCompatSpinner$SavedState.A00 = z;
        return appCompatSpinner$SavedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-455843648);
        AbstractViewOnTouchListenerC42257K0o abstractViewOnTouchListenerC42257K0o = this.A06;
        if (abstractViewOnTouchListenerC42257K0o != null && abstractViewOnTouchListenerC42257K0o.onTouch(this, motionEvent)) {
            C0DX.A0B(1183333584, iA05);
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-93545254, iA05);
        return zOnTouchEvent;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        L01 l01 = this.A05;
        if (l01 == null) {
            return super.performClick();
        }
        L01.A00(l01, this);
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.A07) {
            this.A03 = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        L01 l01 = this.A05;
        if (l01 != null) {
            Context context = this.A01;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            K1T k1t = new K1T();
            k1t.A01 = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                k1t.A00 = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (!C0FU.A00(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            }
            l01.Cw0(k1t);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AnonymousClass524 anonymousClass524 = this.A04;
        if (anonymousClass524 != null) {
            anonymousClass524.A01();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AnonymousClass524 anonymousClass524 = this.A04;
        if (anonymousClass524 != null) {
            anonymousClass524.A02(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        L01 l01 = this.A05;
        if (l01 == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            l01.Czo(i);
            l01.Czn(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        L01 l01 = this.A05;
        if (l01 != null) {
            l01.D66(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.A05 != null) {
            this.A00 = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        L01 l01 = this.A05;
        if (l01 != null) {
            l01.Cwb(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(AbstractC36437HSs.A0U(this.A01, i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        L01 l01 = this.A05;
        if (l01 != null) {
            l01.D3f(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }
}
