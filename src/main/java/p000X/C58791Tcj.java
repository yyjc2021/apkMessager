package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.Tcj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58791Tcj implements InterfaceC60100U7w {
    public int A00;
    public long A01;
    public long A02;

    @Override // p000X.InterfaceC60100U7w
    public void DMe(C1EN c1en) {
        long j = this.A02;
        int i = this.A00;
        long j2 = this.A01;
        c1en.A0B(8, 24);
        c1en.A0F(j2);
        int i2 = 0;
        do {
            ByteBuffer byteBuffer = c1en.A06;
            int i3 = c1en.A03 - 1;
            c1en.A03 = i3;
            byteBuffer.put(i3, (byte) 0);
            i2++;
        } while (i2 < 4);
        ByteBuffer byteBuffer2 = c1en.A06;
        int i4 = c1en.A03 - 4;
        c1en.A03 = i4;
        byteBuffer2.putInt(i4, i);
        c1en.A0F(j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C58791Tcj c58791Tcj = (C58791Tcj) obj;
                if (this.A01 != c58791Tcj.A01 || this.A00 != c58791Tcj.A00 || this.A02 != c58791Tcj.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        return AnonymousClass002.A02(this.A02, (((((int) (j ^ (j >>> 32))) + 31) * 31) + this.A00) * 31);
    }
}
