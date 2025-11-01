package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2JH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2JH {
    public Function0 A00;
    public final int A01;
    public final int A02;
    public final String A03;

    public C2JH(int i, String str, int i2) {
        C24750yX.A0G(str, 2);
        this.A02 = i;
        this.A03 = str;
        this.A01 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2JH) {
                C2JH c2jh = (C2JH) obj;
                if (this.A02 != c2jh.A02 || !C24750yX.areEqual(this.A03, c2jh.A03) || this.A01 != c2jh.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A02 * 31) + this.A03.hashCode()) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StateId(treeId=");
        sbA0k.append(this.A02);
        sbA0k.append(", globalKey=");
        sbA0k.append(this.A03);
        sbA0k.append(", index=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
