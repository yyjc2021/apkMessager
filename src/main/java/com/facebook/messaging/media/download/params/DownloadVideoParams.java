package com.facebook.messaging.media.download.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.attachments.VideoAttachmentData;
import p000X.AbstractC209789yZ;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes5.dex */
public final class DownloadVideoParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(85);
    public VideoAttachmentData A00;
    public Integer A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DownloadVideoParams) {
                DownloadVideoParams downloadVideoParams = (DownloadVideoParams) obj;
                if (!C24750yX.areEqual(this.A00, downloadVideoParams.A00) || this.A01 != downloadVideoParams.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AnonymousClass001.A00(this.A00) * 31;
        Integer num = this.A01;
        return iA00 + (num != null ? C18Q.A03(num, AbstractC209789yZ.A01(num)) : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        Integer num = this.A01;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(AbstractC209789yZ.A01(num));
        }
    }
}
