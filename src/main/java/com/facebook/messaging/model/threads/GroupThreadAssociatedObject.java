package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC30393ELc;
import p000X.AbstractC30399ELi;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.EDQ;
import p000X.EnumC30397ELg;

/* loaded from: classes7.dex */
public final class GroupThreadAssociatedObject implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(39);
    public GroupThreadAssociatedFbGroup A00;
    public final long A01;
    public final String A02;

    public GroupThreadAssociatedObject(GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup, String str, long j) {
        this.A02 = str;
        this.A01 = j;
        EnumEntries enumEntries = EnumC30397ELg.A01;
        EnumC30397ELg enumC30397ELgA00 = AbstractC30393ELc.A00(str);
        AbstractC30399ELi abstractC30399ELi = AbstractC30399ELi.$redex_init_class;
        if (enumC30397ELgA00.ordinal() == 0) {
            if (groupThreadAssociatedFbGroup == null) {
                throw AnonymousClass001.A0O();
            }
            this.A00 = groupThreadAssociatedFbGroup;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                GroupThreadAssociatedObject groupThreadAssociatedObject = (GroupThreadAssociatedObject) obj;
                if (!C24750yX.areEqual(this.A02, groupThreadAssociatedObject.A02) || !C24750yX.areEqual(this.A00, groupThreadAssociatedObject.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A02, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        String str = this.A02;
        parcel.writeString(str);
        parcel.writeLong(this.A01);
        EnumEntries enumEntries = EnumC30397ELg.A01;
        EnumC30397ELg enumC30397ELgA00 = AbstractC30393ELc.A00(str);
        AbstractC30399ELi abstractC30399ELi = AbstractC30399ELi.$redex_init_class;
        if (enumC30397ELgA00.ordinal() == 0) {
            parcel.writeParcelable(this.A00, i);
        }
    }

    public GroupThreadAssociatedObject(Parcel parcel) {
        String string = parcel.readString();
        this.A02 = string;
        this.A01 = parcel.readLong();
        EnumEntries enumEntries = EnumC30397ELg.A01;
        EnumC30397ELg enumC30397ELgA00 = AbstractC30393ELc.A00(string);
        AbstractC30399ELi abstractC30399ELi = AbstractC30399ELi.$redex_init_class;
        if (enumC30397ELgA00.ordinal() == 0) {
            Parcelable parcelableA07 = C18O.A07(parcel, GroupThreadAssociatedFbGroup.class);
            if (parcelableA07 != null) {
                this.A00 = (GroupThreadAssociatedFbGroup) parcelableA07;
                return;
            }
            throw AnonymousClass001.A0O();
        }
    }
}
