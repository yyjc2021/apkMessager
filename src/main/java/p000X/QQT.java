package p000X;

/* loaded from: classes10.dex */
public final class QQT {
    public float A00;

    public static String A00(float f) {
        if (f == 0.0f) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f == 0.5f) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f == -1.0f) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        if (f == 1.0f) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        StringBuilder sbA0n = AnonymousClass001.A0n("LineHeightStyle.Alignment(topPercentage = ");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }

    public boolean equals(Object obj) {
        return (obj instanceof QQT) && Float.compare(this.A00, ((QQT) obj).A00) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        return A00(this.A00);
    }
}
