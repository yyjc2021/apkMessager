package com.facebook.privacy.audience.uafprivacyoption;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class UAFPrivacyRowInputSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new UAFPrivacyRowInputSerializer(), UAFPrivacyRowInput.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        UAFPrivacyRowInput uAFPrivacyRowInput = (UAFPrivacyRowInput) obj;
        if (uAFPrivacyRowInput == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, uAFPrivacyRowInput.privacyTargeting, "privacyTargeting");
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "allow", uAFPrivacyRowInput.allow);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "deny", uAFPrivacyRowInput.deny);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, uAFPrivacyRowInput.tagExpansionState, "tagExpansionState");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, uAFPrivacyRowInput.baseState, "baseState");
        c4mk.A0j();
    }
}
