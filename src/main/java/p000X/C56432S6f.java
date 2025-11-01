package p000X;

/* renamed from: X.S6f */
/* loaded from: classes11.dex */
public final class C56432S6f extends THC {
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public AbstractC57097Sdo A04;
    public UBE A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56432S6f) {
                C56432S6f c56432S6f = (C56432S6f) obj;
                if (!C24750yX.areEqual(this.A05, c56432S6f.A05) || this.A03 != c56432S6f.A03 || this.A01 != c56432S6f.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A03, (C18N.A06(this.A05) + ((int) (0 >>> 32))) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BitmapPainter(image=");
        sbA0k.append(this.A05);
        sbA0k.append(", srcOffset=");
        StringBuilder sbA10 = AbstractC56225RyY.A10();
        sbA10.append((int) (0 >> 32));
        AnonymousClass001.A1G(sbA10);
        sbA10.append(0);
        sbA0k.append((Object) AnonymousClass001.A0g(sbA10, ')'));
        sbA0k.append(", srcSize=");
        long j = this.A03;
        sbA0k.append((Object) AbstractC10760Rg.A0B((int) (j >> 32), AbstractC36437HSs.A07(j), " x "));
        sbA0k.append(", filterQuality=");
        sbA0k.append((Object) (this.A01 == 0 ? "None" : "Low"));
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
