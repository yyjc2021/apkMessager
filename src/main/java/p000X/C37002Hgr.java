package p000X;

/* renamed from: X.Hgr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37002Hgr extends AbstractC40088J0c {
    public final Runnable A00;

    public C37002Hgr(Runnable runnable) {
        this.A00 = runnable;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C37002Hgr) && C24750yX.areEqual(this.A00, ((C37002Hgr) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Subscription(cancelToken=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
