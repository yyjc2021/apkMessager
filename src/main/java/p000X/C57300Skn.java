package p000X;

/* renamed from: X.Skn */
/* loaded from: classes11.dex */
public final class C57300Skn {
    public C53587QQa A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C57300Skn) && C24750yX.areEqual(this.A00, ((C57300Skn) obj).A00));
    }

    public int hashCode() {
        C53587QQa c53587QQa = this.A00;
        if (c53587QQa != null) {
            return c53587QQa.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC36440HSv.A1R(sbA0k, "PlatformTextStyle(spanStyle=");
        sbA0k.append(", paragraphSyle=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
