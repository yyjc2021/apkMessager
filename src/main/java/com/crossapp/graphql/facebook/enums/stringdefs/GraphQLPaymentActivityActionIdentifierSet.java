package com.crossapp.graphql.facebook.enums.stringdefs;

import com.facebook.acra.util.minidump.MinidumpReader;
import java.util.Set;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC56227Rya;

/* loaded from: classes11.dex */
public final class GraphQLPaymentActivityActionIdentifierSet {
    public static final Set A00;

    static {
        String[] strArr = new String[170];
        System.arraycopy(AbstractC56226RyZ.A1O(), 0, strArr, 0, 27);
        AbstractC56227Rya.A08(strArr);
        System.arraycopy(AbstractC56227Rya.A0g(), 0, strArr, 54, 27);
        System.arraycopy(AbstractC56227Rya.A0R(), 0, strArr, 81, 27);
        System.arraycopy(AbstractC56226RyZ.A1V(), 0, strArr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(AbstractC56227Rya.A0S(), 0, strArr, 135, 27);
        A00 = AbstractC50865Og0.A16(new String[]{"VIEW_ORDER_DETAILS", "VIEW_PDP", "VIEW_RECEIPT", "VIEW_REFUNDED_CLAIM", "VIEW_RETURN_LABEL", "VIEW_SELLER", "VIEW_SHOP_ORDER", "WRITE_REVIEW"}, strArr, 0, 162, 8);
    }

    public static final Set getSet() {
        return A00;
    }
}
