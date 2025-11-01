package com.instagram.direct.modularsync.persistence.database;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import p000X.AnonymousClass001;
import p000X.C102364qE;
import p000X.InterfaceC161297gt;
import p000X.LMM;
import p000X.NOC;

/* loaded from: classes9.dex */
public final class MDCoreDatabase_Impl extends MDCoreDatabase {
    public volatile NOC A00;

    @Override // p000X.C79B
    public C102364qE A02() {
        return new C102364qE(this, new HashMap(0), new HashMap(0), "mdcore_messages", "mdcore_threads", "mdcore_authoritative_store_info", "mdcore_authoritative_store_pagination_cursors", "mdcore_message_list_pagination_cursors");
    }

    @Override // p000X.C79B
    public /* bridge */ /* synthetic */ InterfaceC161297gt A04() {
        return new LMM(this);
    }

    @Override // p000X.C79B
    public ArrayList A07() {
        return AnonymousClass001.A0t();
    }

    @Override // p000X.C79B
    public HashMap A08() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(NOC.class, Collections.emptyList());
        return mapA0w;
    }
}
