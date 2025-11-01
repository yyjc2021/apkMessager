package p000X;

import android.os.Bundle;
import com.facebook.payments.cart.model.SimpleCartItem;

/* renamed from: X.Msd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48043Msd {
    public C48349Mzm A00;
    public C183928l4 A01;
    public AbstractC48678NGv A02;

    public static void A00(C48043Msd c48043Msd, SimpleCartItem simpleCartItem, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("extra_user_action", simpleCartItem);
        bundleA0G.putString("view_name", str);
        c48043Msd.A02.A05(new C47959MrA(bundleA0G, C0RG.A0j));
    }
}
