package com.facebook.messaging.montage.composer.art.circularpicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FbImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.C24750yX;
import p000X.C40980JaA;
import p000X.ECK;
import p000X.JVG;

/* loaded from: classes8.dex */
public final class CircularArtPickerResetButton extends CustomFrameLayout implements CallerContextable {
    public int A00;
    public C40980JaA A01;
    public C40980JaA A02;
    public FbImageView A03;
    public boolean A04;
    public JVG A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularArtPickerResetButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A05 = (JVG) AbstractC272018e.A05(114818);
        A0T(C01932._name_removed__res_0x7f1e0120);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12fa);
        FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12f9);
        this.A03 = fbImageView;
        AbstractC36435HSq.A1S(fbImageView);
        this.A02 = this.A05.A00(viewA02);
        C40980JaA c40980JaAA00 = this.A05.A00(this);
        c40980JaAA00.A09 = true;
        this.A01 = c40980JaAA00;
        this.A00 = -context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19004e);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularArtPickerResetButton(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CircularArtPickerResetButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularArtPickerResetButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
