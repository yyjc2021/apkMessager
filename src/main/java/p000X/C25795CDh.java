package p000X;

import java.util.Map;

/* renamed from: X.CDh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25795CDh extends QR8 {
    public final Map A00;

    public C25795CDh(Map map) {
        super(null, C0RG.A04, C0RG.A0C, C0RG.A01, "preparing_to_install", null, map, 48);
        this.A00 = map;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25795CDh) && C24750yX.areEqual(this.A00, ((C25795CDh) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C25795CDh() {
        this(C05A.A0E());
    }
}
