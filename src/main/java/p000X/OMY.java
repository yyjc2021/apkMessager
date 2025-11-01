package p000X;

import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayActiveNowListBottomsheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OMY extends C0L1 implements C08R {

    /* renamed from: $t */
    public final int f3049$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public OMY(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f3049$t = i;
        switch (i) {
            case 0:
                cls = InboxTrayActiveNowListBottomsheetFragment.class;
                str = "onViewportChanged(IIIII)V";
                i2 = 0;
                i3 = 5;
                str2 = "onViewportChanged";
                break;
            case 1:
                cls = AbstractC46709MMp.class;
                str = "queryProductDetailsAsync(Lcom/facebook/payments/dcp/xapp/billingclient/impl/v7/DcpBillingClientV7;Ljava/util/List;Lcom/facebook/payments/dcp/xapp/billingclient/interfaces/DcpPurchaseType;Ljava/util/List;ZLkotlin/jvm/functions/Function2;)V";
                i2 = 1;
                i3 = 5;
                str2 = "queryProductDetailsAsync";
                break;
            default:
                cls = AbstractC46709MMp.class;
                str = "querySkuDetailsAsync(Lcom/facebook/payments/dcp/xapp/billingclient/impl/v7/DcpBillingClientV7;Ljava/util/List;Lcom/facebook/payments/dcp/xapp/billingclient/interfaces/DcpPurchaseType;Ljava/util/List;ZLkotlin/jvm/functions/Function2;)V";
                i2 = 1;
                i3 = 5;
                str2 = "querySkuDetailsAsync";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        switch (this.f3049$t) {
            case 0:
                ((Number) obj).intValue();
                ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                ((Number) obj4).intValue();
                ((Number) obj5).intValue();
                CHG chg = MigBottomSheetDialogFragment.A00;
                break;
            case 1:
                List list = (List) obj;
                EnumC46557MFk enumC46557MFk = (EnumC46557MFk) obj2;
                List list2 = (List) obj3;
                boolean zA1U = AnonymousClass001.A1U(obj4);
                Function2 function2 = (Function2) obj5;
                C24750yX.A0I(list, enumC46557MFk);
                C24750yX.A0G(function2, 4);
                NGU ngu = (NGU) this.receiver;
                ArrayList arrayListA1S = AnonymousClass177.A1S(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1S.add(new C47946Mqx(enumC46557MFk, AnonymousClass001.A0h(it)));
                }
                C47945Mqw c47945Mqw = new C47945Mqw(list2, function2);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
                Iterator it2 = arrayListA1S.iterator();
                while (it2.hasNext()) {
                    C47946Mqx c47946Mqx = (C47946Mqx) it2.next();
                    String str = c47946Mqx.A01;
                    String strA00 = AbstractC47314Mg2.A00(c47946Mqx.A00);
                    if ("first_party".equals(strA00)) {
                        throw AnonymousClass001.A0L("Serialized doc id must be provided for first party products.");
                    }
                    if (str == null) {
                        throw AnonymousClass001.A0L("Product id must be provided.");
                    }
                    C46782MPo c46782MPo = new C46782MPo();
                    c46782MPo.A00 = str;
                    c46782MPo.A01 = strA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1S2.add(c46782MPo);
                }
                if (arrayListA1S2.isEmpty()) {
                    throw AnonymousClass001.A0L("Product list cannot be empty.");
                }
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Iterator it3 = arrayListA1S2.iterator();
                while (it3.hasNext()) {
                    String str2 = ((C46782MPo) it3.next()).A01;
                    if (!"play_pass_subs".equals(str2)) {
                        hashSetA0x.add(str2);
                    }
                }
                if (hashSetA0x.size() > 1) {
                    throw AnonymousClass001.A0L("All products should be of the same product type.");
                }
                MD9 md9A01 = MD9.A01(arrayListA1S2);
                MOG mog = new MOG();
                mog.A00 = md9A01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C47946Mqx c47946Mqx2 = (C47946Mqx) AbstractC12100Xa.A0V(arrayListA1S);
                new LxP(new C48934Nde(c47945Mqw), mog, NGU.A00(zA1U), ngu, c47946Mqx2 != null ? c47946Mqx2.A01 : null).A02();
                break;
            case 2:
                Collection collection = (Collection) obj;
                EnumC46557MFk enumC46557MFk2 = (EnumC46557MFk) obj2;
                boolean zA1U2 = AnonymousClass001.A1U(obj4);
                Function2 function22 = (Function2) obj5;
                C24750yX.A0I(collection, enumC46557MFk2);
                C24750yX.A0G(function22, 4);
                NGU ngu2 = (NGU) this.receiver;
                C47947Mqy c47947Mqy = new C47947Mqy((List) obj3, function22);
                String strA002 = AbstractC47314Mg2.A00(enumC46557MFk2);
                ArrayList arrayListA0v = AnonymousClass001.A0v(collection);
                C47886Mpw c47886Mpw = new C47886Mpw();
                c47886Mpw.A00 = strA002;
                c47886Mpw.A01 = arrayListA0v;
                new LxS(c47886Mpw, new C48938Ndi(c47947Mqy), NGU.A00(zA1U2), ngu2).A02();
                break;
            default:
                return null;
        }
        return C0Es.A00;
    }
}
