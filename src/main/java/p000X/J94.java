package p000X;

/* loaded from: classes8.dex */
public final class J94 {
    public C40344JAn A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof J94) && C24750yX.areEqual(this.A00, ((J94) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BlockLatexWidgetParams(latex=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
