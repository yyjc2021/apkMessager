package p000X;

import java.util.Map;

/* loaded from: classes6.dex */
public final class CDC extends QR8 {
    public Integer A00;
    public Map A01;

    @Override // p000X.QR8
    public Integer A01() {
        return this.A00;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CDC) {
                CDC cdc = (CDC) obj;
                if (this.A00 != cdc.A00 || !C24750yX.areEqual(this.A01, cdc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, QT0.A00(this.A00) * 31);
    }
}
