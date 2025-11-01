package p000X;

import com.facebook.payments.checkout.configuration.model.NotesCheckoutPurchaseInfoExtension;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.model.FormFieldProperty;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuV implements OZM {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0018  */
    @Override // p000X.OZM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        boolean z;
        MLD mldA00 = MLD.A00(C0FA.A0J(abstractC38141kx.A0G("identifier"), null));
        if (mldA00 != MLD.A09) {
            z = mldA00 == MLD.A02;
        }
        Preconditions.checkArgument(z);
        FormFieldAttributes formFieldAttributes = new FormFieldAttributes(ML6.NOTE, ML7.A00(AbstractC93744aC.A0q(abstractC38141kx, "type", null)), C0FA.A0L(abstractC38141kx.A0G("optional"), false) ? FormFieldProperty.OPTIONAL : FormFieldProperty.REQUIRED, null, AbstractC93744aC.A0q(abstractC38141kx, "placeholder_text", null), AbstractC93744aC.A0q(abstractC38141kx, "prefilled_content", null), null, null, AbstractC93744aC.A02(abstractC38141kx, "length", 0));
        NotesCheckoutPurchaseInfoExtension notesCheckoutPurchaseInfoExtension = new NotesCheckoutPurchaseInfoExtension();
        notesCheckoutPurchaseInfoExtension.A01 = formFieldAttributes;
        notesCheckoutPurchaseInfoExtension.A00 = mldA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return notesCheckoutPurchaseInfoExtension;
    }
}
