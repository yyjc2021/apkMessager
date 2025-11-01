package com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.subscriptions;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.threadview.model.inlineentity.intf.InlineEntity;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class AiBotSubscriptionsEntity extends C0JW implements InlineEntity {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(74);
    public String A00 = null;

    public AiBotSubscriptionsEntity() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof AiBotSubscriptionsEntity) && C24750yX.areEqual(this.A00, ((AiBotSubscriptionsEntity) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
