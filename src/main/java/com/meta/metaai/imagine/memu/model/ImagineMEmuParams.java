package com.meta.metaai.imagine.memu.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImagineSource;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC56830SXs;
import p000X.EnumC56836SXz;
import p000X.InterfaceC30062E6z;

/* loaded from: classes8.dex */
public final class ImagineMEmuParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(34);
    public final EnumC56830SXs A00;
    public final EnumC56836SXz A01;
    public final ImagineSource A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final List A0A;
    public final Map A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public ImagineMEmuParams(EnumC56830SXs enumC56830SXs, EnumC56836SXz enumC56836SXz, ImagineSource imagineSource, Integer num, String str, String str2, String str3, String str4, String str5, String str6, List list, Map map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C18P.A1J(enumC56830SXs, str2);
        C24750yX.A0G(num, 5);
        C24750yX.A0G(list, 14);
        this.A00 = enumC56830SXs;
        this.A05 = str;
        this.A07 = str2;
        this.A04 = str3;
        this.A03 = num;
        this.A0D = z;
        this.A0B = map;
        this.A08 = str4;
        this.A09 = str5;
        this.A0F = z2;
        this.A0C = z3;
        this.A01 = enumC56836SXz;
        this.A06 = str6;
        this.A0A = list;
        this.A02 = imagineSource;
        this.A0E = z4;
        this.A0H = z5;
        this.A0G = z6;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "NONE";
            case 1:
                return "CAPTURE_CONSENT";
            case 2:
                return "LIVE_CAPTURE";
            case 3:
                return "EXTENDED_CAPTURE";
            default:
                return "SWAP_ME_CONSENT";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineMEmuParams) {
                ImagineMEmuParams imagineMEmuParams = (ImagineMEmuParams) obj;
                if (this.A00 != imagineMEmuParams.A00 || !C24750yX.areEqual(this.A05, imagineMEmuParams.A05) || !C24750yX.areEqual(this.A07, imagineMEmuParams.A07) || !C24750yX.areEqual(this.A04, imagineMEmuParams.A04) || this.A03 != imagineMEmuParams.A03 || this.A0D != imagineMEmuParams.A0D || !C24750yX.areEqual(this.A0B, imagineMEmuParams.A0B) || !C24750yX.areEqual(this.A08, imagineMEmuParams.A08) || !C24750yX.areEqual(this.A09, imagineMEmuParams.A09) || this.A0F != imagineMEmuParams.A0F || this.A0C != imagineMEmuParams.A0C || this.A01 != imagineMEmuParams.A01 || !C24750yX.areEqual(this.A06, imagineMEmuParams.A06) || !C24750yX.areEqual(this.A0A, imagineMEmuParams.A0A) || this.A02 != imagineMEmuParams.A02 || this.A0E != imagineMEmuParams.A0E || this.A0H != imagineMEmuParams.A0H || this.A0G != imagineMEmuParams.A0G) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A07, (C18N.A06(this.A00) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31;
        Integer num = this.A03;
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A0A, (((AbstractC56782gY.A01(AbstractC56782gY.A01((((((AbstractC56782gY.A01(AbstractC36440HSv.A0A(num, A00(num), iA04), this.A0D) + AnonymousClass001.A00(this.A0B)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31, this.A0F), this.A0C) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A06)) * 31) + AbstractC93734aB.A02(this.A02)) * 31, this.A0E), this.A0H), this.A0G);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineMEmuParams(entryPoint=");
        sbA0k.append(this.A00);
        sbA0k.append(", entryPointStringOverride=");
        AbstractC36440HSv.A1O(sbA0k, this.A05);
        AbstractC36440HSv.A1Q(sbA0k, this.A07);
        sbA0k.append(this.A04);
        sbA0k.append(", skipToScreen=");
        sbA0k.append(A00(this.A03));
        sbA0k.append(", forceDarkMode=");
        sbA0k.append(this.A0D);
        sbA0k.append(", appContextData=");
        sbA0k.append(this.A0B);
        sbA0k.append(", threadType=");
        sbA0k.append(this.A08);
        sbA0k.append(", triggerMessageId=");
        sbA0k.append(this.A09);
        sbA0k.append(", isUploadingAdditionalPhotos=");
        sbA0k.append(this.A0F);
        sbA0k.append(", closeBottomSheetOnFailure=");
        sbA0k.append(this.A0C);
        sbA0k.append(", metaAIIntentsPlatformSurface=");
        sbA0k.append(this.A01);
        sbA0k.append(", metaAIIntentsPlatformSurfaceStringOverride=");
        sbA0k.append(this.A06);
        sbA0k.append(", inputPrompts=");
        sbA0k.append(this.A0A);
        sbA0k.append(", imagineSource=");
        sbA0k.append(this.A02);
        sbA0k.append(", isLaunchedFromAnotherFeature=");
        sbA0k.append(this.A0E);
        sbA0k.append(", shouldShowMetaAiHeaderText=");
        sbA0k.append(this.A0H);
        sbA0k.append(", shouldShowMetaAiDonut=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0G);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A00);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeString(this.A04);
        parcel.writeString(A00(this.A03));
        parcel.writeInt(this.A0D ? 1 : 0);
        Map map = this.A0B;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                parcel.writeString((String) AbstractC36441HSw.A0D(parcel, itA12));
            }
        }
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        AbstractC36441HSw.A0P(parcel, this.A01);
        parcel.writeString(this.A06);
        parcel.writeStringList(this.A0A);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
    }
}
