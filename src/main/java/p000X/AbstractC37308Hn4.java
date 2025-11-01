package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.maps.FbStaticMapView;
import com.facebook.orca.R$drawable.C01892;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.EnumSet;

/* renamed from: X.Hn4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37308Hn4 extends FrameLayout {
    public static String A0N = "jpg";
    public static float[] A0O;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public Paint A04;
    public Paint A05;
    public Rect A06;
    public Drawable A07;
    public Drawable A08;
    public Drawable A09;
    public Uri A0A;
    public View A0B;
    public C41761Jn6 A0C;
    public StaticMapView$StaticMapOptions A0D;
    public OGP A0E;
    public JSZ A0F;
    public Integer A0G;
    public String A0H;
    public EnumSet A0I;
    public float[] A0J;
    public int A0K;
    public int A0L;
    public View A0M;

    public static Uri A00(Resources resources, StaticMapView$StaticMapOptions staticMapView$StaticMapOptions, String str, int i, int i2) {
        int i3;
        int i4 = resources.getDisplayMetrics().density < 1.5f ? 1 : 2;
        float f = resources.getDisplayMetrics().density;
        if (f < 1.5f) {
            i3 = 1;
        } else {
            i3 = 3;
            if (f < 2.5f) {
                i3 = 2;
            }
        }
        AbstractC85703yw.A03(AbstractC85703yw.A07);
        Uri.Builder builderAppendQueryParameter = Uri.parse(AbstractC85703yw.A01(AbstractC85703yw.A0D.A03)).buildUpon().appendQueryParameter("size", AbstractC10760Rg.A0B(i / i4, i2 / i4, "x")).appendQueryParameter("scale", String.valueOf(i4));
        builderAppendQueryParameter.appendQueryParameter("marker_scale", String.valueOf(i3));
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("language", str);
        String str2 = staticMapView$StaticMapOptions.A05;
        if (str2 == null) {
            str2 = A0N;
        }
        builderAppendQueryParameter2.appendQueryParameter("format", str2);
        String str3 = staticMapView$StaticMapOptions.A0A;
        if (str3 != null) {
            builderAppendQueryParameter.appendQueryParameter(Property.VISIBLE, str3);
        }
        String str4 = staticMapView$StaticMapOptions.A03;
        if (str4 != null) {
            builderAppendQueryParameter.appendQueryParameter("circle", str4);
        }
        String str5 = staticMapView$StaticMapOptions.A06;
        if (str5 != null) {
            builderAppendQueryParameter.appendQueryParameter("markers", str5);
        }
        String str6 = staticMapView$StaticMapOptions.A07;
        if (str6 != null) {
            builderAppendQueryParameter.appendQueryParameter("path", str6);
        }
        String str7 = staticMapView$StaticMapOptions.A02;
        if (str7 != null) {
            builderAppendQueryParameter.appendQueryParameter("center", str7);
        }
        String str8 = staticMapView$StaticMapOptions.A0B;
        if (str8 != null) {
            builderAppendQueryParameter.appendQueryParameter("zoom", str8);
        }
        int size = staticMapView$StaticMapOptions.A0C.size();
        for (int i5 = 0; i5 < size; i5++) {
            String strA0i = AbstractC10760Rg.A0i("marker_list[", "]", i5);
            String strA0w = C18N.A0w(staticMapView$StaticMapOptions.A0C, i5);
            if (strA0w != null) {
                builderAppendQueryParameter.appendQueryParameter(strA0i, strA0w);
            }
        }
        String str9 = staticMapView$StaticMapOptions.A09;
        if (str9 != null) {
            builderAppendQueryParameter.appendQueryParameter("theme", str9);
        }
        String str10 = staticMapView$StaticMapOptions.A04;
        if (str10 == null) {
            str10 = "StaticMapView.java";
        }
        if (str10 != null) {
            builderAppendQueryParameter.appendQueryParameter("_nc_client_caller", str10);
        }
        String str11 = staticMapView$StaticMapOptions.A08;
        if (str11 != null) {
            builderAppendQueryParameter.appendQueryParameter("_nc_client_id", str11);
        }
        return builderAppendQueryParameter.build();
    }

    private void A01() {
        String queryParameter;
        if (this.A02 == 0 || this.A01 == 0) {
            return;
        }
        StaticMapView$StaticMapOptions staticMapView$StaticMapOptions = this.A0D;
        if (((staticMapView$StaticMapOptions.A0B == null || staticMapView$StaticMapOptions.A02 == null) && staticMapView$StaticMapOptions.A03 == null && staticMapView$StaticMapOptions.A0A == null && staticMapView$StaticMapOptions.A06 == null && staticMapView$StaticMapOptions.A0C.isEmpty() && staticMapView$StaticMapOptions.A07 == null) || this.A0M.getVisibility() != 0) {
            return;
        }
        Uri uriA00 = A00(getResources(), staticMapView$StaticMapOptions, ((FbStaticMapView) this).A07, (int) (staticMapView$StaticMapOptions.A00 * this.A02), (int) (staticMapView$StaticMapOptions.A01 * this.A01));
        if (uriA00.equals(this.A0A)) {
            return;
        }
        this.A0A = uriA00;
        if (this.A0H == null && (queryParameter = uriA00.getQueryParameter("v")) != null) {
            this.A0H = queryParameter;
        }
        C53996QlE c53996QlE = C53996QlE.A0R;
        if (C53996QlE.A07 != null) {
            if (!((C28441Es) r1.A00.get()).A02.A03.A00.getStringSet(C18M.A00(894), Collections.emptySet()).contains(AbstractC50862Ofx.A00(102))) {
                c53996QlE.A05(new C43284KcE(this));
            }
        }
        View view = this.A0M;
        String str = staticMapView$StaticMapOptions.A08;
        this.A03 = System.nanoTime();
        OGP ogp = this.A0E;
        if (ogp != null) {
            NOh.A00().AE2(ogp);
        }
        ((ImageView) view).setImageDrawable(null);
        C37738Hvq c37738Hvq = new C37738Hvq(uriA00, view, this, str);
        this.A0E = c37738Hvq;
        NOh.A02(c37738Hvq);
    }

    public static void A02(AttributeSet attributeSet, AbstractC37308Hn4 abstractC37308Hn4) {
        if (attributeSet != null) {
            abstractC37308Hn4.A0G = JBX.A00(attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "infoButtonPosition"));
            int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/facebook", "centeredMapPinDrawable", 0);
            float attributeFloatValue = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/facebook", "centeredMapPinDrawableAnchorU", 0.5f);
            float attributeFloatValue2 = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/facebook", "centeredMapPinDrawableAnchorV", 0.5f);
            if (attributeResourceValue != 0) {
                Drawable drawable = abstractC37308Hn4.getResources().getDrawable(attributeResourceValue);
                AbstractC36436HSr.A1X(abstractC37308Hn4.A0J, attributeFloatValue, attributeFloatValue2);
                abstractC37308Hn4.A07 = drawable;
                A04(abstractC37308Hn4);
                abstractC37308Hn4.invalidate();
            }
        }
        abstractC37308Hn4.setWillNotDraw(false);
        Resources resources = abstractC37308Hn4.getResources();
        float f = resources.getDisplayMetrics().density;
        abstractC37308Hn4.A0K = (int) (16.0f * f);
        int iMax = Math.max(1, (int) (f * 1.0f));
        abstractC37308Hn4.A0L = iMax;
        Paint paint = abstractC37308Hn4.A05;
        paint.setStrokeWidth(iMax);
        paint.setColor(-1842984);
        FbStaticMapView fbStaticMapView = (FbStaticMapView) abstractC37308Hn4;
        ImageView imageView = new ImageView(fbStaticMapView.getContext());
        fbStaticMapView.A05 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ImageView imageView2 = fbStaticMapView.A05;
        abstractC37308Hn4.A0M = imageView2;
        abstractC37308Hn4.addView(imageView2, -1, -1);
        Paint paint2 = abstractC37308Hn4.A04;
        paint2.setColor(-1);
        paint2.setAlpha(178);
        float f2 = resources.getDisplayMetrics().density;
        abstractC37308Hn4.A0B = new View(abstractC37308Hn4.getContext());
        C23016AvV c23016AvV = new C23016AvV(abstractC37308Hn4, 0);
        abstractC37308Hn4.A08 = c23016AvV;
        abstractC37308Hn4.A0B.setBackground(c23016AvV);
        FrameLayout.LayoutParams layoutParamsA0a = AbstractC36437HSs.A0a();
        int i = (int) (f2 * 8.0f);
        layoutParamsA0a.setMargins(0, 0, i, i);
        layoutParamsA0a.gravity = 85;
        abstractC37308Hn4.A0B.setLayoutParams(layoutParamsA0a);
        ViewOnTouchListenerC42255K0m.A00(abstractC37308Hn4.A0B, abstractC37308Hn4, 0);
        View view = abstractC37308Hn4.A0B;
        abstractC37308Hn4.A0B = view;
        abstractC37308Hn4.addView(view);
        abstractC37308Hn4.A00 = 0;
        if (abstractC37308Hn4.isEnabled()) {
            abstractC37308Hn4.A0B.setVisibility(0);
        }
    }

    public static void A03(AbstractC37308Hn4 abstractC37308Hn4) {
        abstractC37308Hn4.A0D = new StaticMapView$StaticMapOptions("");
        abstractC37308Hn4.A04 = new Paint(2);
        abstractC37308Hn4.A06 = new Rect();
        abstractC37308Hn4.A0G = C0RG.A0N;
        abstractC37308Hn4.A0I = EnumSet.of(EnumC39881IwQ.A00);
        abstractC37308Hn4.A05 = new Paint();
        abstractC37308Hn4.A03 = 0L;
        abstractC37308Hn4.A0J = new float[2];
    }

    public static void A04(AbstractC37308Hn4 abstractC37308Hn4) {
        Drawable drawable = abstractC37308Hn4.A07;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = abstractC37308Hn4.A07.getIntrinsicHeight();
            int paddingLeft = abstractC37308Hn4.getPaddingLeft() + (AbstractC36438HSt.A0J(abstractC37308Hn4, abstractC37308Hn4.getWidth()) / 2);
            float[] fArr = abstractC37308Hn4.A0J;
            int i = paddingLeft - ((int) (intrinsicWidth * fArr[0]));
            int paddingTop = (abstractC37308Hn4.getPaddingTop() + (AbstractC36439HSu.A05(abstractC37308Hn4) / 2)) - ((int) (intrinsicHeight * fArr[1]));
            abstractC37308Hn4.A07.setBounds(i, paddingTop, intrinsicWidth + i, intrinsicHeight + paddingTop);
        }
    }

    public final void A05(StaticMapView$StaticMapOptions staticMapView$StaticMapOptions) {
        StaticMapView$StaticMapOptions staticMapView$StaticMapOptions2 = this.A0D;
        if (staticMapView$StaticMapOptions2.equals(staticMapView$StaticMapOptions)) {
            return;
        }
        staticMapView$StaticMapOptions2.A04 = staticMapView$StaticMapOptions.A04;
        staticMapView$StaticMapOptions2.A08 = staticMapView$StaticMapOptions.A08;
        staticMapView$StaticMapOptions2.A0B = staticMapView$StaticMapOptions.A0B;
        staticMapView$StaticMapOptions2.A02 = staticMapView$StaticMapOptions.A02;
        staticMapView$StaticMapOptions2.A0A = staticMapView$StaticMapOptions.A0A;
        staticMapView$StaticMapOptions2.A03 = staticMapView$StaticMapOptions.A03;
        staticMapView$StaticMapOptions2.A05 = staticMapView$StaticMapOptions.A05;
        staticMapView$StaticMapOptions2.A06 = staticMapView$StaticMapOptions.A06;
        staticMapView$StaticMapOptions2.A07 = staticMapView$StaticMapOptions.A07;
        staticMapView$StaticMapOptions2.A00 = staticMapView$StaticMapOptions.A00;
        staticMapView$StaticMapOptions2.A01 = staticMapView$StaticMapOptions.A01;
        staticMapView$StaticMapOptions2.A0C = staticMapView$StaticMapOptions.A0C;
        staticMapView$StaticMapOptions2.A09 = staticMapView$StaticMapOptions.A09;
        A01();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Drawable drawable;
        super.dispatchDraw(canvas);
        if (this.A0M.getVisibility() != 0 || (drawable = this.A07) == null) {
            return;
        }
        drawable.draw(canvas);
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.A0M.getVisibility() == 0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.A0M.getVisibility() == 0) {
            int iSave = canvas.save();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int iA0G = AbstractC36438HSt.A0G(this);
            int iA0F = AbstractC36438HSt.A0F(this);
            canvas.clipRect(paddingLeft, paddingTop, iA0G, iA0F);
            canvas.drawColor(-987675);
            int i = iA0G - paddingLeft;
            int i2 = iA0F - paddingTop;
            canvas.translate(paddingLeft, paddingTop);
            int i3 = this.A0K;
            int i4 = ((((i + i3) - 1) / i3) + (((i2 + i3) - 1) / i3)) << 2;
            float[] fArr = A0O;
            if (fArr == null || fArr.length < i4) {
                fArr = new float[i4];
                A0O = fArr;
            }
            int i5 = i3 - ((this.A0L + 1) / 2);
            int i6 = 0;
            for (int i7 = i5; i7 < i; i7 += i3) {
                int i8 = i6 + 1;
                float f = i7;
                fArr[i6] = f;
                int i9 = i8 + 1;
                fArr[i8] = 0.0f;
                int i10 = i9 + 1;
                fArr[i9] = f;
                i6 = i10 + 1;
                fArr[i10] = i2;
            }
            while (i5 < i2) {
                int i11 = i6 + 1;
                fArr[i6] = 0.0f;
                int i12 = i11 + 1;
                float f2 = i5;
                fArr[i11] = f2;
                int i13 = i12 + 1;
                fArr[i12] = i;
                i6 = i13 + 1;
                fArr[i13] = f2;
                i5 += i3;
            }
            canvas.drawLines(fArr, 0, i6, this.A05);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iHeight;
        int iWidth;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = this.A02;
        int i6 = this.A01;
        this.A02 = this.A0M.getWidth();
        this.A01 = this.A0M.getHeight();
        Drawable drawable = this.A09;
        if (drawable == null) {
            drawable = ((FbStaticMapView) this).A04.getDrawable(C01892.fb_ic_info_circle_filled_16);
            this.A09 = drawable;
        }
        Rect rect = this.A06;
        int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
        Drawable drawable2 = this.A09;
        rect.set(0, 0, intrinsicWidth, drawable2 != null ? drawable2.getIntrinsicHeight() : 0);
        int iHeight2 = (int) (AbstractC36437HSs.A0X(this).density * 8.0f);
        int iIntValue = this.A0G.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                iWidth = (this.A02 - rect.width()) - iHeight2;
            } else if (iIntValue != 2) {
                iWidth = (this.A02 - rect.width()) - iHeight2;
                iHeight2 = (this.A01 - rect.height()) - iHeight2;
            } else {
                iHeight = (this.A01 - rect.height()) - iHeight2;
            }
            iHeight = iHeight2;
            iHeight2 = iWidth;
        } else {
            iHeight = iHeight2;
        }
        rect.offsetTo(iHeight2, iHeight);
        if (i5 != this.A02 || i6 != this.A01) {
            A01();
        }
        A04(this);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        View view = this.A0M;
        if (!z) {
            view.setVisibility(8);
            this.A0B.setVisibility(8);
        } else {
            view.setVisibility(0);
            this.A0B.setVisibility(this.A00);
            A01();
        }
    }
}
