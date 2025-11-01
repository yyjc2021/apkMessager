package p000X;

/* renamed from: X.Dce, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28550Dce implements E70 {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C28550Dce) {
                C28550Dce c28550Dce = (C28550Dce) obj;
                if (!C24750yX.areEqual(this.A02, c28550Dce.A02) || !C24750yX.areEqual(this.A03, c28550Dce.A03) || !C24750yX.areEqual(this.A00, c28550Dce.A00) || !C24750yX.areEqual(this.A01, c28550Dce.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A17("MetaAIReelsData(reelsUrl=", this.A02, ", thumbnailUrl=", this.A03, ", author=", this.A00, ", profilePictureUrl=", this.A01);
    }
}
