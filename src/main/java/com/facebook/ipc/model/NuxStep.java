package com.facebook.ipc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.C54143QqF;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes10.dex */
public class NuxStep implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(98);

    @JsonProperty("name")
    public String name = null;

    @JsonProperty("is_current")
    public int isCurrent = 0;

    public NuxStep() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NuxStep{name='");
        AbstractC50866Og1.A1T(sbA0k, this.name);
        sbA0k.append(", isCurrent=");
        sbA0k.append(this.isCurrent);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeInt(this.isCurrent);
    }
}
