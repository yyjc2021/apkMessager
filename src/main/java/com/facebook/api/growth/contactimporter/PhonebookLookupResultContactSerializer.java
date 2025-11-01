package com.facebook.api.growth.contactimporter;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes9.dex */
public class PhonebookLookupResultContactSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new PhonebookLookupResultContactSerializer(), PhonebookLookupResultContact.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        PhonebookLookupResultContact phonebookLookupResultContact = (PhonebookLookupResultContact) obj;
        if (phonebookLookupResultContact == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "name", phonebookLookupResultContact.name);
        long j = phonebookLookupResultContact.recordId;
        c4mk.A16("record_id");
        c4mk.A0u(j);
        AbstractC39481nm.A0E(c4mk, "email", phonebookLookupResultContact.email);
        AbstractC39481nm.A0E(c4mk, "cell", phonebookLookupResultContact.phone);
        long j2 = phonebookLookupResultContact.userId;
        c4mk.A16("uid");
        c4mk.A0u(j2);
        boolean z = phonebookLookupResultContact.isFriend;
        c4mk.A16("is_friend");
        c4mk.A1D(z);
        AbstractC39481nm.A0E(c4mk, "pic_square_with_logo", phonebookLookupResultContact.profilePic);
        long j3 = phonebookLookupResultContact.ordinal;
        c4mk.A16("ordinal");
        c4mk.A0u(j3);
        AbstractC39481nm.A0E(c4mk, "native_name", phonebookLookupResultContact.nativeName);
        ECK.A1W(c4mk, "mutual_friends", phonebookLookupResultContact.mutualFriends);
    }
}
