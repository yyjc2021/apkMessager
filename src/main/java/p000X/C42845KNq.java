package p000X;

import java.util.List;

/* renamed from: X.KNq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42845KNq implements InterfaceC44180KsO {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42845KNq) && C24750yX.areEqual(this.A00, ((C42845KNq) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Inspiration(ideas=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
