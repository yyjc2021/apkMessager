package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class OFR implements Runnable {
    public static final String __redex_internal_original_name = "FBPaymentMethodsAPI$fetchPaymentMethods$1$1";
    public final /* synthetic */ C49869O1v A00;
    public final /* synthetic */ C48629NDd A01;
    public final /* synthetic */ ListenableFuture A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public OFR(C49869O1v c49869O1v, C48629NDd c48629NDd, ListenableFuture listenableFuture, String str, String str2) {
        this.A02 = listenableFuture;
        this.A01 = c48629NDd;
        this.A04 = str;
        this.A03 = str2;
        this.A00 = c49869O1v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        List list = (List) this.A02.get();
        MX4 mx4 = (MX4) list.get(0);
        MX4 mx42 = (MX4) list.get(1);
        String str = "";
        String str2 = (!AnonymousClass001.A1T(mx4.A01) || (obj2 = mx4.A00) == null) ? "" : (String) obj2;
        if (mx42.A01 == null && (obj = mx42.A00) != null) {
            str = (String) obj;
        }
        try {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str2, 0);
            graphQlQueryParamSetA0U.A06("legacy_dev_pub_key", str2);
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("shared_dev_pub_key", str);
            graphQlQueryParamSetA0U.A06("family_device_id", ((C30841Pv) C273418w.A0D(this.A01.A02)).A04(C1QL.A0j));
            graphQlQueryParamSetA0U.A06("iab_session_id", this.A04);
            graphQlQueryParamSetA0U.A06("ad_id", this.A03);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45583LgN.class, null, "PaymentMethodsRetrieve", null, "fbandroid", null, -256273593, 0, 1297627864L, 1297627864L, false, true));
            c84793wtA0F.A0C(TimeUnit.HOURS.toSeconds(1L));
            c84793wtA0F.A0B(TimeUnit.SECONDS.toSeconds(15L));
            if (!((C1E2) AbstractC272018e.A05(67710)).A02()) {
                c84793wtA0F.A08 = EnumC84823wx.A08;
            }
            C49871O1x c49871O1x = this.A00.A00;
            synchronized (c49871O1x) {
                Map map = c49871O1x.A03;
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    c49871O1x.A02.A0E(AnonymousClass001.A0i(AnonymousClass001.A13(itA12)));
                }
                c49871O1x.A01 = c84793wtA0F;
                Iterator itA122 = AnonymousClass001.A12(map);
                while (itA122.hasNext()) {
                    C49871O1x.A00(c49871O1x, (OVF) AnonymousClass001.A13(itA122).getKey());
                }
            }
        } catch (RuntimeException e) {
            C18960nH.A0E("FBPaymentMethodsAPI", AnonymousClass001.A0Z(e, "Failed to update graphql request. Observers will not receive any updates due to ", AnonymousClass001.A0k()));
        }
    }
}
