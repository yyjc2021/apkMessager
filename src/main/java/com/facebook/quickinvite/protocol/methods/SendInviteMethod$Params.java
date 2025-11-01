package com.facebook.quickinvite.protocol.methods;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C34914GhT;
import p000X.C44839L7x;

/* loaded from: classes7.dex */
public final class SendInviteMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(25);
    public final ImmutableMap A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public SendInviteMethod$Params(Parcel parcel) {
        String string = parcel.readString();
        if (!string.equals("MESSENGER")) {
            throw AnonymousClass001.A0L(string);
        }
        this.A01 = C0RG.A00;
        this.A05 = parcel.readString();
        this.A03 = parcel.readString();
        this.A04 = parcel.readString();
        this.A02 = parcel.readString();
        this.A00 = ImmutableMap.copyOf((Map) parcel.readHashMap(C34914GhT.class.getClassLoader()));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString("MESSENGER");
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeMap(this.A00);
    }
}
