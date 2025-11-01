package p000X;

import java.util.Arrays;

/* renamed from: X.QyF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54201QyF implements InterfaceC164057lV {
    public String A00;
    public String A01;
    public byte[] A02;

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public void Chk(C132536Lg c132536Lg) {
        String str = this.A00;
        if (str != null) {
            c132536Lg.A0G = str;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.A02, ((C54201QyF) obj).A02);
    }

    public int hashCode() {
        return Arrays.hashCode(this.A02);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", C18O.A1a(this.A00, this.A01, this.A02.length));
    }
}
