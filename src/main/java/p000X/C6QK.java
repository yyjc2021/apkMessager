package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QK implements InterfaceC162237iP {
    public byte A00;
    public byte A01;
    public int A02 = -1;
    public int A03 = -1;
    public C6QH A04;
    public C6QD A05;
    public C6QC A06;
    public C6QC A07;
    public C6QC A08;
    public C6QC A09;
    public C6QC A0A;
    public byte[] A0B;
    public byte[] A0C;
    public C6QC[] A0D;
    public String[] A0E;

    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        this.A02 = iA00 != 0 ? byteBuffer.getInt(iA00) : 0;
        this.A0B = C6Q8.A04(byteBuffer, i, 1);
    }
}
