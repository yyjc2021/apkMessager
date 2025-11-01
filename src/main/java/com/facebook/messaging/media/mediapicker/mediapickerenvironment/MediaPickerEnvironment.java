package com.facebook.messaging.media.mediapicker.mediapickerenvironment;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.MoreObjects;
import p000X.C147906v1;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C51T;

/* loaded from: classes4.dex */
public final class MediaPickerEnvironment implements Parcelable {
    public static final MediaPickerEnvironment A0Q = new MediaPickerEnvironment();
    public static final Parcelable.Creator CREATOR = new C186178pZ(24);
    public final int A00;
    public final ThreadKey A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;

    public MediaPickerEnvironment(Parcel parcel) {
        this.A0E = C51T.A0L(parcel);
        this.A0B = C51T.A0L(parcel);
        this.A0A = C51T.A0L(parcel);
        this.A0N = C51T.A0L(parcel);
        this.A0O = C51T.A0L(parcel);
        this.A0P = C51T.A0L(parcel);
        this.A0M = C51T.A0L(parcel);
        this.A0I = C51T.A0L(parcel);
        this.A0C = C51T.A0L(parcel);
        this.A05 = C51T.A0L(parcel);
        this.A09 = C51T.A0L(parcel);
        this.A0F = C51T.A0L(parcel);
        this.A06 = C51T.A0L(parcel);
        this.A08 = C51T.A0L(parcel);
        this.A0K = C51T.A0L(parcel);
        this.A0J = C51T.A0L(parcel);
        this.A07 = C51T.A0L(parcel);
        this.A0L = C51T.A0L(parcel);
        this.A0D = C51T.A0L(parcel);
        this.A0G = C51T.A0L(parcel);
        this.A0H = C51T.A0L(parcel);
        Integer numA07 = C51T.A07(parcel);
        this.A00 = numA07 != null ? numA07.intValue() : 1;
        this.A04 = C51T.A07(parcel);
        this.A03 = C51T.A07(parcel);
        this.A01 = (ThreadKey) parcel.readParcelable(ThreadKey.class.getClassLoader());
        this.A02 = C51T.A07(parcel);
    }

    public MediaPickerEnvironment(ThreadKey threadKey, Integer num, Integer num2, Integer num3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A0E = z2;
        this.A0B = false;
        this.A0A = false;
        this.A0N = false;
        this.A0O = z3;
        this.A0P = z4;
        this.A0M = true;
        this.A0I = false;
        this.A0C = false;
        this.A05 = false;
        this.A09 = false;
        this.A0F = false;
        this.A06 = false;
        this.A08 = false;
        this.A0K = z;
        this.A0J = false;
        this.A07 = false;
        this.A0L = false;
        this.A0D = false;
        this.A0G = false;
        this.A0H = true;
        this.A00 = 1;
        this.A04 = num3;
        this.A03 = num2;
        this.A01 = threadKey;
        this.A02 = num;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("singleMediaItemState", this.A0E);
        stringHelper.add("isHdToggleEnabled", this.A0B);
        stringHelper.add("isHdToggleActive", this.A0A);
        stringHelper.add("supportGifs", this.A0N);
        stringHelper.add("supportVideo", this.A0O);
        stringHelper.add("supportVideoOnly", this.A0P);
        stringHelper.add("supportExternalFolders", this.A0M);
        stringHelper.add("sendInstantly", this.A0I);
        stringHelper.add("shouldToggleMultiselect", this.A0C);
        stringHelper.add("is9By16ThumbnailEnabled", this.A05);
        stringHelper.add("isGradientBackgroundEnabled", this.A09);
        stringHelper.add("isNewEntryPointEnabled", this.A0F);
        stringHelper.add("isAlbumInListEnabled", this.A06);
        stringHelper.add("isCreateWithAiEntrypointEnabled", this.A08);
        stringHelper.add("shouldHideFolderSelectionTitle", this.A0K);
        stringHelper.add("shouldCenterSelectedToggle", this.A0J);
        stringHelper.add("isAlwaysDarkMode", this.A07);
        stringHelper.add("shouldUseArrowIconButton", this.A0L);
        stringHelper.add("isRtcMediaPickerEnabled", this.A0D);
        stringHelper.add("themeBackgroundColorEnabled", this.A0G);
        stringHelper.add("themeTitleTextColorEnabled", this.A0H);
        stringHelper.add("thumbnailSelectionStyle", this.A00);
        stringHelper.add("permissionRequestTextId", this.A04);
        stringHelper.add("permissionRequestDeniedTextId", this.A03);
        stringHelper.add("threadKey", this.A01);
        stringHelper.add("maxSelectedMediaItems", this.A02);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        C51T.A0G(parcel, Integer.valueOf(this.A00));
        C51T.A0G(parcel, this.A04);
        C51T.A0G(parcel, this.A03);
        parcel.writeParcelable(this.A01, i);
        C51T.A0G(parcel, this.A02);
    }

    public MediaPickerEnvironment(C147906v1 c147906v1) {
        int iIntValue;
        this.A0E = c147906v1.A0L;
        this.A0B = c147906v1.A0B;
        this.A0A = c147906v1.A0A;
        this.A0N = c147906v1.A0N;
        this.A0O = c147906v1.A0O;
        this.A0P = c147906v1.A0P;
        this.A0M = c147906v1.A0M;
        this.A0I = c147906v1.A0H;
        this.A0C = c147906v1.A0C;
        this.A05 = c147906v1.A05;
        this.A09 = c147906v1.A09;
        this.A0F = c147906v1.A0E;
        this.A06 = c147906v1.A06;
        this.A08 = c147906v1.A08;
        this.A0K = c147906v1.A0J;
        this.A0J = c147906v1.A0I;
        this.A07 = c147906v1.A07;
        this.A0L = c147906v1.A0K;
        this.A0D = c147906v1.A0D;
        this.A0G = c147906v1.A0F;
        this.A0H = c147906v1.A0G;
        Integer num = c147906v1.A04;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        this.A00 = iIntValue;
        this.A04 = c147906v1.A03;
        this.A03 = c147906v1.A02;
        this.A01 = c147906v1.A00;
        this.A02 = c147906v1.A01;
    }

    public MediaPickerEnvironment() {
        this.A0E = false;
        this.A0B = false;
        this.A0A = false;
        this.A0N = true;
        this.A0O = true;
        this.A0M = true;
        this.A0I = false;
        this.A0C = false;
        this.A0P = false;
        this.A05 = false;
        this.A09 = false;
        this.A0F = false;
        this.A06 = false;
        this.A08 = false;
        this.A0K = false;
        this.A0J = false;
        this.A07 = true;
        this.A0L = false;
        this.A0D = false;
        this.A0G = false;
        this.A0H = false;
        this.A00 = 1;
        this.A04 = null;
        this.A03 = null;
        this.A01 = null;
        this.A02 = null;
    }
}
