package p000X;

import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;

/* renamed from: X.QOb */
/* loaded from: classes10.dex */
public final class C53560QOb {
    public int A07;
    public LatLng A08;
    public LatLngBounds A09;
    public float A03 = -2.1474836E9f;
    public float A04 = -2.1474836E9f;
    public float A05 = -2.1474836E9f;
    public float A06 = -2.1474836E9f;
    public float A01 = -2.1474836E9f;
    public float A02 = -2.1474836E9f;
    public float A00 = -2.1474836E9f;

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("{mLatLng=");
        sbA0p.append(this.A08);
        sbA0p.append(", mZoom=");
        sbA0p.append(this.A03);
        sbA0p.append(", mZoomBy=");
        sbA0p.append(this.A04);
        sbA0p.append(", mZoomX=");
        sbA0p.append(this.A05);
        sbA0p.append(", mZoomY=");
        sbA0p.append(this.A06);
        sbA0p.append(", mXPixel=");
        sbA0p.append(this.A01);
        sbA0p.append(", mYPixel=");
        sbA0p.append(this.A02);
        sbA0p.append(", mRotation = ");
        sbA0p.append(this.A00);
        sbA0p.append(", mRendererBounds=");
        sbA0p.append(this.A09);
        sbA0p.append(", mWidth=");
        sbA0p.append(0);
        sbA0p.append(", mHeight=");
        sbA0p.append(0);
        sbA0p.append(", mPadding=");
        sbA0p.append(this.A07);
        return C18O.A0n(sbA0p);
    }
}
