package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C4MV;
import p000X.EIV;

@AutoGenJsonSerializer
@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = MontageReactionStickerSerializer.class)
/* loaded from: classes7.dex */
public final class MontageReactionSticker implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(6);
    public final MontageStickerOverlayBounds A00;
    public final ImmutableList A01;
    public final ImmutableSet A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public final class Deserializer extends JsonDeserializer {
        public static final MontageReactionSticker_MontageReactionStickerBuilderDeserializer A00 = new MontageReactionSticker_MontageReactionStickerBuilderDeserializer();

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C24750yX.A0I(abstractC78133k5, c4mv);
            Object objA0P = A00.A0P(abstractC78133k5, c4mv);
            C24750yX.A0K(objA0P, "null cannot be cast to non-null type com.facebook.messaging.montage.model.cards.MontageReactionSticker.MontageReactionStickerBuilder");
            MontageReactionStickerBuilder montageReactionStickerBuilder = (MontageReactionStickerBuilder) objA0P;
            String str = montageReactionStickerBuilder.A01;
            String str2 = montageReactionStickerBuilder.A03;
            return new MontageReactionSticker(montageReactionStickerBuilder.A00, C18N.A0d(montageReactionStickerBuilder.A04), null, str, str2, montageReactionStickerBuilder.A02);
        }
    }

    @AutoGenJsonDeserializer
    @JsonDeserialize(using = MontageReactionSticker_MontageReactionStickerBuilderDeserializer.class)
    public final class MontageReactionStickerBuilder {
        public MontageStickerOverlayBounds A00;
        public String A01;
        public String A02;
        public String A03;
        public List A04 = AnonymousClass001.A0t();

        @JsonProperty("id")
        public final MontageReactionStickerBuilder setId(String str) {
            this.A01 = str;
            return this;
        }

        @JsonProperty("image_asset_url")
        public final MontageReactionStickerBuilder setImageAssetUrl(String str) {
            this.A02 = str;
            return this;
        }

        @JsonProperty("sticker_animation_asset_list")
        public final MontageReactionStickerBuilder setStickerAnimationAssetList(List<MontageStickerAnimationAsset> list) {
            C24750yX.A0G(list, 0);
            this.A04 = list;
            return this;
        }

        @JsonProperty("sticker_asset_id")
        public final MontageReactionStickerBuilder setStickerAssetId(String str) {
            this.A03 = str;
            return this;
        }

        @JsonProperty("sticker_bounds")
        public final MontageReactionStickerBuilder setStickerBounds(MontageStickerOverlayBounds montageStickerOverlayBounds) {
            this.A00 = montageStickerOverlayBounds;
            return this;
        }
    }

    public MontageReactionSticker(MontageStickerOverlayBounds montageStickerOverlayBounds, ImmutableList immutableList, ImmutableSet immutableSet, String str, String str2, String str3) {
        this.A03 = str;
        this.A05 = str2;
        this.A01 = immutableList;
        this.A04 = str3;
        this.A00 = montageStickerOverlayBounds;
        this.A02 = immutableSet;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @JsonProperty("id")
    public final String getId() {
        return this.A03;
    }

    @JsonProperty("image_asset_url")
    public final String getImageAssetUrl() {
        return this.A04;
    }

    @JsonProperty("sticker_animation_asset_list")
    public final ImmutableList<MontageStickerAnimationAsset> getStickerAnimationAssetList() {
        return this.A01;
    }

    @JsonProperty("sticker_asset_id")
    public final String getStickerAssetId() {
        return this.A05;
    }

    @JsonProperty("sticker_bounds")
    public final MontageStickerOverlayBounds getStickerBounds() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeSerializable(this.A01);
        parcel.writeString(this.A04);
        MontageStickerOverlayBounds montageStickerOverlayBounds = this.A00;
        if (montageStickerOverlayBounds == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageStickerOverlayBounds.writeToParcel(parcel, i);
        }
        parcel.writeSerializable(this.A02);
    }
}
