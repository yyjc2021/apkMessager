package p000X;

import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.messaging.business.commerce.model.retail.Shipment;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JWt */
/* loaded from: classes8.dex */
public final class C40890JWt {
    public int A00;
    public int A01;
    public LatLngBounds A02;
    public JKG A03;
    public JKG A04;

    public static LatLng A00(RetailAddress retailAddress) {
        if (retailAddress == null) {
            return null;
        }
        double d = retailAddress.A00;
        if (d == 0.0d && retailAddress.A01 == 0.0d) {
            return null;
        }
        return new LatLng(d, retailAddress.A01);
    }

    public void A01(FbMapViewDelegate fbMapViewDelegate, CommerceBubbleModel commerceBubbleModel) {
        Shipment shipment;
        LatLng latLngA00;
        LatLng latLngA002;
        int i;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        if (!(commerceBubbleModel instanceof Shipment)) {
            if ((commerceBubbleModel instanceof ShipmentTrackingEvent) && (shipment = ((ShipmentTrackingEvent) commerceBubbleModel).A02) != null) {
                latLngA00 = A00(shipment.A05);
                latLngA002 = A00(shipment.A06);
                immutableListM410of = shipment.A09;
            }
            i = 8;
            fbMapViewDelegate.setVisibility(i);
        }
        Shipment shipment2 = (Shipment) commerceBubbleModel;
        latLngA00 = A00(shipment2.A05);
        latLngA002 = A00(shipment2.A06);
        if (latLngA00 == null || latLngA002 == null) {
            i = 8;
        } else {
            fbMapViewDelegate.A06(new C42522KAu(latLngA00, latLngA002, this, immutableListM410of));
            i = 0;
        }
        fbMapViewDelegate.setVisibility(i);
    }
}
