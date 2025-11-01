package com.facebook.messaging.groups.create.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C51T;
import p000X.ELt;
import p000X.EnumC32486FMe;
import p000X.FKD;

/* loaded from: classes7.dex */
public final class GroupCreationParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(34);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public EnumC32486FMe A04;
    public FKD A05;
    public MediaResource A06;
    public ImmutableList A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public List A0C;

    public void A00(ImmutableList immutableList) {
        if (Objects.equal(immutableList, this.A07)) {
            return;
        }
        this.A07 = immutableList;
        Iterator it = this.A0C.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onStateChanged");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeList(this.A07);
        parcel.writeInt(this.A03);
        parcel.writeParcelable(this.A06, i);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        C51T.A0F(parcel, this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        EnumC32486FMe enumC32486FMe = this.A04;
        parcel.writeString(enumC32486FMe == null ? null : enumC32486FMe.name());
    }
}
