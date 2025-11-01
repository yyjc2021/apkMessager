package com.meta.metaai.messaging.contextualtask.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.C42123Jvq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class Task implements Parcelable {
    public String A00;

    public final class AnalyzeMessages extends Task {
        public static final AnalyzeMessages A00 = new AnalyzeMessages();
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(70);

        public AnalyzeMessages() {
            this.A00 = "Analyze Messages";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class MetaAI extends Task {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(71);
        public String A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof MetaAI) && C24750yX.areEqual(this.A00, ((MetaAI) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return AbstractC93764aE.A0b("MetaAI(prompt=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
        }
    }
}
