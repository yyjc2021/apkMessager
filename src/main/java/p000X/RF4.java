package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class RF4 implements InterfaceC55758Ro2 {
    @Override // p000X.InterfaceC55758Ro2
    public byte[] AIf(byte[] bytes, int offset, int size) {
        return Arrays.copyOfRange(bytes, offset, size + offset);
    }
}
