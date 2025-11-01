package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class NvJ implements EAO {
    public C4JT A00;
    public String A01;

    public static void A00(AbstractCollection abstractCollection, Iterator it) {
        BT1 bt1 = (BT1) it.next();
        C58472je c58472je = new C58472je(165);
        String str = bt1.A01;
        C24750yX.A0G(str, 0);
        c58472je.A0A("sku", str);
        c58472je.A0A(AbstractC93724aA.A00(1475), bt1.A00);
        abstractCollection.add(c58472je);
    }

    @Override // p000X.EAO
    public void AiM(InterfaceC36353HPe interfaceC36353HPe, List list, List list2) throws Exception {
        GraphQlCallInput graphQlCallInputA0H;
        try {
            Object objA0n = AbstractC93754aD.A0n(N5A.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.payments.dcp.xapp.foa.mutator.DCPProductInfoQuery.BuilderForInput");
            C49389NnG c49389NnG = (C49389NnG) objA0n;
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(166);
            C24750yX.A0G(list, 0);
            c58472jeA0H.A0B("product_ids", list);
            c58472jeA0H.A0A("platform", "GOOGLE");
            c58472jeA0H.A0A("product_type", AbstractC93724aA.A00(570));
            if (list2 != null) {
                graphQlCallInputA0H = AbstractC22352AkD.A0H(164);
                ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    A00(arrayListA1R, it);
                }
                graphQlCallInputA0H.A0B("purchase_history", arrayListA1R);
            } else {
                graphQlCallInputA0H = null;
            }
            c58472jeA0H.A06(graphQlCallInputA0H, AbstractC93724aA.A00(1495));
            c49389NnG.A01.A01(c58472jeA0H, "input");
            InterfaceC89604Fx interfaceC89604FxACR = c49389NnG.ACR();
            this.A00.ASb(new C30364EJw(interfaceC36353HPe, 7), new C34864Ggf(interfaceC36353HPe, 8), interfaceC89604FxACR);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // p000X.EAO
    public void B8C(C27597CyI c27597CyI, BRR brr, String str, List list, List list2) throws Exception {
        String str2;
        AnonymousClass067 anonymousClass067 = null;
        C06T c06tA02 = null;
        boolean z = false;
        C24750yX.A0G(brr, 0);
        String strA0i = C18P.A0i();
        try {
            Object objA0s = AbstractC36438HSt.A0s(N58.class);
            C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.facebook.payments.dcp.xapp.foa.mutator.DCPCreatePurchaseQuoteMutation.BuilderForInput");
            C49404NnX c49404NnX = (C49404NnX) objA0s;
            GraphQlCallInput ezi = new EZI(85);
            String str3 = this.A01;
            C24750yX.A0G(str3, 0);
            ezi.A0A("actor_id", str3);
            ezi.A0A("session_id", str);
            ezi.A0A("client_mutation_id", strA0i);
            ezi.A0A("platform", "GOOGLE");
            String str4 = brr.A0B;
            if (str4 == null || str4.length() <= 0) {
                str4 = null;
            }
            ezi.A0A("quotable_id", str4);
            ezi.A0A("developer_payload", brr.A05);
            ezi.A0A("external_product_id", brr.A07);
            ezi.A0B(AbstractC93724aA.A00(928), list);
            ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                A00(arrayListA1R, it);
            }
            ezi.A0B("purchase_history", arrayListA1R);
            BT1 bt1 = brr.A01;
            if (bt1 != null && (str2 = bt1.A00) != null) {
                anonymousClass067 = GraphQlCallInput.A02;
                c06tA02 = anonymousClass067.A02();
                C06T.A00(c06tA02, str2, "offer_id");
                z = true;
            }
            String strA00 = AbstractC93724aA.A00(1456);
            if (z) {
                C06T c06tA03 = ezi.A03();
                if (c06tA02 == null) {
                    c06tA02 = anonymousClass067.A02();
                }
                c06tA03.A0I(c06tA02, strA00);
            }
            c49404NnX.A01.A01(ezi, "input");
            this.A00.ASb(new C58923Tf3(c27597CyI, 7), new Tf5(c27597CyI, 2), C49404NnX.A00(c49404NnX));
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.2je, com.facebook.graphql.calls.GraphQlCallInput] */
    @Override // p000X.EAO
    public void Cjp(InterfaceC36354HPf interfaceC36354HPf, String str, String str2, List list) throws Exception {
        boolean z;
        C23941BRs c23941BRsB8B;
        String strA0i = C18P.A0i();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7TU c7tu = (C7TU) it.next();
            String strA06 = c7tu.A06();
            AbstractC44810L6p.A1J(strA06);
            linkedHashMapA0s.put(strA06, c7tu.A0A());
        }
        AnonymousClass067 anonymousClass067 = null;
        C06T c06tA02 = null;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C7TU c7tu2 = (C7TU) it2.next();
            String strA062 = c7tu2.A06();
            String str3 = null;
            if (strA062 != null) {
                OYk oYkA03 = c7tu2.A03();
                if (oYkA03 == null || (c23941BRsB8B = oYkA03.B8B()) == null) {
                    z = false;
                } else {
                    anonymousClass067 = GraphQlCallInput.A02;
                    Integer numValueOf = Integer.valueOf(c23941BRsB8B.A00);
                    c06tA02 = anonymousClass067.A02();
                    C06T.A00(c06tA02, numValueOf, "amount_in_hundredths");
                    String str4 = c23941BRsB8B.A01;
                    C24750yX.A0G(str4, 0);
                    C06T.A00(c06tA02, str4, "currency");
                    z = true;
                }
                String str5 = c7tu2.A02().A01;
                ?? A0H = AbstractC22352AkD.A0H(167);
                A0H.A0A("platform", "GOOGLE");
                String strA0A = c7tu2.A0A();
                C24750yX.A0G(strA0A, 0);
                A0H.A0A("external_product_id", strA0A);
                A0H.A0A(AbstractC93724aA.A00(1690), AbstractC44811L6q.A0n(AbstractC44812L6r.A1Z(c7tu2.A07()), 2));
                A0H.A0A("session_id", str2);
                A0H.A0A("external_transaction_id", strA062);
                A0H.A0A(AbstractC93724aA.A00(1139), c7tu2.A08());
                A0H.A0A("developer_payload", c7tu2.A05());
                A0H.A0A("product_type", str);
                A0H.A0A(AbstractC93724aA.A00(1092), c7tu2.A09());
                if (str5 != null && str5.length() > 0) {
                    str3 = str5;
                }
                A0H.A0A("quote_id", str3);
                A0H.A09(AbstractC93724aA.A00(1660), Integer.valueOf((int) AbstractC93734aB.A07(c7tu2.A01())));
                str3 = A0H;
                if (z) {
                    String strA00 = AbstractC93724aA.A00(1286);
                    C06T c06tA03 = A0H.A03();
                    if (c06tA02 == null) {
                        c06tA02 = anonymousClass067.A02();
                    }
                    c06tA03.A0I(c06tA02, strA00);
                }
            }
            arrayListA1S.add(str3);
        }
        List listA0j = AbstractC12100Xa.A0j(arrayListA1S);
        EZI ezi = new EZI(86);
        String str6 = this.A01;
        C24750yX.A0G(str6, 0);
        ezi.A0A("actor_id", str6);
        ezi.A0A("client_mutation_id", strA0i);
        ezi.A0B(AbstractC93724aA.A00(1105), listA0j);
        C7TU c7tu3 = (C7TU) AbstractC12100Xa.A0V(list);
        if (c7tu3 != null) {
            AbstractC22354AkF.A1B(AbstractC93734aB.A0Q(GraphQlCallInput.A02, Integer.valueOf(c7tu3.A00()), AbstractC93724aA.A00(1484)), ezi, AbstractC93724aA.A00(948));
        }
        try {
            Object objA0n = AbstractC93754aD.A0n(N59.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.payments.dcp.xapp.foa.mutator.DCPCreatePurchasedOrderMutation.BuilderForInput");
            C49405NnY c49405NnY = (C49405NnY) objA0n;
            c49405NnY.A01.A01(ezi, "input");
            this.A00.ASb(new C30364EJw(interfaceC36354HPf, 8), new C34865Ggg(1, interfaceC36354HPf, this, linkedHashMapA0s), C49405NnY.A00(c49405NnY));
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
