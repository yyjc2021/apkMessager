package com.facebook.messaging.data.repository.sharedmedia;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C5Rl;
import p000X.InterfaceC163647kn;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class SharedMediaDataModel implements Parcelable, InterfaceC163647kn {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(79);
    public ImmutableList A00;
    public String A01 = "";
    public String A02;
    public String A03;

    public SharedMediaDataModel(ImmutableList immutableList, String str, String str2) {
        this.A00 = immutableList;
        C2N6.A07(str, "mediaType");
        this.A02 = str;
        this.A03 = str2;
        C5Rl.A00(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC163647kn
    public String Ans() {
        return this.A01;
    }

    @Override // p000X.InterfaceC163647kn
    public String BFa() {
        return this.A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SharedMediaDataModel) {
                SharedMediaDataModel sharedMediaDataModel = (SharedMediaDataModel) obj;
                if (!C24750yX.areEqual(this.A00, sharedMediaDataModel.A00) || !C24750yX.areEqual(this.A01, sharedMediaDataModel.A01) || !C24750yX.areEqual(this.A02, sharedMediaDataModel.A02) || !C24750yX.areEqual(this.A03, sharedMediaDataModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((SharedMedia) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
