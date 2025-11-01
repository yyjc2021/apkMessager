package p000X;

import java.util.List;

/* renamed from: X.Hfg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36930Hfg {
    public final List A00;

    public C36930Hfg(List list) {
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C36930Hfg) && C24750yX.areEqual(this.A00, ((C36930Hfg) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksComponentQueryNetworkParseResponse(results=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
