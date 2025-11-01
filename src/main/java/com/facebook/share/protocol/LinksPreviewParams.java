package com.facebook.share.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C44839L7x;

/* loaded from: classes7.dex */
public final class LinksPreviewParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(71);
    public final ImmutableList A00;
    public final String A01;
    public final String A02;
    public final String A03;

    @AutoGenJsonSerializer
    @JsonSerialize(using = LinksPreviewParams_SizeSerializer.class)
    /* loaded from: classes9.dex */
    public abstract class Size {

        @JsonProperty(Property.ICON_TEXT_FIT_HEIGHT)
        public final int mHeight;

        @JsonProperty(Property.ICON_TEXT_FIT_WIDTH)
        public final int mWidth;
    }

    public LinksPreviewParams(Parcel parcel) {
        this.A02 = parcel.readString();
        this.A03 = parcel.readString();
        this.A01 = parcel.readString();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        parcel.readList(arrayListA0t, List.class.getClassLoader());
        this.A00 = ImmutableList.copyOf((Collection) arrayListA0t);
    }

    public LinksPreviewParams(ImmutableList.Builder builder, String str) {
        this.A02 = null;
        this.A03 = str;
        this.A01 = null;
        this.A00 = builder.build();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeList(this.A00);
    }
}
