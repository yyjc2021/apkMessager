package com.meta.metaai.imagine.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class PromptParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(43);
    public final String A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public PromptParams() {
        this(null, null, false, false, true, true);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PromptParams) {
                PromptParams promptParams = (PromptParams) obj;
                if (!C24750yX.areEqual(this.A01, promptParams.A01) || this.A03 != promptParams.A03 || this.A02 != promptParams.A02 || !C24750yX.areEqual(this.A00, promptParams.A00) || this.A04 != promptParams.A04 || this.A05 != promptParams.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(C18P.A05(this.A01) * 31, this.A03), this.A02) + AbstractC93734aB.A04(this.A00)) * 31, this.A04), this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PromptParams(inputPrompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", isTextInputDisabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", alwaysShowAddOn=");
        sbA0k.append(this.A02);
        sbA0k.append(", displayPrompt=");
        sbA0k.append(this.A00);
        sbA0k.append(", shouldAutoFocusTextInput=");
        sbA0k.append(this.A04);
        sbA0k.append(", shouldClearTextOnFocus=");
        return AbstractC36440HSv.A0i(sbA0k, this.A05);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
    }

    public PromptParams(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = str;
        this.A03 = z;
        this.A02 = z2;
        this.A00 = str2;
        this.A04 = z3;
        this.A05 = z4;
    }
}
