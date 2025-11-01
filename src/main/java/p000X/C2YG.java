package p000X;

/* renamed from: X.2YG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2YG extends C0JW implements InterfaceC90074Ie {
    public final InterfaceC78183kB A00;
    public final String A01;

    public C2YG(InterfaceC78183kB interfaceC78183kB, String str) {
        this.A00 = interfaceC78183kB;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2YG) {
                C2YG c2yg = (C2YG) obj;
                if (!C24750yX.areEqual(this.A00, c2yg.A00) || !C24750yX.areEqual(this.A01, c2yg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }
}
