package com.facebook.messaging.memories.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC56782gY;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public interface MemoriesTrayPogModel extends Parcelable {

    public final class Consent extends C0JW implements MemoriesTrayPogModel {
        public static final Parcelable.Creator CREATOR = EDQ.A00(8);
        public boolean A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Consent) && this.A00 == ((Consent) obj).A00);
        }

        public int hashCode() {
            return AbstractC56782gY.A02(this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeInt(this.A00 ? 1 : 0);
        }
    }

    public final class Memory extends C0JW implements MemoriesTrayPogModel {
        public static final Memory A01;
        public static final Parcelable.Creator CREATOR = EDQ.A00(9);
        public ImmutableList A00;

        static {
            ImmutableList immutableListA0c = C18N.A0c();
            Memory memory = new Memory();
            memory.A00 = immutableListA0c;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A01 = memory;
        }

        public Memory(ImmutableList immutableList) {
            this.A00 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Memory) && C24750yX.areEqual(this.A00, ((Memory) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeSerializable(this.A00);
        }
    }
}
