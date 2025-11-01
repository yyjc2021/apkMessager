package p000X;

/* renamed from: X.Inn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39366Inn extends AbstractC40088J0c {
    public final AbstractC36886Hev A00;

    public C39366Inn(AbstractC36886Hev abstractC36886Hev) {
        this.A00 = abstractC36886Hev;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39366Inn) && C24750yX.areEqual(this.A00, ((C39366Inn) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Response(response=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
