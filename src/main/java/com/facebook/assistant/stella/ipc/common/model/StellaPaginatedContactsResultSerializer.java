package com.facebook.assistant.stella.ipc.common.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes7.dex */
public class StellaPaginatedContactsResultSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new StellaPaginatedContactsResultSerializer(), StellaPaginatedContactsResult.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        StellaPaginatedContactsResult stellaPaginatedContactsResult = (StellaPaginatedContactsResult) obj;
        if (stellaPaginatedContactsResult == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, stellaPaginatedContactsResult.contacts, "contacts");
        int i = stellaPaginatedContactsResult.totalPages;
        c4mk.A16("totalPages");
        c4mk.A0q(i);
        ECK.A1W(c4mk, "pageNumber", stellaPaginatedContactsResult.pageNumber);
    }
}
