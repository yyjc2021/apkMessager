package com.facebook.omnistore;

import java.util.List;
import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public class IndexedFields {
    public final List mEntries = AnonymousClass001.A0t();

    public class IndexEntry {
        public final String key;
        public final String value;

        public IndexEntry(String str, String str2) {
            this.key = str;
            this.value = str2;
        }
    }

    public void addFieldValue(String str, String str2) {
        this.mEntries.add(new IndexEntry(str, str2));
    }
}
