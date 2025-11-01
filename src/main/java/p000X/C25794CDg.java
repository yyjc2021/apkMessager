package p000X;

import java.util.Map;

/* renamed from: X.CDg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25794CDg extends QR8 {
    public final Map A00;

    public C25794CDg(Map map) {
        super(null, C0RG.A04, C0RG.A0C, C0RG.A01, "installing_in_progress", null, map, 48);
        this.A00 = map;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25794CDg) && C24750yX.areEqual(this.A00, ((C25794CDg) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C25794CDg() {
        this(C05A.A0E());
    }
}
