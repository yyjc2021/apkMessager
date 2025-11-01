package com.facebook.papaya.client.type;

import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.EnumC118205hE;

/* loaded from: classes4.dex */
public final class PapayaRestrictions {
    public final Map A00 = AnonymousClass001.A0w();

    public final ImmutableMap A00() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            builderA0O.put(((EnumC118205hE) entryA13.getKey()).identifier, Long.valueOf(AnonymousClass001.A07(entryA13.getValue())));
        }
        return AbstractC93744aC.A0R(builderA0O);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((PapayaRestrictions) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
