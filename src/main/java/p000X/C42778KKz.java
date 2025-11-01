package p000X;

/* renamed from: X.KKz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42778KKz implements InterfaceC30062E6z {
    public AnonymousClass473 A00;
    public CZM A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42778KKz) {
                C42778KKz c42778KKz = (C42778KKz) obj;
                if (!C24750yX.areEqual(this.A00, c42778KKz.A00) || !C24750yX.areEqual(this.A01, c42778KKz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceCardArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A00);
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
