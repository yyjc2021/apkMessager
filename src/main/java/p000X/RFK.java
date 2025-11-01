package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class RFK implements InterfaceC55760Ro4 {
    @Override // p000X.InterfaceC55760Ro4
    public byte[] AIf(byte[] bytes, int offset, int size) {
        return Arrays.copyOfRange(bytes, offset, size + offset);
    }
}
