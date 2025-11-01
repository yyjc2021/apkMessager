package p000X;

/* loaded from: classes8.dex */
public final class J91 {
    public C41626Jkh A00;

    public boolean equals(Object obj) {
        return (obj instanceof J91) && C24750yX.areEqual(this.A00, ((J91) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        C41626Jkh c41626Jkh = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Snackbar(config=");
        return AnonymousClass001.A0a(c41626Jkh, sbA0k);
    }
}
