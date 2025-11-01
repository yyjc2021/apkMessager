package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Inp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39368Inp extends AbstractC36886Hev {
    public C36884Het A00;
    public String A01;
    public Throwable A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39368Inp(C36884Het c36884Het, String str, Throwable th) {
        super(c36884Het, str, true);
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A02 = th;
        this.A00 = c36884Het;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39368Inp) {
                C39368Inp c39368Inp = (C39368Inp) obj;
                if (!C24750yX.areEqual(this.A01, c39368Inp.A01) || !C24750yX.areEqual(this.A02, c39368Inp.A02) || !C24750yX.areEqual(this.A00, c39368Inp.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A01)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failure(key=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC93724aA.A00(522));
        sbA0k.append(this.A02);
        sbA0k.append(", summary=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
