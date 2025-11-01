package com.facebook.user.profilepic;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import p000X.AbstractC29301Ir;
import p000X.C0RU;
import p000X.C18O;
import p000X.C61592qo;
import p000X.C62702se;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PicSquareDeserializer.class)
/* loaded from: classes2.dex */
public class PicSquare implements Parcelable {
    public static final Comparator A00 = new C62702se(8);
    public static final Parcelable.Creator CREATOR = new C61592qo(79);

    @JsonProperty("picSquareUrls")
    public final ImmutableList<PicSquareUrlWithSize> mPicSquareUrlsWithSizes;

    @NeverInline
    public PicSquare(ImmutableList immutableList) {
        boolean z = !immutableList.isEmpty();
        if (!z) {
            Preconditions.checkArgument(z);
            throw C0RU.createAndThrow();
        }
        ArrayList arrayListA02 = AbstractC29301Ir.A02(immutableList);
        Collections.sort(arrayListA02, A00);
        this.mPicSquareUrlsWithSizes = ImmutableList.copyOf((Collection) arrayListA02);
    }

    public PicSquareUrlWithSize A00(int i) {
        int size = this.mPicSquareUrlsWithSizes.size();
        for (int i2 = 0; i2 < size; i2++) {
            PicSquareUrlWithSize picSquareUrlWithSize = this.mPicSquareUrlsWithSizes.get(i2);
            if (i <= picSquareUrlWithSize.size) {
                return picSquareUrlWithSize;
            }
        }
        return this.mPicSquareUrlsWithSizes.get(size - 1);
    }

    public PicSquareUrlWithSize A01(int i) {
        int size = this.mPicSquareUrlsWithSizes.size();
        int i2 = 0;
        int iAbs = Math.abs(i - this.mPicSquareUrlsWithSizes.get(0).size);
        int i3 = 1;
        while (true) {
            ImmutableList<PicSquareUrlWithSize> immutableList = this.mPicSquareUrlsWithSizes;
            if (i3 >= size) {
                return immutableList.get(i2);
            }
            if (Math.abs(i - immutableList.get(i3).size) <= iAbs) {
                i2 = i3;
            }
            i3++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equal(this.mPicSquareUrlsWithSizes, ((PicSquare) obj).mPicSquareUrlsWithSizes);
    }

    public int hashCode() {
        ImmutableList<PicSquareUrlWithSize> immutableList = this.mPicSquareUrlsWithSizes;
        return (immutableList != null ? immutableList.hashCode() : 0) + 31;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(PicSquare.class);
        stringHelper.add("mPicSquareUrlsWithSizes", this.mPicSquareUrlsWithSizes);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.mPicSquareUrlsWithSizes);
    }

    @NeverInline
    public PicSquare(Parcel parcel) {
        this.mPicSquareUrlsWithSizes = ImmutableList.copyOf((Collection) C18O.A0p(parcel, PicSquareUrlWithSize.class));
    }

    public PicSquare(PicSquareUrlWithSize picSquareUrlWithSize, PicSquareUrlWithSize picSquareUrlWithSize2, PicSquareUrlWithSize picSquareUrlWithSize3) {
        ImmutableList<PicSquareUrlWithSize> immutableListM411of;
        int i = picSquareUrlWithSize != null ? 1 : 0;
        i = picSquareUrlWithSize2 != null ? i + 1 : i;
        i = picSquareUrlWithSize3 != null ? i + 1 : i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (picSquareUrlWithSize.size <= picSquareUrlWithSize2.size) {
                        picSquareUrlWithSize2 = picSquareUrlWithSize;
                        picSquareUrlWithSize = picSquareUrlWithSize2;
                    }
                    if (picSquareUrlWithSize.size <= picSquareUrlWithSize3.size) {
                        picSquareUrlWithSize3 = picSquareUrlWithSize;
                        picSquareUrlWithSize = picSquareUrlWithSize3;
                    }
                    immutableListM411of = ImmutableList.m413of((Object) picSquareUrlWithSize2, (Object) picSquareUrlWithSize3, (Object) picSquareUrlWithSize);
                } else {
                    if (picSquareUrlWithSize == null) {
                        picSquareUrlWithSize = picSquareUrlWithSize3;
                    } else if (picSquareUrlWithSize2 == null) {
                        picSquareUrlWithSize2 = picSquareUrlWithSize3;
                    }
                    if (picSquareUrlWithSize.size < picSquareUrlWithSize2.size) {
                        immutableListM411of = ImmutableList.m412of((Object) picSquareUrlWithSize, (Object) picSquareUrlWithSize2);
                    } else {
                        immutableListM411of = ImmutableList.m412of((Object) picSquareUrlWithSize2, (Object) picSquareUrlWithSize);
                    }
                }
            } else if (picSquareUrlWithSize != null) {
                immutableListM411of = ImmutableList.m411of((Object) picSquareUrlWithSize);
            } else if (picSquareUrlWithSize2 != null) {
                immutableListM411of = ImmutableList.m411of((Object) picSquareUrlWithSize2);
            } else {
                immutableListM411of = ImmutableList.m411of((Object) picSquareUrlWithSize3);
            }
            this.mPicSquareUrlsWithSizes = immutableListM411of;
            return;
        }
        Preconditions.checkArgument(false);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSquare(PicSquareUrlWithSize picSquareUrlWithSize) {
        this(picSquareUrlWithSize, null, null);
        if (picSquareUrlWithSize != null) {
        } else {
            Preconditions.checkNotNull(picSquareUrlWithSize);
            throw C0RU.createAndThrow();
        }
    }

    public PicSquare() {
        this.mPicSquareUrlsWithSizes = null;
    }
}
