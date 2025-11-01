package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes6.dex */
public final class NotePrompt extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(96);
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final NotePromptResponse A04;
    public final NotePromptResponse A05;
    public final User A06;
    public final Double A07;
    public final String A08;
    public final List A09;
    public final boolean A0A;

    public NotePrompt(NotePromptResponse notePromptResponse, NotePromptResponse notePromptResponse2, User user, Double d, String str, List list, int i, long j, long j2, long j3, boolean z) {
        C24750yX.A0J(user, str);
        this.A03 = j;
        this.A06 = user;
        this.A08 = str;
        this.A01 = j2;
        this.A02 = j3;
        this.A00 = i;
        this.A04 = notePromptResponse;
        this.A05 = notePromptResponse2;
        this.A09 = list;
        this.A0A = z;
        this.A07 = d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePrompt) {
                NotePrompt notePrompt = (NotePrompt) obj;
                if (this.A03 != notePrompt.A03 || !C24750yX.areEqual(this.A06, notePrompt.A06) || !C24750yX.areEqual(this.A08, notePrompt.A08) || this.A01 != notePrompt.A01 || this.A02 != notePrompt.A02 || this.A00 != notePrompt.A00 || !C24750yX.areEqual(this.A04, notePrompt.A04) || !C24750yX.areEqual(this.A05, notePrompt.A05) || !C24750yX.areEqual(this.A09, notePrompt.A09) || this.A0A != notePrompt.A0A || !C24750yX.areEqual(this.A07, notePrompt.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((((((((AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A08, AnonymousClass002.A03(this.A06, AnonymousClass002.A00(this.A03))))) + this.A00) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A09)) * 31, this.A0A) + AbstractC93734aB.A02(this.A07);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A03);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A08);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
        NotePromptResponse notePromptResponse = this.A04;
        if (notePromptResponse == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            notePromptResponse.writeToParcel(parcel, i);
        }
        NotePromptResponse notePromptResponse2 = this.A05;
        if (notePromptResponse2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            notePromptResponse2.writeToParcel(parcel, i);
        }
        List list = this.A09;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA12 = AbstractC22359AkK.A12(parcel, list);
            while (itA12.hasNext()) {
                ((NotePromptResponse) itA12.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A0A ? 1 : 0);
        Double d = this.A07;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
    }
}
