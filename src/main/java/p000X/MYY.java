package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.pages.app.message.p2p.markaspaid.model.PagesMarkAsPaidP2pPaymentData;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.model.P2pThemeOrGiftWrap;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class MYY {
    public C47810Mod A00;

    public void A00(MGQ mgq, String str) {
        NxT nxT = this.A00.A00.A06;
        P2pPaymentData p2pPaymentData = nxT.A08;
        C2N6.A06(p2pPaymentData);
        if (p2pPaymentData == null) {
            throw AnonymousClass001.A0R("getAmount");
        }
        CurrencyAmount currencyAmount = p2pPaymentData.A01;
        String str2 = p2pPaymentData.A08;
        String str3 = p2pPaymentData.A09;
        PaymentMethod paymentMethod = p2pPaymentData.A04;
        InvoiceData invoiceData = p2pPaymentData.A02;
        String str4 = p2pPaymentData.A0A;
        MediaResource mediaResource = p2pPaymentData.A05;
        String str5 = p2pPaymentData.A0B;
        PagesMarkAsPaidP2pPaymentData pagesMarkAsPaidP2pPaymentData = p2pPaymentData.A00;
        String str6 = p2pPaymentData.A0C;
        String str7 = p2pPaymentData.A0D;
        String str8 = p2pPaymentData.A0E;
        ImmutableList immutableList = p2pPaymentData.A06;
        P2pThemeOrGiftWrap p2pThemeOrGiftWrap = p2pPaymentData.A03;
        Long l = p2pPaymentData.A07;
        HashSet hashSetA0y = C18N.A0y(p2pPaymentData.A0F);
        int iOrdinal = mgq.ordinal();
        if (iOrdinal == 1) {
            str6 = str;
        } else if (iOrdinal == 2) {
            str4 = str;
        } else if (iOrdinal == 3) {
            str2 = str;
        } else if (iOrdinal == 5) {
            str7 = str;
        }
        String str9 = str2;
        P2pPaymentData p2pPaymentData2 = new P2pPaymentData(pagesMarkAsPaidP2pPaymentData, currencyAmount, invoiceData, p2pThemeOrGiftWrap, paymentMethod, mediaResource, immutableList, l, str9, str3, str4, str5, str6, str7, str8, hashSetA0y);
        nxT.A08 = p2pPaymentData2;
        MY2 my2 = nxT.A07;
        my2.A04 = p2pPaymentData2;
        C4GG it = my2.A05.iterator();
        while (it.hasNext()) {
            ((N3y) it.next()).A0H(p2pPaymentData2);
        }
        my2.A00();
    }

    public void A01(PaymentMethod paymentMethod) {
        NxT nxT = this.A00.A00.A06;
        P2pPaymentData p2pPaymentData = nxT.A08;
        C2N6.A06(p2pPaymentData);
        if (p2pPaymentData == null) {
            throw AnonymousClass001.A0R("getAmount");
        }
        CurrencyAmount currencyAmount = p2pPaymentData.A01;
        String str = p2pPaymentData.A08;
        String str2 = p2pPaymentData.A09;
        InvoiceData invoiceData = p2pPaymentData.A02;
        String str3 = p2pPaymentData.A0A;
        MediaResource mediaResource = p2pPaymentData.A05;
        String str4 = p2pPaymentData.A0B;
        PagesMarkAsPaidP2pPaymentData pagesMarkAsPaidP2pPaymentData = p2pPaymentData.A00;
        String str5 = p2pPaymentData.A0C;
        String str6 = p2pPaymentData.A0D;
        String str7 = p2pPaymentData.A0E;
        P2pPaymentData p2pPaymentData2 = new P2pPaymentData(pagesMarkAsPaidP2pPaymentData, currencyAmount, invoiceData, p2pPaymentData.A03, paymentMethod, mediaResource, p2pPaymentData.A06, p2pPaymentData.A07, str, str2, str3, str4, str5, str6, str7, C18N.A0y(p2pPaymentData.A0F));
        nxT.A08 = p2pPaymentData2;
        MY2 my2 = nxT.A07;
        my2.A04 = p2pPaymentData2;
        C4GG it = my2.A05.iterator();
        while (it.hasNext()) {
            ((N3y) it.next()).A0H(p2pPaymentData2);
        }
        my2.A00();
    }
}
