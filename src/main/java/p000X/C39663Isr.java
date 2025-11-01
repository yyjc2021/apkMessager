package p000X;

/* renamed from: X.Isr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39663Isr extends KL1 {
    public AnonymousClass473 A00;
    public C40971Ja0 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39663Isr) {
                C39663Isr c39663Isr = (C39663Isr) obj;
                if (!C24750yX.areEqual(this.A00, c39663Isr.A00) || !C24750yX.areEqual(this.A01, c39663Isr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteWithAIArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A00);
        sbA0k.append(this.A01);
        sbA0k.append(", callback=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
