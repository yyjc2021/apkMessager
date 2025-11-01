package com.meta.metaai.shared.feedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22351AkC;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class FeedbackSuggestionPreviewState implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(77);
    public final FeedbackMedia A00;
    public final Integer A01;
    public final String A02;

    public FeedbackSuggestionPreviewState(FeedbackMedia feedbackMedia, Integer num, String str) {
        this.A01 = num;
        this.A02 = str;
        this.A00 = feedbackMedia;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "IMAGE";
            case 2:
                return "VIDEO";
            default:
                return "TEXT";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackSuggestionPreviewState) {
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj;
                if (this.A01 != feedbackSuggestionPreviewState.A01 || !C24750yX.areEqual(this.A02, feedbackSuggestionPreviewState.A02) || !C24750yX.areEqual(this.A00, feedbackSuggestionPreviewState.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return (((C18Q.A03(num, A00(num)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FeedbackSuggestionPreviewState(previewType=");
        sbA0k.append(A00(this.A01));
        sbA0k.append(", previewText=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(207));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(A00(this.A01));
        parcel.writeString(this.A02);
        FeedbackMedia feedbackMedia = this.A00;
        if (feedbackMedia == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            feedbackMedia.writeToParcel(parcel, i);
        }
    }
}
