package p000X;

/* loaded from: classes8.dex */
public final class KM8 implements InterfaceC44170KsE {
    public int A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KM8) {
                KM8 km8 = (KM8) obj;
                if (this.A01 != km8.A01 || this.A00 != km8.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EmuFlashMediaRendered(isMemu=");
        sbA0k.append(this.A01);
        sbA0k.append(", instanceKey=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
