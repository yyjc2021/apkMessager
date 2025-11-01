package p000X;

import android.net.Uri;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.business.commerce.model.retail.ReceiptCancellation;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.messaging.business.commerce.model.retail.RetailCarrier;
import com.facebook.messaging.business.commerce.model.retail.Shipment;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.messaging.model.share.ShareProperty;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.4n8 */
/* loaded from: classes4.dex */
public final class C100694n8 {
    public final C100704n9 A00 = (C100704n9) AbstractC272018e.A05(115128);

    @NeverInline
    public C100694n8() {
    }

    public static final C2L6 A00(LogoImage logoImage) {
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        if (logoImage != null) {
            Uri uri = logoImage.A02;
            c2l6A0v.A0r("url", uri != null ? String.valueOf(uri) : "");
            c2l6A0v.A0n(Property.ICON_TEXT_FIT_WIDTH, logoImage.A01);
            c2l6A0v.A0n(Property.ICON_TEXT_FIT_HEIGHT, logoImage.A00);
        }
        return c2l6A0v;
    }

    public static final C2L6 A01(RetailAddress retailAddress) {
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        if (retailAddress != null) {
            c2l6A0v.A0r("street_1", retailAddress.A06);
            c2l6A0v.A0r("street_2", retailAddress.A07);
            c2l6A0v.A0r(ServerW3CShippingAddressConstants.CITY, retailAddress.A02);
            c2l6A0v.A0r("state", retailAddress.A05);
            c2l6A0v.A0r("postal_code", retailAddress.A04);
            c2l6A0v.A0r("country", retailAddress.A03);
            c2l6A0v.A0r("timezone", retailAddress.A08);
            c2l6A0v.A0r(Location.LATITUDE, String.valueOf(retailAddress.A00));
            c2l6A0v.A0r("longitude", String.valueOf(retailAddress.A01));
        }
        return c2l6A0v;
    }

