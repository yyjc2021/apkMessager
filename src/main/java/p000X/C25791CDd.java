package p000X;

import java.util.Map;

/* renamed from: X.CDd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25791CDd extends QR8 {
    public final Map A00;

    public C25791CDd(Map map) {
        super(C25797CDj.A00, C0RG.A1G, C0RG.A01, C0RG.A0N, "error_screen_closed", null, map, 32);
        this.A00 = map;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25791CDd) && C24750yX.areEqual(this.A00, ((C25791CDd) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C25791CDd() {
        this(C05A.A0E());
    }
}
