package p000X;

/* renamed from: X.DZb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28390DZb implements InterfaceC30060E6x {
    public Throwable A00;

    public boolean equals(Object obj) {
        return (obj instanceof C28390DZb) && C24750yX.areEqual(this.A00, ((C28390DZb) obj).A00);
    }

    public int hashCode() {
        Throwable th = this.A00;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public String toString() {
        Throwable th = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(throwable=");
        return AnonymousClass001.A0a(th, sbA0k);
    }
}
