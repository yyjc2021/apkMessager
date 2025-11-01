package com.facebook.msys.cql.dataclasses;

import org.json.JSONObject;
import p000X.AbstractC187648sH;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C4LI;
import p000X.C56519SBz;
import p000X.C57661Ssi;
import p000X.InterfaceC60185UCp;

/* loaded from: classes11.dex */
public final class SignedDataclassValidationParamsAdapter extends C4LI {
    public static final C57661Ssi Companion = new C57661Ssi();
    public static final SignedDataclassValidationParamsAdapter INSTANCE = new SignedDataclassValidationParamsAdapter();

    @Override // p000X.C4LI
    public InterfaceC60185UCp toAdaptedObject(String str) {
        if (str != null) {
            return new C56519SBz(new JSONObject(str));
        }
        throw AnonymousClass001.A0R("Trying to create SignedDataclassValidationParams from null string");
    }

    @Override // p000X.C4LI
    public InterfaceC60185UCp toNullableAdaptedObject(String str) {
        if (str == null) {
            return null;
        }
        C02M.A05("SignedDataclassValidationParamsImpl.toNullableAdaptedObject.Deserialize", 1388539392);
        try {
            C56519SBz c56519SBz = new C56519SBz(new JSONObject(str));
            C02M.A00(487506651);
            return c56519SBz;
        } catch (Throwable th) {
            C02M.A00(-955696922);
            throw th;
        }
    }

    public String toNullableRawObject(InterfaceC60185UCp interfaceC60185UCp) {
        if (interfaceC60185UCp != null) {
            return toRawObject(interfaceC60185UCp);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toRawObject(InterfaceC60185UCp interfaceC60185UCp) {
        String string;
        if (interfaceC60185UCp == 0 || (string = ((AbstractC187648sH) interfaceC60185UCp).A01.toString()) == null) {
            throw AnonymousClass001.A0R("Trying to get string from null SignedDataclassValidationParams");
        }
        return string;
    }
}
