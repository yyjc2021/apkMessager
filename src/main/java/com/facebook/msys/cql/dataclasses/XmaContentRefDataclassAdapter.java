package com.facebook.msys.cql.dataclasses;

import org.json.JSONObject;
import p000X.AbstractC187648sH;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C138796em;
import p000X.C18N;
import p000X.C4LI;
import p000X.C7A2;
import p000X.InterfaceC138806en;

/* loaded from: classes4.dex */
public final class XmaContentRefDataclassAdapter extends C4LI {
    public static final C138796em Companion = new C138796em();
    public static final XmaContentRefDataclassAdapter INSTANCE = new XmaContentRefDataclassAdapter();

    @Override // p000X.C4LI
    public InterfaceC138806en toAdaptedObject(String str) {
        if (str != null) {
            return new C7A2(C18N.A18(str));
        }
        throw AnonymousClass001.A0R("Trying to create XmaContentRefDataclass from null string");
    }

    @Override // p000X.C4LI
    public InterfaceC138806en toNullableAdaptedObject(String str) {
        if (str == null) {
            return null;
        }
        C02M.A05("XmaContentRefDataclassImpl.toNullableAdaptedObject.Deserialize", -1366890266);
        try {
            C7A2 c7a2 = new C7A2(new JSONObject(str));
            C02M.A00(-1950496410);
            return c7a2;
        } catch (Throwable th) {
            C02M.A00(1078972292);
            throw th;
        }
    }

    public String toNullableRawObject(InterfaceC138806en interfaceC138806en) {
        if (interfaceC138806en != null) {
            return toRawObject(interfaceC138806en);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toRawObject(InterfaceC138806en interfaceC138806en) {
        String string;
        if (interfaceC138806en == 0 || (string = ((AbstractC187648sH) interfaceC138806en).A01.toString()) == null) {
            throw AnonymousClass001.A0R("Trying to get string from null XmaContentRefDataclass");
        }
        return string;
    }
}
