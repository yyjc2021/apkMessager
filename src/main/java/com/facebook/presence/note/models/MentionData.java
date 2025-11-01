package com.facebook.presence.note.models;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC18180ln;
import p000X.AbstractC33497Fqa;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C0RU;
import p000X.C160107ev;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.C47R;

@Serializable
/* loaded from: classes4.dex */
public final class MentionData extends C0JW implements Parcelable {
    public final int A00;
    public final long A01;
    public final long A02;
    public final String A03;
    public final String A04;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C44839L7x(2);

    public final class Companion {
        public final C47R serializer() {
            return C160107ev.A00;
        }
    }

    public MentionData(String str, String str2, int i) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        this.A04 = str;
        this.A03 = str2;
        this.A00 = i;
        this.A01 = str2.length();
        Long lA0g = AbstractC18180ln.A0g(str);
        this.A02 = lA0g != null ? lA0g.longValue() : 0L;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MentionData) {
                MentionData mentionData = (MentionData) obj;
                if (!C24750yX.areEqual(this.A04, mentionData.A04) || !C24750yX.areEqual(this.A03, mentionData.A03) || this.A00 != mentionData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04)) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
    }

    public /* synthetic */ MentionData(String str, String str2, int i, int i2, long j, long j2) {
        if (7 != (i & 7)) {
            AbstractC33497Fqa.A00(C160107ev.A01, i, 7);
            throw C0RU.createAndThrow();
        }
        this.A04 = str;
        this.A03 = str2;
        this.A00 = i2;
        this.A01 = (i & 8) == 0 ? str2.length() : j;
        if ((i & 16) == 0) {
            this.A02 = AbstractC93754aD.A0A(AbstractC18180ln.A0g(str));
        } else {
            this.A02 = j2;
        }
    }
}
