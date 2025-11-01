package com.facebook.photos.creativeediting.model;

import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C44888LAh;
import p000X.C48675NGk;
import p000X.InterfaceC50846OfI;
import p000X.MGI;
import p000X.OYS;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = TextParamsDeserializer.class)
@JsonSerialize(using = TextParamsSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public final class TextParams implements Parcelable, InterfaceC50846OfI {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(72);

    /* renamed from: id */
    @JsonProperty("id")
    public String f3808id;

    @JsonProperty("isFrameItem")
    public boolean isFrameItem;

    @JsonProperty("isSelectable")
    public boolean isSelectable;

    @JsonProperty("relative_image_overlay_params")
    public RelativeImageOverlayParams overlayParams;

    @JsonProperty("text_color")
    public int textColor;

    @JsonProperty("text_string")
    public String textString;

    @JsonProperty("uniqueId")
    public String uniqueId;

    public TextParams(Uri uri, InspirationTimedElementParams inspirationTimedElementParams, String str, String str2, String str3, float f, float f2, float f3, float f4, float f5, int i, boolean z) {
        this.f3808id = str;
        this.uniqueId = str3;
        this.textString = str2;
        this.textColor = i;
        this.isSelectable = true;
        this.isFrameItem = z;
        C48675NGk c48675NGk = new C48675NGk();
        c48675NGk.A0A = AbstractC93754aD.A0s(uri);
        c48675NGk.A09 = str3;
        C48675NGk.A00(c48675NGk, f2, f4, f5, f);
        c48675NGk.A02 = f3;
        c48675NGk.A07 = inspirationTimedElementParams;
        this.overlayParams = new RelativeImageOverlayParams(c48675NGk);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @JsonIgnore
    public static final boolean A00(float f, float f2) {
        return ((double) Math.abs(f - f2)) < 0.001d;
    }

    @Override // p000X.InterfaceC50846OfI
    public boolean ADO() {
        return false;
    }

    @Override // p000X.OYS
    public OYS AGC(PointF pointF, RectF rectF, float f) {
        String str = this.textString;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        Uri uriBME = BME();
        float f2 = rectF.left;
        float f3 = rectF.top;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        int i = this.textColor;
        String strA0e = this.f3808id;
        String strA0e2 = this.uniqueId;
        boolean z = this.isFrameItem;
        if (strA0e == null || strA0e.length() == 0) {
            strA0e = C18O.A0e();
        }
        if (strA0e2 == null || strA0e2.length() == 0) {
            strA0e2 = C18O.A0e();
        }
        return new TextParams(uriBME, null, strA0e, str, strA0e2, fHeight, f2, f, f3, fWidth, i, z);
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
        return MGI.A04;
    }

    @Override // p000X.OYS
    public float BBF() {
        return this.overlayParams.A02;
    }

    @Override // p000X.InterfaceC50846OfI
    public String BLr() {
        return this.uniqueId;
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
    public /* bridge */ /* synthetic */ boolean BXq() {
        return this.isFrameItem;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JsonIgnore
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof TextParams) {
                RelativeImageOverlayParams relativeImageOverlayParams = this.overlayParams;
                float f = relativeImageOverlayParams.A01;
                TextParams textParams = (TextParams) obj;
                RelativeImageOverlayParams relativeImageOverlayParams2 = textParams.overlayParams;
                if (!A00(f, relativeImageOverlayParams2.A01) || !A00(relativeImageOverlayParams.A03, relativeImageOverlayParams2.A03) || !A00(relativeImageOverlayParams.A04, relativeImageOverlayParams2.A04) || !A00(relativeImageOverlayParams.A00, relativeImageOverlayParams2.A00) || !A00(relativeImageOverlayParams.A02, relativeImageOverlayParams2.A02) || !C24750yX.areEqual(this.f3808id, textParams.f3808id) || !C24750yX.areEqual(this.uniqueId, textParams.uniqueId) || this.textColor != textParams.textColor || !C24750yX.areEqual(this.textString, textParams.textString) || !C24750yX.areEqual(BME(), textParams.BME())) {
                }
            }
            return false;
        }
        return true;
    }

    @JsonIgnore
    public int hashCode() {
        RelativeImageOverlayParams relativeImageOverlayParams = this.overlayParams;
        int iA01 = C18N.A01(C18N.A01(C18N.A01(C18N.A01(527, relativeImageOverlayParams.A01), relativeImageOverlayParams.A03), relativeImageOverlayParams.A04), relativeImageOverlayParams.A00) + Float.floatToIntBits(relativeImageOverlayParams.A02);
        String str = this.textString;
        if (str != null) {
            iA01 = AbstractC93734aB.A05(str, iA01 * 31);
        }
        String str2 = relativeImageOverlayParams.A0A;
        return str2 != null ? AbstractC93734aB.A05(str2, iA01 * 31) : iA01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.f3808id);
        parcel.writeString(this.uniqueId);
        parcel.writeString(this.overlayParams.A0A);
        parcel.writeString(this.textString);
        parcel.writeFloat(this.overlayParams.A01);
        parcel.writeFloat(this.overlayParams.A03);
        parcel.writeFloat(this.overlayParams.A04);
        parcel.writeFloat(this.overlayParams.A00);
        parcel.writeFloat(this.overlayParams.A02);
        parcel.writeInt(this.textColor);
        parcel.writeInt(this.isSelectable ? 1 : 0);
        parcel.writeInt(this.isFrameItem ? 1 : 0);
        if (this.overlayParams.A07 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(this.overlayParams.A07, i);
        }
    }

    public TextParams() {
        this(null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
