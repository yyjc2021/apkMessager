package com.facebook.messaging.publicchats.takedowns.bottomsheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ChannelTakedownBottomSheetModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(37);
    public ThreadSummary A00;
    public String A01;
    public String A02;
    public boolean A03;

    public ChannelTakedownBottomSheetModel(ThreadSummary threadSummary, String str, String str2, boolean z) {
        this.A01 = str;
        this.A03 = z;
        C2N6.A07(threadSummary, "threadSummary");
        this.A00 = threadSummary;
        this.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChannelTakedownBottomSheetModel) {
                ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel = (ChannelTakedownBottomSheetModel) obj;
                if (!C24750yX.areEqual(this.A01, channelTakedownBottomSheetModel.A01) || this.A03 != channelTakedownBottomSheetModel.A03 || !C24750yX.areEqual(this.A00, channelTakedownBottomSheetModel.A00) || !C24750yX.areEqual(this.A02, channelTakedownBottomSheetModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A02(C2N6.A03(this.A01), this.A03)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        parcel.writeInt(this.A03 ? 1 : 0);
        this.A00.writeToParcel(parcel, i);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
