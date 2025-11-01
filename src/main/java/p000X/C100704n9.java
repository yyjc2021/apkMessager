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
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.4n9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100704n9 {
    public static final LogoImage A00(AbstractC38141kx abstractC38141kx) {
        if (abstractC38141kx == null) {
            return null;
        }
        Uri uriA04 = null;
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("url"), null);
        if (strA0J != null && strA0J.length() != 0) {
            try {
                uriA04 = C0C4.A04(strA0J);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        int iA02 = C0FA.A02(abstractC38141kx.A0G(Property.ICON_TEXT_FIT_WIDTH), 0);
        int iA022 = AbstractC93744aC.A02(abstractC38141kx, Property.ICON_TEXT_FIT_HEIGHT, 0);
        LogoImage logoImage = new LogoImage();
        logoImage.A02 = uriA04;
        logoImage.A01 = iA02;
        logoImage.A00 = iA022;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return logoImage;
    }

    public static final RetailAddress A01(AbstractC38141kx abstractC38141kx) {
        if (abstractC38141kx == null) {
            return null;
        }
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("street_1"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "street_2", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, ServerW3CShippingAddressConstants.CITY, null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "state", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "postal_code", null);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "country", null);
        String strA0q6 = AbstractC93744aC.A0q(abstractC38141kx, "timezone", null);
        double dA00 = C0FA.A00(abstractC38141kx.A0G(Location.LATITUDE));
        double dA002 = C0FA.A00(abstractC38141kx.A0G("longitude"));
        RetailAddress retailAddress = new RetailAddress();
        retailAddress.A06 = strA0J;
        retailAddress.A07 = strA0q;
        retailAddress.A02 = strA0q2;
        retailAddress.A05 = strA0q3;
        retailAddress.A04 = strA0q4;
        retailAddress.A03 = strA0q5;
        retailAddress.A08 = strA0q6;
        retailAddress.A00 = dA00;
        retailAddress.A01 = dA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return retailAddress;
    }

    public static final List A02(AbstractC38141kx abstractC38141kx) {
        Uri uriA04;
        if (abstractC38141kx == null || abstractC38141kx.A08() == 0) {
            return C17700kr.A00;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = abstractC38141kx.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) it.next();
            String strA0q = null;
            String strA0q2 = null;
            String strA0q3 = null;
            String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx2, "location", null);
            String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx2, "title", null);
            String strA0q6 = AbstractC93744aC.A0q(abstractC38141kx2, "desc", null);
            String strA0q7 = AbstractC93744aC.A0q(abstractC38141kx2, "price", null);
            int iA02 = AbstractC93754aD.A02(abstractC38141kx2, "quantity");
            String strA0q8 = AbstractC93744aC.A0q(abstractC38141kx2, "thumb_url", null);
            if (strA0q8 == null || strA0q8.length() == 0) {
                uriA04 = null;
            } else {
                try {
                    uriA04 = C0C4.A04(strA0q8);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
            }
            AbstractC38141kx abstractC38141kxA0G = abstractC38141kx2.A0G("metalines");
            if (abstractC38141kxA0G != null) {
                strA0q = AbstractC93744aC.A0q(abstractC38141kxA0G, "metaline_1", null);
                strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0G, "metaline_2", null);
                strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0G, "metaline_3", null);
            }
            builder.add((Object) new PlatformGenericAttachmentItem(null, uriA04, null, null, strA0q6, null, strA0q7, strA0q4, strA0q, strA0q2, strA0q3, null, strA0q5, null, 0.0f, iA02));
        }
        return C1C4.A01(builder);
    }

    public final CommerceData A03(AbstractC38141kx abstractC38141kx) {
        CommerceBubbleModel shipmentTrackingEvent;
        Uri uriA04;
        CommerceData commerceData;
        Uri uriA042;
        Uri uriA043;
        Uri uriA044;
        Uri uriA045;
        AbstractC38141kx abstractC38141kxA0G;
        AbstractC38141kx abstractC38141kx2 = abstractC38141kx;
        AbstractC38141kx abstractC38141kx3 = null;
        if (abstractC38141kx != null && abstractC38141kx2.A0Y() && abstractC38141kx2.A08() != 0 && ((abstractC38141kx2.A0d("fb_object_contents") || (abstractC38141kx2 = (AbstractC38141kx) abstractC38141kx2.iterator().next()) != null) && abstractC38141kx2.A0Y() && (abstractC38141kxA0G = abstractC38141kx2.A0G("fb_object_contents")) != null && abstractC38141kxA0G.A08() != 0)) {
            abstractC38141kx3 = abstractC38141kxA0G;
        }
        if (abstractC38141kx3 != null) {
            AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx3.A0G("messenger_commerce_bubble_type");
            Integer numA00 = abstractC38141kxA0G2 == null ? C0RG.A00 : AbstractC41091Jc0.A00(C0FA.A02(abstractC38141kxA0G2, 0));
            switch (numA00.intValue()) {
                case 1:
                    String strA0q = AbstractC93744aC.A0q(abstractC38141kx3, "receipt_id", null);
                    String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx3, "order_id", null);
                    String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx3, "shipping_method", null);
                    String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx3, "payment_method", null);
                    String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx3, "order_url", null);
                    if (strA0q5 == null || strA0q5.length() == 0) {
                        uriA042 = null;
                    } else {
                        try {
                            uriA042 = C0C4.A04(strA0q5);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                            uriA042 = null;
                        }
                    }
                    String strA0q6 = AbstractC93744aC.A0q(abstractC38141kx3, "cancellation_url", null);
                    if (strA0q6 == null || strA0q6.length() == 0) {
                        uriA043 = null;
                    } else {
                        try {
                            uriA043 = C0C4.A04(strA0q6);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                            uriA043 = null;
                        }
                    }
                    RetailAddress retailAddressA01 = A01(abstractC38141kx3.A0G("structured_address"));
                    String strA0q7 = AbstractC93744aC.A0q(abstractC38141kx3, "status", null);
                    shipmentTrackingEvent = new Receipt(uriA043, uriA042, A00(abstractC38141kx3.A0G("partner_logo")), retailAddressA01, AbstractC93744aC.A0q(abstractC38141kx3, "account_holder_name", null), AbstractC93744aC.A0q(abstractC38141kx3, "shipping_cost", null), AbstractC93744aC.A0q(abstractC38141kx3, "subtotal", null), AbstractC93744aC.A0q(abstractC38141kx3, "total_cost", null), AbstractC93744aC.A0q(abstractC38141kx3, "total_tax", null), strA0q, null, AbstractC93744aC.A0q(abstractC38141kx3, "order_time", null), strA0q2, strA0q4, AbstractC93744aC.A0q(abstractC38141kx3, "recipient_name", null), strA0q3, strA0q7, A02(abstractC38141kx3.A0G("items")), null, 0, 0, false);
                    commerceData = new CommerceData();
                    commerceData.A00 = shipmentTrackingEvent;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return commerceData;
                case 2:
                    shipmentTrackingEvent = new ReceiptCancellation(new Receipt(null, null, A00(abstractC38141kx3.A0G("partner_logo")), null, null, null, null, null, null, AbstractC93744aC.A0q(abstractC38141kx3, "receipt_id", null), null, null, AbstractC93744aC.A0q(abstractC38141kx3, "order_id", null), null, null, null, null, null, null, 0, 0, false), AbstractC93744aC.A0q(abstractC38141kx3, "cancellation_id", null), A02(abstractC38141kx3.A0G("items")), 0);
                    commerceData = new CommerceData();
                    commerceData.A00 = shipmentTrackingEvent;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return commerceData;
                case 3:
                case 9:
                    String strA0q8 = AbstractC93744aC.A0q(abstractC38141kx3, "carrier", null);
                    LogoImage logoImageA00 = A00(abstractC38141kx3.A0G("carrier_logo"));
                    String strA0q9 = AbstractC93744aC.A0q(abstractC38141kx3, "carrier_tracking_url", null);
                    if (strA0q9 == null || strA0q9.length() == 0) {
                        uriA044 = null;
                    } else {
                        try {
                            uriA044 = C0C4.A04(strA0q9);
                        } catch (SecurityException | UnsupportedOperationException unused3) {
                            uriA044 = null;
                        }
                    }
                    RetailCarrier retailCarrier = new RetailCarrier(uriA044, logoImageA00, null, strA0q8);
                    String strA0q10 = AbstractC93744aC.A0q(abstractC38141kx3, "shipment_id", null);
                    String strA0q11 = AbstractC93744aC.A0q(abstractC38141kx3, "receipt_id", null);
                    String strA0q12 = AbstractC93744aC.A0q(abstractC38141kx3, "tracking_number", null);
                    if (strA0q9 == null || strA0q9.length() == 0) {
                        uriA045 = null;
                    } else {
                        try {
                            uriA045 = C0C4.A04(strA0q9);
                        } catch (SecurityException | UnsupportedOperationException unused4) {
                            uriA045 = null;
                        }
                    }
                    String strA0q13 = AbstractC93744aC.A0q(abstractC38141kx3, "ship_date", null);
                    long j = 0;
                    long j2 = strA0q13 != null ? Long.parseLong(strA0q13) : 0L;
                    String strA0q14 = AbstractC93744aC.A0q(abstractC38141kx3, "display_ship_date", null);
                    RetailAddress retailAddressA012 = A01(abstractC38141kx3.A0G("origin"));
                    RetailAddress retailAddressA013 = A01(abstractC38141kx3.A0G("destination"));
                    String strA0q15 = AbstractC93744aC.A0q(abstractC38141kx3, "estimated_delivery_time", null);
                    long j3 = (strA0q15 == null || strA0q15.length() == 0) ? 0L : Long.parseLong(strA0q15) * 1000;
                    String strA0q16 = AbstractC93744aC.A0q(abstractC38141kx3, "estimated_delivery_display_time", null);
                    String strA0q17 = AbstractC93744aC.A0q(abstractC38141kx3, "delayed_delivery_time", null);
                    if (strA0q17 != null && strA0q17.length() != 0) {
                        j = Long.parseLong(strA0q17) * 1000;
                    }
                    Shipment shipment = new Shipment(uriA045, logoImageA00, retailAddressA013, retailAddressA012, retailCarrier, AbstractC93744aC.A0q(abstractC38141kx3, "delayed_delivery_display_time", null), strA0q16, strA0q14, strA0q10, strA0q11, AbstractC93744aC.A0q(abstractC38141kx3, "service_type", null), strA0q12, A02(abstractC38141kx3.A0G("items")), null, j, j3, j2);
                    commerceData = new CommerceData();
                    commerceData.A00 = shipment;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return commerceData;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                    Shipment shipment2 = null;
                    String strA0q18 = AbstractC93744aC.A0q(abstractC38141kx3, "id", null);
                    String strA0q19 = AbstractC93744aC.A0q(abstractC38141kx3, "timestamp", null);
                    long j4 = strA0q19 != null ? Long.parseLong(strA0q19) : 0L;
                    String strA0q20 = AbstractC93744aC.A0q(abstractC38141kx3, "display_time", null);
                    RetailAddress retailAddressA014 = A01(abstractC38141kx3.A0G("tracking_event_location"));
                    if (abstractC38141kx3.A0G("shipment_id") != null) {
                        String strA0q21 = AbstractC93744aC.A0q(abstractC38141kx3, "carrier", null);
                        LogoImage logoImageA002 = A00(abstractC38141kx3.A0G("carrier_logo"));
                        String strA0q22 = AbstractC93744aC.A0q(abstractC38141kx3, "carrier_tracking_url", null);
                        if (strA0q22 == null || strA0q22.length() == 0) {
                            uriA04 = null;
                        } else {
                            try {
                                uriA04 = C0C4.A04(strA0q22);
                            } catch (SecurityException | UnsupportedOperationException unused5) {
                                uriA04 = null;
                            }
                        }
                        shipment2 = new Shipment(null, null, null, null, new RetailCarrier(uriA04, logoImageA002, null, strA0q21), null, null, null, AbstractC93744aC.A0q(abstractC38141kx3, "shipment_id", null), null, AbstractC93744aC.A0q(abstractC38141kx3, "service_type", null), AbstractC93744aC.A0q(abstractC38141kx3, "tracking_number", null), A02(abstractC38141kx3.A0G("items")), null, 0L, 0L, 0L);
                    }
                    shipmentTrackingEvent = new ShipmentTrackingEvent(retailAddressA014, shipment2, numA00, null, strA0q20, strA0q18, j4);
                    commerceData = new CommerceData();
                    commerceData.A00 = shipmentTrackingEvent;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return commerceData;
            }
        }
        return null;
    }
}
