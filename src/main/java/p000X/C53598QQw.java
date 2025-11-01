package p000X;

import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;

/* renamed from: X.QQw */
/* loaded from: classes10.dex */
public final class C53598QQw {
    public LatLng A00;
    public LatLng A01;
    public LatLng A02;
    public LatLng A03;
    public LatLngBounds A04;

    public static LatLngBounds A00(InterfaceC44620Kze interfaceC44620Kze) {
        return interfaceC44620Kze.B7s().A00().A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53598QQw) {
                C53598QQw c53598QQw = (C53598QQw) obj;
                LatLng latLng = this.A02;
                LatLng latLng2 = c53598QQw.A02;
                if (latLng != null ? latLng.equals(latLng2) : latLng2 == null) {
                    LatLng latLng3 = this.A03;
                    LatLng latLng4 = c53598QQw.A03;
                    if (latLng3 != null ? latLng3.equals(latLng4) : latLng4 == null) {
                        LatLng latLng5 = this.A00;
                        LatLng latLng6 = c53598QQw.A00;
                        if (latLng5 != null ? latLng5.equals(latLng6) : latLng6 == null) {
                            LatLng latLng7 = this.A01;
                            LatLng latLng8 = c53598QQw.A01;
                            if (latLng7 != null ? latLng7.equals(latLng8) : latLng8 == null) {
                                LatLngBounds latLngBounds = this.A04;
                                LatLngBounds latLngBounds2 = c53598QQw.A04;
                                if (latLngBounds == null) {
                                    if (latLngBounds2 == null) {
                                    }
                                } else if (latLngBounds.equals(latLngBounds2)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((((((527 + AnonymousClass001.A03(this.A02)) * 31) + AnonymousClass001.A03(this.A03)) * 31) + AnonymousClass001.A03(this.A00)) * 31) + AnonymousClass001.A03(this.A01)) * 31;
        LatLngBounds latLngBounds = this.A04;
        return iA03 + (latLngBounds != null ? latLngBounds.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("{nearLeft=");
        sbA0p.append(this.A02);
        sbA0p.append(", nearRight=");
        sbA0p.append(this.A03);
        sbA0p.append(", farLeft=");
        sbA0p.append(this.A00);
        sbA0p.append(", farRight=");
        sbA0p.append(this.A01);
        sbA0p.append(", latLngBounds=");
        return AbstractC165637oT.A0v(this.A04, sbA0p);
    }
}
