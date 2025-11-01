package com.facebook.xapp.messaging.aibot.imagine;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class EditWithAiE2eeParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(27);
    public final EditWithAiE2eeAttachment A00;
    public final Long A01;

    public EditWithAiE2eeParams(EditWithAiE2eeAttachment editWithAiE2eeAttachment, Long l) {
        C24750yX.A0G(editWithAiE2eeAttachment, 2);
        this.A01 = l;
        this.A00 = editWithAiE2eeAttachment;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EditWithAiE2eeParams) {
                EditWithAiE2eeParams editWithAiE2eeParams = (EditWithAiE2eeParams) obj;
                if (!C24750yX.areEqual(this.A01, editWithAiE2eeParams.A01) || !C24750yX.areEqual(this.A00, editWithAiE2eeParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A00(this.A01) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        this.A00.writeToParcel(parcel, i);
    }
}
