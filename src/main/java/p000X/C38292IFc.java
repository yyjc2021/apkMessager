package p000X;

import android.graphics.RadialGradient;
import android.graphics.Shader;

/* renamed from: X.IFc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38292IFc extends C0JW implements InterfaceC44324Kuj {
    public float A00;
    public long A01;
    public Shader.TileMode A02;
    public BTS A03;

    @Override // p000X.InterfaceC44324Kuj
    public Shader DFC() {
        long j = this.A01;
        long j2 = JJ2.A00;
        float fA00 = AbstractC36440HSv.A00(j);
        float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
        float f = this.A00;
        BTS bts = this.A03;
        return new RadialGradient(fA00, fIntBitsToFloat, f, (int[]) bts.A00, (float[]) bts.A01, this.A02);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38292IFc) {
                C38292IFc c38292IFc = (C38292IFc) obj;
                if (C24750yX.areEqual(this.A03, c38292IFc.A03)) {
                    long j = this.A01;
                    long j2 = c38292IFc.A01;
                    long j3 = JJ2.A00;
                    if (j != j2 || Float.compare(this.A00, c38292IFc.A00) != 0 || this.A02 != c38292IFc.A02) {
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
        return C18N.A07(this.A02, C18N.A01(AbstractC22364AkP.A00(j, iA06), this.A00));
    }
}
