package com.crossapp.graphql.facebook.enums.stringdefs;

import java.util.Set;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC56227Rya;

/* loaded from: classes11.dex */
public final class GraphQLCurrencyCodeSet {
    public static final Set A00;

    static {
        String[] strArr = new String[57];
        System.arraycopy(AbstractC56226RyZ.A1K(), 0, strArr, 0, 27);
        AbstractC56227Rya.A0B(strArr);
        A00 = AbstractC50865Og0.A16(new String[]{"VEF", "VND", "ZAR"}, strArr, 0, 54, 3);
    }

    public static final Set getSet() {
        return A00;
    }
}
