package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC78133k5;
import p000X.C24750yX;
import p000X.C4MV;
import p000X.EIV;

@AutoGenJsonSerializer
@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = MontageStickerAnimationAssetSerializer.class)
/* loaded from: classes7.dex */
public final class MontageStickerAnimationAsset implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(9);
    public final MontageStickerOverlayBounds A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public final class Deserializer extends JsonDeserializer {
        public static final C0152x1a49a2f2 A00 = new C0152x1a49a2f2();

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C24750yX.A0I(abstractC78133k5, c4mv);
            Object objA0P = A00.A0P(abstractC78133k5, c4mv);
            C24750yX.A0K(objA0P, "null cannot be cast to non-null type com.facebook.messaging.montage.model.cards.MontageStickerAnimationAsset.StickerAnimationAssetBuilder");
            StickerAnimationAssetBuilder stickerAnimationAssetBuilder = (StickerAnimationAssetBuilder) objA0P;
            String str = stickerAnimationAssetBuilder.A03;
            C24750yX.A0F(str);
            String str2 = stickerAnimationAssetBuilder.A01;
            C24750yX.A0F(str2);
            String str3 = stickerAnimationAssetBuilder.A02;
            C24750yX.A0F(str3);
            MontageStickerOverlayBounds montageStickerOverlayBounds = stickerAnimationAssetBuilder.A00;
            C24750yX.A0F(montageStickerOverlayBounds);
            return new MontageStickerAnimationAsset(montageStickerOverlayBounds, str, str2, str3);
        }
    }

    @AutoGenJsonDeserializer
    @JsonDeserialize(using = C0152x1a49a2f2.class)
    public final class StickerAnimationAssetBuilder {
        public MontageStickerOverlayBounds A00;
        public String A01;
        public String A02;
        public String A03;

        @JsonProperty("asset_id")
        public final StickerAnimationAssetBuilder setAssetId(String str) {
            this.A01 = str;
            return this;
        }

        @JsonProperty("keyframe_uri")
        public final StickerAnimationAssetBuilder setKeyframeUri(String str) {
            this.A02 = str;
            return this;
        }

        @JsonProperty("sticker_bounds")
        public final StickerAnimationAssetBuilder setStickerBounds(MontageStickerOverlayBounds montageStickerOverlayBounds) {
            this.A00 = montageStickerOverlayBounds;
            return this;
        }

        @JsonProperty("type")
        public final StickerAnimationAssetBuilder setType(String str) {
            this.A03 = str;
            return this;
        }
    }

    public MontageStickerAnimationAsset(MontageStickerOverlayBounds montageStickerOverlayBounds, String str, String str2, String str3) {
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A00 = montageStickerOverlayBounds;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @JsonProperty("asset_id")
    public final String getAssetId() {
        return this.A01;
    }

    @JsonProperty("keyframe_uri")
    public final String getKeyframeUri() {
        return this.A02;
    }

    @JsonProperty("sticker_bounds")
    public final MontageStickerOverlayBounds getStickerBounds() {
        return this.A00;
    }

    @JsonProperty("type")
    public final String getType() {
        return this.A03;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        this.A00.writeToParcel(parcel, i);
    }
}
