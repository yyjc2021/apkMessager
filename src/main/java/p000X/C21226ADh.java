package p000X;

import java.util.Set;

/* renamed from: X.ADh */
/* loaded from: classes5.dex */
public final class C21226ADh implements InterfaceC21880Abz {
    public static volatile C8JC A03;
    public C8JC A00;
    public Integer A01;
    public Set A02;

    public C8JC A00() {
        if (this.A02.contains("effectMenu")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = C8JC.A08;
                }
            }
        }
        return A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21226ADh) {
                C21226ADh c21226ADh = (C21226ADh) obj;
                if (!C24750yX.areEqual(this.A01, c21226ADh.A01) || A00() != c21226ADh.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A01);
        return (iA03 * 31) + AbstractC165647oU.A08(A00());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ExpressionListViewState{desiredPosition=");
        sbA0k.append(this.A01);
        sbA0k.append(", effectMenu=");
        return AbstractC165637oT.A0v(A00(), sbA0k);
    }
}
