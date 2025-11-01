package com.meta.metaai.imagine.creation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC41138Jcn;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39783Iuq;
import p000X.EnumC77263iL;
import p000X.InterfaceC30062E6z;

/* loaded from: classes8.dex */
public final class ImagineCanvasParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(26);
    public final EnumC77263iL A00;
    public final ImageAspectRatio A01;
    public final ImagineSource A02;
    public final EnumC39783Iuq A03;
    public final MetaAILoggingParams A04;
    public final Integer A05;
    public final Integer A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final List A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;

    public ImagineCanvasParams(EnumC77263iL enumC77263iL, ImageAspectRatio imageAspectRatio, ImagineSource imagineSource, EnumC39783Iuq enumC39783Iuq, MetaAILoggingParams metaAILoggingParams, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        AbstractC93764aE.A0k(1, imagineSource, str2, str3);
        C24750yX.A0G(metaAILoggingParams, 7);
        C24750yX.A0G(imageAspectRatio, 18);
        this.A02 = imagineSource;
        this.A0D = str;
        this.A08 = str2;
        this.A0E = str3;
        this.A07 = str4;
        this.A00 = enumC77263iL;
        this.A04 = metaAILoggingParams;
        this.A0L = z;
        this.A0K = z2;
        this.A0F = str5;
        this.A0C = str6;
        this.A03 = enumC39783Iuq;
        this.A0P = z3;
        this.A0G = list;
        this.A0J = z4;
        this.A06 = num;
        this.A09 = str7;
        this.A01 = imageAspectRatio;
        this.A05 = num2;
        this.A0Q = z5;
        this.A0R = z6;
        this.A0H = z7;
        this.A0M = z8;
        this.A0N = z9;
        this.A0I = z10;
        this.A0A = str8;
        this.A0O = z11;
        this.A0B = str9;
        this.A0S = z12;
        this.A0T = z13;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineCanvasParams) {
                ImagineCanvasParams imagineCanvasParams = (ImagineCanvasParams) obj;
                if (this.A02 != imagineCanvasParams.A02 || !C24750yX.areEqual(this.A0D, imagineCanvasParams.A0D) || !C24750yX.areEqual(this.A08, imagineCanvasParams.A08) || !C24750yX.areEqual(this.A0E, imagineCanvasParams.A0E) || !C24750yX.areEqual(this.A07, imagineCanvasParams.A07) || this.A00 != imagineCanvasParams.A00 || !C24750yX.areEqual(this.A04, imagineCanvasParams.A04) || this.A0L != imagineCanvasParams.A0L || this.A0K != imagineCanvasParams.A0K || !C24750yX.areEqual(this.A0F, imagineCanvasParams.A0F) || !C24750yX.areEqual(this.A0C, imagineCanvasParams.A0C) || this.A03 != imagineCanvasParams.A03 || this.A0P != imagineCanvasParams.A0P || !C24750yX.areEqual(this.A0G, imagineCanvasParams.A0G) || this.A0J != imagineCanvasParams.A0J || this.A06 != imagineCanvasParams.A06 || !C24750yX.areEqual(this.A09, imagineCanvasParams.A09) || this.A01 != imagineCanvasParams.A01 || this.A05 != imagineCanvasParams.A05 || this.A0Q != imagineCanvasParams.A0Q || this.A0R != imagineCanvasParams.A0R || this.A0H != imagineCanvasParams.A0H || this.A0M != imagineCanvasParams.A0M || this.A0N != imagineCanvasParams.A0N || this.A0I != imagineCanvasParams.A0I || !C24750yX.areEqual(this.A0A, imagineCanvasParams.A0A) || this.A0O != imagineCanvasParams.A0O || !C24750yX.areEqual(this.A0B, imagineCanvasParams.A0B) || this.A0S != imagineCanvasParams.A0S || this.A0T != imagineCanvasParams.A0T) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01((AbstractC56782gY.A01((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, (((AnonymousClass001.A04(this.A0E, AnonymousClass001.A04(this.A08, (C18N.A06(this.A02) + C18P.A05(this.A0D)) * 31)) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A00)) * 31), this.A0L), this.A0K) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0C)) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A0P) + AnonymousClass001.A00(this.A0G)) * 31, this.A0J);
        Integer num = this.A06;
        int iA03 = AnonymousClass002.A03(this.A01, (((iA01 + (num == null ? 0 : (-1209050217) + num.intValue())) * 31) + C18P.A05(this.A09)) * 31);
        Integer num2 = this.A05;
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((iA03 + (num2 == null ? 0 : C18Q.A03(num2, AbstractC41138Jcn.A01(num2)))) * 31, this.A0Q), this.A0R), this.A0H), this.A0M), this.A0N), this.A0I) + C18P.A05(this.A0A)) * 31, this.A0O) + AbstractC93734aB.A04(this.A0B)) * 31, this.A0S), this.A0T);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCanvasParams(source=");
        sbA0k.append(this.A02);
        sbA0k.append(", sourceStringOverride=");
        AbstractC36440HSv.A1Q(sbA0k, this.A0D);
        AbstractC36440HSv.A1O(sbA0k, this.A08);
        sbA0k.append(this.A0E);
        sbA0k.append(", appSessionId=");
        sbA0k.append(this.A07);
        sbA0k.append(", lsThreadType=");
        sbA0k.append(this.A00);
        sbA0k.append(", loggingParams=");
        sbA0k.append(this.A04);
        sbA0k.append(", isMEmuOnboardingEnabled=");
        sbA0k.append(this.A0L);
        sbA0k.append(", isE2EE=");
        sbA0k.append(this.A0K);
        sbA0k.append(", threadId=");
        AbstractC36440HSv.A1H(sbA0k, this.A0F);
        sbA0k.append(this.A0C);
        sbA0k.append(", memuProfileStatus=");
        sbA0k.append(this.A03);
        sbA0k.append(", launchWithinContainer=");
        sbA0k.append(this.A0P);
        sbA0k.append(", existingMedia=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isAnimateEnabled=");
        sbA0k.append(this.A0J);
        sbA0k.append(", mediaType=");
        sbA0k.append(this.A06 != null ? "USER_SELECTED_LOCAL_IMAGE" : StrictModeDI.empty);
        sbA0k.append(", mediaUrl=");
        sbA0k.append(this.A09);
        sbA0k.append(", imageAspectRatio=");
        sbA0k.append(this.A01);
        sbA0k.append(", actionButtonText=");
        Integer num = this.A05;
        sbA0k.append(num != null ? AbstractC41138Jcn.A01(num) : StrictModeDI.empty);
        sbA0k.append(", persistSession=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", restoreSession=");
        sbA0k.append(this.A0R);
        sbA0k.append(", forceAnimateMode=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isTapToSelectEnabled=");
        sbA0k.append(this.A0M);
        sbA0k.append(", isV2VEnabled=");
        sbA0k.append(this.A0N);
        sbA0k.append(", forceMEmuMode=");
        sbA0k.append(this.A0I);
        sbA0k.append(", navChain=");
        sbA0k.append(this.A0A);
        sbA0k.append(", keepBottomSheetOpenOnSuccess=");
        sbA0k.append(this.A0O);
        sbA0k.append(", placeholderText=");
        sbA0k.append(this.A0B);
        sbA0k.append(", shouldHideMEmuOptions=");
        sbA0k.append(this.A0S);
        sbA0k.append(", skipNux=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0T);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A07);
        AbstractC36441HSw.A0P(parcel, this.A00);
        parcel.writeParcelable(this.A04, i);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0C);
        AbstractC36441HSw.A0P(parcel, this.A03);
        parcel.writeInt(this.A0P ? 1 : 0);
        List list = this.A0G;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA12 = AbstractC22359AkK.A12(parcel, list);
            while (itA12.hasNext()) {
                ((ImagineCanvasImage) itA12.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A0J ? 1 : 0);
        if (this.A06 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString("USER_SELECTED_LOCAL_IMAGE");
        }
        parcel.writeString(this.A09);
        parcel.writeParcelable(this.A01, i);
        Integer num = this.A05;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(AbstractC41138Jcn.A01(num));
        }
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeString(this.A0A);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
    }
}
