package com.facebook.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36440HSv;
import p000X.AbstractC37308Hn4;
import p000X.AbstractC43441vY;
import p000X.AbstractC90794Lp;
import p000X.AbstractC93744aC;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1D3;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C37736Hvn;
import p000X.C4KU;
import p000X.C79Y;
import p000X.NFF;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class FbStaticMapView extends AbstractC37308Hn4 implements CallerContextable {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public ImageView A05;
    public C4KU A06;
    public String A07;
    public AbstractC90794Lp A08;
    public C79Y A09;
    public final C37736Hvn A0A;

    public FbStaticMapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC37308Hn4.A03(this);
        AbstractC37308Hn4.A02(attributeSet, this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = (C37736Hvn) C28231Dh.A01(getContext(), 115413);
        A01(context, attributeSet, i);
    }

    private void A01(Context context, AttributeSet attributeSet, int i) {
        this.A09 = (C79Y) AbstractC272018e.A05(65780);
        this.A08 = (AbstractC90794Lp) C272118f.A01(98397);
        this.A06 = (C4KU) AbstractC36436HSr.A0p();
        C1D3 c1d3A0J = AbstractC36440HSv.A0J();
        NFF nff = (NFF) AbstractC272018e.A07(context, 132751);
        this.A07 = c1d3A0J.A01();
        AbstractC93744aC.A17(context);
        nff.A01();
        AbstractC36436HSr.A13(getResources(), this, 2132025131);
        this.A04 = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1C, i, 0);
        this.A02 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.A03 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.A01 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.A00 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        AbstractC37308Hn4.A0N = C18N.A1X(C1CO.A08(), 36313553350761813L) ? "png" : "jpg";
        if (getId() == -1) {
            setId(R.id._name_removed__res_0x7f0b1539);
        }
        this.A0C = this.A0A;
    }

    @Override // p000X.AbstractC37308Hn4, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.A02 <= 0 && this.A03 <= 0 && this.A01 <= 0 && this.A00 <= 0) {
            super.onDraw(canvas);
            return;
        }
        Bitmap bitmapA0D = AbstractC22353AkE.A0D(this.A06.A03(getWidth(), getHeight()));
        super.onDraw(AbstractC36435HSq.A0S(bitmapA0D));
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int iA0G = AbstractC36438HSt.A0G(this);
        int iA0F = AbstractC36438HSt.A0F(this);
        Bitmap bitmapA0D2 = AbstractC22353AkE.A0D(this.A06.A03(getWidth(), getHeight()));
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapA0D2);
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setShape(0);
        float f = this.A02;
        float[] fArr = {0.0f, 0.0f, f, f, f, f, f, f};
        AbstractC36436HSr.A1X(fArr, f, f);
        float f2 = this.A03;
        float f3 = this.A01;
        float f4 = this.A00;
        gradientDrawableA0c.setCornerRadii(fArr);
        gradientDrawableA0c.setColor(-12434878);
        gradientDrawableA0c.setBounds(paddingLeft, paddingTop, iA0G, iA0F);
        gradientDrawableA0c.draw(canvasA0S);
        Paint paintA0U = AbstractC36435HSq.A0U();
        Rect rectA0Z = AbstractC36435HSq.A0Z(paddingLeft, paddingTop, iA0G, iA0F);
        AbstractC36437HSs.A1E(paintA0U, PorterDuff.Mode.SRC_IN);
        canvasA0S.drawBitmap(bitmapA0D, rectA0Z, rectA0Z, paintA0U);
        canvas.drawBitmap(bitmapA0D2, 0.0f, 0.0f, AbstractC36435HSq.A0U());
    }

    public FbStaticMapView(Context context) {
        super(context);
        AbstractC37308Hn4.A03(this);
        AbstractC37308Hn4.A02(null, this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = (C37736Hvn) C28231Dh.A01(getContext(), 115413);
        A01(context, null, 0);
    }

    public FbStaticMapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC37308Hn4.A03(this);
        AbstractC37308Hn4.A02(attributeSet, this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = (C37736Hvn) C28231Dh.A01(getContext(), 115413);
        A01(context, attributeSet, 0);
    }
}
