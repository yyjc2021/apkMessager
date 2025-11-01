package com.facebook.messaging.search.repository.local.persistance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import p000X.AnonymousClass001;
import p000X.C102364qE;
import p000X.C32671FVa;
import p000X.FVb;
import p000X.FY1;
import p000X.InterfaceC161297gt;
import p000X.LMM;

/* loaded from: classes9.dex */
public final class SearchDatabase_Impl extends SearchDatabase {
    public volatile C32671FVa A00;
    public volatile FVb A01;
    public volatile FY1 A02;

    @Override // p000X.C79B
    public C102364qE A02() {
        HashMap map = new HashMap(2);
        map.put("contacts_fts", "contacts");
        map.put("threads_fts", "threads");
        return new C102364qE(this, map, new HashMap(0), "contacts", "contacts_fts", "threads", "threads_fts", "ranking_scores");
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
        mapA0w.put(C32671FVa.class, Collections.emptyList());
        mapA0w.put(FY1.class, Collections.emptyList());
        mapA0w.put(FVb.class, Collections.emptyList());
        return mapA0w;
    }
}
