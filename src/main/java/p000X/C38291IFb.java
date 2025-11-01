package p000X;

import android.graphics.LinearGradient;
import android.graphics.Shader;

/* renamed from: X.IFb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38291IFb extends C0JW implements InterfaceC44324Kuj {
    public long A00;
    public long A01;
    public Shader.TileMode A02;
    public BTS A03;

    @Override // p000X.InterfaceC44324Kuj
    public Shader DFC() {
        long j = this.A01;
        long j2 = JJ2.A00;
        float fA01 = AbstractC36439HSu.A01(j);
        float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
        long j3 = this.A00;
        float fA012 = AbstractC36439HSu.A01(j3);
        float fIntBitsToFloat2 = Float.intBitsToFloat(AbstractC36437HSs.A07(j3));
        BTS bts = this.A03;
        return new LinearGradient(fA01, fIntBitsToFloat, fA012, fIntBitsToFloat2, (int[]) bts.A00, (float[]) bts.A01, this.A02);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38291IFb) {
                C38291IFb c38291IFb = (C38291IFb) obj;
                if (C24750yX.areEqual(this.A03, c38291IFb.A03)) {
                    long j = this.A01;
                    long j2 = c38291IFb.A01;
                    long j3 = JJ2.A00;
                    if (j != j2 || this.A00 != c38291IFb.A00 || this.A02 != c38291IFb.A02) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A03);
        long j = this.A01;
        long j2 = JJ2.A00;
        return C18N.A07(this.A02, AnonymousClass002.A01(this.A00, AnonymousClass002.A01(j, iA06)));
    }
}
