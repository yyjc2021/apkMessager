package com.meta.metaai.imagine.video.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.ECE;

/* loaded from: classes8.dex */
public final class ImagineVideoGeneration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(58);
    public final long A00;
    public final long A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public ImagineVideoGeneration(Integer num, String str, String str2, String str3, String str4, String str5, String str6, long j, long j2) {
        C18O.A1O(str, 1, str5);
        this.A05 = str;
        this.A03 = str2;
        this.A07 = str3;
        this.A02 = num;
        this.A04 = str4;
        this.A08 = str5;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = str6;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "Failed";
            case 2:
                return "FailedIntegrity";
            case 3:
                return "Pending";
            case 4:
                return "Running";
            case 5:
                return "AwaitingEnqueue";
            case 6:
                return "FailedRateLimit";
            case 7:
                return "Unknown";
            default:
                return "Complete";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineVideoGeneration) {
                ImagineVideoGeneration imagineVideoGeneration = (ImagineVideoGeneration) obj;
                if (!C24750yX.areEqual(this.A05, imagineVideoGeneration.A05) || !C24750yX.areEqual(this.A03, imagineVideoGeneration.A03) || !C24750yX.areEqual(this.A07, imagineVideoGeneration.A07) || this.A02 != imagineVideoGeneration.A02 || !C24750yX.areEqual(this.A04, imagineVideoGeneration.A04) || !C24750yX.areEqual(this.A08, imagineVideoGeneration.A08) || this.A01 != imagineVideoGeneration.A01 || this.A00 != imagineVideoGeneration.A00 || !C24750yX.areEqual(this.A06, imagineVideoGeneration.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((AbstractC93734aB.A03(this.A05) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A07)) * 31;
        Integer num = this.A02;
        return AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A08, (AbstractC36440HSv.A0A(num, A00(num), iA03) + C18P.A05(this.A04)) * 31))) + AbstractC93734aB.A04(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineVideoGeneration(id=");
        sbA0k.append(this.A05);
        sbA0k.append(", conversationId=");
        sbA0k.append(this.A03);
        sbA0k.append(", sceneId=");
        sbA0k.append(this.A07);
        sbA0k.append(", status=");
        sbA0k.append(A00(this.A02));
        sbA0k.append(", generatedVideoUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", userPrompt=");
        sbA0k.append(this.A08);
        sbA0k.append(", estimatedCompletionTime=");
        sbA0k.append(this.A01);
        sbA0k.append(ECE.A00(227));
        sbA0k.append(this.A00);
        sbA0k.append(", localVideoUrl=");
        return AbstractC22360AkL.A0t(this.A06, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A07);
        parcel.writeString(A00(this.A02));
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A06);
    }
}
