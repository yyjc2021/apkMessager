package p000X;

/* loaded from: classes11.dex */
public abstract class TGa {
    public float A00;
    public float A01;

    public static float A00(TGa tGa, TGa tGa2) {
        float f = tGa.A00;
        float f2 = tGa.A01;
        return (float) AbstractC56224RyX.A00(f - tGa2.A00, f2 - tGa2.A01);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TGa)) {
            return false;
        }
        TGa tGa = (TGa) obj;
        return this.A00 == tGa.A00 && this.A01 == tGa.A01;
    }

    public final int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(this.A00), this.A01);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.A00);
        sb.append(',');
        sb.append(this.A01);
        return C18P.A0o(sb);
    }
}
