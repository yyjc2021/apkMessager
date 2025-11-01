package com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.getinfo;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.threadview.model.inlineentity.intf.InlineEntity;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.PhD;
import p000X.PhH;

/* loaded from: classes6.dex */
public final class AiBotGetInfoEntity extends C0JW implements InlineEntity {
    public static final Parcelable.Creator CREATOR = new C36455HTq(73);
    public PhH A00;
    public PhD A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiBotGetInfoEntity) {
                AiBotGetInfoEntity aiBotGetInfoEntity = (AiBotGetInfoEntity) obj;
                if (!C24750yX.areEqual(this.A05, aiBotGetInfoEntity.A05) || !C24750yX.areEqual(this.A06, aiBotGetInfoEntity.A06) || !C24750yX.areEqual(this.A03, aiBotGetInfoEntity.A03) || !C24750yX.areEqual(this.A04, aiBotGetInfoEntity.A04) || !C24750yX.areEqual(this.A02, aiBotGetInfoEntity.A02) || this.A01 != aiBotGetInfoEntity.A01 || this.A00 != aiBotGetInfoEntity.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((AbstractC93734aB.A03(this.A05) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        C18P.A0y(parcel, this.A02);
        PhD phD = this.A01;
        if (phD == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, phD);
        }
        PhH phH = this.A00;
        if (phH == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, phH);
        }
    }
}
