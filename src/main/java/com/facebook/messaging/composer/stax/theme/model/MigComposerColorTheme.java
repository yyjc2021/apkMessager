package com.facebook.messaging.composer.stax.theme.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC93744aC;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes4.dex */
public final class MigComposerColorTheme implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(20);
    public final int A00;
    public final int A01;
    public final int A02;
    public final MigColorScheme A03;
    public final Integer A04;

    public MigComposerColorTheme(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A04 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
        this.A03 = (MigColorScheme) parcel.readParcelable(classLoaderA0Q);
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A02 = parcel.readInt();
    }

    public MigComposerColorTheme(MigColorScheme migColorScheme, Integer num, int i, int i2, int i3) {
        this.A04 = num;
        if (migColorScheme == null) {
            C2N6.A07(migColorScheme, "colorScheme");
            throw C0RU.createAndThrow();
        }
        this.A03 = migColorScheme;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MigComposerColorTheme) {
                MigComposerColorTheme migComposerColorTheme = (MigComposerColorTheme) obj;
                if (!C24750yX.areEqual(this.A04, migComposerColorTheme.A04) || !C24750yX.areEqual(this.A03, migComposerColorTheme.A03) || this.A00 != migComposerColorTheme.A00 || this.A01 != migComposerColorTheme.A01 || this.A02 != migComposerColorTheme.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C2N6.A04(this.A03, C2N6.A03(this.A04)) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        Integer num = this.A04;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
    }
}
