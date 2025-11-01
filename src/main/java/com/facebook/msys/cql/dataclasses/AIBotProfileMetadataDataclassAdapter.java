package com.facebook.msys.cql.dataclasses;

import org.json.JSONObject;
import p000X.AbstractC187648sH;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C4LI;
import p000X.C56518SBy;
import p000X.C57660Ssh;
import p000X.InterfaceC60184UCo;

/* loaded from: classes11.dex */
public final class AIBotProfileMetadataDataclassAdapter extends C4LI {
    public static final C57660Ssh Companion = new C57660Ssh();
    public static final AIBotProfileMetadataDataclassAdapter INSTANCE = new AIBotProfileMetadataDataclassAdapter();

    @Override // p000X.C4LI
    public InterfaceC60184UCo toAdaptedObject(String str) {
        if (str != null) {
            return new C56518SBy(new JSONObject(str));
        }
        throw AnonymousClass001.A0R("Trying to create AIBotProfileMetadataDataclass from null string");
    }

    @Override // p000X.C4LI
    public InterfaceC60184UCo toNullableAdaptedObject(String str) {
        if (str == null) {
            return null;
        }
        C02M.A05("AIBotProfileMetadataDataclassImpl.toNullableAdaptedObject.Deserialize", -1988403300);
        try {
            C56518SBy c56518SBy = new C56518SBy(new JSONObject(str));
            C02M.A00(609547912);
            return c56518SBy;
        } catch (Throwable th) {
            C02M.A00(-1328794345);
            throw th;
        }
    }

    public String toNullableRawObject(InterfaceC60184UCo interfaceC60184UCo) {
        if (interfaceC60184UCo != null) {
            return toRawObject(interfaceC60184UCo);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toRawObject(InterfaceC60184UCo interfaceC60184UCo) {
        String string;
        if (interfaceC60184UCo == 0 || (string = ((AbstractC187648sH) interfaceC60184UCo).A01.toString()) == null) {
            throw AnonymousClass001.A0R("Trying to get string from null AIBotProfileMetadataDataclass");
        }
        return string;
    }
}
