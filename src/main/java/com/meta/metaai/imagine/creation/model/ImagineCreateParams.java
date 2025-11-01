package com.meta.metaai.imagine.creation.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC41138Jcn;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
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
public final class ImagineCreateParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(27);
    public final int A00;
    public final EnumC77263iL A01;
    public final EntrypointContextParams A02;
    public final MEmuClientInteractionParams A03;
    public final ImageAspectRatio A04;
    public final ImagineFeature A05;
    public final ImagineSource A06;
    public final MediaEditParams A07;
    public final PopoverParams A08;
    public final PromptParams A09;
    public final MetaAILoggingParams A0A;
    public final EnumC39908Iwr A0B;
    public final CharSequence A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;

    public ImagineCreateParams(EnumC77263iL enumC77263iL, EntrypointContextParams entrypointContextParams, MEmuClientInteractionParams mEmuClientInteractionParams, ImageAspectRatio imageAspectRatio, ImagineFeature imagineFeature, ImagineSource imagineSource, MediaEditParams mediaEditParams, PopoverParams popoverParams, PromptParams promptParams, MetaAILoggingParams metaAILoggingParams, EnumC39908Iwr enumC39908Iwr, CharSequence charSequence, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        AbstractC93744aC.A1L(imagineSource, 1, imageAspectRatio);
        C24750yX.A0G(imagineFeature, 11);
        AbstractC36437HSs.A1V(str4, 14, metaAILoggingParams);
        this.A06 = imagineSource;
        this.A0L = str;
        this.A09 = promptParams;
        this.A0U = z;
        this.A0R = z2;
        this.A0X = z3;
        this.A0W = z4;
        this.A0S = z5;
        this.A0D = num;
        this.A04 = imageAspectRatio;
        this.A05 = imagineFeature;
        this.A0G = str2;
        this.A0M = str3;
        this.A0H = str4;
        this.A0T = z6;
        this.A0K = str5;
        this.A0J = str6;
        this.A0I = str7;
        this.A01 = enumC77263iL;
        this.A0A = metaAILoggingParams;
        this.A0V = z7;
        this.A0P = z8;
        this.A0Z = z9;
        this.A08 = popoverParams;
        this.A00 = i;
        this.A07 = mediaEditParams;
        this.A0c = z10;
        this.A0d = z11;
        this.A0Y = z12;
        this.A0b = z13;
        this.A0N = str8;
        this.A0F = num2;
        this.A0C = charSequence;
        this.A0O = z14;
        this.A0E = num3;
        this.A0Q = z15;
        this.A03 = mEmuClientInteractionParams;
        this.A02 = entrypointContextParams;
        this.A0B = enumC39908Iwr;
        this.A0e = z16;
        this.A0a = z17;
    }

    public static String A00(Integer num) {
        return 1 - num.intValue() != 0 ? "None" : "MEmuPregen";
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "MEmu";
            case 2:
                return "MEmuCleared";
            default:
                return "Never";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineCreateParams) {
                ImagineCreateParams imagineCreateParams = (ImagineCreateParams) obj;
                if (this.A06 != imagineCreateParams.A06 || !C24750yX.areEqual(this.A0L, imagineCreateParams.A0L) || !C24750yX.areEqual(this.A09, imagineCreateParams.A09) || this.A0U != imagineCreateParams.A0U || this.A0R != imagineCreateParams.A0R || this.A0X != imagineCreateParams.A0X || this.A0W != imagineCreateParams.A0W || this.A0S != imagineCreateParams.A0S || this.A0D != imagineCreateParams.A0D || this.A04 != imagineCreateParams.A04 || this.A05 != imagineCreateParams.A05 || !C24750yX.areEqual(this.A0G, imagineCreateParams.A0G) || !C24750yX.areEqual(this.A0M, imagineCreateParams.A0M) || !C24750yX.areEqual(this.A0H, imagineCreateParams.A0H) || this.A0T != imagineCreateParams.A0T || !C24750yX.areEqual(this.A0K, imagineCreateParams.A0K) || !C24750yX.areEqual(this.A0J, imagineCreateParams.A0J) || !C24750yX.areEqual(this.A0I, imagineCreateParams.A0I) || this.A01 != imagineCreateParams.A01 || !C24750yX.areEqual(this.A0A, imagineCreateParams.A0A) || this.A0V != imagineCreateParams.A0V || this.A0P != imagineCreateParams.A0P || this.A0Z != imagineCreateParams.A0Z || !C24750yX.areEqual(this.A08, imagineCreateParams.A08) || this.A00 != imagineCreateParams.A00 || !C24750yX.areEqual(this.A07, imagineCreateParams.A07) || this.A0c != imagineCreateParams.A0c || this.A0d != imagineCreateParams.A0d || this.A0Y != imagineCreateParams.A0Y || this.A0b != imagineCreateParams.A0b || !C24750yX.areEqual(this.A0N, imagineCreateParams.A0N) || this.A0F != imagineCreateParams.A0F || !C24750yX.areEqual(this.A0C, imagineCreateParams.A0C) || this.A0O != imagineCreateParams.A0O || this.A0E != imagineCreateParams.A0E || this.A0Q != imagineCreateParams.A0Q || !C24750yX.areEqual(this.A03, imagineCreateParams.A03) || !C24750yX.areEqual(this.A02, imagineCreateParams.A02) || this.A0B != imagineCreateParams.A0B || this.A0e != imagineCreateParams.A0e || this.A0a != imagineCreateParams.A0a) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((C18N.A06(this.A06) + C18P.A05(this.A0L)) * 31) + AnonymousClass001.A00(this.A09)) * 31, this.A0U), this.A0R), this.A0X), this.A0W), this.A0S);
        Integer num = this.A0D;
        int iA012 = (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A0A, (((((((AbstractC56782gY.A01(AnonymousClass001.A04(this.A0H, (((AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A04, AbstractC36440HSv.A0A(num, AbstractC41138Jcn.A01(num), iA01))) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0M)) * 31), this.A0T) + C18P.A05(this.A0K)) * 31) + C18P.A05(this.A0J)) * 31) + C18P.A05(this.A0I)) * 31) + AnonymousClass001.A00(this.A01)) * 31), this.A0V), this.A0P), this.A0Z) + AnonymousClass001.A00(this.A08)) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A07)) * 31, this.A0c), this.A0d), this.A0Y), this.A0b) + C18P.A05(this.A0N)) * 31;
        Integer num2 = this.A0F;
        int iA013 = AbstractC56782gY.A01((AbstractC36440HSv.A0A(num2, A00(num2), iA012) + AnonymousClass001.A00(this.A0C)) * 31, this.A0O);
        Integer num3 = this.A0E;
        return AbstractC93734aB.A00(AbstractC56782gY.A01((((((AbstractC56782gY.A01(AbstractC36440HSv.A0A(num3, A01(num3), iA013), this.A0Q) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A0B)) * 31, this.A0e), this.A0a);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCreateParams(source=");
        sbA0k.append(this.A06);
        sbA0k.append(", sourceStringOverride=");
        sbA0k.append(this.A0L);
        sbA0k.append(", promptParams=");
        sbA0k.append(this.A09);
        sbA0k.append(", isEditingEnabled=");
        sbA0k.append(this.A0U);
        sbA0k.append(", isAnimateEnabled=");
        sbA0k.append(this.A0R);
        sbA0k.append(", isMEmuEnabled=");
        sbA0k.append(this.A0X);
        sbA0k.append(", isIgPersonalizationEnabled=");
        sbA0k.append(this.A0W);
        sbA0k.append(", isDarkModeForced=");
        sbA0k.append(this.A0S);
        sbA0k.append(", actionButtonText=");
        sbA0k.append(AbstractC41138Jcn.A01(this.A0D));
        sbA0k.append(", imageAspectRatio=");
        sbA0k.append(this.A04);
        sbA0k.append(", launchWithFeature=");
        sbA0k.append(this.A05);
        sbA0k.append(", appSessionId=");
        AbstractC36440HSv.A1O(sbA0k, this.A0G);
        AbstractC36440HSv.A1Q(sbA0k, this.A0M);
        sbA0k.append(this.A0H);
        sbA0k.append(", isE2EE=");
        sbA0k.append(this.A0T);
        sbA0k.append(", igCameraEntryPoint=");
        sbA0k.append(this.A0K);
        sbA0k.append(", igCameraDestination=");
        sbA0k.append(this.A0J);
        sbA0k.append(", entrypointForAppContextLog=");
        sbA0k.append(this.A0I);
        sbA0k.append(", lsThreadType=");
        sbA0k.append(this.A01);
        sbA0k.append(", loggingParams=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isEmuEditEnabled=");
        sbA0k.append(this.A0V);
        sbA0k.append(", appendResults=");
        sbA0k.append(this.A0P);
        sbA0k.append(", isTapToSelectEnabled=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", popoverParams=");
        sbA0k.append(this.A08);
        sbA0k.append(", numberOfImagesToGenerate=");
        sbA0k.append(this.A00);
        sbA0k.append(", mediaEditParams=");
        sbA0k.append(this.A07);
        sbA0k.append(", persistSession=");
        sbA0k.append(this.A0c);
        sbA0k.append(", restoreSession=");
        sbA0k.append(this.A0d);
        sbA0k.append(", isMEmuOnlyCreation=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", keepBottomSheetOpenOnSuccess=");
        sbA0k.append(this.A0b);
        sbA0k.append(", textInputPlaceholderText=");
        sbA0k.append(this.A0N);
        sbA0k.append(", suggestionToResultPassthrough=");
        sbA0k.append(A00(this.A0F));
        sbA0k.append(", headerSubtitleText=");
        sbA0k.append((Object) this.A0C);
        sbA0k.append(", allowBackNavWhenResultsIsInitialScreen=");
        sbA0k.append(this.A0O);
        sbA0k.append(", promptSummarizationStrategy=");
        sbA0k.append(A01(this.A0E));
        sbA0k.append(", forceLaunchMEmuOnboarding=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", memuClientInteractionParams=");
        sbA0k.append(this.A03);
        sbA0k.append(", entrypointContextParams=");
        sbA0k.append(this.A02);
        sbA0k.append(", nuxIntentTypeOverride=");
        sbA0k.append(this.A0B);
        sbA0k.append(", shouldSkipNux=");
        sbA0k.append(this.A0e);
        sbA0k.append(", isV2VEnabled=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A0L);
        parcel.writeParcelable(this.A09, i);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeString(AbstractC41138Jcn.A01(this.A0D));
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0I);
        AbstractC36441HSw.A0P(parcel, this.A01);
        parcel.writeParcelable(this.A0A, i);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeParcelable(this.A08, i);
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A07, i);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeString(this.A0N);
        parcel.writeString(A00(this.A0F));
        TextUtils.writeToParcel(this.A0C, parcel, i);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(A01(this.A0E));
        parcel.writeInt(this.A0Q ? 1 : 0);
        MEmuClientInteractionParams mEmuClientInteractionParams = this.A03;
        if (mEmuClientInteractionParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mEmuClientInteractionParams.writeToParcel(parcel, i);
        }
        EntrypointContextParams entrypointContextParams = this.A02;
        if (entrypointContextParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            entrypointContextParams.writeToParcel(parcel, i);
        }
        AbstractC36441HSw.A0P(parcel, this.A0B);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
    }
}
