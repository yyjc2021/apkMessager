package com.meta.metaai.imagine.feedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.InterfaceC30062E6z;

/* loaded from: classes8.dex */
public final class FeedbackBadResultParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(33);
    public final float A00;
    public final ImagineSource A01;
    public final ImagineGeneratedMedia A02;
    public final boolean A03;

    public FeedbackBadResultParams(ImagineSource imagineSource, ImagineGeneratedMedia imagineGeneratedMedia, float f, boolean z) {
        C18P.A1J(imagineGeneratedMedia, imagineSource);
        this.A02 = imagineGeneratedMedia;
        this.A00 = f;
        this.A01 = imagineSource;
        this.A03 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackBadResultParams) {
                FeedbackBadResultParams feedbackBadResultParams = (FeedbackBadResultParams) obj;
                if (!C24750yX.areEqual(this.A02, feedbackBadResultParams.A02) || Float.compare(this.A00, feedbackBadResultParams.A00) != 0 || this.A01 != feedbackBadResultParams.A01 || this.A03 != feedbackBadResultParams.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, C18N.A01(C18N.A06(this.A02), this.A00)), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FeedbackBadResultParams(media=");
        sbA0k.append(this.A02);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", source=");
        sbA0k.append(this.A01);
        sbA0k.append(", isDarkModeForced=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeFloat(this.A00);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
