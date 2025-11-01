package com.facebook.messaging.model.messagemetadata.types.p2ppayments;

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
public final class P2PPaymentMetadata implements MessageMetadata {
    public static final InterfaceC60155UBk CREATOR = new C58578TWi(1);
    public float A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // com.facebook.messaging.model.messagemetadata.common.MessageMetadata
    public C2L6 AIV() {
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        c2l6.A0r("name", EnumC56745SUd.A05.value);
        c2l6.A0r("name", this.A03);
        c2l6.A0m("confidence", this.A00);
        c2l6.A0o("amount", this.A01);
        c2l6.A0r("currency", this.A02);
        c2l6.A0r("type", this.A04);
        return c2l6;
    }

    @Override // com.facebook.messaging.model.messagemetadata.common.MessageMetadata
    public EnumC56745SUd BLO() {
        return EnumC56745SUd.A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof P2PPaymentMetadata)) {
            return false;
        }
        P2PPaymentMetadata p2PPaymentMetadata = (P2PPaymentMetadata) obj;
        return AbstractC29281Ij.A0B(this.A03, p2PPaymentMetadata.A03) && this.A00 == p2PPaymentMetadata.A00 && this.A01 == p2PPaymentMetadata.A01 && AbstractC29281Ij.A0B(this.A02, p2PPaymentMetadata.A02) && AbstractC29281Ij.A0B(this.A04, p2PPaymentMetadata.A04);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.A00)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeFloat(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
    }
}
