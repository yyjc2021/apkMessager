package com.facebook.contacts.graphql;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class ContactPhoneSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ContactPhoneSerializer(), ContactPhone.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ContactPhone contactPhone = (ContactPhone) obj;
        if (contactPhone == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "id", contactPhone.mId);
        AbstractC39481nm.A0E(c4mk, "label", contactPhone.mLabel);
        AbstractC39481nm.A0E(c4mk, "displayNumber", contactPhone.mDisplayNumber);
        AbstractC39481nm.A0E(c4mk, "universalNumber", contactPhone.mUniversalNumber);
        boolean z = contactPhone.mIsVerified;
        c4mk.A16("isVerified");
        c4mk.A1D(z);
        c4mk.A0j();
    }
}
