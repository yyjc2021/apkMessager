package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC101844pI {
    ENQUEUED,
    RUNNING,
    SUCCEEDED,
    FAILED,
    BLOCKED,
    CANCELLED;

    @NeverInline
    public final boolean A00() {
        return this == SUCCEEDED || this == FAILED || this == CANCELLED;
    }
}
