package com.facebook.messaging.montage.logging.storyevent;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.ECI;
import p000X.EDQ;
import p000X.EnumC40069Izj;

/* loaded from: classes8.dex */
public final class MessengerStoryCreationLoggerData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(77);
    public final Long A00;
    public final Long A01;
    public final List A02;
    public final List A03;

    public MessengerStoryCreationLoggerData(Long l, Long l2, List list, List list2) {
        this.A00 = l;
        this.A03 = list;
        this.A02 = list2;
        this.A01 = l2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18P.A0z(parcel, this.A00);
        List list = this.A03;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA12 = AbstractC22359AkK.A12(parcel, list);
            while (itA12.hasNext()) {
                parcel.writeLong(ECI.A07(itA12));
            }
        }
        List list2 = this.A02;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA122 = AbstractC22359AkK.A12(parcel, list2);
            while (itA122.hasNext()) {
                C18N.A1D(parcel, (EnumC40069Izj) itA122.next());
            }
        }
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }

    public MessengerStoryCreationLoggerData() {
        this(null, null, null, null);
    }
}
