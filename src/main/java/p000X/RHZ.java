package p000X;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class RHZ implements InterfaceC55840Rqn {
    public C53717QYy A00;
    public RHB A01;
    public byte[] A02;

    @Override // p000X.InterfaceC55840Rqn
    public void AEA() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return;
     */
    @Override // p000X.InterfaceC55840Rqn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bds() {
        int i;
        byte[] bArrCopyOf;
        RHB rhb = this.A01;
        rhb.A00 = 0L;
        try {
            rhb.CfB(this.A00);
            do {
                i = (int) rhb.A00;
                bArrCopyOf = this.A02;
                if (bArrCopyOf == null) {
                    bArrCopyOf = new byte[1024];
                } else {
                    int length = bArrCopyOf.length;
                    if (i == length) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, length * 2);
                    }
                }
                this.A02 = bArrCopyOf;
            } while (rhb.read(bArrCopyOf, i, bArrCopyOf.length - i) != -1);
        } finally {
            try {
                rhb.close();
            } catch (IOException unused) {
            }
        }
    }
}
