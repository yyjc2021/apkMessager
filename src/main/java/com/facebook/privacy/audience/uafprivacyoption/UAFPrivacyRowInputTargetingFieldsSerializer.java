package com.facebook.privacy.audience.uafprivacyoption;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes8.dex */
public class UAFPrivacyRowInputTargetingFieldsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new UAFPrivacyRowInputTargetingFieldsSerializer(), UAFPrivacyRowInputTargetingFields.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        UAFPrivacyRowInputTargetingFields uAFPrivacyRowInputTargetingFields = (UAFPrivacyRowInputTargetingFields) obj;
        if (uAFPrivacyRowInputTargetingFields == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "targetedPublishingFields", uAFPrivacyRowInputTargetingFields.targetedPublishingFields);
        AbstractC39481nm.A0E(c4mk, "targetedPublishingId", uAFPrivacyRowInputTargetingFields.targetedPublishingId);
        c4mk.A0j();
    }
}
