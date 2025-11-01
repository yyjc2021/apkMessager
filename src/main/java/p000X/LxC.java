package p000X;

import android.net.Uri;
import android.os.Parcelable;
import com.facebook.payments.cart.model.CatalogItemsConfig;
import com.facebook.payments.cart.model.CustomItemsConfig;
import com.facebook.payments.cart.model.InvoiceConfirmationCreationConfig;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.FormRowDefinition;
import com.facebook.payments.invoice.protocol.InvoiceConfigResult;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LxC extends AbstractC864840v {
    public static final String __redex_internal_original_name = "PaymentsNetworkOperation";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.google.common.collect.ImmutableCollection] */
    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        Uri uriA0F;
        CustomItemsConfig customItemsConfig;
        CatalogItemsConfig catalogItemsConfig;
        InvoiceConfirmationCreationConfig invoiceConfirmationCreationConfig;
        SimpleCartScreenConfig simpleCartScreenConfig;
        if (!(this instanceof LxB)) {
            return (Parcelable) c867842a.A00().A1G(this.A01);
        }
        MPD mpd = ((LxB) this).A01;
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        AbstractC38141kx abstractC38141kxA0E = C0FA.A09(abstractC38141kxA01, "data").A0E(0);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0E.A0G("invoice_creation_config");
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0E.A0G("invoice_content_configuration");
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0E.A0G("invoice_onboarding_config");
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0E.A0G("invoice_confirmation_config");
        if (abstractC38141kxA0G3 != null) {
            uriA0F = AbstractC93734aB.A0F(C0FA.A0I(abstractC38141kxA0G3, "onboarding_url"));
            simpleCartScreenConfig = null;
        } else {
            if (abstractC38141kxA0G == null) {
                throw AbstractC44814L6t.A0s("Json data received ", abstractC38141kxA01.toString());
            }
            uriA0F = null;
            String strA0J = C0FA.A0J(abstractC38141kxA0G.A0G("title"), null);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0G, "currency", null);
            int iA02 = C0FA.A02(abstractC38141kxA0G.A0G("invoice_item_limit"), Integer.MAX_VALUE);
            AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0G.A0G("custom_items");
            if (abstractC38141kxA0G5 == null) {
                customItemsConfig = null;
            } else {
                ImmutableList immutableListM410of = ImmutableList.m410of();
                try {
                    immutableListM410of = (ImmutableCollection) AbstractC44813L6s.A0K(mpd.A00.A0I).CgU(C0FA.A09(abstractC38141kxA0G5, "item_info"), "1.1.1");
                } catch (IOException unused) {
                }
                ImmutableMap.Builder builderA0O = C18O.A0O();
                if (!immutableListM410of.isEmpty()) {
                    C4GG it = immutableListM410of.iterator();
                    while (it.hasNext()) {
                        ImmutableList immutableList = ((FormRowDefinition) it.next()).A00;
                        builderA0O.put(((FormFieldAttributes) immutableList.get(0)).A01, immutableList.get(0));
                    }
                }
                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0G5, "actionable_title", null);
                int iA022 = AbstractC93744aC.A02(abstractC38141kxA0G5, "quantity_limit", Integer.MAX_VALUE);
                ImmutableMap immutableMapBuild = builderA0O.build();
                customItemsConfig = new CustomItemsConfig();
                customItemsConfig.A02 = strA0q2;
                customItemsConfig.A00 = iA022;
                customItemsConfig.A01 = immutableMapBuild;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA0G.A0G("catalog_items");
            if (abstractC38141kxA0G6 == null) {
                catalogItemsConfig = null;
            } else {
                boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA0G6, "customize_price", false);
                catalogItemsConfig = new CatalogItemsConfig();
                catalogItemsConfig.A00 = zA1T;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (abstractC38141kxA0G4 == null) {
                invoiceConfirmationCreationConfig = null;
            } else {
                Parcelable.Creator creator = CurrencyAmount.CREATOR;
                CurrencyAmount currencyAmount = new CurrencyAmount(AbstractC93744aC.A0q(abstractC38141kxA0G4, "currency", null), AbstractC93744aC.A02(abstractC38141kxA0G4, "max_amount", 0));
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0G4, "title", null);
                String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0G4, "item_title", null);
                invoiceConfirmationCreationConfig = new InvoiceConfirmationCreationConfig();
                invoiceConfirmationCreationConfig.A02 = strA0q3;
                invoiceConfirmationCreationConfig.A01 = strA0q4;
                invoiceConfirmationCreationConfig.A00 = currencyAmount;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            Parcelable parcelable = (Parcelable) AbstractC44813L6s.A0K(mpd.A00.A0K).CgU(abstractC38141kxA0G2, "1.1.2");
            simpleCartScreenConfig = new SimpleCartScreenConfig();
            simpleCartScreenConfig.A06 = strA0J;
            simpleCartScreenConfig.A05 = strA0q;
            simpleCartScreenConfig.A00 = iA02;
            simpleCartScreenConfig.A03 = customItemsConfig;
            simpleCartScreenConfig.A02 = catalogItemsConfig;
            simpleCartScreenConfig.A04 = invoiceConfirmationCreationConfig;
            simpleCartScreenConfig.A01 = parcelable;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        InvoiceConfigResult invoiceConfigResult = new InvoiceConfigResult();
        invoiceConfigResult.A01 = simpleCartScreenConfig;
        invoiceConfigResult.A00 = uriA0F;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return invoiceConfigResult;
    }
}
