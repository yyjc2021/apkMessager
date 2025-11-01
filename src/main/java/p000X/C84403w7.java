package p000X;

/* renamed from: X.3w7 */
/* loaded from: classes3.dex */
public final class C84403w7 {
    public C84383w5 A00;
    public C84343w1 A01;
    public final /* synthetic */ C84383w5 A02;

    public C84403w7(C84383w5 c84383w5, C84383w5 c84383w52) {
        this.A02 = c84383w5;
        this.A00 = c84383w52;
    }

    public String toString() {
        String strA0e = "[ ";
        if (this.A01 != null) {
            int i = 0;
            do {
                float f = this.A01.A09[i];
                StringBuilder sbA0n = AnonymousClass001.A0n(strA0e);
                sbA0n.append(f);
                strA0e = AnonymousClass001.A0e(" ", sbA0n);
                i++;
            } while (i < 9);
        }
        StringBuilder sbA0n2 = AnonymousClass001.A0n(strA0e);
        sbA0n2.append("] ");
        return AnonymousClass001.A0b(this.A01, sbA0n2);
    }
}
