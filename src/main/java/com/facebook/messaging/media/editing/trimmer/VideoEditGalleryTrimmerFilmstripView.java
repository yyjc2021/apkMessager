package com.facebook.messaging.media.editing.trimmer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36440HSv;

/* loaded from: classes8.dex */
public class VideoEditGalleryTrimmerFilmstripView extends CustomFrameLayout {
    public int A00;
    public View A01;
    public View A02;
    public View A03;
    public View A04;
    public DraweeStripView A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public View A0A;
    public View A0B;

    public VideoEditGalleryTrimmerFilmstripView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) {
        A0T(C01932._name_removed__res_0x7f1e0452);
        this.A05 = (DraweeStripView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b08fc);
        this.A04 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0880);
        this.A03 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0882);
        this.A0A = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0881);
        this.A0B = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0883);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b087f);
        this.A02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0884);
        int iA06 = AbstractC36440HSv.A06(context);
        this.A00 = iA06;
        this.A07 = iA06 * 2;
        this.A09 = -1;
        this.A06 = -1;
        this.A08 = -1;
    }

    public void A0U(int i) {
        this.A06 = i;
        View view = this.A03;
        view.offsetLeftAndRight(i - (view.getLeft() + this.A00));
        this.A0B.setLeft(this.A03.getRight() - AbstractC36435HSq.A0M(this.A03));
        this.A01.setRight(this.A03.getRight() - this.A00);
        this.A0B.setRight(this.A05.getWidth() - this.A07);
    }

    public void A0V(int i) {
        this.A08 = i;
        this.A02.setVisibility(0);
        View view = this.A02;
        view.offsetLeftAndRight(this.A08 - (view != null ? view.getLeft() + AbstractC36435HSq.A0M(this.A02) : 0));
    }

    public void A0W(int i) {
        this.A09 = i;
        View view = this.A04;
        view.offsetLeftAndRight(i - (view.getRight() - this.A00));
        this.A0A.setRight(this.A04.getLeft() + AbstractC36435HSq.A0M(this.A04));
        this.A01.setLeft(this.A04.getLeft() + this.A00);
        this.A0A.setLeft(this.A07);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = this.A09;
        if (i5 != -1) {
            A0W(i5);
        }
        int i6 = this.A06;
        if (i6 != -1) {
            A0U(i6);
        }
        int i7 = this.A08;
        if (i7 != -1) {
            A0V(i7);
        }
    }

    public VideoEditGalleryTrimmerFilmstripView(Context context) {
        super(context);
        A00(context);
    }

    public VideoEditGalleryTrimmerFilmstripView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
