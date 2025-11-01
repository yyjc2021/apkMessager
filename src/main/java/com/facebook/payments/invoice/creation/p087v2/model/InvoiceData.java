package com.facebook.payments.invoice.creation.p087v2.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class InvoiceData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(16);
    public ViewerContext A00;
    public ThreadKey A01;
    public SourcedImagesData A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;

    public InvoiceData(ViewerContext viewerContext, ThreadKey threadKey, SourcedImagesData sourcedImagesData, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        C2N6.A07(immutableList, "attachments");
        this.A03 = immutableList;
        C2N6.A07(str, "buyerId");
        this.A04 = str;
        C2N6.A07(str2, "currencyCode");
        this.A05 = str2;
        this.A06 = str3;
        this.A07 = str4;
        C2N6.A07(str5, "invoiceType");
        this.A08 = str5;
        this.A09 = str6;
        C2N6.A07(str7, "sellerId");
        this.A0A = str7;
        C2N6.A07(str8, "sessionID");
        this.A0B = str8;
        this.A02 = sourcedImagesData;
        this.A01 = threadKey;
        this.A0C = str9;
        this.A00 = viewerContext;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InvoiceData) {
                InvoiceData invoiceData = (InvoiceData) obj;
                if (!C24750yX.areEqual(this.A03, invoiceData.A03) || !C24750yX.areEqual(this.A04, invoiceData.A04) || !C24750yX.areEqual(this.A05, invoiceData.A05) || !C24750yX.areEqual(this.A06, invoiceData.A06) || !C24750yX.areEqual(this.A07, invoiceData.A07) || !C24750yX.areEqual(this.A08, invoiceData.A08) || !C24750yX.areEqual(this.A09, invoiceData.A09) || !C24750yX.areEqual(this.A0A, invoiceData.A0A) || !C24750yX.areEqual(this.A0B, invoiceData.A0B) || !C24750yX.areEqual(this.A02, invoiceData.A02) || !C24750yX.areEqual(this.A01, invoiceData.A01) || !C24750yX.areEqual(this.A0C, invoiceData.A0C) || !C24750yX.areEqual(this.A00, invoiceData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A0C, C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A03(this.A03)))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ImageData) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        C18P.A10(parcel, this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        C18P.A0w(parcel, this.A02, i);
        ThreadKey threadKey = this.A01;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0C);
        ViewerContext viewerContext = this.A00;
        if (viewerContext == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            viewerContext.writeToParcel(parcel, i);
        }
    }
}
