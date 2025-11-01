package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.orca.R;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity;
import com.facebook.payments.p2m.attachreceipt.models.BankAccountDetail;
import com.facebook.payments.p2m.attachreceipt.models.BankDetailsComponent;
import com.facebook.payments.p2m.attachreceipt.models.ConfirmButtonComponent;
import com.facebook.payments.p2m.attachreceipt.models.PhotoUploadComponent;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KJJ implements C4LW {

    /* renamed from: $t */
    public final int f2443$t;
    public final Object A00;
    public final String A01;

    public KJJ(String str, Object obj, int i) {
        this.f2443$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2443$t) {
            case 0:
                C41965Jsa c41965Jsa = (C41965Jsa) this.A00;
                Set set = C41965Jsa.A0I;
                c41965Jsa.A0G.remove(this.A01);
                C18960nH.A0I("NTTypeaheadSource", "Normal search query failed", th);
                break;
            case 1:
                ((InterfaceC44315Kua) this.A00).BzM();
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException {
        List listA01;
        String strA0h;
        I83 i83;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        switch (this.f2443$t) {
            case 0:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                C41965Jsa c41965Jsa = (C41965Jsa) this.A00;
                Set set = C41965Jsa.A0I;
                if (graphQLResult == null || ((AbstractC1519679d) graphQLResult).A03 == null) {
                    listA01 = c41965Jsa.A0C;
                } else {
                    Map mapA02 = C41965Jsa.A02(graphQLResult, c41965Jsa);
                    List listA012 = C41965Jsa.A01(c41965Jsa, mapA02);
                    Map map = c41965Jsa.A0F;
                    map.putAll(mapA02);
                    List list = c41965Jsa.A0D;
                    Set set2 = C41965Jsa.A0J;
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            strA0h = AnonymousClass001.A0h(it);
                            if (set2.contains(strA0h)) {
                            }
                        } else {
                            strA0h = "reorder";
                        }
                    }
                    if (strA0h.equals("append_new_results")) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(c41965Jsa.A0C);
                        linkedHashSet.addAll(listA012);
                        listA01 = AnonymousClass001.A0v(linkedHashSet);
                    } else {
                        listA01 = C41965Jsa.A01(c41965Jsa, map);
                    }
                }
                if (c41965Jsa.A08.equals(this.A01)) {
                    C42033JuD.A05();
                    c41965Jsa.A0C = listA01;
                    JO6.A00(c41965Jsa.A03, c41965Jsa.A09, listA01, false, false);
                    return;
                }
                return;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (i83 = (I83) abstractC1519679d.A03) != null && i83.A0w() != null) {
                    C38056I5x c38056I5xA0w = i83.A0w();
                    HT4 ht4A0J4 = c38056I5xA0w != null ? C18N.A0J(c38056I5xA0w, C38053I5u.class, -878512131, -2071289636) : null;
                    BankDetailsComponent bankDetailsComponent = null;
                    if (ht4A0J4 != null) {
                        String strA0q = ht4A0J4.A0q();
                        String strA0i = ht4A0J4.A0i();
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J4, C38052I5t.class, -1787434815, 828917081);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                        while (c4ggA0e.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                            String strA0t = ht4A0V.A0t(-1787383122);
                            String strA0t2 = ht4A0V.A0t(652065612);
                            String strA0t3 = ht4A0V.A0t(550036478);
                            String strA0t4 = ht4A0V.A0t(727380379);
                            String strA0t5 = ht4A0V.A0t(-1938127243);
                            if (strA0t != null && strA0t2 != null && strA0t4 != null) {
                                BankAccountDetail bankAccountDetail = new BankAccountDetail();
                                bankAccountDetail.A00 = strA0t3;
                                bankAccountDetail.A01 = strA0t4;
                                bankAccountDetail.A02 = strA0t5;
                                bankAccountDetail.A03 = strA0t2;
                                bankAccountDetail.A04 = strA0t;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) bankAccountDetail);
                            }
                        }
                        ImmutableList immutableListA01 = C1C4.A01(builder);
                        if (strA0q != null && strA0i != null && !immutableListA01.isEmpty()) {
                            ImmutableList.m410of();
                            bankDetailsComponent = new BankDetailsComponent();
                            bankDetailsComponent.A00 = immutableListA01;
                            bankDetailsComponent.A01 = strA0i;
                            bankDetailsComponent.A02 = strA0q;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    C38056I5x c38056I5xA0w2 = i83.A0w();
                    HT4 ht4A0J5 = c38056I5xA0w2 != null ? C18N.A0J(c38056I5xA0w2, C38055I5w.class, -1449329416, 1287740859) : null;
                    PhotoUploadComponent photoUploadComponent = null;
                    if (ht4A0J5 != null) {
                        String strA0q2 = ht4A0J5.A0q();
                        String strA0i2 = ht4A0J5.A0i();
                        if (strA0q2 != null && strA0i2 != null) {
                            photoUploadComponent = new PhotoUploadComponent();
                            photoUploadComponent.A00 = strA0i2;
                            photoUploadComponent.A01 = strA0q2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    C38056I5x c38056I5xA0w3 = i83.A0w();
                    HT4 ht4A0J6 = c38056I5xA0w3 != null ? C18N.A0J(c38056I5xA0w3, C38054I5v.class, 1285659205, 798582225) : null;
                    ConfirmButtonComponent confirmButtonComponent = null;
                    if (ht4A0J6 != null) {
                        String strA0t6 = ht4A0J6.A0t(1292959499);
                        String strA0t7 = ht4A0J6.A0t(1253979765);
                        if (strA0t6 != null && strA0t7 != null) {
                            confirmButtonComponent = new ConfirmButtonComponent();
                            confirmButtonComponent.A00 = strA0t7;
                            confirmButtonComponent.A01 = strA0t6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    if (bankDetailsComponent != null && photoUploadComponent != null && confirmButtonComponent != null) {
                        InterfaceC44315Kua interfaceC44315Kua = (InterfaceC44315Kua) this.A00;
                        String str = this.A01;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AttachReceiptActivity attachReceiptActivity = (AttachReceiptActivity) interfaceC44315Kua;
                        A53 a53 = (A53) C273418w.A0D(attachReceiptActivity.A04);
                        if (attachReceiptActivity.A00 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "load_success");
                        Fragment fragmentA0a = attachReceiptActivity.BH4().A0a("attach_receipt_loading_fragment");
                        if (fragmentA0a != null) {
                            AbstractC22359AkK.A1D(fragmentA0a, attachReceiptActivity.BH4());
                        }
                        C37769Hx9 c37769Hx9 = new C37769Hx9();
                        C0A7 c0a7A0F = AbstractC22357AkI.A0F(attachReceiptActivity);
                        c0a7A0F.A0T(c37769Hx9, "attach_receipt_title_fragment", R.id._name_removed__res_0x7f0b1711);
                        c0a7A0F.A06();
                        C37753Hwt c37753Hwt = new C37753Hwt();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("bank_details_param_key", bankDetailsComponent);
                        c37753Hwt.setArguments(bundleA0G);
                        C0A7 c0a7A0F2 = AbstractC22357AkI.A0F(attachReceiptActivity);
                        c0a7A0F2.A0T(c37753Hwt, C37753Hwt.__redex_internal_original_name, R.id._name_removed__res_0x7f0b01f3);
                        c0a7A0F2.A06();
                        C37783HxP c37783HxP = new C37783HxP();
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putParcelable("photo_upload_photo_fragment", photoUploadComponent);
                        c37783HxP.setArguments(bundleA0G2);
                        C0A7 c0a7A0F3 = AbstractC22357AkI.A0F(attachReceiptActivity);
                        c0a7A0F3.A0T(c37783HxP, C37783HxP.__redex_internal_original_name, R.id._name_removed__res_0x7f0b17db);
                        c0a7A0F3.A06();
                        ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG = new ViewOnClickListenerC37775HxG();
                        Bundle bundleA0G3 = C18N.A0G();
                        bundleA0G3.putString("invoice_id", str);
                        bundleA0G3.putParcelable("confirm_button_param_key", confirmButtonComponent);
                        viewOnClickListenerC37775HxG.setArguments(bundleA0G3);
                        C0A7 c0a7A0F4 = AbstractC22357AkI.A0F(attachReceiptActivity);
                        c0a7A0F4.A0T(viewOnClickListenerC37775HxG, ViewOnClickListenerC37775HxG.__redex_internal_original_name, R.id._name_removed__res_0x7f0b0550);
                        c0a7A0F4.A06();
                        return;
                    }
                }
                ((InterfaceC44315Kua) this.A00).BzM();
                return;
            default:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d2, 0);
                HT4 ht4 = (HT4) abstractC1519679d2.A03;
                if (ht4 == null || (ht4A0J = C18N.A0J(ht4, I7H.class, -1792473084, -1473652160)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, I7G.class, -2076820660, 390057734)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, I7F.class, -998411062, 85426213)) == null) {
                    return;
                }
                Function2 function2 = (Function2) this.A00;
                String str2 = this.A01;
                ImmutableList immutableListA0c = ht4A0J3.A0c(-1122997398, I7E.class, 940969069);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                Iterator<E> it2 = immutableListA0c.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                    String strA0t8 = ht4A0V2.A0t(-867509719);
                    if (strA0t8 != null) {
                        arrayListA0y.add(new MessageReactionCount(strA0t8, null, null, AbstractC22354AkF.A01(ht4A0V2), 0L, false));
                    }
                }
                function2.invoke(str2, new C22775ArS(C18N.A0d(arrayListA0y), ht4A0J3.A0t(352259510), ht4A0J3.getIntValue(1652927956)));
                return;
        }
    }
}
