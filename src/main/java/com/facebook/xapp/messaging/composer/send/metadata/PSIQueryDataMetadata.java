package com.facebook.xapp.messaging.composer.send.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36441HSw;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC118405he;

/* loaded from: classes8.dex */
public final class PSIQueryDataMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(40);
    public Long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public Map A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PSIQueryDataMetadata) {
                PSIQueryDataMetadata pSIQueryDataMetadata = (PSIQueryDataMetadata) obj;
                if (!C24750yX.areEqual(this.A05, pSIQueryDataMetadata.A05) || !C24750yX.areEqual(this.A01, pSIQueryDataMetadata.A01) || !C24750yX.areEqual(this.A03, pSIQueryDataMetadata.A03) || !C24750yX.areEqual(this.A00, pSIQueryDataMetadata.A00) || !C24750yX.areEqual(this.A02, pSIQueryDataMetadata.A02) || !C24750yX.areEqual(this.A04, pSIQueryDataMetadata.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A01, AnonymousClass001.A00(this.A05) * 31)) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A04);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Map map = this.A05;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Iterator itA122 = AbstractC22359AkK.A12(parcel, (List) AbstractC36441HSw.A0D(parcel, itA12));
                while (itA122.hasNext()) {
                    Map map2 = (Map) itA122.next();
                    parcel.writeInt(map2.size());
                    Iterator itA123 = AnonymousClass001.A12(map2);
                    while (itA123.hasNext()) {
                        parcel.writeValue(AbstractC36441HSw.A0D(parcel, itA123));
                    }
                }
            }
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        C18P.A0z(parcel, this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
    }
}
