package com.facebook.photos.creativeediting.model;

import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.C0C4;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C44888LAh;
import p000X.C48675NGk;
import p000X.ECH;
import p000X.InterfaceC50846OfI;
import p000X.MGI;
import p000X.OYS;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = DoodleParamsDeserializer.class)
@JsonSerialize(using = DoodleParamsSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public final class DoodleParams implements Parcelable, InterfaceC50846OfI {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(62);

    /* renamed from: id */
    @JsonProperty("id")
    public String f3806id = null;

    @JsonProperty("relative_image_overlay_params")
    public RelativeImageOverlayParams overlayParams;

    public DoodleParams() {
        C48675NGk c48675NGk = new C48675NGk();
        c48675NGk.A0A = null;
        c48675NGk.A08 = null;
        c48675NGk.A09 = null;
        c48675NGk.A02(0.0f);
        c48675NGk.A03(0.0f);
        c48675NGk.A04(0.0f);
        c48675NGk.A01(0.0f);
        c48675NGk.A02 = 0.0f;
        this.overlayParams = new RelativeImageOverlayParams(c48675NGk);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @JsonIgnore
    public static final boolean A00(float f, float f2) {
        return ((double) Math.abs(f - f2)) < 0.001d;
    }

    public final Uri A01() {
        String str = this.overlayParams.A08;
        if (str != null) {
            return C0C4.A04(str);
        }
        return null;
    }

    @Override // p000X.InterfaceC50846OfI
    public boolean ADO() {
        return false;
    }

    @Override // p000X.OYS
    public OYS AGC(PointF pointF, RectF rectF, float f) {
        Uri uriBME = BME();
        Uri uriA01 = A01();
        float f2 = rectF.left;
        float f3 = rectF.top;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        String strA0e = this.f3806id;
        if (strA0e == null || strA0e.length() == 0) {
            strA0e = C18O.A0e();
        }
        DoodleParams doodleParams = new DoodleParams();
        doodleParams.f3806id = strA0e;
        C48675NGk c48675NGk = new C48675NGk();
        c48675NGk.A09 = strA0e;
        c48675NGk.A0A = ECH.A10(null, uriBME);
        c48675NGk.A08 = uriA01 != null ? uriA01.toString() : null;
        C48675NGk.A00(c48675NGk, f2, f3, fWidth, fHeight);
        c48675NGk.A02 = f;
        doodleParams.overlayParams = new RelativeImageOverlayParams(c48675NGk);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return doodleParams;
    }

    @Override // p000X.InterfaceC50846OfI
    public float ArR() {
        return this.overlayParams.A00;
    }

    @Override // p000X.OYS
    public RectF Auc() {
        RelativeImageOverlayParams relativeImageOverlayParams = this.overlayParams;
        float f = relativeImageOverlayParams.A01;
        float f2 = relativeImageOverlayParams.A03;
        return new RectF(f, f2, f + relativeImageOverlayParams.A04, f2 + relativeImageOverlayParams.A00);
    }

    @Override // p000X.OYS
    public PointF Aui() {
        return AbstractC44815L6u.A07(this.overlayParams);
    }

    @Override // p000X.OYS
    public MGI B3y() {
        return MGI.A02;
    }

    @Override // p000X.OYS
    public float BBF() {
        return this.overlayParams.A02;
    }

    @Override // p000X.InterfaceC50846OfI
    public String BLr() {
        return null;
    }

    @Override // p000X.InterfaceC50846OfI
    public Uri BME() {
        String str = this.overlayParams.A0A;
        if (str != null) {
            return C0C4.A04(str);
        }
        return null;
    }

    @Override // p000X.InterfaceC50846OfI
    public float BOj() {
        return this.overlayParams.A04;
    }

    @Override // p000X.InterfaceC50846OfI
    public boolean BXh() {
        return false;
    }

    @Override // p000X.InterfaceC50846OfI
    public boolean BXq() {
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JsonIgnore
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof DoodleParams) {
                RelativeImageOverlayParams relativeImageOverlayParams = this.overlayParams;
                float f = relativeImageOverlayParams.A01;
                DoodleParams doodleParams = (DoodleParams) obj;
                RelativeImageOverlayParams relativeImageOverlayParams2 = doodleParams.overlayParams;
                if (!A00(f, relativeImageOverlayParams2.A01) || !A00(relativeImageOverlayParams.A03, relativeImageOverlayParams2.A03) || !A00(relativeImageOverlayParams.A04, relativeImageOverlayParams2.A04) || !A00(relativeImageOverlayParams.A00, relativeImageOverlayParams2.A00) || !A00(relativeImageOverlayParams.A02, relativeImageOverlayParams2.A02) || !C24750yX.areEqual(this.f3806id, doodleParams.f3806id) || !C24750yX.areEqual(BME(), doodleParams.BME()) || !C24750yX.areEqual(A01(), doodleParams.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    @JsonIgnore
    public int hashCode() {
        String str = this.f3806id;
        int iHashCode = str != null ? str.hashCode() + 527 : 17;
        RelativeImageOverlayParams relativeImageOverlayParams = this.overlayParams;
        String str2 = relativeImageOverlayParams.A0A;
        if (str2 != null) {
            iHashCode = AbstractC93734aB.A05(str2, iHashCode * 31);
        }
        return C18N.A01(C18N.A01(C18N.A01(C18N.A01(iHashCode * 31, relativeImageOverlayParams.A01), relativeImageOverlayParams.A03), relativeImageOverlayParams.A04), relativeImageOverlayParams.A00) + Float.floatToIntBits(relativeImageOverlayParams.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.f3806id);
        parcel.writeString(this.overlayParams.A0A);
        parcel.writeString(this.overlayParams.A08);
        parcel.writeFloat(this.overlayParams.A01);
        parcel.writeFloat(this.overlayParams.A03);
        parcel.writeFloat(this.overlayParams.A04);
        parcel.writeFloat(this.overlayParams.A00);
        parcel.writeFloat(this.overlayParams.A02);
    }
}
