package com.meta.metaai.imagine.edit.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39955Ixc;
import p000X.EnumC77263iL;
import p000X.InterfaceC30062E6z;

/* loaded from: classes8.dex */
public final class ImagineEditCanvasParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(32);
    public final EnumC77263iL A00;
    public final EnumC39955Ixc A01;
    public final EditCanvasMediaParams A02;
    public final ImagineSource A03;
    public final MetaAILoggingParams A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public ImagineEditCanvasParams(EnumC77263iL enumC77263iL, EnumC39955Ixc enumC39955Ixc, EditCanvasMediaParams editCanvasMediaParams, ImagineSource imagineSource, MetaAILoggingParams metaAILoggingParams, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        AbstractC93764aE.A0k(1, imagineSource, str2, str3);
        AbstractC22360AkL.A1Q(metaAILoggingParams, editCanvasMediaParams);
        C24750yX.A0G(enumC39955Ixc, 19);
        this.A03 = imagineSource;
        this.A09 = str;
        this.A06 = str2;
        this.A0A = str3;
        this.A05 = str4;
        this.A00 = enumC77263iL;
        this.A04 = metaAILoggingParams;
        this.A02 = editCanvasMediaParams;
        this.A0B = str5;
        this.A0H = z;
        this.A0I = z2;
        this.A0E = z3;
        this.A0C = z4;
        this.A07 = str6;
        this.A0G = z5;
        this.A08 = str7;
        this.A0J = z6;
        this.A0D = z7;
        this.A01 = enumC39955Ixc;
        this.A0F = z8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineEditCanvasParams) {
                ImagineEditCanvasParams imagineEditCanvasParams = (ImagineEditCanvasParams) obj;
                if (this.A03 != imagineEditCanvasParams.A03 || !C24750yX.areEqual(this.A09, imagineEditCanvasParams.A09) || !C24750yX.areEqual(this.A06, imagineEditCanvasParams.A06) || !C24750yX.areEqual(this.A0A, imagineEditCanvasParams.A0A) || !C24750yX.areEqual(this.A05, imagineEditCanvasParams.A05) || this.A00 != imagineEditCanvasParams.A00 || !C24750yX.areEqual(this.A04, imagineEditCanvasParams.A04) || !C24750yX.areEqual(this.A02, imagineEditCanvasParams.A02) || !C24750yX.areEqual(this.A0B, imagineEditCanvasParams.A0B) || this.A0H != imagineEditCanvasParams.A0H || this.A0I != imagineEditCanvasParams.A0I || this.A0E != imagineEditCanvasParams.A0E || this.A0C != imagineEditCanvasParams.A0C || !C24750yX.areEqual(this.A07, imagineEditCanvasParams.A07) || this.A0G != imagineEditCanvasParams.A0G || !C24750yX.areEqual(this.A08, imagineEditCanvasParams.A08) || this.A0J != imagineEditCanvasParams.A0J || this.A0D != imagineEditCanvasParams.A0D || this.A01 != imagineEditCanvasParams.A01 || this.A0F != imagineEditCanvasParams.A0F) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A04, (((AnonymousClass001.A04(this.A0A, AnonymousClass001.A04(this.A06, (C18N.A06(this.A03) + C18P.A05(this.A09)) * 31)) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A00)) * 31)) + C18P.A05(this.A0B)) * 31, this.A0H), this.A0I), this.A0E), this.A0C) + C18P.A05(this.A07)) * 31, this.A0G) + AbstractC93734aB.A04(this.A08)) * 31, this.A0J), this.A0D)), this.A0F);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineEditCanvasParams(source=");
        sbA0k.append(this.A03);
        sbA0k.append(", sourceStringOverride=");
        AbstractC36440HSv.A1Q(sbA0k, this.A09);
        AbstractC36440HSv.A1O(sbA0k, this.A06);
        sbA0k.append(this.A0A);
        sbA0k.append(", appSessionId=");
        sbA0k.append(this.A05);
        sbA0k.append(", lsThreadType=");
        sbA0k.append(this.A00);
        sbA0k.append(", loggingParams=");
        sbA0k.append(this.A04);
        sbA0k.append(", editCanvasMediaParams=");
        sbA0k.append(this.A02);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", persistSession=");
        sbA0k.append(this.A0H);
        sbA0k.append(", restoreSession=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isLaunchedFromCanvasFlow=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isAnimateEnabled=");
        sbA0k.append(this.A0C);
        sbA0k.append(", editPrompt=");
        sbA0k.append(this.A07);
        sbA0k.append(", launchWithinContainer=");
        sbA0k.append(this.A0G);
        sbA0k.append(", promptId=");
        sbA0k.append(this.A08);
        sbA0k.append(", shouldEditInPlace=");
        sbA0k.append(this.A0J);
        sbA0k.append(", isImageToVideoExperience=");
        sbA0k.append(this.A0D);
        sbA0k.append(", darkModeConfig=");
        sbA0k.append(this.A01);
        sbA0k.append(", keepBottomSheetOpenOnSuccess=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0F);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A09);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A05);
        EnumC77263iL enumC77263iL = this.A00;
        if (enumC77263iL == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC77263iL);
        }
        parcel.writeParcelable(this.A04, i);
        this.A02.writeToParcel(parcel, i);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        C18N.A1D(parcel, this.A01);
        parcel.writeInt(this.A0F ? 1 : 0);
    }
}
