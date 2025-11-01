package com.facebook.messaging.composer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.ComposerBarEditorActionBarContainerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.widget.text.BetterEditTextView;
import p000X.C0DX;
import p000X.C0RG;

/* loaded from: classes3.dex */
public class ComposerBarEditorActionBarContainerView extends FbFrameLayout {
    public int A00;
    public int A01;
    public int A02;
    public Context A03;
    public FrameLayout A04;
    public FrameLayout A05;
    public LithoView A06;
    public LithoView A07;
    public ComposerActionBar A08;
    public ComposerActionButton A09;
    public ComposerActionButton A0A;
    public FbLinearLayout A0B;
    public FbLinearLayout A0C;
    public BetterEditTextView A0D;
    public Integer A0E;
    public int A0F;
    public final Runnable A0G;

    public ComposerBarEditorActionBarContainerView(Context context) {
        super(context);
        this.A0E = C0RG.A00;
        this.A0G = new Runnable() { // from class: X.3wa
            public static final String __redex_internal_original_name = "ComposerBarEditorActionBarContainerView$1";

            public RunnableC84643wa() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = this.A00;
                if (composerBarEditorActionBarContainerView.A0E == C0RG.A00) {
                    composerBarEditorActionBarContainerView.A01();
                } else {
                    composerBarEditorActionBarContainerView.A0B.getLayoutParams().width = composerBarEditorActionBarContainerView.getMeasuredWidth() - composerBarEditorActionBarContainerView.A02;
                    composerBarEditorActionBarContainerView.A0B.requestLayout();
                }
                composerBarEditorActionBarContainerView.A0B.requestLayout();
                composerBarEditorActionBarContainerView.A08.requestLayout();
            }
        };
        A00(context);
    }

    private void A00(Context context) {
        this.A03 = context;
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0131, (ViewGroup) this, true);
        this.A08 = (ComposerActionBar) requireViewById(R.id._name_removed__res_0x7f0b052b);
        this.A0B = (FbLinearLayout) requireViewById(R.id._name_removed__res_0x7f0b0750);
        this.A0C = (FbLinearLayout) requireViewById(R.id._name_removed__res_0x7f0b074f);
        this.A09 = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b053f);
        this.A0A = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b0541);
        this.A0D = (BetterEditTextView) requireViewById(R.id._name_removed__res_0x7f0b1694);
        this.A04 = (FrameLayout) requireViewById(R.id._name_removed__res_0x7f0b018d);
        this.A06 = (LithoView) requireViewById(R.id._name_removed__res_0x7f0b0d8e);
        this.A07 = (LithoView) requireViewById(R.id._name_removed__res_0x7f0b179e);
        this.A05 = (FrameLayout) requireViewById(R.id._name_removed__res_0x7f0b0d8f);
        this.A02 = ((ViewGroup.MarginLayoutParams) this.A0C.getLayoutParams()).rightMargin;
        A01();
        FbLinearLayout fbLinearLayout = this.A0C;
        if (fbLinearLayout != null) {
            fbLinearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.3wm
                public ViewOnLayoutChangeListenerC84733wm() {
                }

                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = this.A00;
                    ViewGroup.LayoutParams layoutParams = composerBarEditorActionBarContainerView.A06.getLayoutParams();
                    layoutParams.width = composerBarEditorActionBarContainerView.A0C.getWidth();
                    composerBarEditorActionBarContainerView.A06.setLayoutParams(layoutParams);
                }
            });
        }
    }

    public void A01() {
        ViewGroup.LayoutParams layoutParams = this.A0B.getLayoutParams();
        int measuredWidth = getMeasuredWidth();
        this.A08.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        layoutParams.width = (measuredWidth - this.A08.getMeasuredWidth()) - this.A02;
        this.A0B.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1465232264);
        removeCallbacks(this.A0G);
        super.onDetachedFromWindow();
        C0DX.A0C(2028637614, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.A0F != i5) {
            post(this.A0G);
        }
        this.A0F = i5;
    }

    public ComposerBarEditorActionBarContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0E = C0RG.A00;
        this.A0G = new Runnable() { // from class: X.3wa
            public static final String __redex_internal_original_name = "ComposerBarEditorActionBarContainerView$1";

            public RunnableC84643wa() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = this.A00;
                if (composerBarEditorActionBarContainerView.A0E == C0RG.A00) {
                    composerBarEditorActionBarContainerView.A01();
                } else {
                    composerBarEditorActionBarContainerView.A0B.getLayoutParams().width = composerBarEditorActionBarContainerView.getMeasuredWidth() - composerBarEditorActionBarContainerView.A02;
                    composerBarEditorActionBarContainerView.A0B.requestLayout();
                }
                composerBarEditorActionBarContainerView.A0B.requestLayout();
                composerBarEditorActionBarContainerView.A08.requestLayout();
            }
        };
        A00(context);
    }

    public ComposerBarEditorActionBarContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0E = C0RG.A00;
        this.A0G = new Runnable() { // from class: X.3wa
            public static final String __redex_internal_original_name = "ComposerBarEditorActionBarContainerView$1";

            public RunnableC84643wa() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = this.A00;
                if (composerBarEditorActionBarContainerView.A0E == C0RG.A00) {
                    composerBarEditorActionBarContainerView.A01();
                } else {
                    composerBarEditorActionBarContainerView.A0B.getLayoutParams().width = composerBarEditorActionBarContainerView.getMeasuredWidth() - composerBarEditorActionBarContainerView.A02;
                    composerBarEditorActionBarContainerView.A0B.requestLayout();
                }
                composerBarEditorActionBarContainerView.A0B.requestLayout();
                composerBarEditorActionBarContainerView.A08.requestLayout();
            }
        };
        A00(context);
    }
}
