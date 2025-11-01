package p000X;

/* renamed from: X.Tc5 */
/* loaded from: classes11.dex */
public final class C58753Tc5 implements UBX {
    public long A00;

    @Override // p000X.UBX
    public float AYi() {
        return TVs.A00(this.A00);
    }

    @Override // p000X.UBX
    public long Af4() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58753Tc5) {
                long j = this.A00;
                long j2 = ((C58753Tc5) obj).A00;
                long j3 = TVs.A01;
                if (j == j2) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        long j2 = TVs.A01;
        return C18O.A00(j);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ColorStyle(value=");
        return AnonymousClass001.A0a(TVs.A07(this.A00), sbA0k);
    }
}
