package p000X;

/* renamed from: X.S6e */
/* loaded from: classes11.dex */
public final class C56431S6e extends THC {
    public float A00;
    public long A01;
    public AbstractC57097Sdo A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56431S6e) {
                long j = this.A01;
                long j2 = ((C56431S6e) obj).A01;
                long j3 = TVs.A01;
                if (j == j2) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        long j2 = TVs.A01;
        return C18O.A00(j);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ColorPainter(color=");
        return AnonymousClass001.A0a(TVs.A07(this.A01), sbA0k);
    }
}
