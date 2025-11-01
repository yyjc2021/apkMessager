package p000X;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class R0C implements InterfaceC163397kO {
    public C6OB A00;
    public C133246Nz A01;
    public byte[] A02;

    @Override // p000X.InterfaceC163397kO
    public void AEA() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return;
     */
    @Override // p000X.InterfaceC163397kO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bds() {
        int i;
        byte[] bArrCopyOf;
        C133246Nz c133246Nz = this.A01;
        c133246Nz.A00 = 0L;
        try {
            c133246Nz.Cf9(this.A00);
            do {
                i = (int) c133246Nz.A00;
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
            } while (c133246Nz.read(bArrCopyOf, i, bArrCopyOf.length - i) != -1);
        } finally {
            try {
                c133246Nz.close();
            } catch (IOException unused) {
            }
        }
    }
}
