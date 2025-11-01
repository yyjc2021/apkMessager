package p000X;

/* loaded from: classes11.dex */
public final class TGI {
    public int A00;

    public static String A00(int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LineBreak(strategy=");
        int i2 = i & 255;
        sbA0k.append((Object) (i2 == 1 ? "Strategy.Simple" : i2 == 2 ? "Strategy.HighQuality" : i2 == 3 ? "Strategy.Balanced" : i2 == 0 ? "Strategy.Unspecified" : "Invalid"));
        sbA0k.append(", strictness=");
        int i3 = (i >> 8) & 255;
        sbA0k.append((Object) (i3 == 1 ? "Strictness.None" : i3 == 2 ? "Strictness.Loose" : i3 == 3 ? "Strictness.Normal" : i3 == 4 ? "Strictness.Strict" : i3 == 0 ? "Strictness.Unspecified" : "Invalid"));
        sbA0k.append(", wordBreak=");
        int i4 = (i >> 16) & 255;
        return AnonymousClass001.A0a(i4 == 1 ? "WordBreak.None" : i4 == 2 ? "WordBreak.Phrase" : i4 == 0 ? "WordBreak.Unspecified" : "Invalid", sbA0k);
    }

    public boolean equals(Object obj) {
        return (obj instanceof TGI) && this.A00 == ((TGI) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return A00(this.A00);
    }
}
