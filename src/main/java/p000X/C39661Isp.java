package p000X;

/* renamed from: X.Isp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39661Isp extends KL1 {
    public AnonymousClass473 A00;
    public InterfaceC44394Kvx A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39661Isp) {
                C39661Isp c39661Isp = (C39661Isp) obj;
                if (!C24750yX.areEqual(this.A00, c39661Isp.A00) || !C24750yX.areEqual(this.A01, c39661Isp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessagingResponseConsumptionCardArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A00);
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
