package p000X;

import java.util.List;

/* renamed from: X.J8u, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40299J8u {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C40299J8u) && C24750yX.areEqual(this.A00, ((C40299J8u) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PressedStateStyleValues(pressedStateAnimations=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
