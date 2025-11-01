package p000X;

import android.net.Uri;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.messaging.business.commerce.model.retail.RetailCarrier;
import com.facebook.messaging.business.commerce.model.retail.Shipment;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.JsU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41959JsU {
    public static LogoImage A00(HT4 ht4) {
        return A01((C58462jc) ht4.A0L(161701570, C58462jc.class, 2132723742));
    }

    public static final LogoImage A01(C58462jc c58462jc) {
        Uri uriA04;
        if (c58462jc == null) {
            return null;
        }
        String strA0n = c58462jc.A0n();
        if (strA0n == null || strA0n.length() == 0) {
            uriA04 = null;
        } else {
            uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0n);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        int intValue = c58462jc.getIntValue(113126854);
        int intValue2 = c58462jc.getIntValue(-1221029593);
        LogoImage logoImage = new LogoImage();
        logoImage.A02 = uriA04;
        logoImage.A01 = intValue;
        logoImage.A00 = intValue2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return logoImage;
    }

    public static final RetailAddress A02(C38023I4q c38023I4q) {
        if (c38023I4q == null) {
            return null;
        }
        ImmutableList immutableListA0Z = c38023I4q.A0Z(-1881886512);
        String str = immutableListA0Z.isEmpty() ? null : (String) C18N.A0p(immutableListA0Z);
        String strA0w = immutableListA0Z.size() > 1 ? C18N.A0w(immutableListA0Z, 1) : null;
        String strA0t = c38023I4q.A0t(3053931);
        String strA0t2 = c38023I4q.A0t(109757585);
        String strA0t3 = c38023I4q.A0t(957831062);
        String strA0t4 = c38023I4q.A0t(-2053263135);
        String strA0t5 = c38023I4q.A0t(-2076227591);
        double doubleValue = c38023I4q.getDoubleValue(-1439978388);
        double doubleValue2 = c38023I4q.getDoubleValue(137365935);
        RetailAddress retailAddress = new RetailAddress();
        retailAddress.A06 = str;
        retailAddress.A07 = strA0w;
        retailAddress.A02 = strA0t;
        retailAddress.A05 = strA0t2;
        retailAddress.A04 = strA0t4;
        retailAddress.A03 = strA0t3;
        retailAddress.A08 = strA0t5;
        retailAddress.A00 = doubleValue;
        retailAddress.A01 = doubleValue2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return retailAddress;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Shipment A03(L0a l0a) {
        Uri uriA04;
        ImmutableList immutableListA0a;
        Integer num;
        RetailCarrier retailCarrier = null;
        ArrayList arrayListA0t = null;
        ArrayList arrayList = null;
        HT4 ht4 = (HT4) l0a;
        String strA0m = ht4.A0m();
        String strA0t = ht4.A0t(1234304940);
        String strA0t2 = ht4.A0t(-133689903);
        HT4 ht4A0J = C18N.A0J(ht4, C58462jc.class, 37012412, 1787245264);
        if (ht4A0J != null) {
            String strA0l = ht4A0J.A0l();
            LogoImage logoImageA01 = A01(C18N.A0K(ht4A0J, 3327403, 2132723742));
            HT4 ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, -1414494687, 403209445);
            retailCarrier = new RetailCarrier(null, logoImageA01, ht4A0J2 != null ? ht4A0J2.A0k() : null, strA0l);
        }
        String strA0t3 = ht4.A0t(-1790738994);
        if (strA0t3 == null || strA0t3.length() == 0) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(strA0t3);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        String strA0t4 = ht4.A0t(821202551);
        RetailAddress retailAddressA02 = A02(l0a.AfD());
        RetailAddress retailAddressA022 = A02((C38023I4q) ht4.A0L(-984474454, C38023I4q.class, 98323935));
        String strA0t5 = ht4.A0t(1880935298);
        String strA0t6 = ht4.A0t(582875432);
        String strA0t7 = ht4.A0t(1155049153);
        LogoImage logoImageA012 = ht4A0J != null ? A01(C18N.A0K(ht4A0J, 3327403, 2132723742)) : null;
        C38016I4j c38016I4jBAw = l0a.BAw();
        if (c38016I4jBAw != null) {
            arrayListA0t = AnonymousClass001.A0t();
            ImmutableList immutableListA0a2 = c38016I4jBAw.A0a(1203327745, I8I.class);
            if (immutableListA0a2 != null) {
                C4GG c4ggA0e = C18N.A0e(immutableListA0a2);
                while (c4ggA0e.hasNext()) {
                    AbstractC41090Jbz.A01(arrayListA0t, c4ggA0e);
                }
            }
        }
        HT4 ht4A0J3 = C18N.A0J(ht4, C58462jc.class, 1849648892, -590829585);
        if (ht4A0J3 != null && (immutableListA0a = ht4A0J3.A0a(1194641906, I8H.class)) != null) {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            C4GG c4ggA0e2 = C18N.A0e(immutableListA0a);
            while (c4ggA0e2.hasNext()) {
                Object obj = (L0N) c4ggA0e2.next();
                if (obj != null) {
                    HT4 ht42 = (HT4) obj;
                    String strA0m2 = ht42.A0m();
                    String strA0t8 = ht42.A0t(1413260879);
                    EnumC39963Ixk enumC39963Ixk = (EnumC39963Ixk) ht42.A0h(EnumC39963Ixk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 778996493);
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
                        arrayListA0t2.add(new ShipmentTrackingEvent(A02((C38023I4q) ht42.A0L(684593773, C38023I4q.class, 98323935)), null, num, strA0t8, ht42.A0t(176796263), strA0m2, 0L));
                    }
                }
            }
            arrayList = arrayListA0t2;
        }
        return new Shipment(uriA04, logoImageA012, retailAddressA022, retailAddressA02, retailCarrier, strA0t6, strA0t5, strA0t4, strA0m, strA0t, strA0t7, strA0t2, arrayListA0t, arrayList, 0L, 0L, 0L);
    }
}
