package com.facebook.messaging.model.messagemetadata.types.businesspurchase;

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
public final class BusinessPurchaseMetadata implements MessageMetadata {
    public static final InterfaceC60155UBk CREATOR = new C58578TWi(0);
    public float A00;
    public long A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // com.facebook.messaging.model.messagemetadata.common.MessageMetadata
    public C2L6 AIV() {
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        c2l6.A0r("name", EnumC56745SUd.A02.value);
        c2l6.A0r("name", this.A04);
        c2l6.A0m("confidence", this.A00);
        c2l6.A0o("amount", this.A01);
        c2l6.A0r("trigger_id", this.A05);
        c2l6.A0o("page_id", this.A02);
        c2l6.A0r("currency_code", this.A03);
        return c2l6;
    }

    @Override // com.facebook.messaging.model.messagemetadata.common.MessageMetadata
    public EnumC56745SUd BLO() {
        return EnumC56745SUd.A02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BusinessPurchaseMetadata)) {
            return false;
        }
        return AbstractC29281Ij.A0B(this.A05, ((BusinessPurchaseMetadata) obj).A05);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeFloat(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A05);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A03);
    }
}
