package p000X;

/* renamed from: X.MEg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46534MEg extends MNJ {
    public final String A00;

    public C46534MEg(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C46534MEg) && C24750yX.areEqual(this.A00, ((C46534MEg) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0a(AbstractC22351AkC.A00(408), this.A00, ')');
    }

    public C46534MEg() {
        this("");
    }
}
