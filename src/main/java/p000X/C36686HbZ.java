package p000X;

/* renamed from: X.HbZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36686HbZ {
    public C44871L9k A00;
    public final int A01;
    public final InterfaceC44570Kyq A02;

    public C36686HbZ(InterfaceC44570Kyq interfaceC44570Kyq, C44871L9k c44871L9k, int i) {
        this.A00 = c44871L9k;
        this.A02 = interfaceC44570Kyq;
        this.A01 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36686HbZ) {
                C36686HbZ c36686HbZ = (C36686HbZ) obj;
                if (!C24750yX.areEqual(this.A00, c36686HbZ.A00) || !C24750yX.areEqual(this.A02, c36686HbZ.A02) || this.A01 != c36686HbZ.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A00) + AnonymousClass001.A00(this.A02)) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksLispyInterpreterStackFrame(arguments=");
        sbA0k.append(this.A00);
        sbA0k.append(", sourceMapNode=");
        sbA0k.append(this.A02);
        sbA0k.append(", lispyOffset=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
