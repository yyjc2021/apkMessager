package p000X;

import com.facebook.payments.shipping.model.ShippingStyle;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.MWy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46934MWy {
    public C0M4 A00;
    public ImmutableMap A01;

    public C48633NDj A00(ShippingStyle shippingStyle) {
        ImmutableMap immutableMap = this.A01;
        if (!immutableMap.containsKey(shippingStyle)) {
            shippingStyle = ShippingStyle.SIMPLE;
        }
        return (C48633NDj) ((MUU) immutableMap.get(shippingStyle)).A00.get();
    }
}
