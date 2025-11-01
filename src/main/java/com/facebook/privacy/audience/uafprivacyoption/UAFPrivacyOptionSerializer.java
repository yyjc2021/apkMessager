package com.facebook.privacy.audience.uafprivacyoption;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes11.dex */
public class UAFPrivacyOptionSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new UAFPrivacyOptionSerializer(), UAFPrivacyOption.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        UAFPrivacyOption uAFPrivacyOption = (UAFPrivacyOption) obj;
        if (uAFPrivacyOption == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "name", uAFPrivacyOption.name);
        AbstractC39481nm.A0E(c4mk, "label", uAFPrivacyOption.label);
        AbstractC39481nm.A0E(c4mk, "legacyGraphApiPrivacyJson", uAFPrivacyOption.legacyGraphApiPrivacyJson);
        AbstractC39481nm.A0E(c4mk, "privacyPostParam", uAFPrivacyOption.privacyPostParam);
        AbstractC39481nm.A0E(c4mk, "explanation", uAFPrivacyOption.explanation);
        AbstractC39481nm.A0E(c4mk, "descriptionText", uAFPrivacyOption.descriptionText);
        AbstractC39481nm.A0E(c4mk, "id", uAFPrivacyOption.f3810id);
        AbstractC39481nm.A0E(c4mk, "type", uAFPrivacyOption.type);
        boolean z = uAFPrivacyOption.isEarlyAccessOn;
        c4mk.A16("isEarlyAccessOn");
        c4mk.A1D(z);
        boolean z2 = uAFPrivacyOption.isPrimary;
        c4mk.A16("isPrimary");
        c4mk.A1D(z2);
        boolean z3 = uAFPrivacyOption.isSelected;
        c4mk.A16("isSelected");
        c4mk.A1D(z3);
        boolean z4 = uAFPrivacyOption.isMostRecent;
        c4mk.A16("isMostRecent");
        c4mk.A1D(z4);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, uAFPrivacyOption.currentTagExpansion, "currentTagExpansion");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, uAFPrivacyOption.infoType, "infoType");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, uAFPrivacyOption.savedCustomPrivacyType, "savedCustomPrivacyType");
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "excludedMembers", uAFPrivacyOption.excludedMembers);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "includedMembers", uAFPrivacyOption.includedMembers);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, uAFPrivacyOption.iconImage, "iconImage");
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tagExpansionOptions", uAFPrivacyOption.tagExpansionOptions);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, uAFPrivacyOption.privacyRowInput, "privacyRowInput");
        c4mk.A0j();
    }
}
