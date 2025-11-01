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
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C4MV;

@AutoGenJsonSerializer
@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = MontageStickerOverlayBoundsSerializer.class)
/* loaded from: classes4.dex */
public final class MontageStickerOverlayBounds implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(45);
    public final double A00;
    public final double A01;
    public final double A02;
    public final double A03;
    public final double A04;

    /* loaded from: classes7.dex */
    public final class Deserializer extends JsonDeserializer {
        public static final C0153x2399b0cf A00 = new C0153x2399b0cf();

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C24750yX.A0I(abstractC78133k5, c4mv);
            Object objA0P = A00.A0P(abstractC78133k5, c4mv);
            C24750yX.A0K(objA0P, "null cannot be cast to non-null type com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder");
            return ((MontageStickerOverlayBoundsBuilder) objA0P).A00();
        }
    }

    @AutoGenJsonDeserializer
    @JsonDeserialize(using = C0153x2399b0cf.class)
    /* loaded from: classes7.dex */
    public final class MontageStickerOverlayBoundsBuilder {
        public double A00;
        public double A01;
        public double A02;
        public double A03;
        public double A04;

        public final MontageStickerOverlayBounds A00() {
            return new MontageStickerOverlayBounds(this.A00, this.A01, this.A04, this.A02, this.A03);
        }

        @JsonProperty("bound_x")
        public final MontageStickerOverlayBoundsBuilder setBoundX(double d) {
            this.A00 = d;
            return this;
        }

        @JsonProperty("bound_y")
        public final MontageStickerOverlayBoundsBuilder setBoundY(double d) {
            this.A01 = d;
            return this;
        }

        @JsonProperty("bound_height")
        public final MontageStickerOverlayBoundsBuilder setHeight(double d) {
            this.A02 = d;
            return this;
        }

        @JsonProperty("bound_rotation")
        public final MontageStickerOverlayBoundsBuilder setRotation(double d) {
            this.A03 = d;
            return this;
        }

        @JsonProperty("bound_width")
        public final MontageStickerOverlayBoundsBuilder setWidth(double d) {
            this.A04 = d;
            return this;
        }
    }

    public MontageStickerOverlayBounds(double d, double d2, double d3, double d4, double d5) {
        this.A00 = d;
        this.A01 = d2;
        this.A04 = d3;
        this.A02 = d4;
        this.A03 = d5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @JsonProperty("bound_x")
    public final double getBoundX() {
        return this.A00;
    }

    @JsonProperty("bound_y")
    public final double getBoundY() {
        return this.A01;
    }

    @JsonProperty("bound_height")
    public final double getHeight() {
        return this.A02;
    }

    @JsonProperty("bound_rotation")
    public final double getRotation() {
        return this.A03;
    }

    @JsonProperty("bound_width")
    public final double getWidth() {
        return this.A04;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        parcel.writeDouble(this.A04);
        parcel.writeDouble(this.A02);
        parcel.writeDouble(this.A03);
    }
}
