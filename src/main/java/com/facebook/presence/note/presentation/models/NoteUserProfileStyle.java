package com.facebook.presence.note.presentation.models;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class NoteUserProfileStyle extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C4M6(21);
    public final List A00;

    @NeverInline
    public NoteUserProfileStyle(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof NoteUserProfileStyle) && C24750yX.areEqual(this.A00, ((NoteUserProfileStyle) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        List list = this.A00;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            parcel.writeInt(AnonymousClass001.A01(it.next()));
        }
    }
}
