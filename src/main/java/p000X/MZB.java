package p000X;

import java.util.Set;

/* loaded from: classes9.dex */
public final class MZB {
    public Set A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MZB) && C24750yX.areEqual(this.A00, ((MZB) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksCapabilities(capabilities=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
