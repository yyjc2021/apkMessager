package p000X;

/* renamed from: X.It6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39678It6 extends J1E {
    public InterfaceC44397Kw0 A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39678It6) && C24750yX.areEqual(this.A00, ((C39678It6) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Active(taskState=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
