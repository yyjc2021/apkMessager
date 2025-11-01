package p000X;

/* renamed from: X.JYh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40927JYh {
    public final AbstractC36886Hev A00;
    public final C37000Hgp A01;

    public C40927JYh(AbstractC36886Hev abstractC36886Hev, C37000Hgp c37000Hgp) {
        C24750yX.A0G(abstractC36886Hev, 2);
        this.A01 = c37000Hgp;
        this.A00 = abstractC36886Hev;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40927JYh) {
                C40927JYh c40927JYh = (C40927JYh) obj;
                if (!C24750yX.areEqual(this.A01, c40927JYh.A01) || !C24750yX.areEqual(this.A00, c40927JYh.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PendingResponse(queryDefinition=");
        sbA0k.append(this.A01);
        sbA0k.append(", response=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
