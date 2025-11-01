package p000X;

/* renamed from: X.HgG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36966HgG {
    public final C03R A00;

    public boolean equals(Object obj) {
        return (obj instanceof C36966HgG) && C24750yX.areEqual(this.A00, ((C36966HgG) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        C03R c03r = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteThroughCacheResponse(response=");
        return AnonymousClass001.A0a(c03r, sbA0k);
    }
}
