package com.meta.metaai.aistudio.home.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39808IvF;
import p000X.EnumC39809IvG;
import p000X.InterfaceC30062E6z;

/* loaded from: classes8.dex */
public final class AiStudioHomeParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(21);
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final EnumC39808IvF A04;
    public final EnumC39809IvG A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    public AiStudioHomeParams(EnumC39808IvF enumC39808IvF, EnumC39809IvG enumC39809IvG, String str, float f, int i, int i2, int i3, boolean z, boolean z2) {
        C18O.A1N(enumC39809IvG, 1, enumC39808IvF);
        this.A05 = enumC39809IvG;
        this.A06 = str;
        this.A07 = z;
        this.A08 = z2;
        this.A04 = enumC39808IvF;
        this.A00 = f;
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiStudioHomeParams) {
                AiStudioHomeParams aiStudioHomeParams = (AiStudioHomeParams) obj;
                if (this.A05 != aiStudioHomeParams.A05 || !C24750yX.areEqual(this.A06, aiStudioHomeParams.A06) || this.A07 != aiStudioHomeParams.A07 || this.A08 != aiStudioHomeParams.A08 || this.A04 != aiStudioHomeParams.A04 || Float.compare(this.A00, aiStudioHomeParams.A00) != 0 || this.A01 != aiStudioHomeParams.A01 || this.A03 != aiStudioHomeParams.A03 || this.A02 != aiStudioHomeParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((C18N.A01(AnonymousClass002.A03(this.A04, AbstractC56782gY.A01(AbstractC56782gY.A01((C18N.A06(this.A05) + C18P.A05(this.A06)) * 31, this.A07), this.A08)), this.A00) + this.A01) * 31) + this.A03) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiStudioHomeParams(source=");
        sbA0k.append(this.A05);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A06);
        sbA0k.append(", forceDarkMode=");
        sbA0k.append(this.A07);
        sbA0k.append(", showHeader=");
        sbA0k.append(this.A08);
        sbA0k.append(", homeLayout=");
        sbA0k.append(this.A04);
        sbA0k.append(", profileAspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", bottomPaddingDp=");
        sbA0k.append(this.A01);
        sbA0k.append(", topPaddingDp=");
        sbA0k.append(this.A03);
        sbA0k.append(", featuredFetchCount=");
        return AbstractC36440HSv.A0h(sbA0k, this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A05);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18N.A1D(parcel, this.A04);
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A02);
    }
}
