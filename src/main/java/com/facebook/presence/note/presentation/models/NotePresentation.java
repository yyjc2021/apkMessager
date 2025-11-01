package com.facebook.presence.note.presentation.models;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class NotePresentation extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C4M6(20);
    public final NoteBubbleStyle A00;
    public final NotePresentationDecoration A01;
    public final NotePresentationDecoration A02;
    public final NoteUserProfileStyle A03;

    @NeverInline
    public NotePresentation(NoteBubbleStyle noteBubbleStyle, NotePresentationDecoration notePresentationDecoration, NotePresentationDecoration notePresentationDecoration2, NoteUserProfileStyle noteUserProfileStyle) {
        C24750yX.A0G(noteBubbleStyle, 1);
        this.A00 = noteBubbleStyle;
        this.A01 = notePresentationDecoration;
        this.A02 = notePresentationDecoration2;
        this.A03 = noteUserProfileStyle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePresentation) {
                NotePresentation notePresentation = (NotePresentation) obj;
                if (!C24750yX.areEqual(this.A00, notePresentation.A00) || !C24750yX.areEqual(this.A01, notePresentation.A01) || !C24750yX.areEqual(this.A02, notePresentation.A02) || !C24750yX.areEqual(this.A03, notePresentation.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((((this.A00.hashCode() * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31;
        NoteUserProfileStyle noteUserProfileStyle = this.A03;
        return iHashCode + (noteUserProfileStyle != null ? noteUserProfileStyle.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
        NotePresentationDecoration notePresentationDecoration = this.A01;
        if (notePresentationDecoration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            notePresentationDecoration.writeToParcel(parcel, i);
        }
        NotePresentationDecoration notePresentationDecoration2 = this.A02;
        if (notePresentationDecoration2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            notePresentationDecoration2.writeToParcel(parcel, i);
        }
        NoteUserProfileStyle noteUserProfileStyle = this.A03;
        if (noteUserProfileStyle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            noteUserProfileStyle.writeToParcel(parcel, i);
        }
    }
}