    public static final C2L6 A02(List list) {
        String string;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PlatformGenericAttachmentItem platformGenericAttachmentItem = (PlatformGenericAttachmentItem) it.next();
                C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                String str = platformGenericAttachmentItem.A0A;
                c2l6A0w2.A0r("location", str);
                c2l6A0w2.A0r("title", platformGenericAttachmentItem.A0G);
                c2l6A0w2.A0r("desc", platformGenericAttachmentItem.A07);
                c2l6A0w2.A0r("price", platformGenericAttachmentItem.A09);
                c2l6A0w2.A0r("quantity", String.valueOf(platformGenericAttachmentItem.A01));
                Uri uri = platformGenericAttachmentItem.A03;
                if (uri == null || (string = uri.toString()) == null) {
                    string = "";
                }
                c2l6A0w2.A0r("thumb_url", string);
                C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w3.A0r("metaline_1", platformGenericAttachmentItem.A0B);
                c2l6A0w3.A0r("metaline_2", platformGenericAttachmentItem.A0C);
                c2l6A0w3.A0r("metaline_3", platformGenericAttachmentItem.A0D);
                c2l6A0w2.A0i(c2l6A0w3, "metalines");
                c2l6A0w.A0i(c2l6A0w2, str);
            }
        }
        return c2l6A0w;
    }

    public Share A03(AbstractC38141kx abstractC38141kx) {
        OpenGraphActionRobotext openGraphActionRobotext;
        ShareMedia.Type typeValueOf;
        C24750yX.A0C(Collections.emptyList());
        C24750yX.A0C(Collections.emptyList());
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "fbid", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "name", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "shareableid", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "caption", null);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "description", null);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("media");
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = abstractC38141kxA0G.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kxA0G2 = (AbstractC38141kx) it.next();
            String strA0q6 = null;
            String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA0G2, "href", null);
            String strA0q8 = AbstractC93744aC.A0q(abstractC38141kxA0G2, "type", null);
            C24750yX.A0G(strA0q8, 0);
            try {
                typeValueOf = ShareMedia.Type.valueOf(AbstractC93754aD.A0t(strA0q8));
            } catch (IllegalArgumentException | NullPointerException unused) {
                typeValueOf = ShareMedia.Type.A04;
            }
            String strA0q9 = AbstractC93744aC.A0q(abstractC38141kxA0G2, "src", null);
            String str = "playable_src";
            if (abstractC38141kxA0G2.A0d("playable_src")) {
                strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0G2, str, null);
            } else if (abstractC38141kxA0G2.A0d("video")) {
                abstractC38141kxA0G2 = abstractC38141kxA0G2.A0G("video");
                str = "source_url";
                strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0G2, str, null);
            }
            builder.add((Object) new ShareMedia(typeValueOf, strA0q7, strA0q6, strA0q9, null));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0G(immutableListBuild, 0);
        String strA0q10 = AbstractC93744aC.A0q(abstractC38141kx, "href", null);
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("properties");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < abstractC38141kxA0G3.A08(); i++) {
            AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0G3.A0E(i);
            if (abstractC38141kxA0E.A0d("name") && abstractC38141kxA0E.A0d("text")) {
                String strA0q11 = AbstractC93744aC.A0q(abstractC38141kxA0E, "name", null);
                String strA0q12 = AbstractC93744aC.A0q(abstractC38141kxA0E, "text", null);
                String strA0q13 = AbstractC93744aC.A0q(abstractC38141kxA0E, "href", null);
                ShareProperty shareProperty = new ShareProperty();
                shareProperty.A01 = strA0q11;
                shareProperty.A02 = strA0q12;
                shareProperty.A00 = strA0q13;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(shareProperty);
            }
        }
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kx.A0G("robotext");
        if (abstractC38141kxA0G4 == null || (abstractC38141kxA0G4 instanceof C105504xM)) {
            openGraphActionRobotext = null;
        } else {
            String strA0q14 = AbstractC93744aC.A0q(abstractC38141kxA0G4, "robotext", null);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0G4.A0G("spans");
            for (int i2 = 0; i2 < abstractC38141kxA0G5.A08(); i2++) {
                AbstractC38141kx abstractC38141kxA0E2 = abstractC38141kxA0G5.A0E(i2);
                int iA02 = AbstractC93744aC.A02(abstractC38141kxA0E2, "start", 0);
                int iA022 = AbstractC93744aC.A02(abstractC38141kxA0E2, "end", 0) - iA02;
                OpenGraphActionRobotext.Span span = new OpenGraphActionRobotext.Span();
                span.start = iA02;
                span.length = iA022;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t2.add(span);
            }
            openGraphActionRobotext = new OpenGraphActionRobotext(strA0q14, arrayListA0t2);
        }
        return new Share(this.A00.A03(abstractC38141kx.A0G("commerce_data")), null, openGraphActionRobotext, null, AbstractC93744aC.A0q(abstractC38141kx, "attribution", null), strA0q4, null, AbstractC93744aC.A0q(abstractC38141kx, "deep_link_url", null), strA0q5, strA0q, strA0q10, strA0q2, null, null, null, null, strA0q3, null, immutableListBuild, arrayListA0t);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:110:0x00ed. Please report as an issue. */
    public C2L6 A04(Share share) {
        C2L6 c2l6;
        CommerceBubbleModel commerceBubbleModel;
        C2L6 c2l6A0w;
        ImmutableList immutableList;
        Shipment shipment;
        String string;
        String str;
        if (share == null) {
            return null;
        }
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w2.A0r("fbid", share.A0B);
        c2l6A0w2.A0r("name", share.A0D);
        c2l6A0w2.A0r("shareableid", share.A0H);
        c2l6A0w2.A0r("caption", share.A07);
        c2l6A0w2.A0r("description", share.A0A);
        c2l6A0w2.A0r("href", share.A0C);
        ImmutableList immutableList2 = share.A04;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        Iterator<E> it = immutableList2.iterator();
        while (it.hasNext()) {
            ShareMedia shareMedia = (ShareMedia) it.next();
            C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
            ShareMedia.Type type = shareMedia.A00;
            c2l6A0w3.A0r("type", type.toString());
            c2l6A0w3.A0r("src", shareMedia.A03);
            c2l6A0w3.A0r("href", shareMedia.A01);
            if (ShareMedia.Type.A05.equals(type) && (str = shareMedia.A02) != null) {
                c2l6A0w3.A0r("playable_src", str);
            }
            c77173i9.A0h(c2l6A0w3);
        }
        c2l6A0w2.A0i(c77173i9, "media");
        ImmutableList immutableList3 = share.A05;
        C77173i9 c77173i92 = new C77173i9(c38941mF);
        Iterator<E> it2 = immutableList3.iterator();
        while (it2.hasNext()) {
            ShareProperty shareProperty = (ShareProperty) it2.next();
            C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w4.A0r("name", shareProperty.A01);
            c2l6A0w4.A0r("text", shareProperty.A02);
            c2l6A0w4.A0r("href", shareProperty.A00);
            c77173i92.A0h(c2l6A0w4);
        }
        c2l6A0w2.A0i(c77173i92, "properties");
        OpenGraphActionRobotext openGraphActionRobotext = share.A02;
        if (openGraphActionRobotext == null) {
            c2l6 = null;
        } else {
            C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w5.A0r("robotext", openGraphActionRobotext.A00);
            C77173i9 c77173i93 = new C77173i9(c38941mF);
            for (OpenGraphActionRobotext.Span span : openGraphActionRobotext.A01) {
                C2L6 c2l6A0w6 = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w6.A0n("start", span.start);
                c2l6A0w6.A0n("end", span.start + span.length);
                c77173i93.A0h(c2l6A0w6);
            }
            c2l6A0w5.A0i(c77173i93, "spans");
            c2l6 = c2l6A0w5;
        }
        c2l6A0w2.A0i(c2l6, "robotext");
        c2l6A0w2.A0r("attribution", share.A06);
        c2l6A0w2.A0r("deep_link_url", share.A09);
        CommerceData commerceData = share.A00;
        C2L6 c2l6A0w7 = null;
        c2l6A0w7 = null;
        c2l6A0w7 = null;
        if (commerceData != null && (commerceBubbleModel = commerceData.A00) != null) {
            Integer numBLW = commerceBubbleModel.BLW();
            switch (numBLW.intValue()) {
                case 1:
                    Receipt receipt = (Receipt) commerceBubbleModel;
                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w.A0r("receipt_id", receipt.A0E);
                    c2l6A0w.A0r("order_id", receipt.A0H);
                    c2l6A0w.A0r("shipping_method", receipt.A0K);
                    c2l6A0w.A0r("payment_method", receipt.A0I);
                    String strA0s = AbstractC93754aD.A0s(receipt.A03);
                    if (strA0s == null) {
                        strA0s = "";
                    }
                    c2l6A0w.A0r("order_url", strA0s);
                    Uri uri = receipt.A02;
                    c2l6A0w.A0r("cancellation_url", uri != null ? uri.toString() : "");
                    c2l6A0w.A0i(A01(receipt.A05), "structured_address");
                    c2l6A0w.A0r("status", receipt.A0L);
                    c2l6A0w.A0r("total_cost", receipt.A0C);
                    c2l6A0w.A0r("total_tax", receipt.A0D);
                    c2l6A0w.A0r("shipping_cost", receipt.A0A);
                    c2l6A0w.A0r("subtotal", receipt.A0B);
                    c2l6A0w.A0r("order_time", receipt.A0G);
                    c2l6A0w.A0i(A00(receipt.A04), "partner_logo");
                    c2l6A0w.A0i(A02(receipt.A06), "items");
                    c2l6A0w.A0r("recipient_name", receipt.A0J);
                    c2l6A0w.A0r("account_holder_name", receipt.A09);
                    c2l6A0w.A0n("messenger_commerce_bubble_type", JDR.A00(numBLW));
                    c2l6A0w7 = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w7.A0i(c2l6A0w, "fb_object_contents");
                    break;
                case 2:
                    ReceiptCancellation receiptCancellation = (ReceiptCancellation) commerceBubbleModel;
                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w.A0r("cancellation_id", receiptCancellation.A04);
                    Receipt receipt2 = receiptCancellation.A01;
                    c2l6A0w.A0r("receipt_id", receipt2 != null ? receipt2.A0E : null);
                    c2l6A0w.A0r("order_id", receipt2 != null ? receipt2.A0H : null);
                    c2l6A0w.A0i(A00(receipt2 != null ? receipt2.A04 : null), "partner_logo");
                    immutableList = receiptCancellation.A02;
                    c2l6A0w.A0i(A02(immutableList), "items");
                    c2l6A0w.A0n("messenger_commerce_bubble_type", JDR.A00(numBLW));
                    c2l6A0w7 = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w7.A0i(c2l6A0w, "fb_object_contents");
                    break;
                case 3:
                case 9:
                    shipment = (Shipment) commerceBubbleModel;
                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w.A0r("shipment_id", shipment.A0E);
                    c2l6A0w.A0r("receipt_id", shipment.A0F);
                    c2l6A0w.A0r("tracking_number", shipment.A0H);
                    c2l6A0w.A0r("carrier", shipment.A07.A03);
                    Uri uri2 = shipment.A03;
                    c2l6A0w.A0r("carrier_tracking_url", uri2 != null ? uri2.toString() : "");
                    c2l6A0w.A0r("ship_date", String.valueOf(shipment.A02 / 1000));
                    c2l6A0w.A0r("display_ship_date", shipment.A0D);
                    c2l6A0w.A0i(A01(shipment.A06), "origin");
                    c2l6A0w.A0i(A01(shipment.A05), "destination");
                    long j = shipment.A01;
                    c2l6A0w.A0r("estimated_delivery_time", j != 0 ? String.valueOf(j / 1000) : "");
                    c2l6A0w.A0r("estimated_delivery_display_time", shipment.A0C);
                    long j2 = shipment.A00;
                    c2l6A0w.A0r("delayed_delivery_time", j2 != 0 ? String.valueOf(j2 / 1000) : "");
                    c2l6A0w.A0r("delayed_delivery_display_time", shipment.A0B);
                    c2l6A0w.A0r("service_type", shipment.A0G);
                    c2l6A0w.A0i(A00(shipment.A04), "carrier_logo");
                    immutableList = shipment.A08;
                    c2l6A0w.A0i(A02(immutableList), "items");
                    c2l6A0w.A0n("messenger_commerce_bubble_type", JDR.A00(numBLW));
                    c2l6A0w7 = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w7.A0i(c2l6A0w, "fb_object_contents");
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                    ShipmentTrackingEvent shipmentTrackingEvent = (ShipmentTrackingEvent) commerceBubbleModel;
                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w.A0r("id", shipmentTrackingEvent.A06);
                    shipment = shipmentTrackingEvent.A02;
                    c2l6A0w.A0r("tracking_number", shipment != null ? shipment.A0H : null);
                    c2l6A0w.A0r("timestamp", String.valueOf(AbstractC93734aB.A07(shipmentTrackingEvent.A00)));
                    c2l6A0w.A0r("display_time", shipmentTrackingEvent.A05);
                    c2l6A0w.A0i(A01(shipmentTrackingEvent.A01), "tracking_event_location");
                    if (shipment != null) {
                        c2l6A0w.A0r("shipment_id", shipment.A0E);
                        RetailCarrier retailCarrier = shipment.A07;
                        c2l6A0w.A0r("carrier", retailCarrier.A03);
                        Uri uri3 = retailCarrier.A00;
                        if (uri3 == null || (string = uri3.toString()) == null) {
                            string = "";
                        }
                        c2l6A0w.A0r("carrier_tracking_url", string);
                        c2l6A0w.A0i(A00(retailCarrier.A01), "carrier_logo");
                        c2l6A0w.A0r("service_type", shipment.A0G);
                        immutableList = shipment.A08;
                        c2l6A0w.A0i(A02(immutableList), "items");
                    }
                    c2l6A0w.A0n("messenger_commerce_bubble_type", JDR.A00(numBLW));
                    c2l6A0w7 = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w7.A0i(c2l6A0w, "fb_object_contents");
                    break;
            }
        }
        c2l6A0w2.A0i(c2l6A0w7, "commerce_data");
        return c2l6A0w2;
    }
}
