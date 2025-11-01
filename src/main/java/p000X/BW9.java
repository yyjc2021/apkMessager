package p000X;

import android.graphics.Canvas;
import java.util.List;

/* loaded from: classes6.dex */
public final class BW9 extends C0JW implements InterfaceC30089E8a {
    public final float A00;
    public final int A01;
    public final long A02;
    public final IFp A03;
    public final List A04;
    public final IFx A05;

    public BW9(IFp iFp, IFx iFx, List list, float f, int i, long j) {
        C24750yX.A0G(iFx, 1);
        this.A05 = iFx;
        this.A02 = j;
        this.A03 = iFp;
        this.A00 = f;
        this.A01 = i;
        this.A04 = list;
    }

    @Override // p000X.InterfaceC30089E8a
    public void APS(Canvas canvas, C41722JmS c41722JmS) {
        C24750yX.A0G(c41722JmS, 1);
        c41722JmS.A01(this.A05, new C22394Aku(4, canvas, this, c41722JmS));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BW9) {
                BW9 bw9 = (BW9) obj;
                if (!C24750yX.areEqual(this.A05, bw9.A05) || this.A02 != bw9.A02 || !C24750yX.areEqual(this.A03, bw9.A03) || Float.compare(this.A00, bw9.A00) != 0 || this.A01 != bw9.A01 || !C24750yX.areEqual(this.A04, bw9.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, (C18N.A01((AbstractC22364AkP.A00(this.A02, C18N.A06(this.A05)) + AnonymousClass001.A00(this.A03)) * 31, this.A00) + this.A01) * 31);
    }
}
