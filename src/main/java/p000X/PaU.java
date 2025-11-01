package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.maps.mapbox.common.FbMapboxMapOptions;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.http.HttpRequest;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.OnMapReadyCallback;
import com.mapbox.mapboxsdk.module.http.HttpRequestImpl;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PaU extends MapView implements InterfaceC55973RtZ {
    public static C53368QEd A0D;
    public ImageView A00;
    public InterfaceC56082RvX A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C54417R4z A06;
    public RGB A07;
    public MapboxMap A08;
    public Integer A09;
    public boolean A0A;
    public final JLL A0B;
    public final FbMapboxMapOptions A0C;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PaU(Context context, FbMapboxMapOptions fbMapboxMapOptions, Integer num) {
        JLL jll = new JLL();
        jll.A00 = (C37736Hvn) C28231Dh.A01(context, 115413);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super(context, fbMapboxMapOptions);
        this.A01 = InterfaceC56082RvX.A00;
        this.A0C = fbMapboxMapOptions;
        this.A0B = jll;
        this.A04 = C271818c.A00(65663);
        this.A03 = new C271918d(context, 132859);
        this.A02 = C271818c.A00(65782);
        this.A05 = C273518x.A00(131091);
        fbMapboxMapOptions.foregroundLoadColor = context.getColor(C01872._name_removed__res_0x7f180290);
        if (fbMapboxMapOptions.A02 == null) {
            C0M4 c0m4A00 = this.A05;
            if (c0m4A00 == null) {
                c0m4A00 = C273518x.A00(131091);
                this.A05 = c0m4A00;
            }
            if (this.A0C.A00.booleanValue()) {
                Preconditions.checkNotNull(c0m4A00);
                String strBGD = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4A00.get())).BGD(36875412383597085L);
                if (strBGD.trim().isEmpty()) {
                    C0M4 c0m4 = this.A05;
                    Preconditions.checkNotNull(c0m4);
                    strBGD = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).BGD(36875412383334938L);
                }
                fbMapboxMapOptions.A02 = strBGD;
                if (strBGD != null) {
                    fbMapboxMapOptions.A02 = fbMapboxMapOptions.A00(strBGD);
                }
            }
        }
        HttpRequestImpl.setUrlRewriter(new HttpRequest.UrlRewriter() { // from class: X.RFe
            @Override // com.mapbox.mapboxsdk.http.HttpRequest.UrlRewriter
            public final String rewrite(String str) {
                return (str == null || !str.contains("/maps/vt")) ? str : this.A00.A0C.A00(str);
            }
        });
        this.A09 = num == null ? C0RG.A0N : num;
        super.getMapAsync(new C54644RGc(context, this, 1));
        Resources resources = getResources();
        int dimension = (int) resources.getDimension(C01882._name_removed__res_0x7f190004);
        int dimension2 = (int) resources.getDimension(2132344837);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(C01892.fb_ic_info_circle_filled_16);
        imageView.setContentDescription(imageView.getContext().getText(2132025134));
        imageView.setPadding(dimension2, imageView.getPaddingTop(), imageView.getPaddingRight(), imageView.getPaddingBottom());
        imageView.setPadding(imageView.getPaddingLeft(), dimension, imageView.getPaddingRight(), imageView.getPaddingBottom());
        imageView.setPadding(imageView.getPaddingLeft(), imageView.getPaddingTop(), dimension2, imageView.getPaddingBottom());
        imageView.setPadding(imageView.getPaddingLeft(), imageView.getPaddingTop(), imageView.getPaddingRight(), dimension);
        Drawable drawable = imageView.getDrawable();
        Preconditions.checkNotNull(drawable);
        drawable.setAlpha(76);
        InsetDrawable insetDrawable = new InsetDrawable(context.getResources().getDrawable(C01903.info_glyph_background, null), dimension2, dimension, dimension2, dimension);
        insetDrawable.setAlpha(178);
        imageView.setBackground(insetDrawable);
        this.A00 = imageView;
        addView(imageView);
        setForeground(new ColorDrawable(getContext().getColor(C01872._name_removed__res_0x7f180290)));
        getMapAsync(new C54643RGb(this, 3));
        FbMapboxMapOptions fbMapboxMapOptions2 = this.A0C;
        C0M4 c0m42 = this.A04;
        Preconditions.checkNotNull(c0m42);
        fbMapboxMapOptions2.debugActive = ((FbSharedPreferences) c0m42.get()).Ac7(AbstractC53321QCd.A00, false);
        getMapAsync(new C54643RGb(this, 0));
    }

    @Override // p000X.InterfaceC55973RtZ
    public void Axq(InterfaceC55675Rmc interfaceC55675Rmc) {
        getMapAsync(new C54644RGc(interfaceC55675Rmc, this, 0));
    }

    @Override // p000X.InterfaceC55973RtZ
    public void D17(InterfaceC56082RvX interfaceC56082RvX) {
        if (interfaceC56082RvX == null) {
            interfaceC56082RvX = InterfaceC56082RvX.A00;
        }
        this.A01 = interfaceC56082RvX;
        RGB rgb = this.A07;
        if (rgb != null) {
            rgb.A00 = interfaceC56082RvX;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1820349416);
        super.onAttachedToWindow();
        getMapAsync(new C54643RGb(this, 2));
        C0DX.A0C(-1267947193, iA06);
    }

    @Override // com.mapbox.mapboxsdk.maps.MapView, p000X.InterfaceC55973RtZ
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getMapAsync(new C54643RGb(this, 1));
    }

    @Override // com.mapbox.mapboxsdk.maps.MapView, p000X.InterfaceC55973RtZ
    public void onDestroy() {
        if (this.A0A) {
            getMapAsync(new OnMapReadyCallback() { // from class: X.RGZ
                @Override // com.mapbox.mapboxsdk.maps.OnMapReadyCallback
                public final void onMapReady(MapboxMap mapboxMap) {
                    mapboxMap.locationComponent.setLocationComponentEnabled(false);
                }
            });
        }
        HttpRequestImpl.setUrlRewriter(null);
        super.onDestroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        MapboxMap mapboxMap = this.A08;
        int[] iArr = mapboxMap == null ? new int[]{0, 0, 0, 0} : mapboxMap.projection.contentPadding;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.A00.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams).width = -2;
        ((ViewGroup.LayoutParams) layoutParams).height = -2;
        int iIntValue = this.A09.intValue();
        if (iIntValue == 0) {
            layoutParams.gravity = 51;
            layoutParams.setMargins(iArr[0], iArr[1], 0, 0);
        } else if (iIntValue == 1) {
            layoutParams.gravity = 53;
            layoutParams.setMargins(0, iArr[1], iArr[2], 0);
        } else if (iIntValue != 2) {
            layoutParams.gravity = 85;
            layoutParams.setMargins(0, 0, iArr[2], iArr[3]);
        } else {
            layoutParams.gravity = 83;
            layoutParams.setMargins(iArr[0], 0, 0, iArr[3]);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ImageView imageView = this.A00;
        imageView.measure(View.MeasureSpec.makeMeasureSpec(imageView.getMinimumWidth(), 0), View.MeasureSpec.makeMeasureSpec(imageView.getMinimumHeight(), 0));
    }
}
