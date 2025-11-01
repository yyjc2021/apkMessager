package com.facebook.messaging.model.mms;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C51T;

/* loaded from: classes4.dex */
public final class MmsData implements Parcelable {
    public static final MmsData A04;
    public static final ImmutableList A05;
    public static final Parcelable.Creator CREATOR;
    public final long A00;
    public final long A01;
    public final ImmutableList A02;
    public final ImmutableList A03;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        A05 = immutableListM410of;
        A04 = new MmsData(immutableListM410of, immutableListM410of);
        CREATOR = new C186178pZ(32);
    }

    public MmsData(Parcel parcel) {
        this.A00 = parcel.readLong();
        this.A01 = parcel.readLong();
        this.A02 = ImmutableList.copyOf((Collection) C18O.A0p(parcel, MediaResource.class));
        this.A03 = C51T.A01(parcel, MediaResource.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeList(this.A02);
        C51T.A0A(parcel, this.A03);
    }

    public MmsData(ImmutableList immutableList, ImmutableList immutableList2) {
        this.A00 = -1L;
        this.A01 = -1L;
        this.A02 = immutableList;
        this.A03 = immutableList2;
        if (immutableList2.size() == immutableList.size()) {
            return;
        }
        Preconditions.checkArgument(false);
        throw C0RU.createAndThrow();
    }
}
