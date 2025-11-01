package p000X;

import java.util.List;

/* renamed from: X.IpA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39446IpA extends AbstractC40101J0q {
    public final List A00;

    public C39446IpA(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39446IpA) && C24750yX.areEqual(this.A00, ((C39446IpA) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShowSources(sources=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
