package com.meta.metaai.shared.feedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class FeedbackMedia implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(76);
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public static String A00(Integer num) {
        return 1 - num.intValue() != 0 ? "PORTRAIT" : "SQUARE";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackMedia) {
                FeedbackMedia feedbackMedia = (FeedbackMedia) obj;
                if (!C24750yX.areEqual(this.A02, feedbackMedia.A02) || !C24750yX.areEqual(this.A01, feedbackMedia.A01) || !C24750yX.areEqual(this.A03, feedbackMedia.A03) || !C24750yX.areEqual(this.A04, feedbackMedia.A04) || this.A00 != feedbackMedia.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31;
        Integer num = this.A00;
        return iA04 + (num != null ? C18Q.A03(num, A00(num)) : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FeedbackMedia(mediaUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", mediaId=");
        AbstractC36440HSv.A1M(sbA0k, this.A01);
        AbstractC36440HSv.A1N(sbA0k, this.A03);
        sbA0k.append(this.A04);
        sbA0k.append(", aspectRatio=");
        Integer num = this.A00;
        return AbstractC22360AkL.A0t(num != null ? A00(num) : StrictModeDI.empty, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A00(num));
        }
    }
}
