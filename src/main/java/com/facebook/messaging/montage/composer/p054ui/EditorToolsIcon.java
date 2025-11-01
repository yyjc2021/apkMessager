package com.facebook.messaging.montage.composer.p054ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.FbImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.C113475Ty;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C38783IZd;
import p000X.C53F;
import p000X.ECK;
import p000X.J81;
import p000X.K0A;

/* loaded from: classes8.dex */
public final class EditorToolsIcon extends CustomLinearLayout {
    public static final C53F A0A = AbstractC22352AkD.A0G(AbstractC22364AkP.A0F());
    public View.OnClickListener A00;
    public final C273418w A01;
    public final C38783IZd A02;
    public final C38783IZd A03;
    public final FbImageView A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;
    public final int A08;
    public final FbTextView A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorToolsIcon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A01 = C273318u.A00(114797);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A0c, i, 0);
        A0E(C01932._name_removed__res_0x7f1e01bb);
        FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a0b);
        this.A04 = fbImageView;
        FbTextView fbTextViewA0j = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b0a0f);
        this.A09 = fbTextViewA0j;
        int resourceId = typedArrayA0I.getResourceId(4, 0);
        if (resourceId != 0) {
            fbImageView.setImageResource(resourceId);
        }
        fbImageView.setContentDescription(getContentDescription());
        setImportantForAccessibility(2);
        int resourceId2 = typedArrayA0I.getResourceId(2, 0);
        this.A08 = resourceId2;
        if (resourceId2 != 0) {
            fbImageView.setBackgroundResource(resourceId2);
        }
        int dimensionPixelSize = typedArrayA0I.getDimensionPixelSize(3, 0);
        if (dimensionPixelSize != 0) {
            fbImageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        }
        int dimensionPixelSize2 = typedArrayA0I.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize2 != 0) {
            fbImageView.getLayoutParams().width = dimensionPixelSize2;
            fbImageView.getLayoutParams().height = dimensionPixelSize2;
        }
        String strA01 = AbstractC79683n4.A01(context, typedArrayA0I, 6);
        this.A05 = strA01 == null ? "" : strA01;
        if (strA01 != null) {
            fbTextViewA0j.setText(strA01);
        }
        this.A06 = typedArrayA0I.getBoolean(0, false);
        this.A07 = typedArrayA0I.getBoolean(5, true);
        typedArrayA0I.recycle();
        C273418w.A0G(this.A01);
        C38783IZd c38783IZd = new C38783IZd(fbTextViewA0j);
        this.A03 = c38783IZd;
        c38783IZd.A00 = false;
        c38783IZd.A01 = false;
        C273418w.A0G(this.A01);
        C38783IZd c38783IZd2 = new C38783IZd(fbImageView);
        this.A02 = c38783IZd2;
        c38783IZd2.A01 = false;
    }

    public final void A0F() {
        setVisibility(8);
        this.A02.A02();
        this.A03.A02();
    }

    public final void A0G() {
        this.A02.A01();
        setVisibility(0);
    }

    public final void A0H() {
        if (this.A07) {
            this.A03.A01();
        }
    }

    public final void A0I(int i) {
        FbImageView fbImageView = this.A04;
        fbImageView.setImageResource(i);
        if (i != 0) {
            fbImageView.setBackgroundResource(this.A08);
        }
    }

    public final void A0J(int i) {
        Drawable drawable = this.A04.getDrawable();
        if (drawable != null) {
            drawable.mutate();
            drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
    }

    public final void A0K(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C38783IZd c38783IZd = this.A02;
        C113475Ty c113475Ty = c38783IZd.A02;
        c113475Ty.A06(0.0d);
        c113475Ty.A02();
        ((J81) c38783IZd).A00.setVisibility(8);
        C38783IZd c38783IZd2 = this.A03;
        C113475Ty c113475Ty2 = c38783IZd2.A02;
        c113475Ty2.A06(0.0d);
        c113475Ty2.A02();
        ((J81) c38783IZd2).A00.setVisibility(8);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.A00 = onClickListener;
        K0A.A02(this.A04, this, onClickListener, 42);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorToolsIcon(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ EditorToolsIcon(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorToolsIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
