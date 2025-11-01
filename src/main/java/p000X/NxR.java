package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class NxR implements InterfaceC50840OfA {
    public Context A00;
    public C41876Jqw A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;
    public C47951Mr2 A05;
    public AbstractC48678NGv A06;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // p000X.InterfaceC50840OfA
    public void BQi(FbUserSession fbUserSession, MVC mvc) {
        String str;
        String str2 = mvc.A02;
        int iHashCode = str2.hashCode();
        switch (iHashCode) {
            case -1824339240:
                str = "MARK_AS_SHIPPED";
                break;
            case -758820001:
                str = "ATTACH_NEW_RECEIPT";
                break;
            case 1545200455:
                str = "MARK_AS_PAID";
                break;
            case 1650203220:
                if (str2.equals("COMMERCE_PAY_REQUEST")) {
                    HT4 ht4A0J = C18N.A0J(mvc.A00, C58462jc.class, 1843215588, 1273151631);
                    Preconditions.checkNotNull(ht4A0J);
                    HT4 ht4 = (HT4) ht4A0J.A0U(C58462jc.class, -1542080492);
                    Preconditions.checkNotNull(ht4);
                    Intent data = AbstractC93734aB.A0C().setData(C0C4.A04(AbstractC10760Rg.A0x("fb-messenger://payments/checkout/?product_type=pages_commerce&product_id=", ht4A0J.A0m(), "&seller_id=", ht4.A0m())));
                    data.addFlags(33554432);
                    AbstractC44812L6r.A0o(this.A02).A0B(this.A00, data);
                    this.A06.A05(new C47959MrA(null, C0RG.A00));
                    return;
                }
                return;
            case 1755512969:
                str = "REQUEST_NEW_RECEIPT";
                break;
            case 1980572282:
                str = "CANCEL";
                break;
            default:
                return;
        }
        if (str2.equals(str)) {
            NxW nxW = (NxW) mvc.A01;
            String str3 = "CANCEL";
            switch (iHashCode) {
                case -1824339240:
                    if (str2.equals("MARK_AS_SHIPPED")) {
                        str3 = "MARK_AS_SHIPPED";
                        break;
                    } else {
                        return;
                    }
                case 1545200455:
                    if (str2.equals("MARK_AS_PAID")) {
                        str3 = "MARK_AS_PAID";
                        break;
                    } else {
                        return;
                    }
                case 1650203220:
                    if (str2.equals("COMMERCE_PAY_REQUEST")) {
                        str3 = "COMMERCE_PAY_REQUEST";
                        break;
                    } else {
                        return;
                    }
                case 1755512969:
                    if (str2.equals("REQUEST_NEW_RECEIPT")) {
                        str3 = "REQUEST_NEW_RECEIPT";
                        break;
                    } else {
                        return;
                    }
                case 1980572282:
                    if (!str2.equals("CANCEL")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            if (nxW != null) {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG it = nxW.A01.iterator();
                while (it.hasNext()) {
                    C46846MSq c46846MSq = (C46846MSq) it.next();
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(79);
                    c58472jeA0H.A0A("key", c46846MSq.A02);
                    c58472jeA0H.A0A("value", c46846MSq.A00.A06);
                    builderA0x.add((Object) c58472jeA0H);
                }
                C47951Mr2 c47951Mr2 = this.A05;
                String str4 = nxW.A02;
                SY0 sy0 = nxW.A00;
                ImmutableList immutableListBuild = builderA0x.build();
                EZI ezi = new EZI(53);
                ezi.A0A("actor_id", c47951Mr2.A01.mUserId);
                ezi.A0A("product_id", str4);
                ezi.A0A("product_type", sy0.toString());
                ezi.A0A("action_identifier", str3);
                ezi.A0B("action_data", immutableListBuild);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(ezi, "input");
                C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC44813L6s.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45659Lht.class, "PaymentInvoiceMutation", null, "input", "fbandroid", -1492588861, 192, 976435591L, 976435591L, false, true))));
                C1E6.A0C(this.A03, new C45224La8(this, 2), c2ahA00);
                this.A06.A07(c2ahA00);
            }
        }
    }

    @Override // p000X.InterfaceC50840OfA
    public void Bqu() {
    }

    @Override // p000X.OU9
    public void C38(C58462jc c58462jc) {
        AbstractC36437HSs.A1Q(this.A04);
        String strA02 = this.A01.A02(c58462jc);
        Intent intentA0C = AbstractC93734aB.A0C();
        AbstractC36436HSr.A12(intentA0C, strA02);
        this.A06.A03(intentA0C);
    }

    @Override // p000X.InterfaceC50840OfA
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A06 = abstractC48678NGv;
    }
}
