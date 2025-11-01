package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class CZ7 {
    public int A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZ7) {
                CZ7 cz7 = (CZ7) obj;
                if (!C24750yX.areEqual(this.A02, cz7.A02) || !C24750yX.areEqual(this.A01, cz7.A01) || this.A00 != cz7.A00 || !C24750yX.areEqual(this.A03, cz7.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, (AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiBotMessageStreamingState(streamingId=");
        sbA0k.append(this.A02);
        sbA0k.append(", promptText=");
        sbA0k.append(this.A01);
        sbA0k.append(", currentStreamingWordIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", wordStops=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
