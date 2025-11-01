package p000X;

/* renamed from: X.Jmp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41744Jmp {
    public final C57162hE A00;
    public final String A01;

    public C41744Jmp(C57162hE c57162hE, String str) {
        C24750yX.A0G(str, 2);
        this.A00 = c57162hE;
        this.A01 = str;
    }

    public static C41744Jmp A00(String str) {
        return new C41744Jmp(new C57162hE(), str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41744Jmp) {
                C41744Jmp c41744Jmp = (C41744Jmp) obj;
                if (!C24750yX.areEqual(this.A00, c41744Jmp.A00) || !C24750yX.areEqual(this.A01, c41744Jmp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnchorHandle(handle=");
        sbA0k.append(this.A00);
        sbA0k.append(", viewTag=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
