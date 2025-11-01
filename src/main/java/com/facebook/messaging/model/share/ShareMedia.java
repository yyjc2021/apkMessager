package com.facebook.messaging.model.share;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.MoreObjects;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ShareMedia implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(35);
    public Type A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes5.dex */
    public final class Type implements Parcelable {
        public static final /* synthetic */ EnumEntries A00;
        public static final /* synthetic */ Type[] A01;
        public static final Type A02;
        public static final Type A03;
        public static final Type A04;
        public static final Type A05;
        public static final Parcelable.Creator CREATOR;

        static {
            Type type = new Type("PHOTO", 0);
            A03 = type;
            Type type2 = new Type("VIDEO", 1);
            A05 = type2;
            Type type3 = new Type("LINK", 2);
            A02 = type3;
            Type type4 = new Type(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3);
            A04 = type4;
            Type[] typeArr = {type, type2, type3, type4};
            A01 = typeArr;
            A00 = AbstractC269016z.A00(typeArr);
            CREATOR = new C186178pZ(34);
        }

        public Type(String str, int i) {
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) A01.clone();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeInt(ordinal());
        }
    }

    public ShareMedia(Type type, String str, String str2, String str3, String str4) {
        if (type == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = str;
        this.A00 = type;
        this.A03 = str3;
        this.A02 = str2;
        this.A04 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(ShareMedia.class);
        stringHelper.add("href", this.A01);
        stringHelper.add("type", String.valueOf(this.A00));
        stringHelper.add("src", this.A03);
        stringHelper.add("playableSrc", this.A02);
        stringHelper.add("watchEligibleSrc", this.A04);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
    }
}
