package p000X;

import java.util.regex.Pattern;

/* renamed from: X.3oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC80583oa {
    public static final Pattern A01 = Pattern.compile("dump_([^_]*_[0-9]*)\\.(hprof|heapsnapshot).*");
    public static final Pattern A00 = Pattern.compile("(space_stats|maps)_([^_]+_[0-9]+)\\.txt");
}
