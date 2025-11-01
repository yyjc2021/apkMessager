package com.facebook.xapp.messaging.composer.hotlike.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC93724aA;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class LikeIconCustomizationPickerParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(37);
    public int A00;
    public ThreadKey A01;
    public Emoji A02;
    public ImmutableList A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public LikeIconCustomizationPickerParams(ThreadKey threadKey, Emoji emoji, ImmutableList immutableList, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A00 = i;
        C2N6.A07(immutableList, AbstractC93724aA.A00(145));
        this.A03 = immutableList;
        this.A04 = z;
        this.A05 = z2;
        this.A02 = emoji;
        this.A06 = z3;
        this.A07 = z4;
        this.A08 = z5;
        C2N6.A07(threadKey, "threadKey");
        this.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LikeIconCustomizationPickerParams) {
                LikeIconCustomizationPickerParams likeIconCustomizationPickerParams = (LikeIconCustomizationPickerParams) obj;
                if (this.A00 != likeIconCustomizationPickerParams.A00 || !C24750yX.areEqual(this.A03, likeIconCustomizationPickerParams.A03) || this.A04 != likeIconCustomizationPickerParams.A04 || this.A05 != likeIconCustomizationPickerParams.A05 || !C24750yX.areEqual(this.A02, likeIconCustomizationPickerParams.A02) || this.A06 != likeIconCustomizationPickerParams.A06 || this.A07 != likeIconCustomizationPickerParams.A07 || this.A08 != likeIconCustomizationPickerParams.A08 || !C24750yX.areEqual(this.A01, likeIconCustomizationPickerParams.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A04(this.A03, this.A00 + 31), this.A04), this.A05)), this.A06), this.A07), this.A08));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            ((EmojiSet) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        Emoji emoji = this.A02;
        if (emoji == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(emoji, i);
        }
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        this.A01.writeToParcel(parcel, i);
    }
}
