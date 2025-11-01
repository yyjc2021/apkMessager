package com.facebook.msys.cql.dataclasses;

import org.json.JSONObject;
import p000X.AbstractC187648sH;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C113765Vi;
import p000X.C4LI;
import p000X.C5Sg;
import p000X.InterfaceC113135Si;

/* loaded from: classes3.dex */
public final class ReadOnlyMessageMetadataDataclassAdapter extends C4LI {
    public static final C5Sg Companion = new C5Sg();
    public static final ReadOnlyMessageMetadataDataclassAdapter INSTANCE = new ReadOnlyMessageMetadataDataclassAdapter();

    @Override // p000X.C4LI
    public InterfaceC113135Si toAdaptedObject(String str) {
        if (str != null) {
            return new C113765Vi(new JSONObject(str));
        }
        throw AnonymousClass001.A0R("Trying to create ReadOnlyMessageMetadataDataclass from null string");
    }

    @Override // p000X.C4LI
    public InterfaceC113135Si toNullableAdaptedObject(String str) {
        if (str == null) {
            return null;
        }
        C02M.A05("ReadOnlyMessageMetadataDataclassAdapter.toNullableAdaptedObject.Deserialize", 912460440);
        try {
            C113765Vi c113765Vi = new C113765Vi(new JSONObject(str));
            C02M.A00(-1169828240);
            return c113765Vi;
        } catch (Throwable th) {
            C02M.A00(-698625127);
            throw th;
        }
    }

    public String toNullableRawObject(InterfaceC113135Si interfaceC113135Si) {
        if (interfaceC113135Si != null) {
            return toRawObject(interfaceC113135Si);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toRawObject(InterfaceC113135Si interfaceC113135Si) {
        String string;
        if (interfaceC113135Si == 0 || (string = ((AbstractC187648sH) interfaceC113135Si).A01.toString()) == null) {
            throw AnonymousClass001.A0R("Trying to get string from null ReadOnlyMessageMetadataDataclass");
        }
        return string;
    }
}
