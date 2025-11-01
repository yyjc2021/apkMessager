package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class J90 {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof J90) && C24750yX.areEqual(this.A00, ((J90) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpotlightUnit(spotlightItems=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
