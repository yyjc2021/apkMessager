package com.meta.metaai.imagine.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC41138Jcn;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39908Iwr;
import p000X.EnumC77263iL;
import p000X.InterfaceC30062E6z;

/* loaded from: classes8.dex */
public final class ImagineEditParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(36);
    public final EnumC77263iL A00;
    public final ImageAspectRatio A01;
    public final ImagineFeature A02;
    public final ImagineSource A03;
    public final MediaEditParams A04;
    public final PopoverParams A05;
    public final PromptParams A06;
    public final MetaAILoggingParams A07;
    public final EnumC39908Iwr A08;
    public final Integer A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public ImagineEditParams(EnumC77263iL enumC77263iL, ImageAspectRatio imageAspectRatio, ImagineFeature imagineFeature, ImagineSource imagineSource, MediaEditParams mediaEditParams, PopoverParams popoverParams, PromptParams promptParams, MetaAILoggingParams metaAILoggingParams, EnumC39908Iwr enumC39908Iwr, Integer num, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        AbstractC22361AkM.A0y(1, imagineSource, imageAspectRatio, imagineFeature);
        C24750yX.A0G(str4, 14);
        C24750yX.A0G(metaAILoggingParams, 16);
        this.A03 = imagineSource;
        this.A04 = mediaEditParams;
        this.A0C = str;
        this.A01 = imageAspectRatio;
        this.A02 = imagineFeature;
        this.A06 = promptParams;
        this.A05 = popoverParams;
        this.A0E = z;
        this.A0G = z2;
        this.A0J = z3;
        this.A0K = z4;
        this.A0A = str2;
        this.A0D = str3;
        this.A0B = str4;
        this.A00 = enumC77263iL;
        this.A07 = metaAILoggingParams;
        this.A09 = num;
        this.A0F = z5;
        this.A0I = z6;
        this.A08 = enumC39908Iwr;
        this.A0H = z7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineEditParams) {
                ImagineEditParams imagineEditParams = (ImagineEditParams) obj;
                if (this.A03 != imagineEditParams.A03 || !C24750yX.areEqual(this.A04, imagineEditParams.A04) || !C24750yX.areEqual(this.A0C, imagineEditParams.A0C) || this.A01 != imagineEditParams.A01 || this.A02 != imagineEditParams.A02 || !C24750yX.areEqual(this.A06, imagineEditParams.A06) || !C24750yX.areEqual(this.A05, imagineEditParams.A05) || this.A0E != imagineEditParams.A0E || this.A0G != imagineEditParams.A0G || this.A0J != imagineEditParams.A0J || this.A0K != imagineEditParams.A0K || !C24750yX.areEqual(this.A0A, imagineEditParams.A0A) || !C24750yX.areEqual(this.A0D, imagineEditParams.A0D) || !C24750yX.areEqual(this.A0B, imagineEditParams.A0B) || this.A00 != imagineEditParams.A00 || !C24750yX.areEqual(this.A07, imagineEditParams.A07) || this.A09 != imagineEditParams.A09 || this.A0F != imagineEditParams.A0F || this.A0I != imagineEditParams.A0I || this.A08 != imagineEditParams.A08 || this.A0H != imagineEditParams.A0H) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A07, (AnonymousClass001.A04(this.A0B, (((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, (((C18N.A06(this.A03) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A0C)) * 31)) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31, this.A0E), this.A0G), this.A0J), this.A0K) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A00)) * 31);
        Integer num = this.A09;
        return AbstractC93734aB.A00((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC36440HSv.A0A(num, AbstractC41138Jcn.A01(num), iA03), this.A0F), this.A0I) + AbstractC93734aB.A02(this.A08)) * 31, this.A0H);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineEditParams(source=");
        sbA0k.append(this.A03);
        sbA0k.append(", mediaEditParams=");
        sbA0k.append(this.A04);
        sbA0k.append(", sourceStringOverride=");
        sbA0k.append(this.A0C);
        sbA0k.append(", imageAspectRatio=");
        sbA0k.append(this.A01);
        sbA0k.append(", launchWithFeature=");
        sbA0k.append(this.A02);
        sbA0k.append(", promptParams=");
        sbA0k.append(this.A06);
        sbA0k.append(", popoverParams=");
        sbA0k.append(this.A05);
        sbA0k.append(", isAnimateEnabled=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isEmuEditEnabled=");
        sbA0k.append(this.A0G);
        sbA0k.append(", persistSession=");
        sbA0k.append(this.A0J);
        sbA0k.append(", restoreSession=");
        sbA0k.append(this.A0K);
        sbA0k.append(", appSessionId=");
        AbstractC36440HSv.A1O(sbA0k, this.A0A);
        AbstractC36440HSv.A1Q(sbA0k, this.A0D);
        sbA0k.append(this.A0B);
        sbA0k.append(", lsThreadType=");
        sbA0k.append(this.A00);
        sbA0k.append(", loggingParams=");
        sbA0k.append(this.A07);
        sbA0k.append(", actionButtonText=");
        sbA0k.append(AbstractC41138Jcn.A01(this.A09));
        sbA0k.append(", isDarkModeForced=");
        sbA0k.append(this.A0F);
        sbA0k.append(", launchImagineLightBox=");
        sbA0k.append(this.A0I);
        sbA0k.append(", nuxIntentTypeOverride=");
        sbA0k.append(this.A08);
        sbA0k.append(", keepBottomSheetOpen=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0H);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A03.writeToParcel(parcel, i);
        MediaEditParams mediaEditParams = this.A04;
        if (mediaEditParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaEditParams.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0C);
        this.A01.writeToParcel(parcel, i);
        this.A02.writeToParcel(parcel, i);
        PromptParams promptParams = this.A06;
        if (promptParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            promptParams.writeToParcel(parcel, i);
        }
        PopoverParams popoverParams = this.A05;
        if (popoverParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            popoverParams.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0B);
        AbstractC36441HSw.A0P(parcel, this.A00);
        parcel.writeParcelable(this.A07, i);
        parcel.writeString(AbstractC41138Jcn.A01(this.A09));
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        AbstractC36441HSw.A0P(parcel, this.A08);
        parcel.writeInt(this.A0H ? 1 : 0);
    }
}
