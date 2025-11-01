package com.facebook.user.profilepic;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.C0RU;
import p000X.C61592qo;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PicSquareUrlWithSizeDeserializer.class)
/* loaded from: classes2.dex */
public class PicSquareUrlWithSize implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(80);

    @JsonProperty("size")
    public final int size;

    @JsonProperty("url")
    public final String url;

    @NeverInline
    public PicSquareUrlWithSize(Parcel parcel) {
        this.size = parcel.readInt();
        this.url = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PicSquareUrlWithSize picSquareUrlWithSize = (PicSquareUrlWithSize) obj;
                if (this.size != picSquareUrlWithSize.size || !Objects.equal(this.url, picSquareUrlWithSize.url)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.size), this.url});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("size", this.size);
        stringHelper.add("url", this.url);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.size);
        parcel.writeString(this.url);
    }

    public PicSquareUrlWithSize(int i, String str) {
        this.size = i;
        if (str != null) {
            this.url = str;
        } else {
            Preconditions.checkNotNull(str);
            throw C0RU.createAndThrow();
        }
    }

    public PicSquareUrlWithSize() {
        this.size = 0;
        this.url = null;
    }
}
