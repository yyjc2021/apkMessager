package p000X;

import java.util.Map;

/* renamed from: X.CDe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25792CDe extends QR8 {
    public final Map A00;

    public C25792CDe(Map map) {
        super(null, C0RG.A04, C0RG.A0C, C0RG.A01, "install_pending", null, map, 48);
        this.A00 = map;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25792CDe) && C24750yX.areEqual(this.A00, ((C25792CDe) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C25792CDe() {
        this(C05A.A0E());
    }
}
