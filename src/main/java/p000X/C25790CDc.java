package p000X;

import java.util.Map;

/* renamed from: X.CDc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25790CDc extends QR8 {
    public final Map A00;

    public C25790CDc(Map map) {
        super(null, C0RG.A04, C0RG.A0C, C0RG.A01, "downloading_in_progress", null, map, 48);
        this.A00 = map;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25790CDc) && C24750yX.areEqual(this.A00, ((C25790CDc) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C25790CDc() {
        this(C05A.A0E());
    }
}
