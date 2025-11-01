package com.facebook.xapp.messaging.composer.theme.customization.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ThemeCustomizationPickerParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(41);
    public long A00;
    public ThreadKey A01;
    public ThreadThemeInfo A02;
    public ImmutableList A03;

    public ThemeCustomizationPickerParams(ThreadKey threadKey, ThreadThemeInfo threadThemeInfo, ImmutableList immutableList, long j) {
        this.A02 = threadThemeInfo;
        this.A00 = j;
        C2N6.A07(immutableList, "themeOptions");
        this.A03 = immutableList;
        this.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThemeCustomizationPickerParams) {
                ThemeCustomizationPickerParams themeCustomizationPickerParams = (ThemeCustomizationPickerParams) obj;
                if (!C24750yX.areEqual(this.A02, themeCustomizationPickerParams.A02) || this.A00 != themeCustomizationPickerParams.A00 || !C24750yX.areEqual(this.A03, themeCustomizationPickerParams.A03) || !C24750yX.areEqual(this.A01, themeCustomizationPickerParams.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A01(C2N6.A03(this.A02), this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ThreadThemeInfo threadThemeInfo = this.A02;
        if (threadThemeInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadThemeInfo.writeToParcel(parcel, i);
        }
        parcel.writeLong(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            ((ThreadThemeInfo) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        ThreadKey threadKey = this.A01;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
    }
}
