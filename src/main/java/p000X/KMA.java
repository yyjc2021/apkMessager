package p000X;

/* loaded from: classes8.dex */
public final class KMA implements InterfaceC44170KsE {
    public CharSequence A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMA) {
                KMA kma = (KMA) obj;
                if (!C24750yX.areEqual(this.A00, kma.A00) || !C24750yX.areEqual(this.A01, kma.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PromptUpdated(prompt=");
        sbA0k.append((Object) this.A00);
        sbA0k.append(", displayPrompt=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
