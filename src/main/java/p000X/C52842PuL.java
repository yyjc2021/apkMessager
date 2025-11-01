package p000X;

/* renamed from: X.PuL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52842PuL {
    public int A00;

    public boolean equals(Object obj) {
        return (obj instanceof C52842PuL) && this.A00 == ((C52842PuL) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        int i = this.A00;
        return i == 0 ? "EmojiSupportMatch.Default" : i == 1 ? "EmojiSupportMatch.None" : i == 2 ? "EmojiSupportMatch.All" : AbstractC10760Rg.A0R("Invalid(value=", ')', i);
    }
}
