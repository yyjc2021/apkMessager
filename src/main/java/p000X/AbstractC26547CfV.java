package p000X;

import java.util.Map;

/* renamed from: X.CfV */
/* loaded from: classes6.dex */
public abstract class AbstractC26547CfV {
    public static final void A00(C104524v2 c104524v2, Integer num, Map map) {
        String str;
        C24750yX.A0G(num, 1);
        switch (num.intValue()) {
            case 0:
                str = "client_load_iap_store_purchases_init";
                break;
            case 1:
                str = "client_load_iap_store_purchases_success";
                break;
            case 2:
                str = "client_load_iap_store_purchases_fail";
                break;
            case 3:
                str = "client_fetch_iapprefetchcache_init";
                break;
            case 4:
                str = "client_fetch_iapprefetchcache_skipped";
                break;
            case 5:
                str = "client_fetch_iapprefetchcache_success";
                break;
            case 6:
                str = "client_fetch_iapprefetchcache_fail";
                break;
            case 7:
                str = "client_update_iapprefetchcache_init";
                break;
            case 8:
                str = "client_update_iapprefetchcache_success";
                break;
            case 9:
                str = "client_update_iapprefetchcache_fail";
                break;
            case 10:
                str = "client_remove_iapprefetchcache_atomic";
                break;
            case 11:
                str = "client_log_null_billing_client";
                break;
            default:
                str = "client_receive_empty_purchase_list_from_google";
                break;
        }
        B2G b2g = new B2G();
        b2g.A07("debug_step", str);
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, C18M.A00(1089));
        if (c62112rgA0A.isSampled()) {
            String str2 = c104524v2.A01;
            if (str2 == null) {
                str2 = c104524v2.A04;
            }
            AbstractC93734aB.A1L(c62112rgA0A, str2);
            AbstractC22363AkO.A15(EnumC56835SXy.A04, b2g, c62112rgA0A);
            AbstractC22352AkD.A1E(c62112rgA0A, C05A.A05(map, c104524v2.A0H()));
            c62112rgA0A.Beo();
        }
    }
}
