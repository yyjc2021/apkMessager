package com.facebook.presence.note.music.lyrics;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36165HHe;
import p000X.C44839L7x;
import p000X.C47R;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes7.dex */
public final class LyricsEntry extends C0JW implements Parcelable {
    public long A00;
    public long A01;
    public String A02;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C44839L7x(5);

    public final class Companion {
        public final C47R serializer() {
            return C36165HHe.A00;
        }
    }

    public LyricsEntry(long j, long j2, String str) {
        C24750yX.A0G(str, 3);
        this.A01 = j;
        this.A00 = j2;
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LyricsEntry) {
                LyricsEntry lyricsEntry = (LyricsEntry) obj;
                if (this.A01 != lyricsEntry.A01 || this.A00 != lyricsEntry.A00 || !C24750yX.areEqual(this.A02, lyricsEntry.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        return AbstractC93734aB.A05(this.A02, AnonymousClass002.A01(this.A00, ((int) (j ^ (j >>> 32))) * 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A02);
    }
}
