package p000X;

import java.util.Map;

/* renamed from: X.CDi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25796CDi extends QR8 {
    public final Map A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C25796CDi(Map map) {
        Integer num = C0RG.A1G;
        Integer num2 = C0RG.A01;
        super(C25797CDj.A00, num, num2, num2, "progress_screen_closed", null, map, 32);
        this.A00 = map;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25796CDi) && C24750yX.areEqual(this.A00, ((C25796CDi) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C25796CDi() {
        this(C05A.A0E());
    }
}
