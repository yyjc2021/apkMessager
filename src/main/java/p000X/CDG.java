package p000X;

import java.util.Map;

/* loaded from: classes6.dex */
public final class CDG extends QR8 {
    public final Integer A00;
    public final Map A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CDG(Integer num, Map map) {
        super(null, C0RG.A02, C0RG.A01, num, "open_app", null, map, 48);
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A01 = map;
    }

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
            if (obj instanceof CDG) {
                CDG cdg = (CDG) obj;
                if (this.A00 != cdg.A00 || !C24750yX.areEqual(this.A01, cdg.A01)) {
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
