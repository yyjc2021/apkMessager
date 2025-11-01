package p000X;

/* renamed from: X.0Cy, reason: invalid class name */
/* loaded from: classes.dex */
public enum C0Cy {
    DATA_INVALID,
    DATA_EXPIRED,
    NOTIF_ACKED,
    NOTIF_DUPED,
    BROADCAST_SENT,
    BROADCAST_FAILED,
    PACKAGE_FAILED,
    PACKAGE_INVALID,
    PACKAGE_UNSUPPORTED,
    PACKAGE_INCOMPATIBLE,
    PACKAGE_NOT_INSTALLED,
    PACKAGE_DISABLED,
    PACKAGE_NOT_TRUSTED,
    PACKAGE_TRUSTED,
    PROCESSOR_FAILED;

    public boolean A00() {
        return this == DATA_INVALID || this == DATA_EXPIRED || this == PACKAGE_INVALID || this == PACKAGE_UNSUPPORTED || this == PACKAGE_INCOMPATIBLE || this == PACKAGE_NOT_INSTALLED || this == PACKAGE_DISABLED || this == PACKAGE_NOT_TRUSTED;
    }

    public boolean A01() {
        return this == NOTIF_ACKED || this == NOTIF_DUPED || this == BROADCAST_SENT;
    }
}
