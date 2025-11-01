package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class KLQ implements InterfaceC44165Ks9 {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KLQ) && this.A00 == ((KLQ) obj).A00);
    }

    public int hashCode() {
        return 1330462752 + this.A00.intValue();
    }

    public String toString() {
        return AbstractC93764aE.A0b("LaunchUI(target=", this.A00 != null ? "DEBUG_UI" : StrictModeDI.empty);
    }
}
