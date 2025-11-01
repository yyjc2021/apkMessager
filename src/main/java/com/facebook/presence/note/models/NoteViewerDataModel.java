package com.facebook.presence.note.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import p000X.AbstractC56782gY;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.EnumC131656Hr;
import p000X.EnumC51172Oe;
import p000X.EnumC56827SXp;

/* loaded from: classes6.dex */
public final class NoteViewerDataModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(3);
    public final int A00;
    public final EnumC131656Hr A01;
    public final EnumC56827SXp A02;
    public final NavigationTrigger A03;
    public final EnumC51172Oe A04;
    public final boolean A05;

    public NoteViewerDataModel(EnumC131656Hr enumC131656Hr, EnumC56827SXp enumC56827SXp, NavigationTrigger navigationTrigger, EnumC51172Oe enumC51172Oe, int i, boolean z) {
        AbstractC93764aE.A0k(1, enumC131656Hr, enumC51172Oe, navigationTrigger);
        this.A01 = enumC131656Hr;
        this.A02 = enumC56827SXp;
        this.A04 = enumC51172Oe;
        this.A03 = navigationTrigger;
        this.A05 = z;
        this.A00 = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NoteViewerDataModel) {
                NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) obj;
                if (this.A01 != noteViewerDataModel.A01 || this.A02 != noteViewerDataModel.A02 || this.A04 != noteViewerDataModel.A04 || !C24750yX.areEqual(this.A03, noteViewerDataModel.A03) || this.A05 != noteViewerDataModel.A05 || this.A00 != noteViewerDataModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, (C18N.A06(this.A01) + AnonymousClass001.A00(this.A02)) * 31)), this.A05) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A01);
        EnumC56827SXp enumC56827SXp = this.A02;
        if (enumC56827SXp == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC56827SXp);
        }
        C18N.A1D(parcel, this.A04);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A00);
    }
}
