package p000X;

import android.util.Pair;
import java.nio.ByteBuffer;

/* renamed from: X.R1s */
/* loaded from: classes10.dex */
public final class C54345R1s implements InterfaceC55787Rpd {
    public Pair A00;
    public final /* synthetic */ P2X A01;

    public C54345R1s(P2X p2x) {
        this.A01 = p2x;
        this.A00 = C18O.A09(p2x.A02, -1);
    }

    @Override // p000X.InterfaceC55787Rpd
    public void CIr(ByteBuffer byteBuffer, int i, long j) {
    }

    @Override // p000X.InterfaceC55787Rpd
    public Pair CrU() {
        ByteBuffer byteBuffer = this.A01.A02;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        return this.A00;
    }
}
