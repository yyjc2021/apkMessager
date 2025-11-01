package p000X;

import java.util.Arrays;

/* renamed from: X.3Ci, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Ci {
    public int A00;
    public int A01;
    public C3JR A02;
    public short A03;
    public short A04;
    public byte[] A05;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DnsAnswer{mName=");
        sbA0k.append(this.A02);
        sbA0k.append(", mType=");
        sbA0k.append((int) this.A04);
        sbA0k.append(", mKlass=");
        sbA0k.append((int) this.A03);
        sbA0k.append(", mTtl=");
        sbA0k.append(this.A01);
        sbA0k.append(", mRdata=");
        sbA0k.append(Arrays.toString(this.A05));
        sbA0k.append(", mNumOfBytes=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }
}
