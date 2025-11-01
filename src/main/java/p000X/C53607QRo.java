package p000X;

import android.net.Uri;

/* renamed from: X.QRo */
/* loaded from: classes10.dex */
public final class C53607QRo {
    public int A00;
    public final long A01;
    public final long A02;
    public final String A03;

    public C53607QRo(String str, long j, long j2) {
        this.A03 = str == null ? "" : str;
        this.A02 = j;
        this.A01 = j2;
    }

    public Uri A00(String str) {
        return Uri.parse(AbstractC53790QbM.A00(str, this.A03));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53607QRo A01(C53607QRo c53607QRo, String str) {
        long j;
        long j2;
        int i;
        String strA00 = AbstractC53790QbM.A00(str, this.A03);
        if (c53607QRo == null || !strA00.equals(AbstractC53790QbM.A00(str, c53607QRo.A03))) {
            return null;
        }
        long j3 = this.A01;
        if (j3 != -1) {
            j2 = this.A02;
            if (j2 + j3 == c53607QRo.A02) {
                j = c53607QRo.A01;
                i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            } else {
                j = c53607QRo.A01;
                if (j == -1) {
                    return null;
                }
                j2 = c53607QRo.A02;
                if (j2 + j != this.A02) {
                    return null;
                }
                i = (j3 > (-1L) ? 1 : (j3 == (-1L) ? 0 : -1));
            }
        }
        return new C53607QRo(strA00, j2, i != 0 ? j3 + j : -1L);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53607QRo c53607QRo = (C53607QRo) obj;
                if (this.A02 != c53607QRo.A02 || this.A01 != c53607QRo.A01 || !this.A03.equals(c53607QRo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iA05 = AbstractC93734aB.A05(this.A03, (((527 + ((int) this.A02)) * 31) + ((int) this.A01)) * 31);
        this.A00 = iA05;
        return iA05;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RangedUri(referenceUri=");
        sbA0k.append(this.A03);
        sbA0k.append(", start=");
        sbA0k.append(this.A02);
        sbA0k.append(", length=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
