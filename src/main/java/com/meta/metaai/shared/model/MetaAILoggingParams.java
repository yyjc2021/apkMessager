package com.meta.metaai.shared.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC40066Izg;
import p000X.EnumC77263iL;

/* loaded from: classes8.dex */
public final class MetaAILoggingParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(80);
    public final EnumC40066Izg A00;
    public final EnumC77263iL A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;

    @NeverInline
    public MetaAILoggingParams(EnumC40066Izg enumC40066Izg, EnumC77263iL enumC77263iL, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        C18O.A1Q(str, 1, enumC40066Izg);
        this.A04 = str;
        this.A09 = str2;
        this.A02 = str3;
        this.A07 = str4;
        this.A06 = str5;
        this.A05 = str6;
        this.A01 = enumC77263iL;
        this.A03 = str7;
        this.A00 = enumC40066Izg;
        this.A0A = str8;
        this.A08 = str9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAILoggingParams) {
                MetaAILoggingParams metaAILoggingParams = (MetaAILoggingParams) obj;
                if (!C24750yX.areEqual(this.A04, metaAILoggingParams.A04) || !C24750yX.areEqual(this.A09, metaAILoggingParams.A09) || !C24750yX.areEqual(this.A02, metaAILoggingParams.A02) || !C24750yX.areEqual(this.A07, metaAILoggingParams.A07) || !C24750yX.areEqual(this.A06, metaAILoggingParams.A06) || !C24750yX.areEqual(this.A05, metaAILoggingParams.A05) || this.A01 != metaAILoggingParams.A01 || !C24750yX.areEqual(this.A03, metaAILoggingParams.A03) || this.A00 != metaAILoggingParams.A00 || !C24750yX.areEqual(this.A0A, metaAILoggingParams.A0A) || !C24750yX.areEqual(this.A08, metaAILoggingParams.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A00, (((((((((((((AbstractC93734aB.A03(this.A04) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A04(this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAILoggingParams(bottomSheetSessionId=");
        AbstractC36440HSv.A1O(sbA0k, this.A04);
        sbA0k.append(this.A09);
        sbA0k.append(", appSessionId=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(204));
        sbA0k.append(this.A07);
        sbA0k.append(", cameraEntrypoint=");
        sbA0k.append(this.A06);
        sbA0k.append(", cameraDestination=");
        sbA0k.append(this.A05);
        sbA0k.append(", lsThreadType=");
        sbA0k.append(this.A01);
        sbA0k.append(", botResponseId=");
        sbA0k.append(this.A03);
        sbA0k.append(", destinationName=");
        sbA0k.append(this.A00);
        sbA0k.append(", qplJoinId=");
        sbA0k.append(this.A0A);
        sbA0k.append(", intentPlatformEntrypoint=");
        return AbstractC22360AkL.A0t(this.A08, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A09);
        parcel.writeString(this.A02);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        EnumC77263iL enumC77263iL = this.A01;
        if (enumC77263iL == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC77263iL);
        }
        parcel.writeString(this.A03);
        C18N.A1D(parcel, this.A00);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A08);
    }
}
