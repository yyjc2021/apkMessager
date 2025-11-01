package com.facebook.photos.creativeediting.model;

import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47250Mex;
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
import p000X.NOp;
import p000X.OYS;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = StickerParamsDeserializer.class)
@JsonSerialize(using = StickerParamsSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public final class StickerParams implements Parcelable, InterfaceC50846OfI {

    @JsonIgnore
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(69);

    @JsonProperty("force_static_burn")
    public boolean forceStaticBurn;

    @JsonProperty("frameCreditText")
    public String frameCreditText;

    /* renamed from: id */
    @JsonProperty("id")
    public String f3807id;

    @JsonProperty("isFlipped")
    public boolean isFlipped;

    @JsonProperty("isFrameItem")
    public boolean isFrameItem;

    @JsonProperty("isSelectable")
    public boolean isSelectable;

    @JsonProperty("relative_image_overlay_params")
    public RelativeImageOverlayParams overlayParams;

    @JsonProperty("stickerType")
    public String stickerType;

    @JsonProperty("uniqueId")
    public String uniqueId;

    public StickerParams(Uri uri, InspirationCaptionStickerInfo inspirationCaptionStickerInfo, InspirationMusicStickerInfo inspirationMusicStickerInfo, InspirationTimedElementParams inspirationTimedElementParams, String str, String str2, String str3, String str4, float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f3807id = str2;
        this.uniqueId = str4;
        this.frameCreditText = str;
        this.isFlipped = z3;
        this.isSelectable = z5;
        this.isFrameItem = z4;
        C48675NGk c48675NGk = new C48675NGk();
        c48675NGk.A0A = AbstractC93754aD.A0s(uri);
        c48675NGk.A09 = str4;
        C48675NGk.A00(c48675NGk, f2, f4, f5, f);
        c48675NGk.A02 = f3;
        c48675NGk.A0B = z;
        c48675NGk.A06 = inspirationMusicStickerInfo;
        c48675NGk.A05 = inspirationCaptionStickerInfo;
        c48675NGk.A07 = inspirationTimedElementParams;
        this.overlayParams = new RelativeImageOverlayParams(c48675NGk);
        this.stickerType = str3;
        this.forceStaticBurn = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @JsonIgnore
    public static final boolean A00(float f, float f2) {
        return ((double) Math.abs(f - f2)) < 0.001d;
    }

    public final boolean A01() {
        InspirationMusicStickerInfo inspirationMusicStickerInfo = this.overlayParams.A06;
        if (inspirationMusicStickerInfo == null) {
            return false;
        }
        ImmutableList immutableList = NOp.A09;
        int i = inspirationMusicStickerInfo.A06;
        return AbstractC47250Mex.A00(i) || i == 201;
    }

    @JsonIgnore
    public final boolean A02(StickerParams stickerParams) {
        C24750yX.A0G(stickerParams, 0);
        RelativeImageOverlayParams relativeImageOverlayParams = this.overlayParams;
        float f = relativeImageOverlayParams.A01;
        RelativeImageOverlayParams relativeImageOverlayParams2 = stickerParams.overlayParams;
        return A00(f, relativeImageOverlayParams2.A01) && A00(relativeImageOverlayParams.A03, relativeImageOverlayParams2.A03) && A00(relativeImageOverlayParams.A04, relativeImageOverlayParams2.A04) && A00(relativeImageOverlayParams.A00, relativeImageOverlayParams2.A00) && A00(relativeImageOverlayParams.A02, relativeImageOverlayParams2.A02) && relativeImageOverlayParams.A0B == relativeImageOverlayParams2.A0B && C24750yX.areEqual(relativeImageOverlayParams.A0A, relativeImageOverlayParams2.A0A) && C24750yX.areEqual(this.f3807id, stickerParams.f3807id) && this.isFlipped == stickerParams.isFlipped && A01() == stickerParams.A01() && AnonymousClass001.A1S(this.overlayParams.A05) == AnonymousClass001.A1S(stickerParams.overlayParams.A05) && this.forceStaticBurn == stickerParams.forceStaticBurn;
    }

    @Override // p000X.InterfaceC50846OfI
    public boolean ADO() {
        return true;
    }

    @Override // p000X.OYS
    public OYS AGC(PointF pointF, RectF rectF, float f) {
        Uri uriBME = BME();
        String str = this.f3807id;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        boolean z = this.isFlipped;
        boolean z2 = this.isFrameItem;
        return new StickerParams(uriBME, null, null, null, "", str, null, C18O.A0e(), fHeight, f2, f, f3, fWidth, this.overlayParams.A0B, this.forceStaticBurn, z, z2, true);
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
        return MGI.A03;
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
    public /* bridge */ /* synthetic */ boolean BXh() {
        return this.isFlipped;
    }

    @Override // p000X.InterfaceC50846OfI
    public /* bridge */ /* synthetic */ boolean BXq() {
        return this.isFrameItem;
    }

    @Override // android.os.Parcelable
    @JsonIgnore
    public int describeContents() {
        return 0;
    }

    @JsonIgnore
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof StickerParams) {
                StickerParams stickerParams = (StickerParams) obj;
                if (!A02(stickerParams) || !C24750yX.areEqual(this.uniqueId, stickerParams.uniqueId)) {
                }
            }
            return false;
        }
        return true;
    }

    @JsonIgnore
    public int hashCode() {
        RelativeImageOverlayParams relativeImageOverlayParams = this.overlayParams;
        int iA07 = C18N.A07(Boolean.valueOf(relativeImageOverlayParams.A0B), C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(527, relativeImageOverlayParams.A01), relativeImageOverlayParams.A03), relativeImageOverlayParams.A04), relativeImageOverlayParams.A00), relativeImageOverlayParams.A02));
        String str = relativeImageOverlayParams.A0A;
        if (str != null) {
            iA07 = AbstractC93734aB.A05(str, iA07 * 31);
        }
        String str2 = this.f3807id;
        if (str2 != null) {
            iA07 = AbstractC93734aB.A05(str2, iA07 * 31);
        }
        String str3 = this.uniqueId;
        if (str3 != null) {
            iA07 = AbstractC93734aB.A05(str3, iA07 * 31);
        }
        int iA072 = (iA07 * 31) + (this.isFlipped ? 1231 : 1237);
        InspirationMusicStickerInfo inspirationMusicStickerInfo = relativeImageOverlayParams.A06;
        if (inspirationMusicStickerInfo != null) {
            iA072 = C18N.A07(inspirationMusicStickerInfo, iA072 * 31);
        }
        InspirationCaptionStickerInfo inspirationCaptionStickerInfo = this.overlayParams.A05;
        if (inspirationCaptionStickerInfo != null) {
            iA072 = C18N.A07(inspirationCaptionStickerInfo, iA072 * 31);
        }
        return (iA072 * 31) + (this.forceStaticBurn ? 1231 : 1237);
    }

    @Override // android.os.Parcelable
    @JsonIgnore
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.f3807id);
        parcel.writeString(this.uniqueId);
        parcel.writeString(this.frameCreditText);
        parcel.writeFloat(this.overlayParams.A02);
        parcel.writeString(this.overlayParams.A0A);
        parcel.writeFloat(this.overlayParams.A01);
        parcel.writeFloat(this.overlayParams.A03);
        parcel.writeFloat(this.overlayParams.A04);
        parcel.writeFloat(this.overlayParams.A00);
        parcel.writeInt(this.overlayParams.A0B ? 1 : 0);
        parcel.writeInt(this.isFlipped ? 1 : 0);
        parcel.writeInt(this.isSelectable ? 1 : 0);
        parcel.writeInt(this.isFrameItem ? 1 : 0);
        if (this.overlayParams.A06 != null) {
            parcel.writeInt(1);
            parcel.writeParcelable(this.overlayParams.A06, i);
        } else {
            parcel.writeInt(0);
        }
        if (this.overlayParams.A05 != null) {
            parcel.writeInt(1);
            parcel.writeParcelable(this.overlayParams.A05, i);
        } else {
            parcel.writeInt(0);
        }
        if (this.overlayParams.A07 != null) {
            parcel.writeInt(1);
            parcel.writeParcelable(this.overlayParams.A07, i);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.stickerType);
        parcel.writeInt(this.forceStaticBurn ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerParams() {
        this(null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, false, false, false, true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
