package p000X;

/* loaded from: classes8.dex */
public final class J92 {
    public AbstractC26202CYj A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof J92) && C24750yX.areEqual(this.A00, ((J92) obj).A00));
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AbstractC56782gY.A00();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIAppInstallParams(appInfo=");
        sbA0k.append(this.A00);
        sbA0k.append(", allowMobileData=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }
}
