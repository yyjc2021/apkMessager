package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutCustomOption;
import com.facebook.payments.checkout.configuration.model.CheckoutOptionsPurchaseInfoExtension;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuG implements OZM {
    public MWE A00;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        Preconditions.checkArgument(C18O.A1W(MLD.A00(C0FA.A0J(abstractC38141kx.A0G("identifier"), null)), MLD.A0A));
        AbstractC44814L6t.A1N(abstractC38141kx, "collected_data_key");
        AbstractC44814L6t.A1N(abstractC38141kx, "title");
        AbstractC44814L6t.A1N(abstractC38141kx, "actionable_title");
        MWE mwe = this.A00;
        ImmutableList immutableList = (ImmutableList) AbstractC44813L6s.A0K(mwe.A07).CgU(C0FA.A09(abstractC38141kx, "options"), str);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "collected_data_key", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "title", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "actionable_title", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "option_list_title", null);
        ImmutableList immutableListA0E = C0FA.A0E(abstractC38141kx, "pre_selected_option_ids");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean zA0L = C0FA.A0L(abstractC38141kx.A0G("allows_multiple_selection"), false);
        boolean zA1T = AbstractC93744aC.A1T(abstractC38141kx, "should_add_to_order_summary", false);
        boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kx, "optional", false);
        CheckoutCustomOption checkoutCustomOption = abstractC38141kx.A0d("custom_option") ? (CheckoutCustomOption) OZM.A00(mwe.A0E, abstractC38141kx, "custom_option", str) : null;
        CheckoutOptionsPurchaseInfoExtension checkoutOptionsPurchaseInfoExtension = new CheckoutOptionsPurchaseInfoExtension();
        checkoutOptionsPurchaseInfoExtension.A05 = strA0q;
        checkoutOptionsPurchaseInfoExtension.A06 = strA0q2;
        checkoutOptionsPurchaseInfoExtension.A03 = strA0q3;
        checkoutOptionsPurchaseInfoExtension.A04 = strA0q4;
        checkoutOptionsPurchaseInfoExtension.A02 = immutableListA0E;
        checkoutOptionsPurchaseInfoExtension.A01 = immutableList;
        checkoutOptionsPurchaseInfoExtension.A07 = zA0L;
        checkoutOptionsPurchaseInfoExtension.A08 = zA1T;
        checkoutOptionsPurchaseInfoExtension.A00 = checkoutCustomOption;
        checkoutOptionsPurchaseInfoExtension.A09 = zA1T2;
        boolean z = true;
        if (immutableListA0E.size() > 1 && !zA0L) {
            z = false;
        }
        Preconditions.checkArgument(z, "Multiple options can be preselected only when multi-selection is allowed.");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutOptionsPurchaseInfoExtension;
    }
}
