package com.meta.flytrap.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.C47R;
import p000X.C50254OIq;
import p000X.MNG;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes9.dex */
public final class BugReportAttachmentResult$Skipped extends MNG implements Parcelable {
    public BugReportAttachmentMediaSource A00;
    public BugReportAttachmentMediaType A01;
    public String A02;
    public String A03;
    public String A04;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C42123Jvq(11);
    public static final C47R[] A05 = AbstractC44815L6u.A1a();

    public final class Companion {
        public final C47R serializer() {
            return C50254OIq.A00;
        }
    }

    public BugReportAttachmentResult$Skipped(BugReportAttachmentMediaSource bugReportAttachmentMediaSource, BugReportAttachmentMediaType bugReportAttachmentMediaType, String str, String str2, String str3) {
        AbstractC93764aE.A0k(2, str2, bugReportAttachmentMediaType, bugReportAttachmentMediaSource);
        C24750yX.A0G(str3, 5);
        this.A02 = str;
        this.A03 = str2;
        this.A01 = bugReportAttachmentMediaType;
        this.A00 = bugReportAttachmentMediaSource;
        this.A04 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BugReportAttachmentResult$Skipped) {
                BugReportAttachmentResult$Skipped bugReportAttachmentResult$Skipped = (BugReportAttachmentResult$Skipped) obj;
                if (!C24750yX.areEqual(this.A02, bugReportAttachmentResult$Skipped.A02) || !C24750yX.areEqual(this.A03, bugReportAttachmentResult$Skipped.A03) || this.A01 != bugReportAttachmentResult$Skipped.A01 || this.A00 != bugReportAttachmentResult$Skipped.A00 || !C24750yX.areEqual(this.A04, bugReportAttachmentResult$Skipped.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A04, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A03, C18P.A05(this.A02) * 31))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Skipped(fileName=");
        sbA0k.append(this.A02);
        sbA0k.append(", generatorName=");
        sbA0k.append(this.A03);
        sbA0k.append(", mediaType=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaSource=");
        sbA0k.append(this.A00);
        sbA0k.append(", skipReason=");
        return AbstractC22360AkL.A0t(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        C18N.A1D(parcel, this.A01);
        this.A00.writeToParcel(parcel, i);
        parcel.writeString(this.A04);
    }
}
