package p000X;

/* renamed from: X.Isy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39670Isy extends KL1 {
    public final AnonymousClass473 A00;
    public final JAB A01;
    public final InterfaceC44496Kxd A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39670Isy(AnonymousClass473 anonymousClass473, JAB jab, InterfaceC44496Kxd interfaceC44496Kxd) {
        super(anonymousClass473, C0RG.A00, 16);
        C18P.A1I(anonymousClass473, jab);
        this.A00 = anonymousClass473;
        this.A01 = jab;
        this.A02 = interfaceC44496Kxd;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39670Isy) {
                C39670Isy c39670Isy = (C39670Isy) obj;
                if (!C24750yX.areEqual(this.A00, c39670Isy.A00) || !C24750yX.areEqual(this.A01, c39670Isy.A01) || !C24750yX.areEqual(this.A02, c39670Isy.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, C18N.A06(this.A00)) + AnonymousClass001.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIArtifactArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A00);
        sbA0k.append(this.A01);
        sbA0k.append(", callback=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
