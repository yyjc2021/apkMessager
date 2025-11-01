package com.facebook.presence.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22351AkC;
import p000X.C05A;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C61592qo;
import p000X.HH2;

@Serializable(with = HH2.class)
/* loaded from: classes2.dex */
public final class GIFMetadata extends C0JW implements Parcelable {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C61592qo(67);

    public final class Companion {
        public final C47R serializer() {
            return HH2.A00;
        }
    }

    public GIFMetadata(Uri uri, int i, int i2) {
        C24750yX.A0G(uri, 1);
        this.A02 = uri;
        this.A01 = i;
        this.A00 = i2;
    }

    public final Map A00() {
        return C05A.A0D(C18N.A17(AbstractC22351AkC.A00(61), this.A02.toString()), C18N.A17("gif_width", C18N.A0l(this.A01)), C18N.A17("gif_height", C18N.A0l(this.A00)));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GIFMetadata) {
                GIFMetadata gIFMetadata = (GIFMetadata) obj;
                if (!C24750yX.areEqual(this.A02, gIFMetadata.A02) || this.A01 != gIFMetadata.A01 || this.A00 != gIFMetadata.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A02) + this.A01) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
