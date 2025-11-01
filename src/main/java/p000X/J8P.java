package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* loaded from: classes8.dex */
public final class J8P {
    public View A00;
    public boolean A01;
    public C22891AtO A02;

    /* JADX WARN: Removed duplicated region for block: B:50:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() {
        int iIntValue;
        View view;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        int i;
        FrameLayout.LayoutParams layoutParams3;
        Integer numValueOf;
        C22891AtO c22891AtO = this.A02;
        if (c22891AtO != null && (numValueOf = Integer.valueOf(c22891AtO.A01)) != null) {
            int iA0I = AbstractC36435HSq.A0I(this.A00.getResources());
            iIntValue = numValueOf.intValue();
            if (iIntValue == iA0I) {
                this.A01 = true;
                view = this.A00;
                layoutParams = view.getLayoutParams();
                boolean z = layoutParams instanceof FrameLayout.LayoutParams;
                if (iIntValue == 1) {
                    if (z) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams4.gravity = 49;
                        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = 1;
                    } else {
                        if (!(layoutParams instanceof RelativeLayout.LayoutParams)) {
                            return;
                        }
                        layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 1;
                        i = 10;
                    }
                } else if (z) {
                    layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams3.gravity = 19;
                    ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = iIntValue;
                } else {
                    if (!(layoutParams instanceof RelativeLayout.LayoutParams)) {
                        return;
                    }
                    layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iIntValue;
                    i = 9;
                }
                layoutParams2.addRule(15, 0);
                layoutParams2.addRule(10, 0);
                layoutParams2.addRule(9, 0);
                layoutParams2.addRule(i);
            }
        } else {
            if (!this.A01) {
                return;
            }
            iIntValue = 0;
            this.A01 = false;
            view = this.A00;
            layoutParams = view.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                this.A01 = false;
                layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams3.gravity = 17;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = iIntValue;
            } else {
                if (!(layoutParams instanceof RelativeLayout.LayoutParams)) {
                    return;
                }
                layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
                i = 15;
                layoutParams2.addRule(15, 0);
                layoutParams2.addRule(10, 0);
                layoutParams2.addRule(9, 0);
                layoutParams2.addRule(i);
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public final void A01(C22891AtO c22891AtO) {
        if (C24750yX.areEqual(this.A02, c22891AtO)) {
            return;
        }
        this.A02 = c22891AtO;
        A00();
    }
}
