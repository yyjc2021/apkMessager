package com.facebook.messaging.reactions;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AC9;
import p000X.AbstractC07540Bh;
import p000X.AbstractC49292Ff;
import p000X.C0DX;
import p000X.C18O;
import p000X.C27503CwI;
import p000X.C34081dK;
import p000X.C57238SjP;
import p000X.C58953Tfc;
import p000X.C6T7;

/* loaded from: classes11.dex */
public class MessageReactionsOverlayView extends CustomFrameLayout {
    public View A00;
    public ViewGroup A01;
    public ImageView A02;
    public ImageView A03;
    public FbDraweeView A04;
    public C6T7 A05;
    public FastMessageReactionsPanelView A06;
    public C27503CwI A07;
    public C57238SjP A08;
    public AC9 A09;
    public Capabilities A0A;
    public boolean A0B;
    public boolean A0C;
    public float[] A0D;
    public final Point A0E;

    public MessageReactionsOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0E = new Point();
        this.A0C = false;
        this.A0B = false;
        A00();
    }

    private void A00() {
        A0T(C01932._name_removed__res_0x7f1e0407);
        this.A01 = (ViewGroup) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dfb);
        this.A06 = (FastMessageReactionsPanelView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b080f);
        this.A03 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0df9);
        this.A04 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dfa);
        this.A05 = new C6T7(new C58953Tfc(this, 0), null);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1441860414);
        super.onAttachedToWindow();
        this.A05.A00();
        C0DX.A0C(792966740, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(435054702);
        super.onDetachedFromWindow();
        this.A05.A01();
        C0DX.A0C(287019965, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        int top;
        ViewGroup viewGroup;
        int i5;
        C57238SjP c57238SjP;
        View view;
        int right;
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.A0C;
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(z2 ? 2132344901 : 2132344837);
        if (this.A0D != null) {
            boolean z3 = this.A0C;
            int i6 = C01882._name_removed__res_0x7f190092;
            if (z3) {
                i6 = C01882._name_removed__res_0x7f190044;
            }
            top = ((int) this.A0D[1]) - resources.getDimensionPixelSize(i6);
        } else {
            top = this.A0E.y - dimensionPixelSize;
        }
        View view2 = this.A00;
        if (view2 != null && top > view2.getTop()) {
            top = this.A00.getTop() - dimensionPixelSize;
        }
        int measuredHeight = this.A01.getMeasuredHeight();
        int i7 = top - measuredHeight;
        if (i7 < 0) {
            i7 = 0;
            top = measuredHeight;
        }
        if (this.A0C) {
            View view3 = this.A00;
            if (view3 != null) {
                view3.setAlpha(0.0f);
                float bottom = this.A00.getBottom() - this.A00.getTop();
                int dimensionPixelSize2 = top + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
                this.A00.setTop(dimensionPixelSize2);
                this.A00.setBottom((int) (dimensionPixelSize2 + bottom));
                Context context = getContext();
                boolean zA00 = AbstractC49292Ff.A00(context);
                boolean z4 = this.A0B;
                if (zA00 ? z4 : !z4) {
                    int dimensionPixelSize4 = C34081dK.A00.A01() ? context.getResources().getDimensionPixelSize(R.dimen._name_removed__res_0x7f070031) : 0;
                    int i8 = dimensionPixelSize3 + dimensionPixelSize4;
                    this.A01.setLeft(i8);
                    this.A00.setLeft(i8);
                    view = this.A00;
                    right = view.getRight() + dimensionPixelSize3 + dimensionPixelSize4;
                } else {
                    int i9 = C18O.A08(context).widthPixels;
                    int right2 = this.A01.getRight() - this.A01.getLeft();
                    int right3 = this.A00.getRight() - this.A00.getLeft();
                    this.A01.setLeft((i9 - right2) - dimensionPixelSize3);
                    this.A00.setLeft((i9 - right3) - dimensionPixelSize3);
                    view = this.A00;
                    right = i9 - dimensionPixelSize3;
                }
                view.setRight(right);
            }
        } else if (C34081dK.A00.A01()) {
            int dimensionPixelSize5 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
            boolean z5 = this.A0B;
            Context context2 = getContext();
            if (z5) {
                int i10 = C18O.A08(context2).widthPixels;
                int right4 = this.A01.getRight() - this.A01.getLeft();
                viewGroup = this.A01;
                i5 = (i10 - right4) - dimensionPixelSize5;
            } else {
                int dimensionPixelSize6 = context2.getResources().getDimensionPixelSize(R.dimen._name_removed__res_0x7f070031);
                viewGroup = this.A01;
                i5 = dimensionPixelSize5 + dimensionPixelSize6;
            }
            viewGroup.setLeft(i5);
        }
        this.A01.setBottom(top);
        this.A01.setTop(i7);
        if (!this.A0C || (c57238SjP = this.A08) == null) {
            return;
        }
        c57238SjP.A00(50L);
    }

    public MessageReactionsOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0E = new Point();
        this.A0C = false;
        this.A0B = false;
        A00();
    }

    public MessageReactionsOverlayView(Context context) {
        super(context);
        this.A0E = new Point();
        this.A0C = false;
        this.A0B = false;
        A00();
    }
}
