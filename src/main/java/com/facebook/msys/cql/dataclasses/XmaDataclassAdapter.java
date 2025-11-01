package com.facebook.msys.cql.dataclasses;

import org.json.JSONObject;
import p000X.AbstractC187648sH;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C18N;
import p000X.C4LI;
import p000X.C5XE;
import p000X.C6S5;
import p000X.InterfaceC114275Yq;

/* loaded from: classes4.dex */
public final class XmaDataclassAdapter extends C4LI {
    public static final C6S5 Companion = new C6S5();
    public static final XmaDataclassAdapter INSTANCE = new XmaDataclassAdapter();

    @Override // p000X.C4LI
    public InterfaceC114275Yq toAdaptedObject(String str) {
        if (str != null) {
            return new C5XE(C18N.A18(str));
        }
        throw AnonymousClass001.A0R("Trying to create XmaDataclass from null string");
    }

    @Override // p000X.C4LI
    public InterfaceC114275Yq toNullableAdaptedObject(String str) {
        if (str == null) {
            return null;
        }
        C02M.A05("XmaDataclassImpl.toNullableAdaptedObject.Deserialize", 324103212);
        try {
            C5XE c5xe = new C5XE(new JSONObject(str));
            C02M.A00(462920064);
            return c5xe;
        } catch (Throwable th) {
            C02M.A00(-1418394067);
            throw th;
        }
    }

    public String toNullableRawObject(InterfaceC114275Yq interfaceC114275Yq) {
        if (interfaceC114275Yq != null) {
            return toRawObject(interfaceC114275Yq);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toRawObject(InterfaceC114275Yq interfaceC114275Yq) {
        String string;
        if (interfaceC114275Yq == 0 || (string = ((AbstractC187648sH) interfaceC114275Yq).A01.toString()) == null) {
            throw AnonymousClass001.A0R("Trying to get string from null XmaDataclass");
        }
        return string;
    }
}
