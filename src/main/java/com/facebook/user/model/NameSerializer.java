package com.facebook.user.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes2.dex */
public class NameSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new NameSerializer(), Name.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Name name = (Name) obj;
        if (name == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "firstName", name.firstName);
        AbstractC39481nm.A0E(c4mk, "lastName", name.lastName);
        AbstractC39481nm.A0E(c4mk, "displayName", name.displayName);
        c4mk.A0j();
    }
}
