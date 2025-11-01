package com.meta.metaai.imagine.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public abstract class EditSuggestionResponse implements Parcelable {

    public final class Failure extends EditSuggestionResponse {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(45);
        public ImagineError A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Failure) && C24750yX.areEqual(this.A00, ((Failure) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return AnonymousClass001.A0a(this.A00, AbstractC36440HSv.A0j());
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeParcelable(this.A00, i);
        }
    }

    public final class Loading extends EditSuggestionResponse {
        public static final Loading A00 = new Loading();
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(46);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public int hashCode() {
            return -1732074568;
        }

        public String toString() {
            return "Loading";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class Success extends EditSuggestionResponse {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(47);
        public String A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Success) && C24750yX.areEqual(this.A00, ((Success) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return AbstractC93764aE.A0b("Success(suggestionPrompt=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
        }
    }
}
