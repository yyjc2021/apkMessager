package p000X;

import android.graphics.Canvas;
import java.util.List;

/* renamed from: X.IFd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38293IFd extends C0JW implements InterfaceC30089E8a {
    public long A00;
    public IFp A01;
    public IFx A02;
    public List A03;
    public boolean A04;

    @Override // p000X.InterfaceC30089E8a
    public void APS(Canvas canvas, C41722JmS c41722JmS) {
        C24750yX.A0G(c41722JmS, 1);
        c41722JmS.A01(this.A02, new C22394Aku(3, canvas, this, c41722JmS));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38293IFd) {
                C38293IFd c38293IFd = (C38293IFd) obj;
                if (!C24750yX.areEqual(this.A02, c38293IFd.A02) || this.A00 != c38293IFd.A00 || !C24750yX.areEqual(this.A01, c38293IFd.A01) || this.A04 != c38293IFd.A04 || !C24750yX.areEqual(this.A03, c38293IFd.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AbstractC56782gY.A01((AbstractC22364AkP.A00(this.A00, C18N.A06(this.A02)) + AnonymousClass001.A00(this.A01)) * 31, this.A04));
    }
}
