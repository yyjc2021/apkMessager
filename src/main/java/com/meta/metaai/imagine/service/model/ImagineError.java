package com.meta.metaai.imagine.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.ECE;
import p000X.HT4;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class ImagineError implements Parcelable {

    public final class Cancelled extends ImagineError {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(48);
        public String A00 = null;

        public Cancelled() {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
        }
    }

    public final class GraphQLFailure extends ImagineError {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(49);
        public Throwable A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeSerializable(this.A00);
        }
    }

    public final class IgnoreMEmu extends ImagineError {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(50);
        public String A00 = null;
        public boolean A01 = false;

        public IgnoreMEmu() {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
            parcel.writeInt(this.A01 ? 1 : 0);
        }
    }

    public static NoMEmuProfile A00(Object obj) {
        return new NoMEmuProfile(((HT4) obj).A0p());
    }

    public String A01() {
        if (this instanceof Unknown) {
            return ((Unknown) this).A00;
        }
        if (this instanceof NoMEmuProfile) {
            return ((NoMEmuProfile) this).A00;
        }
        if (this instanceof InvalidResponse) {
            return ((InvalidResponse) this).A00;
        }
        if (this instanceof IgnoreMEmu) {
            return ((IgnoreMEmu) this).A00;
        }
        if (!(this instanceof GraphQLFailure)) {
            return ((Cancelled) this).A00;
        }
        Throwable th = ((GraphQLFailure) this).A00;
        if (th != null) {
            return th.getMessage();
        }
        return null;
    }

    public String A02() {
        return this instanceof Unknown ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : this instanceof NoMEmuProfile ? "NO_MEMU_PROFILE" : this instanceof InvalidResponse ? ECE.A00(318) : this instanceof IgnoreMEmu ? "IGNORE_FOR_MEMU" : this instanceof GraphQLFailure ? "GRAPHQL_FAILURE" : "CANCELLED";
    }

    public final class InvalidResponse extends ImagineError {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(51);
        public final String A00;

        public InvalidResponse(String str) {
            this.A00 = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
        }

        public InvalidResponse() {
            this(null);
        }
    }

    public final class NoMEmuProfile extends ImagineError {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(52);
        public String A00;

        public NoMEmuProfile(String str) {
            this.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
        }

        public NoMEmuProfile() {
            this.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
    }

    public final class Unknown extends ImagineError {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(53);
        public final String A00;
        public final boolean A01;

        public Unknown(String str, boolean z) {
            this.A00 = str;
            this.A01 = z;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
            parcel.writeInt(this.A01 ? 1 : 0);
        }

        public Unknown() {
            this(null, false);
        }
    }
}
