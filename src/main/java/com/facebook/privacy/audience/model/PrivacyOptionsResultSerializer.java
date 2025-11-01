package com.facebook.privacy.audience.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC50866Og1;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes11.dex */
public class PrivacyOptionsResultSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new PrivacyOptionsResultSerializer(), PrivacyOptionsResult.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        PrivacyOptionsResult privacyOptionsResult = (PrivacyOptionsResult) obj;
        if (privacyOptionsResult == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "basic_privacy_options", privacyOptionsResult.basicPrivacyOptions);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "friend_list_privacy_options", privacyOptionsResult.friendListPrivacyOptions);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "primary_option_indices", privacyOptionsResult.primaryOptionIndices);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "expandable_privacy_option_indices", privacyOptionsResult.expandablePrivacyOptionIndices);
        int i = privacyOptionsResult.selectedPrivacyOptionIndex;
        c4mk.A16("selected_privacy_option_index");
        c4mk.A0q(i);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, privacyOptionsResult.selectedPrivacyOption, "selected_privacy_option");
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "audience_picker_description_override", privacyOptionsResult.audiencePickerDescriptionFromServer);
        AbstractC39481nm.A0E(c4mk, "privacy_write_id", privacyOptionsResult.privacyWriteId);
        int i2 = privacyOptionsResult.recentPrivacyOptionIndex;
        c4mk.A16("recent_privacy_option_index");
        c4mk.A0q(i2);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, privacyOptionsResult.recentPrivacyOption, "recent_privacy_option");
        boolean z = privacyOptionsResult.isSelectedOptionExternal;
        c4mk.A16("is_selected_option_external");
        c4mk.A1D(z);
        AbstractC50866Og1.A1I(c4mk, "is_result_from_server", privacyOptionsResult.isResultFromServer);
    }
}
