package p000X;

import java.util.List;

/* renamed from: X.KNr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42846KNr implements InterfaceC44180KsO {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42846KNr) && C24750yX.areEqual(this.A00, ((C42846KNr) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Suggestions(suggestions=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
