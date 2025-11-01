package com.meta.flytrap.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.C47R;
import p000X.C50255OIr;
import p000X.MNG;

@Serializable
/* loaded from: classes9.dex */
public final class BugReportAttachmentResult$Success extends MNG implements Parcelable {
    public BugReportAttachment A00;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C42123Jvq(12);

    public final class Companion {
        public final C47R serializer() {
            return C50255OIr.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BugReportAttachmentResult$Success) && C24750yX.areEqual(this.A00, ((BugReportAttachmentResult$Success) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(attachment=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
    }
}
