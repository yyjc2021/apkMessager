package p000X;

/* renamed from: X.62Z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C62Z {
    public final C2EZ A00;
    public final AnonymousClass456 A01;

    public C62Z(C2EZ c2ez, AnonymousClass456 anonymousClass456) {
        if (c2ez == null) {
            throw AnonymousClass001.A0P("CacheTracker.Factory cannot be null");
        }
        this.A00 = c2ez;
        if (anonymousClass456 == null) {
            throw AnonymousClass001.A0P("MemoryTrimmableRegistry cannot be null");
        }
        this.A01 = anonymousClass456;
    }
}
