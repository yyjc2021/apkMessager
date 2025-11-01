package p000X;

import java.util.Map;

/* renamed from: X.CDf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25793CDf extends QR8 {
    public final Map A00;

    public C25793CDf(Map map) {
        super(C25797CDj.A00, C0RG.A1G, C0RG.A01, C0RG.A00, "install_screen_closed", null, map, 32);
        this.A00 = map;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25793CDf) && C24750yX.areEqual(this.A00, ((C25793CDf) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C25793CDf() {
        this(C05A.A0E());
    }
}
