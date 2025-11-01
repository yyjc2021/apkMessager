package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.Fsx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33638Fsx {
    public static final C275219w A06 = AbstractC93734aB.A0R("log_id", "INTEGER PRIMARY KEY AUTOINCREMENT");
    public static final C275219w A09 = AbstractC93734aB.A0R("thread_key", "TEXT");
    public static final C275219w A07 = AbstractC93734aB.A0R("message_id", "TEXT");
    public static final C275219w A03 = AbstractC93734aB.A0R("call_type", "INTEGER");
    public static final C275219w A00 = AbstractC93734aB.A0R("call_role", "INTEGER");
    public static final C275219w A02 = AbstractC93734aB.A0R("call_time", "LONG");
    public static final C275219w A05 = AbstractC93734aB.A0R(TraceFieldType.Duration, "LONG");
    public static final C275219w A01 = AbstractC93734aB.A0R("call_state", "INTEGER");
    public static final C275219w A04 = AbstractC93734aB.A0R("download_uri", "TEXT");
    public static final C275219w A08 = AbstractC93734aB.A0R("seen_or_played", "INTEGER");
}
