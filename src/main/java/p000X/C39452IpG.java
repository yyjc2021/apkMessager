package p000X;

/* renamed from: X.IpG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39452IpG extends JSK {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39452IpG) {
                C39452IpG c39452IpG = (C39452IpG) obj;
                if (!C24750yX.areEqual(this.A00, c39452IpG.A00) || !C24750yX.areEqual(this.A01, c39452IpG.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        return AbstractC36439HSu.A0s("AiHomeLoadingItem(loadingId=", this.A00, ", sectionId=", this.A01);
    }
}
