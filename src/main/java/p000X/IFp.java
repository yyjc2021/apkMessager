package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class IFp extends C0JW implements InterfaceC44123KrT {
    public int A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFp) {
                IFp iFp = (IFp) obj;
                if (this.A00 != iFp.A00 || !C24750yX.areEqual(this.A01, iFp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, this.A00 * 31);
    }
}
