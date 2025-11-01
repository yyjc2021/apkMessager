package p000X;

/* loaded from: classes8.dex */
public final class KPM implements InterfaceC44194Ksc {
    public final C41972Jsm A00;

    public KPM(C41972Jsm c41972Jsm) {
        this.A00 = c41972Jsm;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KPM) && C24750yX.areEqual(this.A00, ((KPM) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShowErrorPopUp(errorInfo=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
