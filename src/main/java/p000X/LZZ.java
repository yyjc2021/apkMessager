package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZZ extends AbstractC877546r {
    public static final C275219w A00 = AbstractC93734aB.A0R("cacheKey", "TEXT");
    public static final C275219w A05 = AbstractC93734aB.A0R("timestamp", "INTEGER");
    public static final C275219w A01 = AbstractC93734aB.A0R("data", "BLOB");
    public static final C275219w A04 = AbstractC93734aB.A0R("metadata", "TEXT");
    public static final C275219w A03 = AbstractC93734aB.A0R("eviction_time", "INTEGER");
    public static final C275219w A02 = AbstractC93734aB.A0R("eviction_priority", "INTEGER");

    /* JADX WARN: Illegal instructions before constructor call */
    public LZZ() {
        C275219w c275219w = A00;
        super(AbstractC44811L6q.A06(c275219w), ImmutableList.m416of((Object) c275219w, (Object) A05, (Object) A01, (Object) A04, (Object) A03, (Object) A02), "stash");
    }
}
