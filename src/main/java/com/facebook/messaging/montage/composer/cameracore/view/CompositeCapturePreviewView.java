package com.facebook.messaging.montage.composer.cameracore.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C29674DwT;
import p000X.C40282J8c;
import p000X.ECK;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class CompositeCapturePreviewView extends CustomFrameLayout {
    public final C40282J8c A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeCapturePreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0T(C01932._name_removed__res_0x7f1e0468);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0893);
        C40282J8c c40282J8c = new C40282J8c();
        c40282J8c.A01 = viewA02;
        c40282J8c.A04 = C29674DwT.A00(C0RG.A0C, c40282J8c, 7);
        c40282J8c.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c40282J8c;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A00.A01(i, i2, i3, i4);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.A00.A00(i, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeCapturePreviewView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CompositeCapturePreviewView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeCapturePreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
