package com.facebook.payments.p2p.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.pages.app.message.p2p.markaspaid.model.PagesMarkAsPaidP2pPaymentData;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2p.model.P2pThemeOrGiftWrap;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class P2pPaymentData implements Parcelable {
    public static volatile CurrencyAmount A0G;
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(34);
    public PagesMarkAsPaidP2pPaymentData A00;
    public CurrencyAmount A01;
    public InvoiceData A02;
    public P2pThemeOrGiftWrap A03;
    public PaymentMethod A04;
    public MediaResource A05;
    public ImmutableList A06;
    public Long A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public Set A0F;

    public P2pPaymentData(PagesMarkAsPaidP2pPaymentData pagesMarkAsPaidP2pPaymentData, CurrencyAmount currencyAmount, InvoiceData invoiceData, P2pThemeOrGiftWrap p2pThemeOrGiftWrap, PaymentMethod paymentMethod, MediaResource mediaResource, ImmutableList immutableList, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, Set set) {
        this.A01 = currencyAmount;
        this.A08 = str;
        this.A09 = str2;
        this.A04 = paymentMethod;
        this.A02 = invoiceData;
        this.A0A = str3;
        this.A05 = mediaResource;
        this.A0B = str4;
        this.A00 = pagesMarkAsPaidP2pPaymentData;
        this.A0C = str5;
        this.A0D = str6;
        this.A0E = str7;
        C2N6.A07(immutableList, "targetUsers");
        this.A06 = immutableList;
        this.A03 = p2pThemeOrGiftWrap;
        this.A07 = l;
        this.A0F = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public CurrencyAmount A00() {
        if (this.A0F.contains("amount")) {
            return this.A01;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = new CurrencyAmount("USD", 0L);
                }
            }
        }
        return A0G;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2pPaymentData) {
                P2pPaymentData p2pPaymentData = (P2pPaymentData) obj;
                if (!C24750yX.areEqual(A00(), p2pPaymentData.A00()) || !C24750yX.areEqual(this.A08, p2pPaymentData.A08) || !C24750yX.areEqual(this.A09, p2pPaymentData.A09) || !C24750yX.areEqual(this.A04, p2pPaymentData.A04) || !C24750yX.areEqual(this.A02, p2pPaymentData.A02) || !C24750yX.areEqual(this.A0A, p2pPaymentData.A0A) || !C24750yX.areEqual(this.A05, p2pPaymentData.A05) || !C24750yX.areEqual(this.A0B, p2pPaymentData.A0B) || !C24750yX.areEqual(this.A00, p2pPaymentData.A00) || !C24750yX.areEqual(this.A0C, p2pPaymentData.A0C) || !C24750yX.areEqual(this.A0D, p2pPaymentData.A0D) || !C24750yX.areEqual(this.A0E, p2pPaymentData.A0E) || !C24750yX.areEqual(this.A06, p2pPaymentData.A06) || !C24750yX.areEqual(this.A03, p2pPaymentData.A03) || !C24750yX.areEqual(this.A07, p2pPaymentData.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A03, C2N6.A04(this.A06, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A00, C2N6.A04(this.A0B, C2N6.A04(this.A05, C2N6.A04(this.A0A, C2N6.A04(this.A02, C2N6.A04(this.A04, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A03(A00())))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A01, i);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A0w(parcel, this.A04, i);
        C18P.A0w(parcel, this.A02, i);
        C18P.A10(parcel, this.A0A);
        MediaResource mediaResource = this.A05;
        if (mediaResource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaResource.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0B);
        PagesMarkAsPaidP2pPaymentData pagesMarkAsPaidP2pPaymentData = this.A00;
        if (pagesMarkAsPaidP2pPaymentData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            pagesMarkAsPaidP2pPaymentData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        C18P.A10(parcel, this.A0E);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A06);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((User) c4ggA0a.next(), i);
        }
        P2pThemeOrGiftWrap p2pThemeOrGiftWrap = this.A03;
        if (p2pThemeOrGiftWrap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            p2pThemeOrGiftWrap.writeToParcel(parcel, i);
        }
        C18P.A0z(parcel, this.A07);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0F);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
