package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.SpinnerAdapter;
import com.facebook.orca.R;

/* renamed from: X.HpR */
/* loaded from: classes8.dex */
public final class C37389HpR extends K24 implements L01 {
    public int A00;
    public ListAdapter A01;
    public CharSequence A02;
    public final Rect A03;
    public final /* synthetic */ C37347HoQ A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37389HpR(Context context, AttributeSet attributeSet, C37347HoQ c37347HoQ) {
        super(context, attributeSet, R.attr._name_removed__res_0x7f040c5d, 0);
        this.A04 = c37347HoQ;
        this.A03 = AbstractC36435HSq.A0Y();
        this.A06 = c37347HoQ;
        this.A0D = true;
        this.A09.setFocusable(true);
        this.A07 = new K1J(this, c37347HoQ, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        int i;
        int iA0F;
        PopupWindow popupWindow = this.A09;
        Drawable background = popupWindow.getBackground();
        C37347HoQ c37347HoQ = this.A04;
        Rect rect = c37347HoQ.A02;
        if (background != null) {
            background.getPadding(rect);
            i = c37347HoQ.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            rect.right = 0;
            rect.left = 0;
            i = 0;
        }
        int paddingLeft = c37347HoQ.getPaddingLeft();
        int paddingRight = c37347HoQ.getPaddingRight();
        int width = c37347HoQ.getWidth();
        int i2 = c37347HoQ.A00;
        if (i2 == -2) {
            int iA00 = c37347HoQ.A00(popupWindow.getBackground(), (SpinnerAdapter) this.A01);
            int i3 = (C18O.A08(c37347HoQ.getContext()).widthPixels - rect.left) - rect.right;
            if (iA00 > i3) {
                iA00 = i3;
            }
            iA0F = AbstractC36435HSq.A0F(width - paddingLeft, paddingRight, iA00);
        } else {
            if (i2 != -1) {
                A01(i2);
                super.A01 = i + (c37347HoQ.getLayoutDirection() != 1 ? ((width - paddingRight) - super.A03) - this.A00 : paddingLeft + this.A00);
            }
            iA0F = (width - paddingLeft) - paddingRight;
        }
        A01(iA0F);
        super.A01 = i + (c37347HoQ.getLayoutDirection() != 1 ? ((width - paddingRight) - super.A03) - this.A00 : paddingLeft + this.A00);
    }

    @Override // p000X.L01
    public CharSequence Arl() {
        return this.A02;
    }

    @Override // p000X.K24, p000X.L01
    public void Cw0(ListAdapter listAdapter) {
        super.Cw0(listAdapter);
        this.A01 = listAdapter;
    }

    @Override // p000X.L01
    public void Czo(int i) {
        this.A00 = i;
    }

    @Override // p000X.L01
    public void D3f(CharSequence charSequence) {
        this.A02 = charSequence;
    }

    @Override // p000X.L01
    public void D9N(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        PopupWindow popupWindow = this.A09;
        boolean zIsShowing = popupWindow.isShowing();
        A02();
        popupWindow.setInputMethodMode(2);
        super.D9M();
        C37335Ho0 c37335Ho0 = this.A0A;
        c37335Ho0.setChoiceMode(1);
        c37335Ho0.setTextDirection(i);
        c37335Ho0.setTextAlignment(i2);
        C37347HoQ c37347HoQ = this.A04;
        int selectedItemPosition = c37347HoQ.getSelectedItemPosition();
        C37335Ho0 c37335Ho02 = this.A0A;
        if (popupWindow.isShowing() && c37335Ho02 != null) {
            c37335Ho02.A08 = false;
            c37335Ho02.setSelection(selectedItemPosition);
            if (c37335Ho02.getChoiceMode() != 0) {
                c37335Ho02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = c37347HoQ.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC36744HcY viewTreeObserverOnGlobalLayoutListenerC36744HcY = new ViewTreeObserverOnGlobalLayoutListenerC36744HcY(this, 3);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC36744HcY);
        popupWindow.setOnDismissListener(new K1X(viewTreeObserverOnGlobalLayoutListenerC36744HcY, this));
    }
}
