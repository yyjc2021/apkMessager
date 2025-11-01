package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutOption;
import com.facebook.payments.checkout.configuration.model.CheckoutOptionsPurchaseInfoExtension;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuE implements OZM {
    public MWE A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    @Override // p000X.OZM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        boolean z;
        Preconditions.checkArgument(C18O.A1W(MLD.A00(AbstractC93754aD.A0r(abstractC38141kx, "identifier")), MLD.A0A));
        AbstractC44814L6t.A1N(abstractC38141kx, "collected_data_key");
        AbstractC44814L6t.A1N(abstractC38141kx, "title");
        AbstractC44814L6t.A1N(abstractC38141kx, "actionable_title");
        ImmutableList immutableList = (ImmutableList) AbstractC44813L6s.A0K(this.A00.A07).CgU(C0FA.A09(abstractC38141kx, "options"), str);
        if (AbstractC93744aC.A1T(abstractC38141kx, "should_pre_select", false)) {
            z = immutableList.isEmpty() ? false : true;
        }
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("collected_data_key"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "title", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "actionable_title", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "option_list_title", null);
        ImmutableList immutableListM411of = z ? ImmutableList.m411of((Object) ((CheckoutOption) immutableList.get(0)).A01) : ImmutableList.m410of();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CheckoutOptionsPurchaseInfoExtension checkoutOptionsPurchaseInfoExtension = new CheckoutOptionsPurchaseInfoExtension();
        checkoutOptionsPurchaseInfoExtension.A05 = strA0J;
        checkoutOptionsPurchaseInfoExtension.A06 = strA0q;
        checkoutOptionsPurchaseInfoExtension.A03 = strA0q2;
        checkoutOptionsPurchaseInfoExtension.A04 = strA0q3;
        checkoutOptionsPurchaseInfoExtension.A02 = immutableListM411of;
        checkoutOptionsPurchaseInfoExtension.A01 = immutableList;
        checkoutOptionsPurchaseInfoExtension.A07 = false;
        checkoutOptionsPurchaseInfoExtension.A08 = true;
        checkoutOptionsPurchaseInfoExtension.A00 = null;
        checkoutOptionsPurchaseInfoExtension.A09 = false;
        Preconditions.checkArgument(immutableListM411of.size() <= 1, "Multiple options can be preselected only when multi-selection is allowed.");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutOptionsPurchaseInfoExtension;
    }
}
