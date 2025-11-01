package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class MontageViewerContent extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C4M6(12);
    public final MontageBirthdayBucketPreview A00;
    public final MontageBucketPreview A01;
    public final MontageNoteBucketPreview A02;
    public final MontageSelfPogIGCrossPostBucketPreview A03;

    public MontageViewerContent(MontageBirthdayBucketPreview montageBirthdayBucketPreview, MontageBucketPreview montageBucketPreview, MontageNoteBucketPreview montageNoteBucketPreview, MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview) {
        this.A01 = montageBucketPreview;
        this.A02 = montageNoteBucketPreview;
        this.A00 = montageBirthdayBucketPreview;
        this.A03 = montageSelfPogIGCrossPostBucketPreview;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageViewerContent) {
                MontageViewerContent montageViewerContent = (MontageViewerContent) obj;
                if (!C24750yX.areEqual(this.A01, montageViewerContent.A01) || !C24750yX.areEqual(this.A02, montageViewerContent.A02) || !C24750yX.areEqual(this.A00, montageViewerContent.A00) || !C24750yX.areEqual(this.A03, montageViewerContent.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = ((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31;
        MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = this.A03;
        return iA00 + (montageSelfPogIGCrossPostBucketPreview != null ? montageSelfPogIGCrossPostBucketPreview.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        MontageBucketPreview montageBucketPreview = this.A01;
        if (montageBucketPreview == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageBucketPreview.writeToParcel(parcel, i);
        }
        MontageNoteBucketPreview montageNoteBucketPreview = this.A02;
        if (montageNoteBucketPreview == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageNoteBucketPreview.writeToParcel(parcel, i);
        }
        MontageBirthdayBucketPreview montageBirthdayBucketPreview = this.A00;
        if (montageBirthdayBucketPreview == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageBirthdayBucketPreview.writeToParcel(parcel, i);
        }
        MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = this.A03;
        if (montageSelfPogIGCrossPostBucketPreview == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageSelfPogIGCrossPostBucketPreview.writeToParcel(parcel, i);
        }
    }
}
