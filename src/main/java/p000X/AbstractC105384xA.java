package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.4xA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC105384xA {
    public static final C275219w A01 = new C275219w(TraceFieldType.RequestID, "TEXT PRIMARY KEY");
    public static final C275219w A06 = new C275219w("status", "TEXT");
    public static final C275219w A03 = new C275219w("queue_name", "TEXT");
    public static final C275219w A05 = new C275219w("data", "TEXT");
    public static final C275219w A00 = new C275219w("created_at", "LONG");
    public static final C275219w A09 = new C275219w("updated_at", "LONG");
    public static final C275219w A08 = new C275219w("ttl", "LONG");
    public static final C275219w A04 = new C275219w(TraceFieldType.RetryCount, "INTEGER");
    public static final C275219w A02 = new C275219w("logging_data", "TEXT");
    public static final C275219w A07 = new C275219w("steps_completed", "TEXT");
}
