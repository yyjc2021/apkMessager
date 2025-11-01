package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.TfA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58927TfA implements U86 {
    public static final Integer A01 = C0RG.A0N;
    public Integer A00;

    public C58927TfA(int i) {
        this.A00 = A01;
    }

    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        Integer num = C0RG.A00(10)[byteBuffer.get(i)];
        C24750yX.A0G(num, 0);
        this.A00 = num;
    }

    public C58927TfA() {
        this(0);
    }
}
