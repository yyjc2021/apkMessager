package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class ThreadCustomization implements Parcelable {
    public static final ThreadCustomization A03 = new ThreadCustomization();
    public static final Parcelable.Creator CREATOR = new C61592qo(41);
    public final NicknamesMap A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public ThreadCustomization(Parcel parcel) {
        this.A02 = parcel.readString();
        this.A01 = parcel.readString();
        Parcelable parcelableA07 = C18O.A07(parcel, NicknamesMap.class);
        if (parcelableA07 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = (NicknamesMap) parcelableA07;
    }

    public ThreadCustomization(NicknamesMap nicknamesMap, String str, String str2) {
        this.A02 = str2;
        this.A01 = str;
        this.A00 = nicknamesMap;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                ThreadCustomization threadCustomization = (ThreadCustomization) obj;
                if (!C24750yX.areEqual(this.A02, threadCustomization.A02) || !C24750yX.areEqual(this.A01, threadCustomization.A01) || !C24750yX.areEqual(this.A00, threadCustomization.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.A02;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.A01;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        return (iHashCode * 31) + this.A00.hashCode();
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("emojilikeString", this.A02);
        stringHelper.add("avatarStickerInstructionKeyID", this.A01);
        stringHelper.add("nicknamesMap", this.A00);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }

    public ThreadCustomization() {
        this.A02 = null;
        this.A01 = null;
        this.A00 = new NicknamesMap();
    }
}
