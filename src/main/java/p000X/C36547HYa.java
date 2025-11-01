package p000X;

/* renamed from: X.HYa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36547HYa {
    public final HYT A00;

    public boolean equals(Object obj) {
        return (obj instanceof C36547HYa) && C24750yX.areEqual(this.A00, ((C36547HYa) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        HYT hyt = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Snapshot(cacheStoreSnapshot=");
        return AnonymousClass001.A0a(hyt, sbA0k);
    }
}
