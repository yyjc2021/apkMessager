package p000X;

/* renamed from: X.3qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public enum EnumC81763qp implements AnonymousClass088 {
    OFFLINE(0),
    ACTIVE_NOW(1),
    RECENTLY_ACTIVE(2),
    DISABLED(3),
    SELF(4);

    public final long mValue;

    EnumC81763qp(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
