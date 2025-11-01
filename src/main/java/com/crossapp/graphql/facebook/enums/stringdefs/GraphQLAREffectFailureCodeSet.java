package com.crossapp.graphql.facebook.enums.stringdefs;

import java.util.Set;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56227Rya;

/* loaded from: classes11.dex */
public final class GraphQLAREffectFailureCodeSet {
    public static final Set A00;

    static {
        String[] strArr = new String[67];
        System.arraycopy(AbstractC56227Rya.A0O(), 0, strArr, 0, 27);
        AbstractC56227Rya.A06(strArr);
        A00 = AbstractC50865Og0.A16(new String[]{"PLACE_CONSTRAINT", "PRODUCT_VISIBILITY", "SUPER_APP_DISALLOWED", "TEST_CONSTRAINT", "TEST_EFFECT_NOT_WHITELISTED", "THIRD_PARTY_ACCESS", "TIME_OF_DAY_CONSTRAINT", "TIME_OF_WEEK_CONSTRAINT", "TIME_RANGE_CONSTRAINT", "UNKNOWN_PRODUCT", "VERSION_CONFIG_GK", "VERSION_CONFIG_QE", "WRONG_SURFACE"}, strArr, 0, 54, 13);
    }

    public static final Set getSet() {
        return A00;
    }
}
