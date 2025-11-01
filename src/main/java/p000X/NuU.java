package p000X;

import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.FormRowDefinition;
import com.facebook.payments.model.FormFieldProperty;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuU implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = abstractC38141kx.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it);
            AbstractC44814L6t.A1N(abstractC38141kxA0V, "identifier");
            InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(C0FA.A0J(abstractC38141kxA0V.A0G("identifier"), null), ML6.values());
            ML6 ml6 = ML6.UNKNOWN;
            if (interfaceC50449OTeA00 == null) {
                interfaceC50449OTeA00 = ml6;
            }
            ML6 ml62 = (ML6) interfaceC50449OTeA00;
            if (ml62 != ml6) {
                String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0V, "placeholder_text", null);
                builderA0x.add((Object) new FormFieldAttributes(ml62, ML7.A00(AbstractC93744aC.A0q(abstractC38141kxA0V, "type", null)), AbstractC44812L6r.A1X(abstractC38141kxA0V, "optional") ? FormFieldProperty.OPTIONAL : FormFieldProperty.REQUIRED, AbstractC93744aC.A0q(abstractC38141kxA0V, "currency", null), strA0q, AbstractC93744aC.A0q(abstractC38141kxA0V, "prefilled_content", null), AbstractC93744aC.A0q(abstractC38141kxA0V, "price_tag", null), null, C0FA.A02(abstractC38141kxA0V.A0G("length"), Integer.MAX_VALUE)));
            }
        }
        ImmutableList immutableListBuild = builderA0x.build();
        FormRowDefinition formRowDefinition = new FormRowDefinition();
        formRowDefinition.A00 = immutableListBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return formRowDefinition;
    }
}
