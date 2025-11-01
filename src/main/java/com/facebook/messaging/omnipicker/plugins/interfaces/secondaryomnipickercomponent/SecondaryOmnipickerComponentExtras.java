package com.facebook.messaging.omnipicker.plugins.interfaces.secondaryomnipickercomponent;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class SecondaryOmnipickerComponentExtras extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(94);
    public Map A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof SecondaryOmnipickerComponentExtras) && C24750yX.areEqual(this.A00, ((SecondaryOmnipickerComponentExtras) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SecondaryOmnipickerComponentExtras(extras=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Map map = this.A00;
        parcel.writeInt(map.size());
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            parcel.writeString(AnonymousClass001.A0j(entry));
            parcel.writeInt(AnonymousClass001.A1U(entry.getValue()) ? 1 : 0);
        }
    }
}
