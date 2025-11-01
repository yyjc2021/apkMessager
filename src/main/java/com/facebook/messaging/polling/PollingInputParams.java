package com.facebook.messaging.polling;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.EGL;
import p000X.EnumC198449Za;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PollingInputParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(14);
    public EnumC198449Za A00;
    public ThreadKey A01;
    public ImmutableList A02;
    public String A03 = null;
    public String A04;
    public String A05;
    public boolean A06;

    public PollingInputParams(EnumC198449Za enumC198449Za, ThreadKey threadKey, ImmutableList immutableList, String str, String str2, boolean z) {
        this.A00 = enumC198449Za;
        this.A06 = z;
        this.A02 = immutableList;
        this.A04 = str;
        this.A05 = str2;
        C2N6.A07(threadKey, "threadKey");
        this.A01 = threadKey;
        if (this.A04 == null && threadKey == null) {
            throw AnonymousClass001.A0P("Question id and thread key can't both be null.");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollingInputParams) {
                PollingInputParams pollingInputParams = (PollingInputParams) obj;
                if (this.A00 != pollingInputParams.A00 || this.A06 != pollingInputParams.A06 || !C24750yX.areEqual(this.A03, pollingInputParams.A03) || !C24750yX.areEqual(this.A02, pollingInputParams.A02) || !C24750yX.areEqual(this.A04, pollingInputParams.A04) || !C24750yX.areEqual(this.A05, pollingInputParams.A05) || !C24750yX.areEqual(this.A01, pollingInputParams.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A03, C2N6.A02(AbstractC165647oU.A08(this.A00) + 31, this.A06))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        parcel.writeInt(this.A06 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        this.A01.writeToParcel(parcel, i);
    }
}
