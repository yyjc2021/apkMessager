package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.SimpleCheckoutPurchaseInfoExtension;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuN implements OZM {
    public MWE A00;

    public CheckoutPurchaseInfoExtension A00(MLD mld, AbstractC38141kx abstractC38141kx, String str) {
        C0M4 c0m4;
        switch (mld.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 11:
            case 14:
                SimpleCheckoutPurchaseInfoExtension simpleCheckoutPurchaseInfoExtension = new SimpleCheckoutPurchaseInfoExtension();
                simpleCheckoutPurchaseInfoExtension.A00 = mld;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return simpleCheckoutPurchaseInfoExtension;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 12:
            case 13:
            default:
                throw AnonymousClass002.A05(mld, "Cannot handle identifier ", AnonymousClass001.A0k());
            case 9:
                MWE mwe = this.A00;
                if (!str.equals("1.1")) {
                    c0m4 = mwe.A0F;
                    break;
                } else {
                    c0m4 = mwe.A08;
                    break;
                }
            case 10:
                c0m4 = this.A00.A0D;
                break;
        }
        return (CheckoutPurchaseInfoExtension) AbstractC44813L6s.A0K(c0m4).CgU(abstractC38141kx, str);
    }

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = abstractC38141kx.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it);
            AbstractC44814L6t.A1N(abstractC38141kxA0V, "identifier");
            builderA0x.add((Object) A00(MLD.A00(AbstractC93754aD.A0r(abstractC38141kxA0V, "identifier")), abstractC38141kxA0V, str));
        }
        return builderA0x.build();
    }
}
