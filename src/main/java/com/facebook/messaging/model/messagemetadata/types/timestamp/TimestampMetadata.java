package com.facebook.messaging.model.messagemetadata.types.timestamp;

import android.os.Parcel;
import com.facebook.messaging.model.messagemetadata.common.MessageMetadata;
import java.util.Arrays;
import p000X.AbstractC29281Ij;
import p000X.C2L6;
import p000X.C38941mF;
import p000X.C58578TWi;
import p000X.EnumC56745SUd;
import p000X.InterfaceC60155UBk;

/* loaded from: classes11.dex */
public final class TimestampMetadata implements MessageMetadata {
    public static final InterfaceC60155UBk CREATOR = new C58578TWi(2);
    public long A00;
    public String A01;

    @Override // com.facebook.messaging.model.messagemetadata.common.MessageMetadata
    public C2L6 AIV() {
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        c2l6.A0r("name", EnumC56745SUd.A06.value);
        c2l6.A0o("value", this.A00);
        c2l6.A0r("action_sheet_data", this.A01);
        return c2l6;
    }

    @Override // com.facebook.messaging.model.messagemetadata.common.MessageMetadata
    public EnumC56745SUd BLO() {
        return EnumC56745SUd.A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TimestampMetadata)) {
            return false;
        }
        TimestampMetadata timestampMetadata = (TimestampMetadata) obj;
        return this.A00 == timestampMetadata.A00 && AbstractC29281Ij.A0B(this.A01, timestampMetadata.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A00)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeString(this.A01);
    }
}
