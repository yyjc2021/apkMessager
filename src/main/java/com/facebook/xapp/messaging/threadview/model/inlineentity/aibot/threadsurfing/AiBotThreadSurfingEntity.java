package com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.threadsurfing;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.threadview.model.inlineentity.intf.InlineEntity;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class AiBotThreadSurfingEntity extends C0JW implements InlineEntity {
    public static final Parcelable.Creator CREATOR = new C36455HTq(76);
    public final String A00;
    public final List A01;

    public AiBotThreadSurfingEntity(String str, List list) {
        this.A00 = str;
        this.A01 = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiBotThreadSurfingEntity) {
                AiBotThreadSurfingEntity aiBotThreadSurfingEntity = (AiBotThreadSurfingEntity) obj;
                if (!C24750yX.areEqual(this.A00, aiBotThreadSurfingEntity.A00) || !C24750yX.areEqual(this.A01, aiBotThreadSurfingEntity.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        List list = this.A01;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, list);
        while (itA12.hasNext()) {
            parcel.writeSerializable((Serializable) itA12.next());
        }
    }

    public AiBotThreadSurfingEntity() {
        this(null, null);
    }
}
