package com.facebook.messaginginblue.mtv.threadview.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC36434HSp;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EnumC198429Yx;
import p000X.MK5;

/* loaded from: classes4.dex */
public final class MibThreadInitParamsMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A0Q;
    public static final Parcelable.Creator CREATOR = new C186178pZ(72);
    public long A00;
    public MK5 A01;
    public EnumC198429Yx A02;
    public ImmutableMap A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0Q = new AnonymousClass289(MibThreadInitParamsMetadata.class, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MibThreadInitParamsMetadata) {
                MibThreadInitParamsMetadata mibThreadInitParamsMetadata = (MibThreadInitParamsMetadata) obj;
                if (!C24750yX.areEqual(this.A09, mibThreadInitParamsMetadata.A09) || !C24750yX.areEqual(this.A06, mibThreadInitParamsMetadata.A06) || !C24750yX.areEqual(this.A0A, mibThreadInitParamsMetadata.A0A) || this.A00 != mibThreadInitParamsMetadata.A00 || this.A01 != mibThreadInitParamsMetadata.A01 || this.A0I != mibThreadInitParamsMetadata.A0I || this.A0H != mibThreadInitParamsMetadata.A0H || this.A0L != mibThreadInitParamsMetadata.A0L || this.A0N != mibThreadInitParamsMetadata.A0N || this.A0K != mibThreadInitParamsMetadata.A0K || !C24750yX.areEqual(this.A03, mibThreadInitParamsMetadata.A03) || !C24750yX.areEqual(this.A0F, mibThreadInitParamsMetadata.A0F) || !C24750yX.areEqual(this.A0D, mibThreadInitParamsMetadata.A0D) || this.A02 != mibThreadInitParamsMetadata.A02 || this.A0M != mibThreadInitParamsMetadata.A0M || !C24750yX.areEqual(this.A04, mibThreadInitParamsMetadata.A04) || !C24750yX.areEqual(this.A0C, mibThreadInitParamsMetadata.A0C) || !C24750yX.areEqual(this.A0E, mibThreadInitParamsMetadata.A0E) || this.A0G != mibThreadInitParamsMetadata.A0G || this.A0O != mibThreadInitParamsMetadata.A0O || !C24750yX.areEqual(this.A08, mibThreadInitParamsMetadata.A08) || !C24750yX.areEqual(this.A07, mibThreadInitParamsMetadata.A07) || this.A0J != mibThreadInitParamsMetadata.A0J || this.A0P != mibThreadInitParamsMetadata.A0P || !C24750yX.areEqual(this.A0B, mibThreadInitParamsMetadata.A0B) || !C24750yX.areEqual(this.A05, mibThreadInitParamsMetadata.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass001.A04(this.A04, AbstractC56782gY.A01((((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AnonymousClass002.A01(this.A00, (AnonymousClass001.A04(this.A06, AbstractC93734aB.A03(this.A09)) + C18P.A05(this.A0A)) * 31)), this.A0I), this.A0H), this.A0L), this.A0N), this.A0K) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A02)) * 31, this.A0M)) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0E)) * 31, this.A0G), this.A0O) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A07)) * 31, this.A0J), this.A0P) + C18P.A05(this.A0B)) * 31) + AbstractC93734aB.A04(this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MibThreadInitParamsMetadata(pluginKey=");
        sbA0k.append(this.A09);
        sbA0k.append(", entryPointTag=");
        sbA0k.append(this.A06);
        sbA0k.append(", productType=");
        sbA0k.append(this.A0A);
        sbA0k.append(", instanceId=");
        sbA0k.append(this.A00);
        sbA0k.append(", threadPresentationStyle=");
        sbA0k.append(this.A01);
        sbA0k.append(", isBackToInbox=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isBackToFeed=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isPageThread=");
        sbA0k.append(this.A0L);
        sbA0k.append(AbstractC36434HSp.A00(67));
        sbA0k.append(this.A0N);
        sbA0k.append(", isBottomSheetView=");
        sbA0k.append(this.A0K);
        sbA0k.append(", perfLoggingAnnotations=");
        sbA0k.append(this.A03);
        sbA0k.append(", threadSessionId=");
        sbA0k.append(this.A0F);
        sbA0k.append(", referrerSessionId=");
        sbA0k.append(this.A0D);
        sbA0k.append(", genAiPromptType=");
        sbA0k.append(this.A02);
        sbA0k.append(", isThreadAiBot=");
        sbA0k.append(this.A0M);
        sbA0k.append(", codeEntryPoint=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC36434HSp.A00(68));
        sbA0k.append(this.A0C);
        sbA0k.append(", storyTrackingInfo=");
        sbA0k.append(this.A0E);
        sbA0k.append(", disableSystemBarColorStyling=");
        sbA0k.append(this.A0G);
        sbA0k.append(", memuInFeedOpenSettings=");
        sbA0k.append(this.A0O);
        sbA0k.append(", memuInFeedSessionId=");
        sbA0k.append(this.A08);
        sbA0k.append(", memuInFeedMediaId=");
        sbA0k.append(this.A07);
        sbA0k.append(", isBizVoiceAgentEnabled=");
        sbA0k.append(this.A0J);
        sbA0k.append(", suppressMicPermissionRequestOnLaunch=");
        sbA0k.append(this.A0P);
        sbA0k.append(", promptSessionId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", deeplinkString=");
        sbA0k.append(this.A05);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A09);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0A);
        parcel.writeLong(this.A00);
        C18N.A1D(parcel, this.A01);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeSerializable(this.A03);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0D);
        EnumC198429Yx enumC198429Yx = this.A02;
        if (enumC198429Yx == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC198429Yx);
        }
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A05);
    }
}
