package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutConfigPrice;
import com.facebook.payments.checkout.configuration.model.CheckoutContentConfiguration;
import com.facebook.payments.checkout.configuration.model.CheckoutEntity;
import com.facebook.payments.checkout.configuration.model.CheckoutPayActionContent;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuK implements OZM {
    public MWE A00;
    public NuM A01;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        CheckoutContentConfiguration checkoutContentConfigurationCgU = this.A01.CgU(abstractC38141kx, str);
        CheckoutEntity checkoutEntity = checkoutContentConfigurationCgU.A01;
        ImmutableList immutableList = checkoutContentConfigurationCgU.A04;
        ImmutableList immutableList2 = checkoutContentConfigurationCgU.A03;
        ImmutableList immutableList3 = checkoutContentConfigurationCgU.A05;
        CheckoutPayActionContent checkoutPayActionContent = checkoutContentConfigurationCgU.A02;
        CheckoutConfigPrice checkoutConfigPrice = checkoutContentConfigurationCgU.A00;
        if (abstractC38141kx.A0d("entity")) {
            checkoutEntity = (CheckoutEntity) OZM.A00(this.A00.A0L, abstractC38141kx, "entity", str);
        }
        if (abstractC38141kx.A0d("price_total")) {
            checkoutConfigPrice = (CheckoutConfigPrice) OZM.A00(this.A00.A00, abstractC38141kx, "price_total", str);
        }
        CheckoutContentConfiguration checkoutContentConfiguration = new CheckoutContentConfiguration();
        checkoutContentConfiguration.A01 = checkoutEntity;
        checkoutContentConfiguration.A04 = immutableList;
        checkoutContentConfiguration.A03 = immutableList2;
        checkoutContentConfiguration.A05 = immutableList3;
        checkoutContentConfiguration.A02 = checkoutPayActionContent;
        checkoutContentConfiguration.A00 = checkoutConfigPrice;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutContentConfiguration;
    }
}
