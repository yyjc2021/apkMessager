package com.crossapp.graphql.facebook.enums.stringdefs;

import java.util.Set;
import p000X.AbstractC23750vr;
import p000X.C18O;
import p000X.L6v;

/* loaded from: classes9.dex */
public final class GraphQLPAYFBPayAuthenticationActionTypeSet {
    public static final Set A00;

    static {
        String[] strArr = new String[32];
        System.arraycopy(new String[]{"VERIFY_PIN_TO_DISABLE_BIO_HUB", "VERIFY_PIN_TO_DISABLE_PIN_HUB", "VERIFY_PIN_TO_ENABLE_BIO_HUB", "VERIFY_PIN_TO_ENABLE_PIN_HUB", "VERIFY_PIN_TO_PAY"}, C18O.A1X(L6v.A08(), strArr) ? 1 : 0, strArr, 27, 5);
        A00 = AbstractC23750vr.A05(strArr);
    }

    public static final Set getSet() {
        return A00;
    }
}
