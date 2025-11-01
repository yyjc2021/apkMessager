package p000X;

/* renamed from: X.Ino, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39367Ino extends AbstractC36891Hf0 {
    public final C36884Het A00;
    public final String A01;

    public C39367Ino(C36884Het c36884Het, String str) {
        super(c36884Het, str, true);
        this.A01 = str;
        this.A00 = c36884Het;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39367Ino) {
                C39367Ino c39367Ino = (C39367Ino) obj;
                if (!C24750yX.areEqual(this.A01, c39367Ino.A01) || !C24750yX.areEqual(this.A00, c39367Ino.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StreamSuccess(key=");
        sbA0k.append(this.A01);
        sbA0k.append(", summary=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
