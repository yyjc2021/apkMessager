package com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.task;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.intf.InlineEntity;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class ContextualMessageInlineEntity extends C0JW implements InlineEntity {
    public static final Parcelable.Creator CREATOR = new C36455HTq(75);
    public final ContextualMessageEntity A00;

    public ContextualMessageInlineEntity(ContextualMessageEntity contextualMessageEntity) {
        C24750yX.A0G(contextualMessageEntity, 1);
        this.A00 = contextualMessageEntity;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ContextualMessageInlineEntity) && C24750yX.areEqual(this.A00, ((ContextualMessageInlineEntity) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
