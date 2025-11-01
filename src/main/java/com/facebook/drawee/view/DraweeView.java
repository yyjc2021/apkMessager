package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import p000X.AbstractC36438HSt;
import p000X.AbstractC54002ao;
import p000X.C0DX;
import p000X.C2B6;
import p000X.C82733sb;
import p000X.HWN;
import p000X.HWS;
import p000X.InterfaceC44505Kxn;
import p000X.JC0;
import p000X.JPX;

@Deprecated
/* loaded from: classes8.dex */
public class DraweeView extends ImageView {
    public float A00;
    public HWN A01;
    public boolean A02;
    public final JPX A03;

    public DraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A03 = new JPX();
        this.A00 = 0.0f;
        this.A02 = false;
        A00();
    }

    private void A00() {
        try {
            if (C2B6.A04()) {
                C2B6.A03("DraweeView#init");
            }
            if (!this.A02) {
                this.A02 = true;
                this.A01 = new HWN(null);
                ColorStateList imageTintList = getImageTintList();
                if (imageTintList != null) {
                    setColorFilter(imageTintList.getDefaultColor());
                }
            }
            if (C2B6.A04()) {
                C2B6.A02();
            }
        } catch (Throwable th) {
            C2B6.A01();
            throw th;
        }
    }

    public void A03(float f) {
        if (f != this.A00) {
            this.A00 = f;
            requestLayout();
        }
    }

    public void A04(HWS hws) {
        this.A01.A04(hws);
        HWS hws2 = this.A01.A00;
        super.setImageDrawable(hws2 == null ? null : hws2.A05);
    }

    public void A05(InterfaceC44505Kxn interfaceC44505Kxn) {
        this.A01.A05(interfaceC44505Kxn);
        HWS hws = this.A01.A00;
        super.setImageDrawable(hws == null ? null : hws.A05);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(930797655);
        super.onAttachedToWindow();
        this.A01.A02();
        C0DX.A0C(-913680866, iA06);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1346235683);
        super.onDetachedFromWindow();
        this.A01.A03();
        C0DX.A0C(-1658255030, iA06);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.A01.A02();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        JPX jpx = this.A03;
        jpx.A01 = i;
        jpx.A00 = i2;
        JC0.A00(getLayoutParams(), jpx, this.A00, AbstractC36438HSt.A0D(this), AbstractC36438HSt.A0H(this));
        super.onMeasure(jpx.A01, jpx.A00);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.A01.A03();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-2129966317);
        if (this.A01.A07(motionEvent)) {
            C0DX.A0B(-1852445464, iA05);
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(1964668756, iA05);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        A00();
        this.A01.A05(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        A00();
        this.A01.A05(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i) {
        A00();
        this.A01.A05(null);
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        A00();
        this.A01.A05(null);
        super.setImageURI(uri);
    }

    @Override // android.view.View
    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        HWN hwn = this.A01;
        C82733sb.A00(c82733sbA00, hwn != null ? hwn.toString() : "<no holder set>", "holder");
        return c82733sbA00.toString();
    }

    public DraweeView(Context context) {
        super(context);
        this.A03 = new JPX();
        this.A00 = 0.0f;
        this.A02 = false;
        A00();
    }

    public DraweeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.A03 = new JPX();
        this.A00 = 0.0f;
        this.A02 = false;
        A00();
    }

    public DraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = new JPX();
        this.A00 = 0.0f;
        this.A02 = false;
        A00();
    }
}
