package com.facebook.maps.delegate.common.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import p000X.C0RG;
import p000X.C51T;
import p000X.EnumC39989IyE;
import p000X.HVy;
import p000X.JBX;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MapOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(14);
    public CameraPosition A03;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0D;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public int A02 = 1;
    public boolean A0E = true;
    public boolean A0J = true;
    public boolean A0C = true;
    public float A01 = 2.0f;
    public float A00 = 21.0f;
    public EnumC39989IyE A04 = EnumC39989IyE.UNKNOWN;
    public Integer A05 = C0RG.A0N;

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MapOptions A00(AttributeSet attributeSet) throws NumberFormatException {
        boolean z;
        float f;
        LatLng latLng;
        float f2;
        String attributeValue;
        EnumC39989IyE enumC39989IyE;
        int i;
        MapOptions mapOptions = new MapOptions();
        if (attributeSet == null) {
            return mapOptions;
        }
        float f3 = Float.MIN_VALUE;
        try {
            f = Float.parseFloat(attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "cameraBearing"));
            z = true;
        } catch (Exception unused) {
            z = false;
            f = Float.MIN_VALUE;
        }
        CameraPosition cameraPosition = null;
        try {
            latLng = new LatLng(Double.parseDouble(attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "cameraTargetLat")), Double.parseDouble(attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "cameraTargetLng")));
            z = true;
        } catch (Exception unused2) {
            latLng = null;
        }
        try {
            f2 = Float.parseFloat(attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "cameraTilt"));
            z = true;
        } catch (Exception unused3) {
            f2 = Float.MIN_VALUE;
        }
        try {
            f3 = Float.parseFloat(attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "cameraZoom"));
        } catch (Exception unused4) {
            if (z) {
            }
        }
        cameraPosition = new CameraPosition();
        cameraPosition.A03 = latLng;
        cameraPosition.A02 = f3;
        cameraPosition.A01 = f2;
        cameraPosition.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapOptions.A03 = cameraPosition;
        mapOptions.A09 = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiCompass", mapOptions.A09);
        String attributeValue2 = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "mapType");
        if (!"defaultNoLabels".equalsIgnoreCase(attributeValue2)) {
            i = "whatsapp".equalsIgnoreCase(attributeValue2) ? 8 : 10;
            mapOptions.A0D = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiRotateGestures", mapOptions.A0D);
            mapOptions.A0E = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiScrollGestures", mapOptions.A0E);
            mapOptions.A0G = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiTiltGestures", mapOptions.A0G);
            mapOptions.A0H = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "mUseViewLifecycleInFragment", mapOptions.A0H);
            mapOptions.A0I = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "zOrderOnTop", mapOptions.A0I);
            mapOptions.A0J = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiZoomGestures", mapOptions.A0J);
            mapOptions.A0C = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "prefetchTilesOnStartup", mapOptions.A0C);
            mapOptions.A00 = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/facebook", "maxZoomLevel", mapOptions.A00);
            mapOptions.A01 = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/facebook", "minZoomLevel", mapOptions.A01);
            mapOptions.A08 = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "surface");
            mapOptions.A06 = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "entryPoint");
            mapOptions.A07 = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "styleUrl");
            attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "map_renderer");
            if (attributeValue == null) {
                String lowerCase = attributeValue.toLowerCase();
                enumC39989IyE = !lowerCase.equals("mapbox") ? lowerCase.equals("facebook") ? EnumC39989IyE.FACEBOOK : EnumC39989IyE.UNKNOWN : EnumC39989IyE.MAPBOX;
            }
            mapOptions.A04 = enumC39989IyE;
            mapOptions.A05 = JBX.A00(attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "info_button_position"));
            mapOptions.A0B = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "disableOsmPois", mapOptions.A0B);
            mapOptions.A0F = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "textureMode", mapOptions.A0F);
            mapOptions.A0A = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "darkMode", mapOptions.A0A);
            return mapOptions;
        }
        mapOptions.A02 = i;
        mapOptions.A0D = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiRotateGestures", mapOptions.A0D);
        mapOptions.A0E = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiScrollGestures", mapOptions.A0E);
        mapOptions.A0G = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiTiltGestures", mapOptions.A0G);
        mapOptions.A0H = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "mUseViewLifecycleInFragment", mapOptions.A0H);
        mapOptions.A0I = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "zOrderOnTop", mapOptions.A0I);
        mapOptions.A0J = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "uiZoomGestures", mapOptions.A0J);
        mapOptions.A0C = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "prefetchTilesOnStartup", mapOptions.A0C);
        mapOptions.A00 = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/facebook", "maxZoomLevel", mapOptions.A00);
        mapOptions.A01 = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/facebook", "minZoomLevel", mapOptions.A01);
        mapOptions.A08 = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "surface");
        mapOptions.A06 = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "entryPoint");
        mapOptions.A07 = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "styleUrl");
        attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "map_renderer");
        if (attributeValue == null) {
        }
        mapOptions.A04 = enumC39989IyE;
        mapOptions.A05 = JBX.A00(attributeSet.getAttributeValue("http://schemas.android.com/apk/facebook", "info_button_position"));
        mapOptions.A0B = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "disableOsmPois", mapOptions.A0B);
        mapOptions.A0F = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "textureMode", mapOptions.A0F);
        mapOptions.A0A = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/facebook", "darkMode", mapOptions.A0A);
        return mapOptions;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A00);
        parcel.writeString(this.A08);
        parcel.writeString(this.A06);
        C51T.A0F(parcel, this.A04);
        switch (this.A05.intValue()) {
            case 1:
                str = "top_right";
                break;
            case 2:
                str = "bottom_left";
                break;
            case 3:
                str = "bottom_right";
                break;
            default:
                str = "top_left";
                break;
        }
        parcel.writeString(str);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
    }
}
