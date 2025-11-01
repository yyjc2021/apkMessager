package p000X;

import android.net.Uri;
import android.os.Parcelable;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.commerce.model.retail.AgentItemSuggestion;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.business.commerce.model.retail.ReceiptCancellation;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JDS {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CommerceData A00(I8V i8v) {
        Integer num;
        Uri uriA04;
        ImmutableList immutableListA1H;
        Uri uriA042;
        Parcelable shipmentTrackingEvent;
        Uri uriA043;
        Uri uriA044;
        String typeName = i8v.getTypeName();
        if (typeName != null) {
            switch (typeName.hashCode()) {
                case -1649510526:
                    if (typeName.equals(ECE.A00(350))) {
                        int iA01 = 0;
                        ArrayList arrayListA0t = null;
                        String strA0m = i8v.A0m();
                        String strA0t = i8v.A0t(204158082);
                        String strA0t2 = i8v.A0t(2033945320);
                        if (strA0t2 == null || strA0t2.length() == 0) {
                            uriA04 = null;
                        } else {
                            try {
                                uriA04 = C0C4.A04(strA0t2);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                                uriA04 = null;
                            }
                        }
                        String strA0t3 = i8v.A0t(-892481550);
                        String strA0t4 = i8v.A0t(110549828);
                        String strA0t5 = i8v.A0t(789711435);
                        RetailAddress retailAddressA02 = C41959JsU.A02((C38023I4q) i8v.A0L(818275078, C38023I4q.class, 98323935));
                        LogoImage logoImageA00 = C41959JsU.A00(i8v);
                        C58462jc c58462jcA0K = C18N.A0K(i8v, -1625150076, -1759282168);
                        if (c58462jcA0K != null && (immutableListA1H = c58462jcA0K.A1H()) != null) {
                            iA01 = AbstractC22354AkF.A01(c58462jcA0K);
                            arrayListA0t = AnonymousClass001.A0t();
                            C4GG c4ggA0e = C18N.A0e(immutableListA1H);
                            while (c4ggA0e.hasNext()) {
                                AbstractC41090Jbz.A01(arrayListA0t, c4ggA0e);
                            }
                        }
                        shipmentTrackingEvent = new Receipt(null, uriA04, logoImageA00, retailAddressA02, null, null, null, strA0t4, null, strA0m, i8v.A0t(2072725154), null, strA0t, strA0t5, null, null, strA0t3, arrayListA0t, null, iA01, 0, false);
                        break;
                    }
                    break;
                case -1039777287:
                    if (typeName.equals(ECE.A00(349))) {
                        int iA012 = 0;
                        ArrayList arrayListA0t2 = null;
                        Receipt receipt = null;
                        String strA0m2 = i8v.A0m();
                        HT4 ht4A0J = C18N.A0J(i8v, C38015I4i.class, 1082290744, -1278618123);
                        if (ht4A0J != null) {
                            String strA0m3 = ht4A0J.A0m();
                            String strA0t6 = ht4A0J.A0t(204158082);
                            String strA0t7 = ht4A0J.A0t(2033945320);
                            if (strA0t7 == null || strA0t7.length() == 0) {
                                uriA042 = null;
                            } else {
                                try {
                                    uriA042 = C0C4.A04(strA0t7);
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                    uriA042 = null;
                                }
                            }
                            receipt = new Receipt(null, uriA042, C41959JsU.A00(ht4A0J), null, null, null, null, ht4A0J.A0t(110549828), null, strA0m3, ht4A0J.A0t(2072725154), null, strA0t6, null, null, null, ht4A0J.A0t(-892481550), null, null, 0, 0, false);
                        }
                        C58462jc c58462jcA0K2 = C18N.A0K(i8v, 1926787922, -1340058660);
                        if (c58462jcA0K2 != null) {
                            iA012 = AbstractC22354AkF.A01(c58462jcA0K2);
                            arrayListA0t2 = AnonymousClass001.A0t();
                            ImmutableList immutableListA1H2 = c58462jcA0K2.A1H();
                            if (immutableListA1H2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C4GG c4ggA0e2 = C18N.A0e(immutableListA1H2);
                            while (c4ggA0e2.hasNext()) {
                                AbstractC41090Jbz.A01(arrayListA0t2, c4ggA0e2);
                            }
                        }
                        shipmentTrackingEvent = new ReceiptCancellation(receipt, strA0m2, arrayListA0t2, iA012);
                        break;
                    }
                    break;
                case 558867059:
                    if (typeName.equals(ECE.A00(352))) {
                        C41959JsU c41959JsU = C41174JdO.A00;
                        String strA0m4 = i8v.A0m();
                        String strA0t8 = i8v.A0t(1413260879);
                        EnumC39963Ixk enumC39963Ixk = (EnumC39963Ixk) i8v.A0h(EnumC39963Ixk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 778996493);
                        if (enumC39963Ixk != null) {
                            switch (enumC39963Ixk.ordinal()) {
                                case 2:
                                    num = C0RG.A03;
                                    break;
                                case 3:
                                    num = C0RG.A0C;
                                    break;
                                case 4:
                                case 5:
                                default:
                                    num = C0RG.A00;
                                    break;
                                case 6:
                                    num = C0RG.A01;
                                    break;
                                case 7:
                                    num = C0RG.A0N;
                                    break;
                                case 8:
                                    num = C0RG.A02;
                                    break;
                                case 9:
                                    num = C0RG.A1O;
                                    break;
                                case 10:
                                    num = C0RG.A15;
                                    break;
                                case 11:
                                    num = C0RG.A1G;
                                    break;
                                case 12:
                                    num = C0RG.A0Y;
                                    break;
                                case 13:
                                    num = C0RG.A0j;
                                    break;
                                case 14:
                                    num = C0RG.A0u;
                                    break;
                            }
                            String strA0t9 = i8v.A0t(176796263);
                            RetailAddress retailAddressA022 = C41959JsU.A02((C38023I4q) i8v.A0L(684593773, C38023I4q.class, 98323935));
                            I8J i8j = (I8J) i8v.A0L(-516329062, I8J.class, -32165649);
                            shipmentTrackingEvent = new ShipmentTrackingEvent(retailAddressA022, i8j != null ? c41959JsU.A03(i8j) : null, num, strA0t8, strA0t9, strA0m4, 0L);
                            break;
                        }
                    }
                    break;
                case 697177488:
                    if (typeName.equals(ECE.A00(351))) {
                        shipmentTrackingEvent = C41174JdO.A00.A03(i8v);
                        break;
                    }
                    break;
                case 1851543484:
                    if (typeName.equals(ECE.A00(98))) {
                        String strA0m5 = i8v.A0m();
                        String strA0l = i8v.A0l();
                        String strA0j = i8v.A0j();
                        String strA0t10 = i8v.A0t(-877823861);
                        if (strA0t10 == null || strA0t10.length() == 0) {
                            uriA043 = null;
                        } else {
                            try {
                                uriA043 = C0C4.A04(strA0t10);
                            } catch (SecurityException | UnsupportedOperationException unused3) {
                                uriA043 = null;
                            }
                        }
                        String str = null;
                        PlatformGenericAttachmentItem platformGenericAttachmentItem = new PlatformGenericAttachmentItem(null, uriA043, null, AbstractC121895oX.A00((C121885oW) i8v.A0L(1624984052, C121885oW.class, 423528630)), null, null, null, strA0m5, strA0j, i8v.A0t(1247651182), null, null, strA0l, null, 0.0f, 0);
                        String strA0t11 = i8v.A0t(486946241);
                        if (strA0t11 == null || strA0t11.length() == 0) {
                            uriA044 = null;
                        } else {
                            try {
                                uriA044 = C0C4.A04(strA0t11);
                            } catch (SecurityException | UnsupportedOperationException unused4) {
                                uriA044 = null;
                            }
                        }
                        String strA0t12 = i8v.A0t(2099726350);
                        String strA0t13 = i8v.A0t(1280954951);
                        HT4 ht4A0J2 = C18N.A0J(i8v, C58462jc.class, -786681338, 1033109522);
                        if (ht4A0J2 != null) {
                            Enum enumA0h = ht4A0J2.A0h(EnumC56804SWm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1605199558);
                            strValueOf = enumA0h != null ? String.valueOf(enumA0h) : null;
                            String strA0m6 = ht4A0J2.A0m();
                            if (strA0m6 != null && strA0m6.length() != 0) {
                                str = strA0m6;
                            }
                        }
                        AgentItemSuggestion agentItemSuggestion = new AgentItemSuggestion();
                        agentItemSuggestion.A02 = C0RG.A03;
                        agentItemSuggestion.A01 = platformGenericAttachmentItem;
                        agentItemSuggestion.A00 = uriA044;
                        agentItemSuggestion.A05 = strValueOf;
                        agentItemSuggestion.A04 = str;
                        agentItemSuggestion.A06 = strA0t12;
                        agentItemSuggestion.A03 = strA0t13;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        shipmentTrackingEvent = agentItemSuggestion;
                        break;
                    }
                    break;
            }
            ShipmentTrackingEvent shipmentTrackingEvent2 = (CommerceBubbleModel) shipmentTrackingEvent;
            if (shipmentTrackingEvent2 == null) {
                return null;
            }
            CommerceData commerceData = new CommerceData();
            commerceData.A00 = shipmentTrackingEvent2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return commerceData;
        }
        throw AnonymousClass001.A0P("Unsupported graphql model.");
    }
}
