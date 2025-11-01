package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.7Um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156267Um {
    public static final ImmutableMap A00(C1D3 c1d3, C97344h5 c97344h5, String str) {
        C24750yX.A0G(c1d3, 0);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put("locale", c1d3.A01());
        if (str != null) {
            builder.put("client_country_code", str);
        }
        if (c97344h5 != null) {
            c97344h5.A00.get();
            c97344h5.A00.get();
            builder.put("access_token", AbstractC10760Rg.A0n("", "256002347743983", AnonymousClass000.A00(8), '|'));
        }
        return AbstractC93744aC.A0R(builder);
    }
}
