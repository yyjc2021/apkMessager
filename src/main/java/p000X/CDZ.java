package p000X;

import java.util.Map;

/* loaded from: classes6.dex */
public final class CDZ extends QR8 {
    public final Map A00;

    public CDZ(Map map) {
        super(null, C0RG.A01, C0RG.A00, C0RG.A0C, "cancel_install_clicked", null, map, 48);
        this.A00 = map;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CDZ) && C24750yX.areEqual(this.A00, ((CDZ) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public CDZ() {
        this(C05A.A0E());
    }
}
