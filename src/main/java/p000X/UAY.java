package p000X;

/* loaded from: classes11.dex */
public interface UAY {
    int blind(byte[] bArr, byte[] bArr2, byte[] bArr3);

    int computeSharedSecret(byte[] bArr, byte[] bArr2, byte[] bArr3);

    int getCurveBytes();

    int unblind(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z, byte[] bArr5, byte[] bArr6, byte[] bArr7);
}
