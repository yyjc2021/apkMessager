package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.payments.cart.model.CatalogItemsConfig;
import com.facebook.payments.cart.model.CustomItemsConfig;
import com.facebook.payments.cart.model.PaymentsCartParams;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.form.PaymentsFormActivity;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.ItemFormData;
import com.facebook.payments.form.model.PaymentsFormParams;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.p093ui.MediaGridTextLayoutParams;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mzm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48349Mzm {
    public Context A00;
    public PaymentsCartParams A01;
    public AbstractC48678NGv A02;

    private void A00(SimpleCartItem simpleCartItem, SimpleCartScreenConfig simpleCartScreenConfig, String str, int i) {
        ImmutableMap immutableMapM424of = RegularImmutableMap.A03;
        int i2 = simpleCartItem.A00;
        int i3 = simpleCartItem.A01;
        CatalogItemsConfig catalogItemsConfig = simpleCartScreenConfig.A02;
        if (catalogItemsConfig != null && catalogItemsConfig.A00) {
            ML6 ml6 = ML6.PRICE;
            immutableMapM424of = ImmutableMap.m424of((Object) ml6, (Object) new FormFieldAttributes(ml6, ML7.PRICE, FormFieldProperty.REQUIRED, null, this.A00.getString(2132030957), String.valueOf(simpleCartItem.A03.A01), null, null, 0));
        }
        String str2 = simpleCartItem.A08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str3 = simpleCartItem.A07;
        String str4 = simpleCartItem.A06;
        String str5 = simpleCartItem.A05;
        ImmutableList immutableListM411of = str5 != null ? ImmutableList.m411of((Object) str5) : null;
        MediaGridTextLayoutParams mediaGridTextLayoutParams = new MediaGridTextLayoutParams();
        if (immutableListM411of == null) {
            immutableListM411of = ImmutableList.m410of();
        }
        mediaGridTextLayoutParams.A00 = immutableListM411of;
        mediaGridTextLayoutParams.A04 = str2;
        mediaGridTextLayoutParams.A05 = null;
        mediaGridTextLayoutParams.A03 = str3;
        mediaGridTextLayoutParams.A02 = str4;
        mediaGridTextLayoutParams.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PaymentsDecoratorParams paymentsDecoratorParams = this.A01.A00;
        PaymentsTitleBarStyle paymentsTitleBarStyle = paymentsDecoratorParams.paymentsTitleBarStyle;
        PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParams.paymentsTitleBarTitleStyle;
        String str6 = paymentsDecoratorParams.paymentsTitleBarButtonText;
        Optional optional = paymentsDecoratorParams.A00;
        boolean z = paymentsDecoratorParams.isFullScreenModal;
        String str7 = paymentsDecoratorParams.paymentsPayBarButtonText;
        PaymentsDecoratorParams paymentsDecoratorParams2 = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A03, paymentsTitleBarStyle, paymentsTitleBarTitleStyle, optional, str7 != null ? str7 : null, str6, z);
        Context context = this.A00;
        MGR mgr = MGR.ITEM_FORM_CONTROLLER;
        String string = context.getString(2132030262);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ItemFormData itemFormData = new ItemFormData(simpleCartItem, mediaGridTextLayoutParams, immutableMapM424of, i2, i3);
        PaymentsFormParams paymentsFormParams = new PaymentsFormParams();
        paymentsFormParams.A01 = mgr;
        paymentsFormParams.A05 = string;
        paymentsFormParams.A00 = paymentsDecoratorParams2;
        paymentsFormParams.A07 = true;
        paymentsFormParams.A02 = itemFormData;
        paymentsFormParams.A06 = str;
        paymentsFormParams.A03 = null;
        paymentsFormParams.A04 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA0E = C18N.A0E(context, PaymentsFormActivity.class);
        intentA0E.putExtra("extra_payments_form_params", paymentsFormParams);
        this.A02.A04(intentA0E, i);
    }

    public void A01(SimpleCartItem simpleCartItem, SimpleCartScreenConfig simpleCartScreenConfig) {
        String string;
        String string2;
        int i;
        int iOrdinal = simpleCartItem.A02.ordinal();
        if (iOrdinal == 1) {
            string = this.A00.getString(2132022823);
            string2 = null;
            i = 2;
        } else {
            if (iOrdinal == 0) {
                A00(simpleCartItem, simpleCartScreenConfig, this.A00.getString(2132022823), 3);
                return;
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 2) {
                    throw AnonymousClass001.A0p();
                }
                A00(simpleCartItem, simpleCartScreenConfig, this.A00.getString(2132022824), 5);
                return;
            } else {
                string = this.A00.getString(2132022824);
                string2 = simpleCartItem.A03.A01.toString();
                i = 4;
            }
        }
        CustomItemsConfig customItemsConfig = simpleCartScreenConfig.A03;
        ImmutableMap immutableMap = customItemsConfig.A01;
        Preconditions.checkNotNull(immutableMap);
        int i2 = customItemsConfig.A00;
        int i3 = simpleCartItem.A00;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        ML6 ml6 = ML6.TITLE;
        if (immutableMap.containsKey(ml6)) {
            builderA0O.put(ml6, ((FormFieldAttributes) immutableMap.get(ml6)).A00(simpleCartItem.A08));
        }
        ML6 ml62 = ML6.SUBTITLE;
        if (immutableMap.containsKey(ml62)) {
            builderA0O.put(ml62, ((FormFieldAttributes) immutableMap.get(ml62)).A00(simpleCartItem.A07));
        }
        ML6 ml63 = ML6.PRICE;
        if (immutableMap.containsKey(ml63)) {
            builderA0O.put(ml63, ((FormFieldAttributes) immutableMap.get(ml63)).A00(string2));
        }
        ImmutableMap immutableMapBuild = builderA0O.build();
        PaymentsDecoratorParams paymentsDecoratorParams = this.A01.A00;
        PaymentsTitleBarStyle paymentsTitleBarStyle = paymentsDecoratorParams.paymentsTitleBarStyle;
        PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle = paymentsDecoratorParams.paymentsTitleBarTitleStyle;
        String str = paymentsDecoratorParams.paymentsTitleBarButtonText;
        Optional optional = paymentsDecoratorParams.A00;
        boolean z = paymentsDecoratorParams.isFullScreenModal;
        String str2 = paymentsDecoratorParams.paymentsPayBarButtonText;
        PaymentsDecoratorParams paymentsDecoratorParams2 = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A03, paymentsTitleBarStyle, paymentsTitleBarTitleStyle, optional, str2 != null ? str2 : null, str, z);
        Context context = this.A00;
        MGR mgr = MGR.ITEM_FORM_CONTROLLER;
        String str3 = customItemsConfig.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ItemFormData itemFormData = new ItemFormData(simpleCartItem, null, immutableMapBuild, i3, i2);
        PaymentsFormParams paymentsFormParams = new PaymentsFormParams();
        paymentsFormParams.A01 = mgr;
        paymentsFormParams.A05 = str3;
        paymentsFormParams.A00 = paymentsDecoratorParams2;
        paymentsFormParams.A07 = true;
        paymentsFormParams.A02 = itemFormData;
        paymentsFormParams.A06 = string;
        paymentsFormParams.A03 = null;
        paymentsFormParams.A04 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Preconditions.checkNotNull(context);
        Intent intentA0E = C18N.A0E(context, PaymentsFormActivity.class);
        intentA0E.putExtra("extra_payments_form_params", paymentsFormParams);
        this.A02.A04(intentA0E, i);
    }
}
