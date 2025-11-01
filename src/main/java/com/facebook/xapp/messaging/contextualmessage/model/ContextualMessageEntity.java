package com.facebook.xapp.messaging.contextualmessage.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes4.dex */
public final class ContextualMessageEntity extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(43);
    public final Integer A00;
    public final Date A01;
    public final C03R A02;

    public ContextualMessageEntity(Integer num, Date date, C03R c03r) {
        C18P.A1I(c03r, num);
        this.A02 = c03r;
        this.A00 = num;
        this.A01 = date;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ContextualMessageEntity) {
                ContextualMessageEntity contextualMessageEntity = (ContextualMessageEntity) obj;
                if (!C24750yX.areEqual(this.A02, contextualMessageEntity.A02) || this.A00 != contextualMessageEntity.A00 || !C24750yX.areEqual(this.A01, contextualMessageEntity.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA06 = C18N.A06(this.A02);
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "LOCATION";
                break;
            case 2:
                str = "PHONENUMBER";
                break;
            default:
                str = "DATETIME";
                break;
        }
        return AbstractC93754aD.A05(str, iIntValue, iA06) + AnonymousClass001.A00(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A02);
        switch (this.A00.intValue()) {
            case 1:
                str = "LOCATION";
                break;
            case 2:
                str = "PHONENUMBER";
                break;
            default:
                str = "DATETIME";
                break;
        }
        parcel.writeString(str);
        parcel.writeSerializable(this.A01);
    }
}
