package p000X;

/* renamed from: X.4dO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95374dO {
    public final C1UG A00;
    public final AnonymousClass067 A01;

    public C95374dO(C1UG c1ug, AnonymousClass067 anonymousClass067) {
        if (anonymousClass067 != null) {
            this.A01 = anonymousClass067;
            if (c1ug != null) {
                this.A00 = c1ug;
                return;
            }
            C0OO.A01(c1ug, "batchSession is null");
        } else {
            C0OO.A01(anonymousClass067, "paramsCollectionPool is null");
        }
        throw C0RU.createAndThrow();
    }
}
