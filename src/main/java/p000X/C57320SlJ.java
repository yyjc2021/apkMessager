package p000X;

/* renamed from: X.SlJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57320SlJ {
    public int A00;
    public int A01;
    public T8Z A02;
    public C59566TsV A03;
    public Object A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57320SlJ) {
                C57320SlJ c57320SlJ = (C57320SlJ) obj;
                if (!C24750yX.areEqual(this.A02, c57320SlJ.A02) || !C24750yX.areEqual(this.A03, c57320SlJ.A03) || this.A00 != c57320SlJ.A00 || this.A01 != c57320SlJ.A01 || !C24750yX.areEqual(this.A04, c57320SlJ.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A03, AnonymousClass001.A00(this.A02) * 31) + this.A00) * 31) + this.A01) * 31) + AbstractC93734aB.A02(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TypefaceRequest(fontFamily=");
        sbA0k.append(this.A02);
        sbA0k.append(", fontWeight=");
        sbA0k.append(this.A03);
        sbA0k.append(", fontStyle=");
        int i = this.A00;
        sbA0k.append((Object) (i == 0 ? "Normal" : i == 1 ? "Italic" : "Invalid"));
        sbA0k.append(", fontSynthesis=");
        int i2 = this.A01;
        sbA0k.append((Object) (i2 == 0 ? "None" : i2 == 1 ? "Weight" : i2 == 2 ? "Style" : i2 == 65535 ? "All" : "Invalid"));
        sbA0k.append(", resourceLoaderCacheKey=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
