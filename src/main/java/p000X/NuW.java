package p000X;

import com.facebook.payments.checkout.configuration.model.MemoCheckoutPurchaseInfoExtension;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.model.FormFieldProperty;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuW implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        Preconditions.checkArgument(C18O.A1W(MLD.A00(C0FA.A0J(abstractC38141kx.A0G("identifier"), null)), MLD.A08));
        ML6 ml6 = ML6.NOTE;
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "placeholder_text", null);
        FormFieldAttributes formFieldAttributes = new FormFieldAttributes(ml6, ML7.A00(AbstractC93744aC.A0q(abstractC38141kx, "type", null)), C0FA.A0L(abstractC38141kx.A0G("optional"), false) ? FormFieldProperty.OPTIONAL : FormFieldProperty.REQUIRED, null, strA0q, AbstractC93744aC.A0q(abstractC38141kx, "prefilled_content", null), null, null, AbstractC93744aC.A02(abstractC38141kx, "length", 0));
        MemoCheckoutPurchaseInfoExtension memoCheckoutPurchaseInfoExtension = new MemoCheckoutPurchaseInfoExtension();
        memoCheckoutPurchaseInfoExtension.A00 = formFieldAttributes;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return memoCheckoutPurchaseInfoExtension;
    }
}
