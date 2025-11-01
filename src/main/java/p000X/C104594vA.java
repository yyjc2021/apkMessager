package p000X;

import android.content.Context;
import android.util.Base64;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.base.Platform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.4vA */
/* loaded from: classes4.dex */
public final class C104594vA implements EAO {
    public final C104604vB A02;
    public final Context A03;
    public final ExecutorService A05 = (ExecutorService) C272118f.A01(16421);
    public final C273418w A00 = C273518x.A00(65727);
    public final C84883x4 A04 = (C84883x4) C272118f.A01(81950);
    public final C273418w A01 = C273318u.A00(83194);

    public C104594vA(Context context) {
        this.A03 = context;
        this.A02 = (C104604vB) AbstractC272018e.A07(context, 99708);
    }

    @Override // p000X.EAO
    public void AiM(InterfaceC36353HPe interfaceC36353HPe, List list, List list2) {
        GraphQlCallInput c58472je;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlCallInput c58472je2 = new C58472je(22);
        c58472je2.A0B(AbstractC44809L6o.A00(66), list);
        c58472je2.A0A("platform", "GOOGLE");
        c58472je2.A0A("product_type", "ALL_PRODUCTS");
        if (list2 != null) {
            c58472je = new C58472je(20);
            ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                BT1 bt1 = (BT1) it.next();
                C58472je c58472je3 = new C58472je(21);
                c58472je3.A0A("sku", bt1.A01);
                c58472je3.A0A("payload_identifier", bt1.A00);
                arrayListA1R.add(c58472je3);
            }
            c58472je.A0B("purchase_history", arrayListA1R);
        } else {
            c58472je = null;
        }
        c58472je2.A06(c58472je, "pre_fetch_product_data");
        graphQlQueryParamSetA0U.A01(c58472je2, "input");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C154037Hq.class, null, "FetchDCPProductQuery", null, "fbandroid", null, 573419568, 0, 915194801L, 915194801L, false, true));
        AbstractC93734aB.A1N(c84793wtA0F, 585961146399395L);
        C273418w.A0G(this.A01);
        if (C18N.A1X(C104494uz.A00(), 36314262022332616L)) {
            c84793wtA0F.A08 = EnumC84823wx.A08;
        }
        C1E6.A0E(new EG8(interfaceC36353HPe, 7), AbstractC93744aC.A0T(AbstractC93754aD.A0M(this.A03), c84793wtA0F), this.A05);
    }

    @Override // p000X.EAO
    public void B8C(C27597CyI c27597CyI, BRR brr, String str, List list, List list2) {
        boolean z;
        String str2;
        AnonymousClass067 anonymousClass067 = null;
        C06T c06tA02 = null;
        C24750yX.A0G(brr, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlCallInput ezi = new EZI(15);
        ezi.A0A("session_id", str);
        ezi.A0A("platform", "GOOGLE");
        String str3 = brr.A0B;
        if (str3 == null || str3.length() <= 0) {
            str3 = null;
        }
        ezi.A0A("quotable_id", str3);
        ezi.A0A("developer_payload", brr.A05);
        ezi.A0A("external_product_id", brr.A07);
        ezi.A0B("active_inuse_skus", list);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            BT1 bt1 = (BT1) it.next();
            C58472je c58472je = new C58472je(21);
            c58472je.A0A("sku", bt1.A01);
            c58472je.A0A("payload_identifier", bt1.A00);
            arrayListA1R.add(c58472je);
        }
        ezi.A0B("purchase_history", arrayListA1R);
        BT1 bt12 = brr.A01;
        if (bt12 == null || (str2 = bt12.A00) == null) {
            z = false;
        } else {
            anonymousClass067 = GraphQlCallInput.A02;
            c06tA02 = anonymousClass067.A02();
            C06T.A00(c06tA02, str2, "offer_id");
            z = true;
        }
        if (z) {
            C06T c06tA03 = ezi.A03();
            if (c06tA02 == null) {
                c06tA02 = anonymousClass067.A02();
            }
            c06tA03.A0I(c06tA02, "offer_details");
        }
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C154027Hp.class, "DigitalContentIAPPurchaseQuoteMutation", null, "input", "fbandroid", -1034619101, 96, 1696031672L, 1696031672L, false, true));
        C273418w.A0G(this.A01);
        if (C18N.A1X(C104494uz.A00(), 36314262022332616L)) {
            AbstractC93734aB.A1N(c99824lLA02, 585961146399395L);
            c99824lLA02.A08 = EnumC84823wx.A08;
        }
        C1E6.A0E(new C56271RzN(c27597CyI, 3), AbstractC93744aC.A0T(AbstractC93754aD.A0M(this.A03), c99824lLA02), this.A05);
    }

    @Override // p000X.EAO
    public void Cjp(InterfaceC36354HPf interfaceC36354HPf, String str, String str2, List list) {
        boolean z;
        String strEncodeToString;
        C23941BRs c23941BRsB8B;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((C7TU) obj).A06() != null) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C7TU c7tu = (C7TU) it.next();
            AnonymousClass067 anonymousClass067 = null;
            C06T c06tA02 = null;
            OYk oYkA03 = c7tu.A03();
            String str3 = null;
            if (oYkA03 == null || (c23941BRsB8B = oYkA03.B8B()) == null) {
                z = false;
            } else {
                anonymousClass067 = GraphQlCallInput.A02;
                Integer numValueOf = Integer.valueOf(c23941BRsB8B.A00);
                String strA00 = AbstractC44809L6o.A00(317);
                c06tA02 = anonymousClass067.A02();
                C06T.A00(c06tA02, numValueOf, strA00);
                C06T.A00(c06tA02, c23941BRsB8B.A01, "currency");
                z = true;
            }
            String str4 = c7tu.A02().A01;
            C58472je c58472je = new C58472je(23);
            c58472je.A0A("platform", "GOOGLE");
            c58472je.A0A("external_product_id", c7tu.A0A());
            String strA07 = c7tu.A07();
            if (Platform.stringIsNullOrEmpty(strA07)) {
                strEncodeToString = null;
            } else {
                C24750yX.A0F(strA07);
                strEncodeToString = Base64.encodeToString(AbstractC93744aC.A1Z(strA07, AnonymousClass062.A05), 2);
            }
            c58472je.A0A("verification_data", strEncodeToString);
            c58472je.A0A("session_id", str2);
            c58472je.A0A("external_transaction_id", c7tu.A06());
            c58472je.A0A("external_purchase_token", c7tu.A08());
            c58472je.A0A("developer_payload", c7tu.A05());
            c58472je.A0A("product_type", str);
            c58472je.A0A("data_signature", c7tu.A09());
            if (str4 != null && str4.length() > 0) {
                str3 = str4;
            }
            c58472je.A0A("quote_id", str3);
            c58472je.A09("transaction_time", Integer.valueOf((int) AbstractC93734aB.A07(c7tu.A01())));
            if (z) {
                C06T c06tA03 = c58472je.A03();
                if (c06tA02 == null) {
                    c06tA02 = anonymousClass067.A02();
                }
                c06tA03.A0I(c06tA02, "local_amount");
            }
            arrayListA1R.add(c58472je);
        }
        EZI ezi = new EZI(11);
        ezi.A0B("digital_content_purchases", arrayListA1R);
        C7TU c7tu2 = (C7TU) AbstractC12100Xa.A0V(list);
        if (c7tu2 != null) {
            ezi.A03().A0I(AbstractC93734aB.A0Q(GraphQlCallInput.A02, Integer.valueOf(c7tu2.A00()), "play_billing_version"), "android_data");
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        graphQlQueryParamSetA0U.A01(this.A04.A00(), "nt_context");
        C84803wu c84803wu = new C84803wu(C154017Ho.class, "CreatePurchase", null, "input", "fbandroid", -422787988, 96, 2904048885L, 2904048885L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(-338181066);
        c1f6.build();
        C99824lL c99824lL = new C99824lL(c84803wu);
        AbstractC93734aB.A1N(c99824lL, 585961146399395L);
        C273418w.A0G(this.A01);
        if (C18N.A1X(C104494uz.A00(), 36314262022332616L)) {
            c99824lL.A08 = EnumC84823wx.A08;
        }
        C0M4 c0m4 = this.A02.A00.A00;
        if (C18N.A0W(c0m4).isMarkerOn(28508161)) {
            C18N.A0W(c0m4).markerEnd(28508161, (short) 3);
        }
        C18N.A0W(c0m4).markerStart(28508161);
        C18N.A0W(c0m4).markerAnnotate(28508161, "product", str);
        C1E6.A0E(new C30202ECv(this, interfaceC36354HPf, 5), AbstractC93744aC.A0T(AbstractC93754aD.A0M(this.A03), c99824lL), this.A05);
    }
}
